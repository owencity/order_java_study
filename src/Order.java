public class Order {

    Product product = new Product();
    PurchasePractice pur = new PurchasePractice();

    public void order() {
        if (pur.remainingBalance > 0) {
            if(pur.remainingBalance >= product.productA) {
                pur.remainingBalance =  pur.remainingBalance - product.productA;
                System.out.print("결제되었습니다 잔액은 " + pur.remainingBalance);
            }
            else {
                int shortfall = product.productA - pur.remainingBalance;
                System.out.print(shortfall + "원이 부족합니다.");
            }
        }
       else {
           System.out.print("잔액이 0입니다.");
        }
    }
}
