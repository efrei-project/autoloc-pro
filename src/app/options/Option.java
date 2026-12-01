package app.options;

import java.util.Scanner;

public abstract class Option<T> {
    private final String question;

    protected Option(final String question) {
        this.question = question;
    }

    protected abstract T parse(String input);

    protected abstract String errorMessage();

    public T ask(Scanner scanner) {
        while (true) {
            System.out.print(question + " : ");
            T value = parse(scanner.nextLine().trim());
            if (value != null) {
                return value;
            }
            System.out.println("Saisie invalide : " + errorMessage());
        }
    }
}
