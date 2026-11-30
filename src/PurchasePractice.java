public class PurchasePractice   {
    int productA = 1000;
    int remainingBalance = 0;

    public int order(int chargePrice) {
        if(chargePrice >= productA) {
           remainingBalance =  chargePrice - productA;
           System.out.print("결제되었습니다 잔액은 " + remainingBalance);
           return remainingBalance;
        }
        else {
            int shortfall = productA - chargePrice;
            System.out.print(shortfall + "원이 부족합니다.");
            return chargePrice;
        }
    }
}
