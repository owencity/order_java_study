import java.math.BigDecimal;
import java.util.Objects;
import java.util.Scanner;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        // 구매할 상품이 존재 , 상품의 가격이 존재 , 구매할 금액이 존재,
        // 20261202 리팩토링
        Product prd = new Product();
        Order order = new Order();
        PurchasePractice pur = new PurchasePractice();

        Scanner scanner = new Scanner(System.in);
        System.out.println("구매를 진행하시겠습니까? 구매를 진행하신다면 y, 아니라면 n을 눌러주세요");
        String orderCheck = scanner.next();

        while (orderCheck.equals("y")) {
            order.order(pur, prd);
            System.out.println("구매를 계속 진행하시겠습니까? 구매를 진행하신다면 y, 아니라면 n을 눌러주세요");
            orderCheck = scanner.next();
//            prd.changePrice(prd);
            prd.changePrice();
        }
        System.out.print("주문 종료");
    }
}