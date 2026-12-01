package app.commands;

import app.options.Option;
import rental.RentalAgency;

import java.util.Scanner;

public abstract class Command {
    private Scanner scanner;

    public final void run(Scanner scanner, RentalAgency agency) {
        this.scanner = scanner;
        execute(agency);
    }

    protected abstract void execute(RentalAgency agency);

    protected <T> T ask(Option<T> option) {
        return option.ask(scanner);
    }
}
