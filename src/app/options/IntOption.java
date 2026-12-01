package app.options;

public class IntOption extends Option<Integer> {
    private final int min;
    private final int max;

    public IntOption(final String question, final int min, final int max) {
        super(question);
        this.min = min;
        this.max = max;
    }

    @Override
    protected Integer parse(String input) {
        try {
            int value = Integer.parseInt(input);
            return value >= min && value <= max ? value : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    @Override
    protected String errorMessage() {
        return "entrez un nombre entier entre " + min + " et " + max + ".";
    }
}
