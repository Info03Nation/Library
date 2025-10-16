package lokesh.project.Library.repository;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class DynamicTableRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Execute CREATE TABLE statement
    public void createTable(String createTableSQL) {
        jdbcTemplate.execute(createTableSQL);
    }

    // Check if table exists (PostgreSQL case-insensitive)
    public boolean tableExists(String tableName) {
        String query = "SELECT EXISTS (" +
                "SELECT FROM information_schema.tables " +
                "WHERE table_schema = 'public' " +
                "AND table_name = ?)";
        Boolean exists = jdbcTemplate.queryForObject(query, Boolean.class, tableName.toLowerCase());
        return Boolean.TRUE.equals(exists);
    }
    
//    public List<Map<String, Object>> fetchTableData(String tableName) {
//        String sql = "SELECT * FROM " + tableName.toLowerCase();
//        return jdbcTemplate.queryForList(sql);
//    }
    
}
