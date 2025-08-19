package com.demo.javalab33.dao;


import com.demo.javalab33.model.Account;

import java.sql.*;

public class AccountDao {
    public Account loginUser(String username, String password) throws ClassNotFoundException {
        String SELECT_USER_SQL = "SELECT a.*, c.firstname, c.lastname FROM account a " +
                                "JOIN customer c ON a.customer_id = c.id " +
                                "WHERE a.username = ? AND a.password = ?";
        Account account = null;

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pttk", "root", "Duong260704");
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_USER_SQL)) {
            
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);

            System.out.println(preparedStatement);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                account = new Account();
                account.setUsername(resultSet.getString("username"));
                account.setPassword(resultSet.getString("password"));
                account.setCustomerId(resultSet.getInt("customer_id"));
            }

        } catch (SQLException e) {
            printSQLException(e);
        }
        return account;
    }

    public int registerAccountWithCustomer(Account account, int customerId) throws ClassNotFoundException {
        String INSERT_ACCOUNT_SQL = "INSERT INTO account" +
                "  (username, password, customer_id) VALUES " +
                " (?, ?, ?);";

        int result = 0;

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pttk", "root", "Duong260704");
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_ACCOUNT_SQL)) {
            
            preparedStatement.setString(1, account.getUsername());
            preparedStatement.setString(2, account.getPassword());
            preparedStatement.setInt(3, customerId);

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
