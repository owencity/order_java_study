import java.util.Scanner;

public class Product {

    int productA = 1000;
    Scanner scanner = new Scanner(System.in);

    public void changePrice(Product prd) {
        System.out.println("판매자님 가격을 바꾸실 예정입니까? 바꾸실거라면 y , 아니라면 n을 선택해주세요");
        String yn = scanner.next();
        if(yn.equals("y")) {
            System.out.println("바꿀 가격을 입력해주세요");
            int changePrice = scanner.nextInt();
            while(changePrice < 0) {
                System.out.println("상품값은 음수일수 없습니다 재 조정해주세요");
                changePrice = scanner.nextInt();
            }
            prd.productA = changePrice;
        }
    }
}
