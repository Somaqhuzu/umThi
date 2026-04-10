package com.tree.umthi.Models.Wallet;

/**
 * Blockchain Ledger
 */
public class PrimeLedger {
    public static final int total_tokens = 1_000_000;

    public PrimeLedger(){
    }

    public void transact(){
        throw new UnsupportedOperationException();
    }

    public boolean transactionSignature(){
        throw new UnsupportedOperationException();
    }
}
