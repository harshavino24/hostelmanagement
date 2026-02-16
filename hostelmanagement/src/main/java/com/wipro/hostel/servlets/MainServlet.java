package com.wipro.hostel.servlets;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import javax.servlet.*;
import javax.servlet.http.*;

import com.wipro.hostel.bean.HostelBean;
import com.wipro.hostel.service.Administrator;

public class MainServlet extends HttpServlet {

    Administrator admin = new Administrator();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String operation = request.getParameter("operation");

        try {

            if ("newRecord".equals(operation)) {

                HostelBean bean = new HostelBean();
                bean.setStudentName(request.getParameter("studentName"));
                bean.setRoomNo(request.getParameter("roomNo"));

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                bean.setJoinDate(sdf.parse(request.getParameter("joinDate")));

                bean.setRentAmount(Double.parseDouble(request.getParameter("rentAmount")));
                bean.setRemarks(request.getParameter("remarks"));

                String result = admin.addRecord(bean);

                if (result.equals("FAIL") || result.equals("INVALID INPUT"))
                    response.sendRedirect("error.html");
                else
                    response.sendRedirect("success.html");
            }

            else if ("viewRecord".equals(operation)) {

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

                HostelBean bean = admin.viewRecord(
                        request.getParameter("studentName"),
                        sdf.parse(request.getParameter("joinDate")));

                request.setAttribute("record", bean);
                RequestDispatcher rd = request.getRequestDispatcher("displayHostel.jsp");
                rd.forward(request, response);
            }

            else if ("viewAllRecords".equals(operation)) {

                List<HostelBean> list = admin.viewAllRecords();
                request.setAttribute("records", list);

                RequestDispatcher rd = request.getRequestDispatcher("displayAllHostels.jsp");
                rd.forward(request, response);
            }

        } catch (Exception e) {
            response.sendRedirect("error.html");
        }
    }
}
