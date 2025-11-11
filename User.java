package com.labs;
import java.util.Scanner;
/*
WAP for the following requirement:
  A bank allows its users to open account,withdraw money,deposit money,
  check their balance,transfer to another acccount and many other
  features.
  Design a java application to replicate the features of a banking
  application like YONO,iMobile,HDFC etc.
*/
class Bank{
String bankName;
String branchCode;
String ifscCode;
Account account;//Every Bank HAS-A Account
public void openAccount(Account account){
System.out.println("Congratulations.Acount has been created.");
}
public void deposite(double amount,Account account,long accNumber) {
	account.balance=account.balance+amount;
	System.out.println("Rs. "+amount+ "has been credited to your account no. "+accNumber);
}
public void withdraw(double amount,Account account){
if(amount<=account.balance){
account.balance = account.balance - amount;
System.out.println("Rs. "+amount+" has been debited from your account no. "
                    +account.accNumber);
}
else{
System.out.println("Insufficient funds.Try Again");
}
}
public void displayBalance( Account account) {
	System.out.println("Your Account balance is"+account.balance);
}
}
class Account{
long accNumber;
String accUserName;
long mobileNo;
String mailId;
double balance;
}
class User{
public static void main(String []args){
Bank bank1 = new Bank();
//.....
Account acc1 = new Account();
//....
bank1.openAccount(acc1);
bank1.deposite(1000,acc1,215543326);
bank1.displayBalance(acc1);
}
}

