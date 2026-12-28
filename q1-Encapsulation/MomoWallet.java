
public class MomoWallet{

    private String ownerName;
    private String phoneNumber;
    private 
    String pin;
    private double balance;
    private   int withdrawnToday = 0;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.00;

    MomoWallet(String ownerName, String phoneNumber, String pin){
        this.ownerName = ownerName;
        
        this.balance = 0;

        if(pin.length() < 4){
            throw new IllegalArgumentException("The pin should be exactly four characters long");
        }
        if(phoneNumber.charAt(0) != '0' || phoneNumber.length() != 10){
            throw new IllegalArgumentException("The number must start with 0 and have ten characters");
        }
         this.phoneNumber = phoneNumber;
         this.pin = pin;
    }
    boolean deposit( double amount){
        if(amount < 0 || withdrawnToday  >= DAILY_LIMIT || amount >= DAILY_LIMIT || (this.balance + amount >= DAILY_LIMIT)){
            System.out.println("Check the amount: The amount invalid or You may have surpassed your daily limit");
            return false;
        }
        
        transactionCount+=1;
        balance+=amount;
        withdrawnToday+=amount;
        return true;
    }
    boolean withdraw(double amount, String pin){
        if( amount < 0 || amount > balance ) {
            System.out.println("Failed tansaction:  Insufficient balance");
            return false;
        }
        if(this.pin != pin){
            System.out.println("Failed transaction: Check your pin");
            return  false;
        }
        if(withdrawnToday >= DAILY_LIMIT || amount >=DAILY_LIMIT || (this.balance + amount >= DAILY_LIMIT)){
            System.out.println("DAILY LIMIT REACHED");
            return  false;
        }
        balance-=amount;
        transactionCount+=1;
        return true;
    }
    boolean transfer(MomoWallet to, double amount, String pin){
        if(to == null || to == this){
            throw new IllegalArgumentException("The receiver must be a valid account and cannot be the same person");
        }
       
        if (withdraw(amount, pin)){
System.out.println("You have sent " + amount+ " to " + to.getOwnerName()  + "\nYour current balance is: " + balance);
        };
         to.deposit(amount);
             
            transactionCount+=1;
            withdrawnToday+= amount;
            return true;
    }
    boolean changePin(String oldPin,String newPin){
        if(pin == oldPin && oldPin.length() == 4){
            pin = newPin;
            return true;
        }

        return false;
    }

    public String getOwnerName(){
        return ownerName;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public double getBalance(){
        return balance;
    }

    public int getTransactionsCount(){
        return transactionCount;
    }

    public String getMaskedPhone(){
        return phoneNumber.substring(0,3) + "****" + phoneNumber.substring(7,10);
    }

    @Override 
    public String toString(){
     System.out.println("\nOwner's Name: " + ownerName +
                        "\nPhone Number: " + getMaskedPhone() +
                        "\nBalance: " + " GHS " + String.format("%.2f", getBalance()) + "."
    );
    return " ";
    }
}