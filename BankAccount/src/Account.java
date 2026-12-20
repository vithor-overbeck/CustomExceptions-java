package bankaccount;
public class Account {

    private Integer number;
    private String holder;
    private Double balance;
    private Double withdrawLimit;

    public Account() {
    }

    public Account(Integer number, String holder, Double balance, Double withdrawLimit) {
        if (balance < 0) {
            throw new Exceptions("Initial balance cannot be negative!");
        }

        if (withdrawLimit <= 0) {
            throw new Exceptions("Withdraw limit must be positive!");
        }

        this.number = number;
        this.holder = holder;
        this.balance = balance;
        this.withdrawLimit = withdrawLimit;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public Double getWithdrawLimit() {
        return withdrawLimit;
    }

    public void setWithdrawLimit(Double withdrawLimit) {
        this.withdrawLimit = withdrawLimit;
    }

    public void deposit(Double amount) {
        if (amount <= 0) {
            throw new Exceptions("Deposit error: Amount must be positive");
        }

        balance += amount;
    }

    public void withdraw(Double amount) {
        if (amount <= 0) {
            throw new Exceptions("Withdraw error: Amount must be positive");
        }

        if (amount > withdrawLimit) {
            throw new Exceptions("Withdraw error: The amount exceeds withdraw limit");
        }

        if (amount > balance) {
            throw new Exceptions("Withdraw error: Not enough balance");
        }

        balance -= amount;
    }

    @Override
    public String toString() {
        return String.format(
                "Account %d, Holder: %s, Balance: %.2f",
                number, holder, balance
        );
    }
}
