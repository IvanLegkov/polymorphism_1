package deals;

public class Expenditure extends Deal {
    private String item;

    public Expenditure (String comment, int creditChange, int debitChange, String item) {
        super(comment, creditChange, debitChange);
        this.item = item;
        this.debitChange = 0;
        comment = "Покупка '" + item + "' на " + creditChange + " руб.";
        System.out.println(comment);
    }
}
