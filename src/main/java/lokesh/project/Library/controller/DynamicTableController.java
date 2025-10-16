package lokesh.project.Library.controller;

import lokesh.project.Library.model.TableDefinition;
import lokesh.project.Library.service.DynamicTableService;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tables")
public class DynamicTableController {

    @Autowired
    private DynamicTableService service;

    @GetMapping("/create")
    public String createTableGet() {
        return "Send a POST request with JSON body to create a table.";
    }

    @GetMapping("/data/{tableName}")
    public List<Map<String, Object>> getTableData(@PathVariable String tableName) {
        return service.getTableData(tableName);
    }
    
    @PostMapping("/create")
    public String createTablePost(@RequestBody TableDefinition tableDefinition) {
        return service.createDynamicTable(tableDefinition);
    }
}
