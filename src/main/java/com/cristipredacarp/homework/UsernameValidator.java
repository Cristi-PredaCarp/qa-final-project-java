package com.cristipredacarp.homework;

import java.util.Scanner;

public class UsernameValidator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String username;
        boolean valid = false;

        do {
            System.out.print("Introdu un username: ");
            username = scanner.nextLine();

            boolean contineSpatii = false;

            // Verificam mai intai spatiile.
            for (int i = 0; i < username.length(); i++) {
                if (username.charAt(i) == ' ') {
                    contineSpatii = true;
                    break;
                }
            }

            if (contineSpatii) {
                System.out.println(
                        "Eroare: Username-ul nu poate contine spatii."
                );
                continue;
            }

            if (username.length() < 6 || username.length() > 12) {
                System.out.println(
                        "Eroare: Username-ul trebuie sa aiba intre 6 si 12 caractere."
                );
                continue;
            }

            boolean contineCifra = false;

            // Verificam daca exista cel putin o cifra intre 0 si 9.
            for (int i = 0; i < username.length(); i++) {
                char caracter = username.charAt(i);

                if (caracter >= '0' && caracter <= '9') {
                    contineCifra = true;
                    break;
                }
            }

            if (!contineCifra) {
                System.out.println(
                        "Eroare: Username-ul trebuie sa contina cel putin o cifra."
                );
                continue;
            }

            valid = true;

        } while (!valid);

        System.out.println("Username acceptat: " + username);
        scanner.close();
    }
}