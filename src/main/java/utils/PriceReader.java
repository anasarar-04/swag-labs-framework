package utils;

public final class PriceReader {

    private PriceReader() {
    }

    public static double read(String text) {
        int dollarIndex = text.indexOf('$');
        if (dollarIndex < 0) {
            throw new IllegalArgumentException("No $ sign found in: " + text);
        }
        String number = text.substring(dollarIndex + 1).trim();
        return Double.parseDouble(number);
    }

    public static double round2(double value) {
        return Math.round(value * 100) / 100.0;
    }
}