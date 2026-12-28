public class WalletTest {
    public static void main(String[] args){
    MomoWallet person1 = new MomoWallet("Ama Mensah", "0245829008", "1234");
    MomoWallet person2 = new MomoWallet("Ben Simmons", "0548882316", "1923");

    //A valid and invalid deposit 
        System.out.println("----Valid Desopit----");
        double amount = 3000;
        if(person1.deposit(amount)){
            System.out.println("You have deposited " + amount + " Your current balance is: " + person1.getBalance());
        };
        amount = 2500;
 if(person2.deposit(amount)){
            System.out.println("You have deposited " + amount + " Your current balance is: " + person2.getBalance());
        };

        System.out.println("----Invalid Desopit----");
        if(!person2.deposit(-40)){
              System.out.println("Transaction failed");
        };
    //A withdrawal with a wrong Pin
    System.out.println("----Withdrawal with a wrong Pin----");
person1.withdraw(20, "1325");
    //A successful withdrawal 
    System.out.println("----A Successful Withdrawal----");
    amount = 100;
if(person1.withdraw(amount, "1234")){
    System.out.println("You have withdrawn " + amount + " Your current balance is: " + person1.getBalance());
};


    //A transfer between the wallets 
    System.out.println("----A transfer between wallets ----");
    amount = 2000;
person2.transfer(person1, amount, "1923");

    //A withdrawal larger than the balance 
    System.out.println("----A Withdrawal larger than the balance----");
    amount = 8000;
person1.withdraw(amount, "1234");
    //A withdrawal that breaks the daily limit 
    
    amount = 2800;
    System.out.println("----A withdrawal that breaks the daily limit ----");
if(person1.withdraw(amount, "1234")){
    System.out.println("Successful Transaction");
};
    //A pin change 
    System.out.println("----Changing Old Pin  ----");
if(person1.changePin("1234", "1456")){
    System.out.println("Successful Pin Change");
};
   

    //Print both wallets at the end
    System.out.println(person1.toString() );
    System.out.println(person2.toString() );

    //  An invalid phone number being caught
    MomoWallet person3 = new MomoWallet("Pizzy", "238492", "1234");
    }
}