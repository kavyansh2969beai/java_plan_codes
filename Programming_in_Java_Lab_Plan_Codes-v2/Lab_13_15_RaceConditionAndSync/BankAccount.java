public class BankAccount {
    private int balance = 1000;

    public void depositUnsync(int amount) {
        int temp = balance;
        try { Thread.sleep(1); } catch (InterruptedException ignored) {}
        balance = temp + amount;
    }

    public synchronized void depositSync(int amount) {
        int temp = balance;
        try { Thread.sleep(1); } catch (InterruptedException ignored) {}
        balance = temp + amount;
    }

    public int getBalance() {
        return balance;
    }

    public void reset() {
        balance = 1000;
    }
}
