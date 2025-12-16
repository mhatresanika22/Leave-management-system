package com.lms.servlet;

import com.lms.dao.LeaveDaoImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.lms.model.Leave;


import java.io.IOException;

@WebServlet("/ApplyLeaveServlet")
public class ApplyLeaveServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String userId = request.getParameter("user_id");
        String reason = request.getParameter("reason");
        String fromDate = request.getParameter("from_date");
        String toDate = request.getParameter("to_date");

        Leave leave = new Leave(Integer.parseInt(userId), reason, fromDate, toDate);
        LeaveDaoImpl dao = new LeaveDaoImpl();
        dao.applyLeave(leave);

        response.sendRedirect("applyLeave.jsp?status=success");
    }
}
