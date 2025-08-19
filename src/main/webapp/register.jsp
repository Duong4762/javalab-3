<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register</title>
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
        .form-group {
            margin-bottom: 20px;
        }
        label {
            display: block;
            margin-bottom: 8px;
            font-weight: bold;
            color: #555;
        }
        input[type="text"], input[type="password"] {
            width: 100%;
            padding: 12px;
            border: 1px solid #ddd;
            border-radius: 4px;
            font-size: 16px;
            box-sizing: border-box;
        }
        input[type="text"]:focus, input[type="password"]:focus {
            outline: none;
            border-color: #4CAF50;
            box-shadow: 0 0 5px rgba(76, 175, 80, 0.3);
        }
        input[type="submit"] {
            background-color: #4CAF50;
            color: white;
            padding: 12px 20px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            width: 100%;
            font-size: 16px;
            font-weight: bold;
        }
        input[type="submit"]:hover {
            background-color: #45a049;
        }
        .error {
            color: #d32f2f;
            background-color: #ffebee;
            padding: 12px;
            border-radius: 4px;
            margin-bottom: 20px;
            border-left: 4px solid #d32f2f;
        }
        .address-section {
            border: 1px solid #ddd;
            padding: 20px;
            margin-bottom: 20px;
            border-radius: 4px;
            background-color: #fafafa;
        }
        .address-section h3 {
            margin-top: 0;
            color: #333;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        .add-address-btn {
            background-color: #2196F3;
            color: white;
            border: none;
            padding: 8px 16px;
            border-radius: 4px;
            cursor: pointer;
            font-size: 14px;
        }
        .add-address-btn:hover {
            background-color: #1976D2;
        }
        .remove-address-btn {
            background-color: #f44336;
            color: white;
            border: none;
            padding: 8px 16px;
            border-radius: 4px;
            cursor: pointer;
            margin-top: 10px;
        }
        .remove-address-btn:hover {
            background-color: #d32f2f;
        }
        .address-item {
            border: 1px solid #ddd;
            padding: 15px;
            margin-bottom: 15px;
            border-radius: 4px;
            background-color: white;
        }
        .login-link {
            text-align: center;
            margin-top: 20px;
            padding-top: 20px;
            border-top: 1px solid #eee;
        }
        .login-link a {
            color: #2196F3;
            text-decoration: none;
            font-weight: bold;
        }
        .login-link a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Đăng Ký Tài Khoản</h1>
        
        <% if (request.getAttribute("error") != null) { %>
            <div class="error"><%= request.getAttribute("error") %></div>
        <% } %>
        
        <form action="<%= request.getContextPath() %>/register" method="post" id="registerForm">
            <div class="form-group">
                <label>Username:</label>
                <input type="text" name="username" required>
            </div>
            
            <div class="form-group">
                <label>Password:</label>
                <input type="password" name="password" required>
            </div>
            
            <div class="form-group">
                <label>First Name:</label>
                <input type="text" name="firstname" required>
            </div>
            
            <div class="form-group">
                <label>Last Name:</label>
                <input type="text" name="lastname" required>
            </div>
            
            <div class="address-section">
                <h3>
                    Thông Tin Địa Chỉ
                    <button type="button" class="add-address-btn" onclick="addAddress()">+ Thêm Địa Chỉ</button>
                </h3>
                <div id="addresses-container">
                    <div class="address-item" id="address-0">
                        <div class="form-group">
                            <label>Street:</label>
                            <input type="text" name="street_0" required>
                        </div>
                        <div class="form-group">
                            <label>City:</label>
                            <input type="text" name="city_0" required>
                        </div>
                    </div>
                </div>
            </div>
            
            <div class="form-group">
                <label>Phone:</label>
                <input type="text" name="phone" required>
            </div>
            
            <div class="form-group">
                <input type="submit" value="Đăng Ký">
            </div>
        </form>
        
        <div class="login-link">
            <p>Đã có tài khoản? <a href="<%= request.getContextPath() %>/login.jsp">Đăng Nhập</a></p>
        </div>
    </div>

    <script>
        let addressCount = 1;
        
        function addAddress() {
            const container = document.getElementById('addresses-container');
            const newAddress = document.createElement('div');
            newAddress.className = 'address-item';
            newAddress.id = 'address-' + addressCount;
            
            newAddress.innerHTML = `
                <div class="form-group">
                    <label>Street:</label>
                    <input type="text" name="street_${addressCount}" required>
                </div>
                <div class="form-group">
                    <label>City:</label>
                    <input type="text" name="city_${addressCount}" required>
                </div>
                <button type="button" class="remove-address-btn" onclick="removeAddress(${addressCount})">Xóa Địa Chỉ</button>
            `;
            
            container.appendChild(newAddress);
            addressCount++;
        }
        
        function removeAddress(id) {
            const addressElement = document.getElementById('address-' + id);
            if (addressElement) {
                addressElement.remove();
            }
        }
    </script>
</body>
</html>
