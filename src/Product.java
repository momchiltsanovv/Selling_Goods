


public record Product(String name, double price) {

    @Override
    public String toString() {
        return name + " (" + String.format("%.2f", price) + "€)";
    }
}

