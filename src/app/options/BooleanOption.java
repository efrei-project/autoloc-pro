package app.options;

public class BooleanOption extends Option<Boolean> {

    public BooleanOption(final String question) {
        super(question + " (o/n)");
    }

    @Override
    protected Boolean parse(String input) {
        if (input.equalsIgnoreCase("o") || input.equalsIgnoreCase("oui")) {
            return true;
        }
        if (input.equalsIgnoreCase("n") || input.equalsIgnoreCase("non")) {
            return false;
        }
        return null;
    }

    @Override
    protected String errorMessage() {
        return "répondez par o (oui) ou n (non).";
    }
}
