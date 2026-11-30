import java.math.BigDecimal;
import java.util.Scanner;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
     // 구매할 상품이 존재 , 상품의 가격이 존재 , 구매할 금액이 존재,
        PurchasePractice purchasePractice = new PurchasePractice();
        Scanner scanner = new Scanner(System.in);
        int orderPrice = scanner.nextInt();
        orderPrice = purchasePractice.order(orderPrice);
        purchasePractice.order(orderPrice);
    }
}