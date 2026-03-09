package taxes;

public class TaxDebitMinusCredit extends TaxSystem {
    private final int DEBIT_MINUS_CREDIT_TAX = 15;

    @Override
    public int calcTaxFor(int debit, int credit) {
        if (debit - credit > 0) {
            return ((debit - credit) * DEBIT_MINUS_CREDIT_TAX / 100);
        } else return 0;
    }
}
