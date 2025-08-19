<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.demo.javalab33.dao.BookDao" %>
<%@ page import="com.demo.javalab33.model.Book" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Select Book</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 20px;
            background-color: #f5f5f5;
        }
        .container {
            max-width: 1000px;
            margin: 30px auto;
            padding: 30px;
            background-color: white;
            border: 1px solid #ddd;
            border-radius: 5px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        h1 {
            text-align: center;
            color: #333;
            margin-bottom: 30px;
        }
        .welcome {
            background-color: #e3f2fd;
            padding: 15px;
            margin-bottom: 25px;
            border-radius: 4px;
            border-left: 4px solid #2196F3;
        }
        .welcome p {
            margin: 0;
            color: #1565c0;
            font-weight: bold;
        }
        .message {
            padding: 15px;
            margin-bottom: 20px;
            border-radius: 4px;
            border-left: 4px solid;
        }
        .success {
            background-color: #e8f5e8;
            color: #2e7d32;
            border-left-color: #4CAF50;
        }
        .error {
            background-color: #ffebee;
            color: #d32f2f;
            border-left-color: #f44336;
        }
        .book-table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 25px;
            box-shadow: 0 1px 3px rgba(0,0,0,0.1);
        }
        .book-table th, .book-table td {
            border: 1px solid #ddd;
            padding: 12px;
            text-align: left;
        }
        .book-table th {
            background-color: #f5f5f5;
            font-weight: bold;
            color: #333;
        }
        .book-table tr:nth-child(even) {
            background-color: #fafafa;
        }
        .book-table tr:hover {
            background-color: #f0f0f0;
        }
        .price {
            font-weight: bold;
            color: #e44d26;
        }
        .order-btn {
            background-color: #4CAF50;
            color: white;
            border: none;
            padding: 8px 16px;
            border-radius: 4px;
            cursor: pointer;
            font-size: 14px;
            text-decoration: none;
            display: inline-block;
        }
        .order-btn:hover {
            background-color: #45a049;
        }
        .logout {
            text-align: center;
            margin-top: 30px;
            padding-top: 20px;
            border-top: 1px solid #eee;
        }
        .logout a {
            background-color: #f44336;
            color: white;
            padding: 12px 24px;
            text-decoration: none;
            border-radius: 4px;
            font-weight: bold;
        }
        .logout a:hover {
            background-color: #d32f2f;
        }
        .no-books {
            text-align: center;
            color: #666;
            font-style: italic;
            padding: 50px;
            background-color: #fafafa;
            border-radius: 4px;
            border: 1px dashed #ddd;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Danh Sách Sách</h1>
        
        <div class="welcome">
            <p>Xin chào, <strong><%= session.getAttribute("username") %></strong>!</p>
        </div>
        
        <% if (request.getParameter("success") != null) { %>
            <div class="message success">
                <%= request.getParameter("success") %>
            </div>
        <% } %>
        
        <% if (request.getParameter("error") != null) { %>
            <div class="message error">
                <%= request.getParameter("error") %>
            </div>
        <% } %>
        
        <%
            BookDao bookDao = new BookDao();
            List<Book> books = null;
            try {
                books = bookDao.getAllBooks();
            } catch (Exception e) {
                e.printStackTrace();
            }
        %>
        
        <% if (books != null && !books.isEmpty()) { %>
            <table class="book-table">
                <thead>
                    <tr>
                        <th>Tên Sách</th>
                        <th>Năm Xuất Bản</th>
                        <th>Nhà Xuất Bản</th>
                        <th>Giá (VNĐ)</th>
                        <th>Thao Tác</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (Book book : books) { %>
                        <tr>
                            <td><strong><%= book.getName() %></strong></td>
                            <td><%= book.getPublishYear() %></td>
                            <td><%= book.getPublisher() %></td>
                            <td class="price"><%= String.format("%,.0f", book.getPrice() * 23000) %></td>
                            <td>
                                <a href="<%= request.getContextPath() %>/order.jsp?bookId=<%= book.getId() %>&bookName=<%= java.net.URLEncoder.encode(book.getName(), "UTF-8") %>&bookPrice=<%= book.getPrice() %>" class="order-btn">Đặt Hàng</a>
                            </td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
        <% } else { %>
            <div class="no-books">
                <p>Không có sách nào trong cơ sở dữ liệu.</p>
                <p>Vui lòng kiểm tra kết nối database hoặc thêm sách mới.</p>
            </div>
        <% } %>
        
        <div class="logout">
            <a href="<%= request.getContextPath() %>/logout.jsp">Đăng Xuất</a>
        </div>
    </div>
</body>
</html>
