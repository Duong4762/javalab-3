<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.demo.javalab33.dao.AddressDao" %>
<%@ page import="com.demo.javalab33.model.Address" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Đặt Hàng</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 20px;
            background-color: #f5f5f5;
        }
        .container {
            max-width: 600px;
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
        .book-info {
            background-color: #e8f5e8;
            padding: 20px;
            margin-bottom: 25px;
            border-radius: 4px;
            border-left: 4px solid #4CAF50;
        }
        .book-info h3 {
            margin-top: 0;
            color: #2e7d32;
        }
        .form-group {
            margin-bottom: 20px;
        }
        label {
            display: block;
            margin-bottom: 8px;
            font-weight: bold;
            color: #555;
        }
        select, input[type="number"] {
            width: 100%;
            padding: 12px;
            border: 1px solid #ddd;
            border-radius: 4px;
            font-size: 16px;
            box-sizing: border-box;
        }
        select:focus, input[type="number"]:focus {
            outline: none;
            border-color: #4CAF50;
            box-shadow: 0 0 5px rgba(76, 175, 80, 0.3);
        }
        .quantity-controls {
            display: flex;
            align-items: center;
            gap: 15px;
        }
        .quantity-btn {
            background-color: #2196F3;
            color: white;
            border: none;
            padding: 10px 15px;
            border-radius: 4px;
            cursor: pointer;
            font-size: 18px;
            font-weight: bold;
        }
        .quantity-btn:hover {
            background-color: #1976D2;
        }
        .quantity-display {
            font-size: 18px;
            font-weight: bold;
            min-width: 50px;
            text-align: center;
        }
        .total-price {
            background-color: #fff3e0;
            padding: 15px;
            margin: 20px 0;
            border-radius: 4px;
            border-left: 4px solid #ff9800;
            font-size: 18px;
            font-weight: bold;
            color: #e65100;
        }
        .submit-btn {
            background-color: #4CAF50;
            color: white;
            padding: 15px 30px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            width: 100%;
            font-size: 18px;
            font-weight: bold;
        }
        .submit-btn:hover {
            background-color: #45a049;
        }
        .back-link {
            text-align: center;
            margin-top: 20px;
        }
        .back-link a {
            color: #2196F3;
            text-decoration: none;
            font-weight: bold;
        }
        .back-link a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Đặt Hàng</h1>
        
        <div class="book-info">
            <h3>Thông Tin Sách</h3>
            <p><strong>Tên sách:</strong> <%= request.getParameter("bookName") %></p>
            <p><strong>Giá:</strong> <%= String.format("%,.0f", Double.parseDouble(request.getParameter("bookPrice")) * 23000) %> VNĐ</p>
        </div>
        
        <%
            int customerId = (Integer) session.getAttribute("customerId");
            if (customerId == 0) {
                customerId = 1;
            }
            
            AddressDao addressDao = new AddressDao();
            List<Address> addresses = null;
            try {
                addresses = addressDao.getAddressesByCustomerId(customerId);
            } catch (Exception e) {
                e.printStackTrace();
            }
        %>
        
        <form action="<%= request.getContextPath() %>/processOrder" method="post">
            <input type="hidden" name="bookId" value="<%= request.getParameter("bookId") %>">
            <input type="hidden" name="bookPrice" value="<%= request.getParameter("bookPrice") %>">
            
            <div class="form-group">
                <label>Chọn Địa Chỉ Giao Hàng:</label>
                <select name="addressId" required>
                    <option value="">-- Chọn địa chỉ --</option>
                    <% if (addresses != null && !addresses.isEmpty()) { %>
                        <% for (Address address : addresses) { %>
                            <option value="<%= address.getId() %>">
                                <%= address.getStreet() %>, <%= address.getCity() %>
                            </option>
                        <% } %>
                    <% } %>
                </select>
            </div>
            
            <div class="form-group">
                <label>Số Lượng:</label>
                <div class="quantity-controls">
                    <button type="button" class="quantity-btn" onclick="decreaseQuantity()">-</button>
                    <span class="quantity-display" id="quantityDisplay">1</span>
                    <button type="button" class="quantity-btn" onclick="increaseQuantity()">+</button>
                </div>
                <input type="hidden" name="quantity" id="quantityInput" value="1">
            </div>
            
            <div class="total-price" id="totalPrice">
                Tổng tiền: <%= String.format("%,.0f", Double.parseDouble(request.getParameter("bookPrice")) * 23000) %> VNĐ
            </div>
            
            <div class="form-group">
                <button type="submit" class="submit-btn">Đặt Hàng</button>
            </div>
        </form>
        
        <div class="back-link">
            <a href="<%= request.getContextPath() %>/selectBook.jsp">← Quay lại danh sách sách</a>
        </div>
    </div>

    <script>
        let quantity = 1;
        const bookPrice = <%= Double.parseDouble(request.getParameter("bookPrice")) %>;
        const exchangeRate = 23000;
        
        function updateDisplay() {
            document.getElementById('quantityDisplay').textContent = quantity;
            document.getElementById('quantityInput').value = quantity;
            
            const totalPrice = quantity * bookPrice * exchangeRate;
            document.getElementById('totalPrice').innerHTML = 
                `Tổng tiền: ${totalPrice.toLocaleString('vi-VN')} VNĐ`;
        }
        
        function increaseQuantity() {
            quantity++;
            updateDisplay();
        }
        
        function decreaseQuantity() {
            if (quantity > 1) {
                quantity--;
                updateDisplay();
            }
        }
        
        updateDisplay();
    </script>
</body>
</html>
