package Bank;
 class BankAccount {
     private String nameOfAccountHolder;
     private int accountNumber;
     private double balance;


     public BankAccount(String nameOfAccountHolder, int accountNumber) {
         this.nameOfAccountHolder = nameOfAccountHolder;
         this.accountNumber = accountNumber;

     }
     public void depositMoney(double money){
         if(money <=0){
             System.out.println("Invaild Deposit : Please Enter the valid Deposit Amount");
         }else{
balance+=money;
         }
        

     }
     public double withDrawMoney(double money) {
         if (money <= 0) {
             System.out.println("Invaild WithDraw");
         } else if (balance >= money) {
             balance -= money;
             ;


         } else {
             money = balance;
             balance = 0;

         }
         return money;
     }
 }
