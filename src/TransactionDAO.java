import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TransactionDAO {
    public void addTransaction(Transaction t) {
        Connection con = DBConnection.getConnection();
        try {
            String sql = "INSERT INTO transactions (id, description, amount) VALUES (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, t.getId());
            pst.setString(2, t.getDescription());
            pst.setDouble(3, t.getAmount());
            pst.executeUpdate();
            pst.close();
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

