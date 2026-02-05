//import org.apache.catalina.User;
//import org.springframework.jdbc.core.RowMapper;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//
//public class UserRowMapper implements RowMapper<User> {
//
//    @Override
//    public User mapRow(ResultSet rs, int rowNum) throws SQLException {
//        User user = new User();
//        user.setUserId(rs.getInt("id"));
//        user.setName(rs.getString("name"));
//        user.setEmail(rs.getString("email"));
//        user.setRole(rs.getString("role"));
//        user.setStatus(rs.getString("status"));
//        return user;
//    }
//}
