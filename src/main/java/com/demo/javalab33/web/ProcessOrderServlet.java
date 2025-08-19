package com.demo.javalab33.web;

import com.demo.javalab33.dao.OrderDetailDao;
import com.demo.javalab33.model.OrderDetail;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/processOrder")
public class ProcessOrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private OrderDetailDao orderDetailDao;

    public void init() {
        orderDetailDao = new OrderDetailDao();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Integer customerId = (Integer) session.getAttribute("customerId");
        
        if (customerId == null) {
            customerId = 1;
        }
        
        String bookIdStr = request.getParameter("bookId");
        String addressIdStr = request.getParameter("addressId");
        String quantityStr = request.getParameter("quantity");
        String bookPriceStr = request.getParameter("bookPrice");
        
        try {
            int bookId = Integer.parseInt(bookIdStr);
            int addressId = Integer.parseInt(addressIdStr);
            int quantity = Integer.parseInt(quantityStr);
            double bookPrice = Double.parseDouble(bookPriceStr);
            
            double totalPrice = bookPrice * quantity;
            
            OrderDetail orderDetail = new OrderDetail();
            orderDetail.setCustomerId(customerId);
            orderDetail.setAddressId(addressId);
            orderDetail.setBookId(bookId);
            orderDetail.setQuantity(quantity);
            orderDetail.setTotalPrice(totalPrice);
            
            int result = orderDetailDao.addOrderDetail(orderDetail);
            
            if (result > 0) {
                request.setAttribute("success", "Đặt hàng thành công! Đơn hàng đã được lưu.");
            } else {
                request.setAttribute("error", "Có lỗi xảy ra khi đặt hàng!");
            }
            
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Dữ liệu không hợp lệ!");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Có lỗi xảy ra: " + e.getMessage());
        }
        
        response.sendRedirect(request.getContextPath() + "/selectBook.jsp");
    }
}
