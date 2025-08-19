package com.demo.javalab33.dao;

import com.demo.javalab33.model.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDao {
    
    public List<Book> getAllBooks() throws ClassNotFoundException {
        String SELECT_ALL_BOOKS_SQL = "SELECT * FROM book ORDER BY name";
        List<Book> books = new ArrayList<>();

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pttk", "root", "Duong260704");
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_BOOKS_SQL)) {
            
            System.out.println(preparedStatement);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Book book = new Book();
                book.setId(resultSet.getInt("id"));
                book.setName(resultSet.getString("name"));
                book.setPublishYear(resultSet.getInt("publishYear"));
                book.setPublisher(resultSet.getString("publisher"));
                book.setPrice(resultSet.getDouble("price"));
                books.add(book);
            }

        } catch (SQLException e) {
            printSQLException(e);
        }
        return books;
    }

    public Book getBookByName(String name) throws ClassNotFoundException {
        String SELECT_BOOK_BY_NAME_SQL = "SELECT * FROM book WHERE name = ?";
        Book book = null;

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pttk", "root", "Duong260704");
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BOOK_BY_NAME_SQL)) {
            
            preparedStatement.setString(1, name);
            System.out.println(preparedStatement);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                book = new Book();
                book.setId(resultSet.getInt("id"));
                book.setName(resultSet.getString("name"));
                book.setPublishYear(resultSet.getInt("publishYear"));
                book.setPublisher(resultSet.getString("publisher"));
                book.setPrice(resultSet.getDouble("price"));
            }

        } catch (SQLException e) {
            printSQLException(e);
        }
        return book;
    }

    public int addBook(Book book) throws ClassNotFoundException {
        String INSERT_BOOK_SQL = "INSERT INTO book (name, publishYear, publisher, price) VALUES (?, ?, ?, ?)";

        int result = 0;

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pttk", "root", "Duong260704");
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_BOOK_SQL, Statement.RETURN_GENERATED_KEYS)) {
            
            preparedStatement.setString(1, book.getName());
            preparedStatement.setInt(2, book.getPublishYear());
            preparedStatement.setString(3, book.getPublisher());
            preparedStatement.setDouble(4, book.getPrice());

            System.out.println(preparedStatement);
            result = preparedStatement.executeUpdate();

            if (result > 0) {
                ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
                if (generatedKeys.next()) {
                    book.setId(generatedKeys.getInt(1));
                }
            }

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
