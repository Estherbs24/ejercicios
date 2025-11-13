package org.ies.tierno.pojosexercises.ej4.reader;

import org.ies.tierno.pojosexercises.ej4.model.Account;
import org.ies.tierno.pojosexercises.ej4.model.Bank;
import org.ies.tierno.pojosexercises.ej4.model.Client;

import java.util.Scanner;

public class BankReader {
    private final Scanner scanner;
    private final AccountReader accountReader;

    public BankReader(Scanner scanner, AccountReader accountReader) {
        this.scanner = scanner;
        this.accountReader = accountReader;
    }

    public Bank read(){
        System.out.println("Introduce los datos del banco:");
        System.out.println("Banco:");
        String bankName = scanner.nextLine();

        System.out.println("Cuentas:");
        int cant = scanner.nextInt();
        scanner.nextLine();
        Account[] account = new Account[cant];
        for (int i = 0; i < account.length; i++) {
            account[i] = accountReader.read();
        }
        return new Bank(bankName, account);
    }
}
