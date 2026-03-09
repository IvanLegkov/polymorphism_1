import taxes.TaxDebit;
import taxes.TaxDebitMinusCredit;

public class Main {
    public static void main(String[] args) {

        Company rosneft = new Company("Роснефть", new TaxDebit());
        Company gazprom = new Company("Газпром", new TaxDebitMinusCredit());

        gazprom.shiftMoney(10_000);
        gazprom.shiftMoney(-2_000);
        gazprom.payTaxes();

        rosneft.shiftMoney(60_000);
        rosneft.shiftMoney(40_000);
        rosneft.payTaxes();

        rosneft.shiftMoney(100_000);
        rosneft.shiftMoney(-20_000);
        rosneft.shiftMoney(0);
        rosneft.setTaxSystem(new TaxDebitMinusCredit());
        rosneft.payTaxes();
    }
}
