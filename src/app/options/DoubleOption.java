package app.options;

public class DoubleOption extends Option<Double> {
    private final double min;

    public DoubleOption(final String question, final double min) {
        super(question);
        this.min = min;
    }

    @Override
    protected Double parse(String input) {
        try {
            double value = Double.parseDouble(input.replace(',', '.'));
            return value >= min && Double.isFinite(value) ? value : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    @Override
    protected String errorMessage() {
        return "entrez un nombre supérieur ou égal à " + min + ".";
    }
}
