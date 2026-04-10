package com.tree.umthi.Models.Wallet;

public class Block {
    @SuppressWarnings("unused")
    private String HashID; //Calculated using the Merkle Root Algorithm
    @SuppressWarnings("unused")
    private String prevHashID;
    private Transaction[] transactions;

    public Block(String prevHash){
        this.prevHashID = prevHash;
        this.transactions = new Transaction[10];
    }

    public void addTransaction(Transaction transaction) throws ArrayIndexOutOfBoundsException{
        transactions[transactions.length+1] = transaction;
    }

    public void calculateHash(){
        throw new UnsupportedOperationException();
    }
}
