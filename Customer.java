package Bank;

public class Customer {
    static void main(String[] args) {
        BankAccount account = new BankAccount("Sarthak ",001);
        account.depositMoney(500);
        System.out.println(account.withDrawMoney(400));
        account.depositMoney(-40);
        account.withDrawMoney(0);
    }
}
