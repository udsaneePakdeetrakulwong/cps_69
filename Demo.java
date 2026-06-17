import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("ป้อนชื่อของคุณ:");
        String name = scanner.nextLine();
        System.out.println("สวัสดี, " + name + "!");
    }
}