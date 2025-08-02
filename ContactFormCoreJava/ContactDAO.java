package ContactFormCoreJava;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class ContactDAO {
    public boolean saveContact(Contact contact) {
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "INSERT INTO contacts (name, email, project) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, contact.getName());
            ps.setString(2, contact.getEmail());
            ps.setString(3, contact.getProject());

            int rows = ps.executeUpdate();

            ps.close();
            conn.close();

            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
