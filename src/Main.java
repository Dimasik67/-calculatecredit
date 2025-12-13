
public class Main {

    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();

        int sumCredit = 1_000_000;
        int month = 12;
        double percentCredit = 9.99;

        double monthlyPayment = (int) service.calculate(sumCredit, month, percentCredit);

        System.out.println("Ежемесячный платеж = " + Math.round(monthlyPayment) + " руб.");
        System.out.println("Процентная ставка = " + percentCredit + " %");

    }
}