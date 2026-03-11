package deals;

public class Sale extends Deal {
    private String item;

    public Sale (String comment, int creditChange, int debitChange, String item) {
        super(comment, creditChange, debitChange);
        this.item = item;
        this.creditChange = 0;
        comment = "Продажа '" + item + "' на " + debitChange + " руб.";
        System.out.println(comment);
    }
}
