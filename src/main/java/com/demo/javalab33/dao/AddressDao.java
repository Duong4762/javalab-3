package com.demo.javalab33.dao;

import com.demo.javalab33.model.Address;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AddressDao {
    
    public List<Address> getAllAddresses() throws ClassNotFoundException {
        String SELECT_ALL_ADDRESSES_SQL = "SELECT * FROM address ORDER BY city, street";
        List<Address> addresses = new ArrayList<>();

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pttk", "root", "Duong260704");
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_ADDRESSES_SQL)) {
            
            System.out.println(preparedStatement);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Address address = new Address();
                address.setId(resultSet.getInt("id"));
                address.setStreet(resultSet.getString("street"));
                address.setCity(resultSet.getString("city"));
                address.setCustomerId(resultSet.getInt("customer_id"));
                addresses.add(address);
            }

        } catch (SQLException e) {
            printSQLException(e);
        }
        return addresses;
    }

    public Address getAddressById(int id) throws ClassNotFoundException {
        String SELECT_ADDRESS_SQL = "SELECT * FROM address WHERE id = ?";
        Address address = null;

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pttk", "root", "Duong260704");
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ADDRESS_SQL)) {
            
            preparedStatement.setInt(1, id);
            System.out.println(preparedStatement);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                address = new Address();
                address.setId(resultSet.getInt("id"));
                address.setStreet(resultSet.getString("street"));
                address.setCity(resultSet.getString("city"));
                address.setCustomerId(resultSet.getInt("customer_id"));
            }

        } catch (SQLException e) {
            printSQLException(e);
        }
        return address;
    }

    public List<Address> getAddressesByCustomerId(int customerId) throws ClassNotFoundException {
        String SELECT_ADDRESSES_BY_CUSTOMER_SQL = "SELECT * FROM address WHERE customer_id = ? ORDER BY city, street";
        List<Address> addresses = new ArrayList<>();

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pttk", "root", "Duong260704");
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ADDRESSES_BY_CUSTOMER_SQL)) {
            
            preparedStatement.setInt(1, customerId);
            System.out.println(preparedStatement);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Address address = new Address();
                address.setId(resultSet.getInt("id"));
                address.setStreet(resultSet.getString("street"));
                address.setCity(resultSet.getString("city"));
                address.setCustomerId(resultSet.getInt("customer_id"));
                addresses.add(address);
            }

        } catch (SQLException e) {
            printSQLException(e);
        }
        return addresses;
    }

    public int addAddress(Address address) throws ClassNotFoundException {
        String INSERT_ADDRESS_SQL = "INSERT INTO address (street, city, customer_id) VALUES (?, ?, ?)";

        int result = 0;

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pttk", "root", "Duong260704");
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_ADDRESS_SQL, Statement.RETURN_GENERATED_KEYS)) {
            
            preparedStatement.setString(1, address.getStreet());
            preparedStatement.setString(2, address.getCity());
            preparedStatement.setInt(3, address.getCustomerId());

            System.out.println(preparedStatement);
            result = preparedStatement.executeUpdate();

            if (result > 0) {
                ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
                if (generatedKeys.next()) {
                    address.setId(generatedKeys.getInt(1));
                }
            }

        } catch (SQLException e) {
            printSQLException(e);
        }
        return result;
    }

    public int updateAddress(Address address) throws ClassNotFoundException {
        String UPDATE_ADDRESS_SQL = "UPDATE address SET street = ?, city = ?, customer_id = ? WHERE id = ?";

        int result = 0;

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pttk", "root", "Duong260704");
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_ADDRESS_SQL)) {
            
            preparedStatement.setString(1, address.getStreet());
            preparedStatement.setString(2, address.getCity());
            preparedStatement.setInt(3, address.getCustomerId());
            preparedStatement.setInt(4, address.getId());

            System.out.println(preparedStatement);
            result = preparedStatement.executeUpdate();

        } catch (SQLException e) {
            printSQLException(e);
        }
        return result;
    }

    public int deleteAddress(int id) throws ClassNotFoundException {
        String DELETE_ADDRESS_SQL = "DELETE FROM address WHERE id = ?";

        int result = 0;

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pttk", "root", "Duong260704");
             PreparedStatement preparedStatement = connection.prepareStatement(DELETE_ADDRESS_SQL)) {
            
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
