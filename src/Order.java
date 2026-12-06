public class Order {
    public void order(PurchasePractice pur , Product prd) {
        System.out.println(pur.remainingBalance);
        int firstProductPrice = prd.productA;
        if (pur.remainingBalance > 0) {
            if(pur.remainingBalance >= prd.productA) {
                pur.remainingBalance =  pur.remainingBalance - prd.productA;
                System.out.println("결제되었습니다 잔액은 " + pur.remainingBalance);
                System.out.println("최초 구매 금액은" + firstProductPrice + "입니다." );
            }
            else {
                int shortfall = prd.productA - pur.remainingBalance;
                System.out.print(shortfall + "원이 부족합니다.");
            }
        }
       else {
           System.out.print("잔액이 0입니다.");
        }
    }
}
