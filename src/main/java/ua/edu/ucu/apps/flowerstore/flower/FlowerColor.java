package ua.edu.ucu.apps.flowerstore.flower;

/**
 * Flower colours and their hexadecimal codes.
 */
public enum FlowerColor {
    RED("#FF0000"), BLUE("#0000FF"), WHITE("#FFFFFF"), YELLOW("#FFFF00");

    private final String hexCode;

    FlowerColor(String hexCode) { this.hexCode = hexCode; }

    @Override
    public String toString() { return hexCode; }
}
