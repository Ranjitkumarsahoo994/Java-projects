import java.util.ArrayList;
class Account
{   
	private String name;
	private int    acNumber;
	private double balance;
	
	public Account(String name,int acNumber,double balance){
		 this.name=name;
		 this.acNumber=acNumber;
		 this.balance=balance;
	} 
	
	public void setName(String name){
		 this.name=name;
	}
	public String getName(){
		return name;
	}
	
	public void setAcNumber(int acNumber){
		 this.acNumber=acNumber;
	}
	public int getAcNumber(){
		return acNumber;
	}
	
	public void setBalance(double balance){
		 this.balance=balance;
	}
	public double getBalance(){
		return balance;
	}
	
	public void deposit(double amount){
		balance +=amount;
	}
	
	public void withdraw(double amount){
		balance -=amount;
	}
	
	public String getAcInfo(){
		 return "Name: "+name+",A/C Number: "+acNumber+",Balance="+balance;
			 
	}
}

//import java.util.ArrayList;
 class Bank
{   
	private ArrayList<Account> accounts;
	
	public Bank(){
		 accounts= new ArrayList<Account>();
	}
    
	public void addAccount(Account account){
		accounts.add(account);
	}
	
	public void removeAccount(Account account){
		 accounts.remove(account);
	}
	
	public void depositMoney(Account account,double amount){
		 account.deposit(amount);
	}
	
	public void withdrawMoney(Account account, double amount) {
         account.withdraw(amount);
  }
  
    public ArrayList<Account> getAccounts() {
         return accounts;
  }
}

 

//import java.util.ArrayList;
public class MainBank {
  
  // Main method, the entry point of the Java application
  public static void main(String[] args) {
    
    // Create a new Bank object
    Bank bank = new Bank();

    // Create three new Account objects with initial details
    Account account1 = new Account("Nishkanta", 15874, 50000);
    Account account2 = new Account("Kailash", 265925, 45000);
    Account account3 = new Account("Rashmi", 14587, 20000);

    // Add the three accounts to the bank
    bank.addAccount(account1);
    bank.addAccount(account2);
    bank.addAccount(account3);

    // Retrieve the list of accounts from the bank
    ArrayList<Account> accounts = bank.getAccounts();

    // Loop through each account in the accounts list
    for (Account account: accounts) {
      // Print the account information for each account
      System.out.println(account.getAcInfo());
    }

    // Print a message indicating the start of a deposit transaction
    System.out.println("\nAfter depositing 1000 into account1:");
    // Deposit 1000 into account1
    bank.depositMoney(account1, 1000);
    // Print the updated account information for account1
    System.out.println(account1.getAcInfo());

    // Print a message indicating no transaction for account2
    System.out.println("No transaction in account2:");
    // Print the account information for account2
    System.out.println(account2.getAcInfo());

    // Print a message indicating the start of a withdrawal transaction
    System.out.println("After withdrawing 5000 from account3:");
    // Withdraw 5000 from account3
    bank.withdrawMoney(account3, 5000);
    // Print the updated account information for account3
    System.out.println(account3.getAcInfo());
  }
} 