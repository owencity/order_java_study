package study.arrays;

public class ArraySearch {
    public static void main(String[] args) {
        int[] orders = {41, 12, 7};
        int[] targets = {41, 7, 99};

        for (int target : targets) {
            boolean found = false;
            for (int orderTarget : orders) {
                if (target == orderTarget) {
                    found = true;
                }
            }

            if (found) {
                System.out.print("찾았습니다.");
            } else {
                System.out.print("찾지못했습니다");
            }
        }
    }
}
