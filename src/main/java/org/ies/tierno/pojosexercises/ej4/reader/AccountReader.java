package org.ies.tierno.pojosexercises.ej4.reader;

import org.ies.tierno.pojosexercises.ej4.model.Account;
import org.ies.tierno.pojosexercises.ej4.model.Client;

import java.util.Scanner;

public class AccountReader {
    private final Scanner scanner;
    private final ClientReader clientReader;

    public AccountReader(Scanner scanner, ClientReader clientReader) {
        this.scanner = scanner;
        this.clientReader = clientReader;
    }

    public Account read() {
        System.out.println("Introduce la información de la cuenta:");
        System.out.println("IBAN:");
        int iban = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Saldo:");
        double money = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Clientes:");
        int cant = scanner.nextInt();
        scanner.nextLine();
        Client[] client = new Client[cant];
        for (int i = 0; i < client.length; i++) {
            client[i] = clientReader.read();
        }
        return new Account(iban, money, client);
    }
}
