package com.demo.javalab33.dao;

import com.demo.javalab33.model.OrderDetail;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDetailDao {
    
    public List<OrderDetail> getAllOrderDetails() throws ClassNotFoundException {
        String SELECT_ALL_ORDER_DETAILS_SQL = "SELECT * FROM order_detail ORDER BY id";
        List<OrderDetail> orderDetails = new ArrayList<>();

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pttk", "root", "Duong260704");
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_ORDER_DETAILS_SQL)) {
            
            System.out.println(preparedStatement);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                OrderDetail orderDetail = new OrderDetail();
                orderDetail.setId(resultSet.getInt("id"));
                orderDetail.setCustomerId(resultSet.getInt("customer_id"));
                orderDetail.setAddressId(resultSet.getInt("address_id"));
                orderDetail.setBookId(resultSet.getInt("book_id"));
                orderDetail.setQuantity(resultSet.getInt("quantity"));
                orderDetail.setTotalPrice(resultSet.getDouble("total_price"));
                orderDetails.add(orderDetail);
            }

        } catch (SQLException e) {
            printSQLException(e);
        }
        return orderDetails;
    }

    public OrderDetail getOrderDetailById(int id) throws ClassNotFoundException {
        String SELECT_ORDER_DETAIL_SQL = "SELECT * FROM order_detail WHERE id = ?";
        OrderDetail orderDetail = null;

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pttk", "root", "Duong260704");
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ORDER_DETAIL_SQL)) {
            
            preparedStatement.setInt(1, id);
            System.out.println(preparedStatement);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                orderDetail = new OrderDetail();
                orderDetail.setId(resultSet.getInt("id"));
                orderDetail.setCustomerId(resultSet.getInt("customer_id"));
                orderDetail.setAddressId(resultSet.getInt("address_id"));
                orderDetail.setBookId(resultSet.getInt("book_id"));
                orderDetail.setQuantity(resultSet.getInt("quantity"));
                orderDetail.setTotalPrice(resultSet.getDouble("total_price"));
            }

        } catch (SQLException e) {
            printSQLException(e);
        }
        return orderDetail;
    }

    public List<OrderDetail> getOrderDetailsByCustomerId(int customerId) throws ClassNotFoundException {
        String SELECT_ORDER_DETAILS_BY_CUSTOMER_SQL = "SELECT * FROM order_detail WHERE customer_id = ? ORDER BY id";
        List<OrderDetail> orderDetails = new ArrayList<>();

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pttk", "root", "Duong260704");
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ORDER_DETAILS_BY_CUSTOMER_SQL)) {
            
            preparedStatement.setInt(1, customerId);
            System.out.println(preparedStatement);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                OrderDetail orderDetail = new OrderDetail();
                orderDetail.setId(resultSet.getInt("id"));
                orderDetail.setCustomerId(resultSet.getInt("customer_id"));
                orderDetail.setAddressId(resultSet.getInt("address_id"));
                orderDetail.setBookId(resultSet.getInt("book_id"));
                orderDetail.setQuantity(resultSet.getInt("quantity"));
                orderDetail.setTotalPrice(resultSet.getDouble("total_price"));
                orderDetails.add(orderDetail);
            }

        } catch (SQLException e) {
            printSQLException(e);
        }
        return orderDetails;
    }

    public int addOrderDetail(OrderDetail orderDetail) throws ClassNotFoundException {
        String INSERT_ORDER_DETAIL_SQL = "INSERT INTO order_detail (customer_id, address_id, book_id, quantity, total_price) VALUES (?, ?, ?, ?, ?)";

        int result = 0;

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pttk", "root", "Duong260704");
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_ORDER_DETAIL_SQL, Statement.RETURN_GENERATED_KEYS)) {
            
            preparedStatement.setInt(1, orderDetail.getCustomerId());
            preparedStatement.setInt(2, orderDetail.getAddressId());
            preparedStatement.setInt(3, orderDetail.getBookId());
            preparedStatement.setInt(4, orderDetail.getQuantity());
            preparedStatement.setDouble(5, orderDetail.getTotalPrice());

            System.out.println(preparedStatement);
            result = preparedStatement.executeUpdate();

            if (result > 0) {
                ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
                if (generatedKeys.next()) {
                    orderDetail.setId(generatedKeys.getInt(1));
                }
            }

        } catch (SQLException e) {
            printSQLException(e);
        }
        return result;
    }

    public int updateOrderDetail(OrderDetail orderDetail) throws ClassNotFoundException {
        String UPDATE_ORDER_DETAIL_SQL = "UPDATE order_detail SET customer_id = ?, address_id = ?, book_id = ?, quantity = ?, total_price = ? WHERE id = ?";

        int result = 0;

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pttk", "root", "Duong260704");
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_ORDER_DETAIL_SQL)) {
            
            preparedStatement.setInt(1, orderDetail.getCustomerId());
            preparedStatement.setInt(2, orderDetail.getAddressId());
            preparedStatement.setInt(3, orderDetail.getBookId());
            preparedStatement.setInt(4, orderDetail.getQuantity());
            preparedStatement.setDouble(5, orderDetail.getTotalPrice());
            preparedStatement.setInt(6, orderDetail.getId());

            System.out.println(preparedStatement);
            result = preparedStatement.executeUpdate();

        } catch (SQLException e) {
            printSQLException(e);
        }
        return result;
    }

    public int deleteOrderDetail(int id) throws ClassNotFoundException {
        String DELETE_ORDER_DETAIL_SQL = "DELETE FROM order_detail WHERE id = ?";

        int result = 0;

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pttk", "root", "Duong260704");
             PreparedStatement preparedStatement = connection.prepareStatement(DELETE_ORDER_DETAIL_SQL)) {
            
            preparedStatement.setInt(1, id);
            System.out.println(preparedStatement);
            result = preparedStatement.executeUpdate();

        } catch (SQLException e) {
            printSQLException(e);
        }
        return result;
    }

    private void printSQLException(SQLException ex) {
        for (Throwable e: ex) {
            if (e instanceof SQLException) {
                e.printStackTrace(System.err);
                System.err.println("SQLState: " + ((SQLException) e).getSQLState());
                System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
                System.err.println("Message: " + e.getMessage());
                Throwable t = ex.getCause();
                while (t != null) {
                    System.out.println("Cause: " + t);
                    t = t.getCause();
                }
            }
        }
    }
}
