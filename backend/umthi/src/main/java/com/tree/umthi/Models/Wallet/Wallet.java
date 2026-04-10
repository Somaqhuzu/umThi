package com.tree.umthi.Models.Wallet;

import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.time.LocalDateTime;

import com.tree.umthi.Models.User.User;

public class Wallet {
    private final User owner;
    private final String walletID;
    /** 
     * Each wallet has a unique RSA key pair for encryption and signing transactions 
     * The public key is used to receive tokens and verify signatures
     * The private key is used to sign transactions
    */
    private final PublicKey publicKey;
    private final PrivateKey privateKey; 
    private final Signature sign;
    public Wallet(User user,String WalletID) throws Exception {
        owner = user;
        walletID = WalletID;
        // Generate RSA Key Pair for the wallet
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
        keyGen.initialize(2048);
        KeyPair keyPair = keyGen.generateKeyPair();
        publicKey = keyPair.getPublic();
        privateKey = keyPair.getPrivate();
        sign = Signature.getInstance("SHA256withRSA");
        try {
            sign.initSign(privateKey);
        } catch (InvalidKeyException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public User getOwner() {
        return owner;
    }

    public String getWalletID() {
        return walletID;
    }

    public String getPublicKeyString() {
        return java.util.Base64.getEncoder().encodeToString(publicKey.getEncoded());
    }

    public PublicKey getPublicKey(){return publicKey;}
             
    public Transaction createTransaction(TransactionService service, int amount, PublicKey receiver){
        Transaction transaction = new Transaction(service,LocalDateTime.now(),receiver,amount);
        return transaction;
       }

    /**
     * 
     * @param transaction
     * @return a Map, whose key is the payload of the transaction and the value is the Signature
     * @throws SignatureException 
     */
    public Signature confirmTransaction(Transaction transaction) throws SignatureException {
        sign.update(transaction.toString().getBytes());
        return sign;
        }

    /**
     * 
     * @param transaction document to be verified
     * @param loadMap
     * @param sender
     * @return
     */
    public boolean verifyTransaction(Transaction transaction,Signature signature,PublicKey sender) {
        // Logic to receive a token, which would involve decrypting the encrypted hash ID and adding it to the wallet's token list
        byte[] load = transaction.toString().getBytes();
        try {
            signature.initVerify(sender);
            return signature.verify(load);
        } catch (InvalidKeyException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (SignatureException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return false;
    }
}
