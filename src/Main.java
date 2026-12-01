import java.math.BigDecimal;
import java.util.Objects;
import java.util.Scanner;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        // 구매할 상품이 존재 , 상품의 가격이 존재 , 구매할 금액이 존재,
        PurchasePractice purchasePractice = new PurchasePractice();
        Scanner scanner = new Scanner(System.in);
        System.out.println("초기금액을 한번 입력해주세요");
        int orderPrice = scanner.nextInt();
        System.out.println("구매를 진행하시겠습니까? 구매를 진행하신다면 y, 아니라면 n을 눌러주세요");
        String orderCheck = scanner.next();

        while (orderCheck.equals("y")) {

            orderPrice = purchasePractice.order(orderPrice);

            System.out.println("구매를 계속 진행하시겠습니까? 구매를 진행하신다면 y, 아니라면 n을 눌러주세요");
            orderCheck = scanner.next();
        }
        System.out.print("주문 종료");
        
    }
}