import java.util.Scanner;
class ATMCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int balance, withdraw;

        System.out.print("Enter available balance: ");
        balance = sc.nextInt();

        System.out.print("Enter withdrawal amount: ");
        withdraw = sc.nextInt();

        if (withdraw <= balance) {
            System.out.println("Transaction Allowed");
        }
    }
}
