package com.tree.umthi.Models.Wallet;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.time.LocalDateTime;
import java.util.Base64;

public record Transaction(
    TransactionService service,LocalDateTime time, PublicKey receiver,double amount) {

    @Override
    public String toString(){
        String receiverKey = Base64.getEncoder().encodeToString(receiver.getEncoded());
        return service.toString() + "\n" + time.toString()+ "\n" + receiverKey + "\n" + amount;
    }

    @Override
    public boolean equals(Object transaction){
        if(transaction instanceof Transaction){
            Transaction trans = (Transaction)transaction;
            return (service.equals(trans.service()) && time.equals(trans.time()) && amount == trans.amount());
        }
        return false;
    }

    public String HashID(){
        MessageDigest md;
        try {
            md = MessageDigest.getInstance("SHA-256");
            md.digest(toString().getBytes());
        return Base64.getEncoder().encodeToString(md.digest());
        } catch (NoSuchAlgorithmException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return "";
    }

}
