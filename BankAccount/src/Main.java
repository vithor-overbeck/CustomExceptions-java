package bankaccount;
void main() {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    try {
        IO.println("Enter account data");

        IO.print("Number: ");
        Integer number = sc.nextInt();
        sc.nextLine();

        IO.print("Holder: ");
        String holder = sc.nextLine();

        IO.print("Initial balance: ");
        Double balance = sc.nextDouble();

        IO.print("Withdraw limit: ");
        Double withdrawLimit = sc.nextDouble();

        Account acc = new Account(number, holder, balance, withdrawLimit);

        IO.print("\nEnter amount for deposit: ");
        Double deposit = sc.nextDouble();

        acc.deposit(deposit);

        IO.print("\nEnter amount for withdraw: ");
        Double amount = sc.nextDouble();

        acc.withdraw(amount);

        IO.println(acc);
    }
    catch (Exceptions e) {
        IO.println("Invalid!");
        IO.println(e.getMessage());
    }
    catch (RuntimeException e) {
        IO.println("Unexpected error!");
        IO.println(e.getMessage());
        e.printStackTrace();
    }
    finally {
        sc.close();
    }
}