package org.ies.tierno.pojosexercises.ej4.model;

import java.util.Arrays;
import java.util.Objects;

public class Account {
    private int iban;
    private double money;
    private Client[] client;

    public Account(int iban, double money, Client[] client) {
        this.iban = iban;
        this.money = money;
        this.client = client;
    }

    public int getIban() {
        return iban;
    }

    public void setIban(int iban) {
        this.iban = iban;
    }

    public double getMoney() {
        return money;
    }

    public void setMoney(double money) {
        this.money = money;
    }

    public Client[] getClient() {
        return client;
    }

    public void setClient(Client[] client) {
        this.client = client;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Account cuenta = (Account) o;
        return iban == cuenta.iban && Double.compare(money, cuenta.money) == 0 && Objects.deepEquals(client, cuenta.client);
    }

    @Override
    public int hashCode() {
        return Objects.hash(iban, money, Arrays.hashCode(client));
    }

    @Override
    public String toString() {
        return "Cuenta{" +
                "iban=" + iban +
                ", money=" + money +
                ", client=" + Arrays.toString(client) +
                '}';
    }
}
