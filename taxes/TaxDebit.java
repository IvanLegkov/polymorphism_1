package taxes;

public class TaxDebit extends TaxSystem {
    private final int DEBIT_TAX = 6;

    @Override
    public int calcTaxFor(int debit, int credit) {
        return (debit * DEBIT_TAX / 100);
    }
}
