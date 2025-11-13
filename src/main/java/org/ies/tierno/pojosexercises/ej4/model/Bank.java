package org.ies.tierno.pojosexercises.ej4.model;

import java.util.Arrays;
import java.util.Objects;

public class Bank {
    private String bankName;
    private Account[] account;

    public Bank(String bankName, Account[] account){
        this.bankName = bankName;
        this.account = account;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public Account[] getAccount() {
        return account;
    }

    public void setAccount(Account[] account) {
        this.account = account;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Bank banco = (Bank) o;
        return Objects.equals(bankName, banco.bankName) && Objects.deepEquals(account, banco.account);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bankName, Arrays.hashCode(account));
    }

    @Override
    public String toString() {
        return "Banco{" +
                "bankName='" + bankName + '\'' +
                ", account=" + Arrays.toString(account) +
                '}';
    }
}
