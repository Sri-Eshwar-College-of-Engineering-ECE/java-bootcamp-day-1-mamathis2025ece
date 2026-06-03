class Bank {
	int balance = 10000;

    void deposit()
    {
        int depositAmount = 2000;
        balance = balance + depositAmount;

        System.out.println("Current Balance: 10000");
        System.out.println("Deposit Amount: " + depositAmount);
        System.out.println("Updated Balance: " + balance);
    }

    public static void main(String[] args)
    {
        Bank b = new Bank();
        b.deposit();
    }


}
