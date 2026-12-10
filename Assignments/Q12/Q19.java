/*
 * Q19. Bank with Synchronized Threads
 * Question: Design a class Bank that uses multiple threads to perform concurrent deposit and withdrawal operations. Use synchronization to maintain consistency of the account balance.
 */

class Bank {
    private int balance = 1000;

    synchronized void deposit(int amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + ", Balance: " + balance);
    }

    synchronized void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + ", Balance: " + balance);
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    int getBalance() {
        return balance;
    }

    public static void main(String[] args) throws InterruptedException {
        Bank bank = new Bank();

        Thread t1 = new Thread(() -> bank.deposit(500));
        Thread t2 = new Thread(() -> bank.withdraw(300));
        Thread t3 = new Thread(() -> bank.deposit(200));

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Final balance = " + bank.getBalance());
    }
}
