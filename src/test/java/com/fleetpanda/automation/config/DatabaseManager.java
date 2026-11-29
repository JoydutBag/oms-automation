package com.fleetpanda.automation.config;

import java.sql.*;
import java.util.Optional;
import java.util.UUID;

public final class DatabaseManager implements AutoCloseable {
    private final Connection connection;

    public record OrderData(String orderId, String product, int quantity, String status) {
    }

    public DatabaseManager() throws SQLException {
        connection = DriverManager.getConnection("jdbc:h2:mem:oms_" + UUID.randomUUID(), "sa", "");
        try (Statement statement = connection.createStatement()) {
            statement.execute("CREATE TABLE orders (order_id VARCHAR(50) PRIMARY KEY, product VARCHAR(100), quantity INT, status VARCHAR(50))");
        } catch (SQLException e) {
            connection.close();
            throw e;
        }
    }

    public void saveOrder(OrderData order) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement("MERGE INTO orders KEY(order_id) VALUES (?, ?, ?, ?)")) {
            statement.setString(1, order.orderId());
            statement.setString(2, order.product());
            statement.setInt(3, order.quantity());
            statement.setString(4, order.status());
            statement.executeUpdate();
        }
    }

    public Optional<OrderData> getOrder(String id) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement("SELECT * FROM orders WHERE order_id = ?")) {
            statement.setString(1, id);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? Optional.of(new OrderData(result.getString("order_id"), result.getString("product"), result.getInt("quantity"), result.getString("status"))) : Optional.empty();
            }
        }
    }

    public void close() throws SQLException {
        connection.close();
    }
}
