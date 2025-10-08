public class Main {
    public static void main(String[] args) {
        Transaction t = new Transaction(1, "Lunch", 250);
        TransactionDAO dao = new TransactionDAO();
        dao.addTransaction(t);

        System.out.println("Transaction added successfully!");
    }
}

