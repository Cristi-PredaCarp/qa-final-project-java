package com.cristipredacarp.homework;

public class Main {

    public static void main(String[] args) {
        UserRepository repository = new UserRepository();

        try {
            repository.addUser(new User("testuser", 25));
        } catch (InvalidUserDataException e) {
            System.out.println("Eroare: " + e.getMessage());
        }

        try {
            repository.addUser(
                    new AdminUser("admin", 30, "full_access")
            );
        } catch (InvalidUserDataException e) {
            System.out.println("Eroare: " + e.getMessage());
        }

        try {
            repository.addUser(new User("ab", 22));
        } catch (InvalidUserDataException e) {
            System.out.println("Eroare: " + e.getMessage());
        }

        try {
            repository.addUser(new User("baduser", -5));
        } catch (InvalidUserDataException e) {
            System.out.println("Eroare: " + e.getMessage());
        }

        try {
            repository.addUser(null);
        } catch (InvalidUserDataException e) {
            System.out.println("Eroare: " + e.getMessage());
        }

        try {
            repository.addUser(new User(null, 20));
        } catch (InvalidUserDataException e) {
            System.out.println("Eroare: " + e.getMessage());
        }

        System.out.println("\nUtilizatori adaugati cu succes:");

        for (User user : repository.getUsers()) {
            System.out.println(user);
        }
    }
}
