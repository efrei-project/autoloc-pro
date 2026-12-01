package app.options;

public class StringOption extends Option<String> {
    private final boolean allowEmpty;

    public StringOption(final String question) {
        this(question, false);
    }

    public StringOption(final String question, final boolean allowEmpty) {
        super(question);
        this.allowEmpty = allowEmpty;
    }

    @Override
    protected String parse(String input) {
        return input.isEmpty() && !allowEmpty ? null : input;
    }

    @Override
    protected String errorMessage() {
        return "ce champ est obligatoire.";
    }
}
