package lokesh.project.Library.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import lokesh.project.Library.model.TableDefinition;
import lokesh.project.Library.repository.DynamicTableRepository;

@Service
public class DynamicTableService {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private DynamicTableRepository repository; // FIXED: now Spring injects it

    public String createDynamicTable(TableDefinition tableDefinition) {
        try {
            String tableName = tableDefinition.getTableName().toLowerCase();

            if (repository.tableExists(tableName)) {
                return "Table '" + tableName + "' already exists.";
            }

            StringBuilder sql = new StringBuilder("CREATE TABLE " + tableName + " (id SERIAL PRIMARY KEY");

            for (TableDefinition.ColumnDefinition column : tableDefinition.getColumns()) {
                if (column.getName().equalsIgnoreCase("id")) continue;
                sql.append(", ").append(column.getName())
                   .append(" ").append(column.getType());
            }

            sql.append(");");

            System.out.println("Executing SQL: " + sql); // debug
            repository.createTable(sql.toString());
            return "✅ Table '" + tableName + "' created successfully.";

        } catch (Exception e) {
            e.printStackTrace();
            return "❌ Error: " + e.getMessage();
        }
    }

    public List<Map<String, Object>> getTableData(String tableName) {
        try {
            String sql = "SELECT * FROM " + tableName.toLowerCase();
            return jdbcTemplate.queryForList(sql);
        } catch (Exception e) {
            e.printStackTrace();
            return List.of(); // return empty list if table not found
        }
    }
}
