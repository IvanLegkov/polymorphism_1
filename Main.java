import deals.Deal;
import deals.Expenditure;
import deals.Sale;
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
        System.out.println();

        Deal gaz = new Sale("", 0, 1_000_000, "100 куб.м. газа в Японию");
        Deal spg = new Expenditure("", 2_500_000, 0, "Установка по сжижению газа");
        Deal gaz2 = new Sale("", 0, 5_000_000, "500 куб.м. газа в Китай");
        Deal ship = new Expenditure("", 3_000_000, 0, "Сухогруз");
        gazprom.applyDeals(new Deal[]{ gaz, spg, gaz2, ship } );
    }
}
