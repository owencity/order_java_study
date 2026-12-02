import java.util.Scanner;

public class Product {

    int productA = 1000;
    Scanner scanner = new Scanner(System.in);

    public void changePrice() {
        System.out.println("판매자님 가격을 바꾸실 예정입니까? 바꾸실거라면 y , 아니라면 n을 선택해주세요");
        String yn = scanner.next();
        if(yn.equals("y")) {
            System.out.println("바꿀 가격을 입력해주세요");
            productA = scanner.nextInt();
        }
    }
}
