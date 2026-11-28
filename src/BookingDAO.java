import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {
    public List<Booking> getAllBooking(){
        List<Booking>List = new ArrayList<>();
        String sql = "{CALL sp_get_all_booking()}";
        try (Connection conn = DBConnection.getConnection());
        CallableStatement cs = conn.prepareCall(sql);
        ResultSet rs = cs.executeQuery(){
    }
}
