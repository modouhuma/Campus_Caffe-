public enum Drink {
    ATTAYA("attaya", 12), COFFEE("coffee", 56), JUICE("juice", 15), TEA("tea", 15);

    private final String displayName;
    private final double basePrice;

    Drink(String displayName, double basePrice){
        this.displayName = displayName;
        this.basePrice = basePrice;
    }

    public String getDisplayName(){
        return this.displayName;
    }

    public double getBasePrice(){
        return this.basePrice;
    }
}
