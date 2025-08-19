package com.demo.javalab33.web;


import com.demo.javalab33.dao.AccountDao;
import com.demo.javalab33.dao.CustomerDao;
import com.demo.javalab33.dao.AddressDao;
import com.demo.javalab33.model.Account;
import com.demo.javalab33.model.Customer;
import com.demo.javalab33.model.Address;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private AccountDao accountDao;
    private CustomerDao customerDao;
    private AddressDao addressDao;

    public void init() {
        accountDao = new AccountDao();
        customerDao = new CustomerDao();
        addressDao = new AddressDao();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String firstname = request.getParameter("firstname");
        String lastname = request.getParameter("lastname");
        String phone = request.getParameter("phone");

        try {
            Customer customer = new Customer();
            customer.setFirstname(firstname);
            customer.setLastname(lastname);
            customer.setPhone(phone);
            
            int customerResult = customerDao.registerCustomer(customer);
            if (customerResult <= 0) {
                request.setAttribute("error", "Có lỗi xảy ra khi tạo thông tin khách hàng!");
                request.getRequestDispatcher("/register.jsp").forward(request, response);
                return;
            }

            List<Address> addresses = new ArrayList<>();
            int addressIndex = 0;
            
            while (true) {
                String street = request.getParameter("street_" + addressIndex);
                String city = request.getParameter("city_" + addressIndex);
                
                if (street == null || city == null) {
                    break;
                }
                
                if (!street.trim().isEmpty() && !city.trim().isEmpty()) {
                    Address address = new Address();
                    address.setStreet(street.trim());
                    address.setCity(city.trim());
                    address.setCustomerId(customer.getId());
                    addresses.add(address);
                }
                
                addressIndex++;
            }
            
            for (Address address : addresses) {
                int addressResult = addressDao.addAddress(address);
                if (addressResult <= 0) {
                    request.setAttribute("error", "Có lỗi xảy ra khi tạo địa chỉ!");
                    request.getRequestDispatcher("/register.jsp").forward(request, response);
                    return;
                }
            }
            
            Account account = new Account();
            account.setUsername(username);
            account.setPassword(password);
            account.setCustomerId(customer.getId());
            
            int accountResult = accountDao.registerAccountWithCustomer(account, customer.getId());
            if (accountResult <= 0) {
                request.setAttribute("error", "Có lỗi xảy ra khi tạo tài khoản!");
                request.getRequestDispatcher("/register.jsp").forward(request, response);
                return;
            }

            request.setAttribute("success", "Đăng ký thành công! Vui lòng đăng nhập.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Có lỗi xảy ra trong quá trình đăng ký: " + e.getMessage());
            request.getRequestDispatcher("/register.jsp").forward(request, response);
        }
    }
}
