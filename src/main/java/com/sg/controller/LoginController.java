package com.sg.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.sg.dao.CustomerDao;
import com.sg.model.Customer;
import com.sg.model.LoginModel;


@WebServlet("/login")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	 protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	        String username = request.getParameter("username");
	        String password = request.getParameter("password");

	        LoginModel loginModel = new LoginModel(username, password);
	        
	        CustomerDao customerDao = new CustomerDao();
	        Customer customer = customerDao.selectCustomer(loginModel);
	        System.out.println(customer);
	        if (customer != null) {
	            HttpSession session = request.getSession();
	            session.setAttribute("currentUser", customer); // Store the user object in the session
	            response.sendRedirect("index.jsp");
	        } else {
	            response.sendRedirect("login.jsp?error");
	        }
	    }
	}