import deals.Deal;
import taxes.TaxSystem;

public class Company {
    private final String title;
    private int debit = 0;
    private int credit = 0;
    private TaxSystem taxSystem;

    public Company(String title, TaxSystem taxSystem) {
        this.title = title;
        this.taxSystem = taxSystem;
    }

    public void shiftMoney(int amount) {
        if (amount > 0) {
            debit += amount;
        } else if (amount < 0) {
            credit += Math.abs(amount);
        }
    }

    public void setTaxSystem(TaxSystem taxSystem) {
        this.taxSystem = taxSystem;
    }

    public void payTaxes() {
        System.out.println("Компания " + title + " уплатила налог в размере: "
                + taxSystem.calcTaxFor(debit, credit) + " руб.");
        debit = 0;
        credit = 0;
    }

    public void applyDeals(Deal[] deals) {
        int difference;

        for (Deal deal : deals) {
            debit += deal.getDebitChange();
            credit += deal.getCreditChange();
        }
        difference = debit - credit;

        System.out.println();
        payTaxes();
        System.out.println("Разница дохода и расхода составила " + difference + " руб.");
    }
}
