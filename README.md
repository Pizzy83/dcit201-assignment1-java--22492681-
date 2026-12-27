# dcit201-assignment1-java--22492681-
Pius Fiebor Seyram Korku - 22492681
The link to the repository - https://github.com/Pizzy83/dcit201-assignment1-java--22492681-.git
Question 1 can be run by running the WalletTest.java file in an appropriate java IDE 
Output of question 1
----Valid Desopit----
You have deposited 3000.0 Your current balance is: 3000.0
You have deposited 2500.0 Your current balance is: 2500.0
----Invalid Desopit----
Check the amount: The amount invalid or You may have surpassed your daily limit
Transaction failed
----Withdrawal with a wrong Pin----
Failed transaction: Check your pin
----A Successful Withdrawal----
You have withdrawn 100.0 Your current balance is: 2900.0
----A transfer between wallets ----
You have sent 2000.0 to Ama Mensah
Your current balance is: 500.0
----A Withdrawal larger than the balance----
Failed tansaction:  Insufficient balance
----A withdrawal that breaks the daily limit ----
DAILY LIMIT REACHED
----Changing Old Pin  ----
Successful Pin Change

Owner's Name: Ama Mensah
Phone Number: 024****008
Balance:  GHS 4900.00.
 

Owner's Name: Ben Simmons
Phone Number: 054****316
Balance:  GHS 500.00.
 
Exception in thread "main" java.lang.IllegalArgumentException: The number must start with 0 and have ten characters
        at MomoWallet.<init>(MomoWallet.java:22)
        at WalletTest.main(WalletTest.java:60)
 
