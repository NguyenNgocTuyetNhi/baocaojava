package com.example.java.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.Statement; // ✅ thêm dòng này đúng vị trí
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



@RestController
@RequestMapping("/api/database")
public class DatabaseController {
    
    @Autowired
    private DataSource dataSource;
    
    @GetMapping("/tables")
    public ResponseEntity<Map<String, Object>> getTables() {
        Map<String, Object> response = new HashMap<>();
        
        try (Connection connection = dataSource.getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();
            ResultSet tables = metaData.getTables("java", null, null, new String[]{"TABLE"});
            
            List<Map<String, Object>> tableList = new ArrayList<>();
            while (tables.next()) {
                String tableName = tables.getString("TABLE_NAME");
                Map<String, Object> tableInfo = new HashMap<>();
                tableInfo.put("name", tableName);
                
                // Get columns for this table
                ResultSet columns = metaData.getColumns("java", null, tableName, null);
                List<Map<String, Object>> columnList = new ArrayList<>();
                while (columns.next()) {
                    Map<String, Object> column = new HashMap<>();
                    column.put("name", columns.getString("COLUMN_NAME"));
                    column.put("type", columns.getString("TYPE_NAME"));
                    column.put("size", columns.getInt("COLUMN_SIZE"));
                    column.put("nullable", columns.getString("IS_NULLABLE"));
                    columnList.add(column);
                }
                tableInfo.put("columns", columnList);
                tableList.add(tableInfo);
            }
            
            response.put("status", "success");
            response.put("tables", tableList);
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    @GetMapping("/addresses-structure")
    public ResponseEntity<Map<String, Object>> getAddressesStructure() {
        Map<String, Object> response = new HashMap<>();
        
        try (Connection connection = dataSource.getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();
            ResultSet columns = metaData.getColumns("java", null, "addresses", null);
            
            List<String> columnNames = new ArrayList<>();
            while (columns.next()) {
                columnNames.add(columns.getString("COLUMN_NAME"));
            }
            
            response.put("status", "success");
            response.put("column_names", columnNames);
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    @GetMapping("/users-structure")
    public ResponseEntity<Map<String, Object>> getUsersStructure() {
        Map<String, Object> response = new HashMap<>();
        
        try (Connection connection = dataSource.getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();
            ResultSet columns = metaData.getColumns("java", null, "users", null);
            
            List<String> columnNames = new ArrayList<>();
            while (columns.next()) {
                columnNames.add(columns.getString("COLUMN_NAME"));
            }
            
            response.put("status", "success");
            response.put("column_names", columnNames);
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    @GetMapping("/carts-structure")
    public ResponseEntity<Map<String, Object>> getCartsStructure() {
        Map<String, Object> response = new HashMap<>();
        
        try (Connection connection = dataSource.getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();
            ResultSet columns = metaData.getColumns("java", null, "carts", null);
            
            List<String> columnNames = new ArrayList<>();
            while (columns.next()) {
                columnNames.add(columns.getString("COLUMN_NAME"));
            }
            
            response.put("status", "success");
            response.put("column_names", columnNames);
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    @GetMapping("/orders-structure")
    public ResponseEntity<Map<String, Object>> getOrdersStructure() {
        Map<String, Object> response = new HashMap<>();
        
        try (Connection connection = dataSource.getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();
            ResultSet columns = metaData.getColumns("java", null, "orders", null);
            
            List<String> columnNames = new ArrayList<>();
            while (columns.next()) {
                columnNames.add(columns.getString("COLUMN_NAME"));
            }
            
            response.put("status", "success");
            response.put("column_names", columnNames);
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    @GetMapping("/cart-items-structure")
    public ResponseEntity<Map<String, Object>> getCartItemsStructure() {
        Map<String, Object> response = new HashMap<>();
        
        try (Connection connection = dataSource.getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();
            ResultSet columns = metaData.getColumns("java", null, "cart_items", null);
            
            List<String> columnNames = new ArrayList<>();
            while (columns.next()) {
                columnNames.add(columns.getString("COLUMN_NAME"));
            }
            
            response.put("status", "success");
            response.put("column_names", columnNames);
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    @GetMapping("/order-items-structure")
    public ResponseEntity<Map<String, Object>> getOrderItemsStructure() {
        Map<String, Object> response = new HashMap<>();
        
        try (Connection connection = dataSource.getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();
            ResultSet columns = metaData.getColumns("java", null, "order_items", null);
            
            List<String> columnNames = new ArrayList<>();
            while (columns.next()) {
                columnNames.add(columns.getString("COLUMN_NAME"));
            }
            
            response.put("status", "success");
            response.put("column_names", columnNames);
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    @GetMapping("/test-connection")
    public ResponseEntity<Map<String, Object>> testConnection() {
        Map<String, Object> response = new HashMap<>();
        
        try (Connection connection = dataSource.getConnection()) {
            response.put("status", "success");
            response.put("message", "Database connection successful");
            response.put("database", connection.getCatalog());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Database connection failed: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    @GetMapping("/update-menu-table")
    public ResponseEntity<Map<String, Object>> updateMenuTable() {
        Map<String, Object> response = new HashMap<>();
        
        try (Connection connection = dataSource.getConnection()) {
            Statement statement = connection.createStatement();
            
            // Add new columns to menus table
            try {
                statement.execute("ALTER TABLE menus ADD COLUMN description TEXT");
            } catch (Exception e) {
                System.out.println("description column might already exist");
            }
            
            try {
                statement.execute("ALTER TABLE menus ADD COLUMN image_url VARCHAR(500)");
            } catch (Exception e) {
                System.out.println("image_url column might already exist");
            }
            
            response.put("status", "success");
            response.put("message", "Menu table updated successfully with description and image_url columns");
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to update menu table: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    @GetMapping("/create-menus-table")
    public ResponseEntity<Map<String, Object>> createMenusTable() {
        Map<String, Object> response = new HashMap<>();
        
        try (Connection connection = dataSource.getConnection()) {
            Statement statement = connection.createStatement();
            
            String createMenusTable = "CREATE TABLE IF NOT EXISTS menus (" +
                "menu_id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "name VARCHAR(255) NOT NULL, " +
                "url VARCHAR(500), " +
                "icon VARCHAR(100), " +
                "position INT DEFAULT 0, " +
                "is_active BOOLEAN DEFAULT TRUE, " +
                "parent_id BIGINT NULL, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP" +
                ")";
            statement.execute(createMenusTable);
            
            response.put("status", "success");
            response.put("message", "Menus table created successfully");
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to create menus table: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        Map<String, Object> response = new HashMap<>();
        
        try (Connection connection = dataSource.getConnection()) {
            // Get total products count
            int totalProducts = 0;
            try (var stmt = connection.prepareStatement("SELECT COUNT(*) FROM products")) {
                var rs = stmt.executeQuery();
                if (rs.next()) {
                    totalProducts = rs.getInt(1);
                }
            }
            
            // Get total users count
            int totalUsers = 0;
            try (var stmt = connection.prepareStatement("SELECT COUNT(*) FROM users")) {
                var rs = stmt.executeQuery();
                if (rs.next()) {
                    totalUsers = rs.getInt(1);
                }
            }
            
            // Get total orders count
            int totalOrders = 0;
            try (var stmt = connection.prepareStatement("SELECT COUNT(*) FROM orders")) {
                var rs = stmt.executeQuery();
                if (rs.next()) {
                    totalOrders = rs.getInt(1);
                }
            }
            
            // Get total revenue (sum of completed payments). Fallback to orders total_amount if payments table not available
            double totalRevenue = 0.0;
            try (var stmt = connection.prepareStatement(
                    "SELECT COALESCE(SUM(amount), 0) FROM payments WHERE status = 'COMPLETED'")) {
                var rs = stmt.executeQuery();
                if (rs.next()) {
                    totalRevenue = rs.getBigDecimal(1) != null ? rs.getBigDecimal(1).doubleValue() : 0.0;
                }
            } catch (Exception ignore) {
                // Fallback: sum orders by fulfilled statuses when payments table doesn't exist
                try (var fallbackStmt = connection.prepareStatement(
                        "SELECT COALESCE(SUM(total_amount), 0) FROM orders WHERE order_status IN ('CONFIRMED','SHIPPED','DELIVERED')")) {
                    var rs = fallbackStmt.executeQuery();
                    if (rs.next()) {
                        totalRevenue = rs.getDouble(1);
                    }
                } catch (Exception innerIgnore) {
                    totalRevenue = 0.0;
                }
            }
            
            response.put("status", "success");
            response.put("totalProducts", totalProducts);
            response.put("totalUsers", totalUsers);
            response.put("totalOrders", totalOrders);
            response.put("totalRevenue", totalRevenue);
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @GetMapping("/revenue-by-day")
    public ResponseEntity<Map<String, Object>> getRevenueByDay() {
        Map<String, Object> response = new HashMap<>();
        try (Connection connection = dataSource.getConnection()) {
            // Query tổng hợp doanh thu 7 ngày gần nhất
            String sql = "SELECT DATE(order_date) as day, SUM(total_amount) as total " +
                         "FROM orders WHERE order_status IN ('DELIVERED','CONFIRMED','SHIPPED') "+
                         "GROUP BY day ORDER BY day DESC LIMIT 7";
            var stmt = connection.prepareStatement(sql);
            var rs = stmt.executeQuery();
            List<Map<String, Object>> data = new ArrayList<>();
            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("day", rs.getString("day"));
                row.put("total", rs.getDouble("total"));
                data.add(row);
            }
            java.util.Collections.reverse(data);
            response.put("status", "success");
            response.put("data", data);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}
