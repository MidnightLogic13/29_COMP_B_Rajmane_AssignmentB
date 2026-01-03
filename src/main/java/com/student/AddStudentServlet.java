package com.student;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/addStudent")
public class AddStudentServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ServletContext context = getServletContext();

        ArrayList<Student> list =
            (ArrayList<Student>) context.getAttribute("students");

        if (list == null) {
            list = new ArrayList<>();
            context.setAttribute("students", list);
        }

        String name = request.getParameter("name");
        int roll = Integer.parseInt(request.getParameter("roll"));
        String branch = request.getParameter("branch");
        double cgpa = Double.parseDouble(request.getParameter("cgpa"));

        list.add(new Student(name, roll, branch, cgpa));

        // 🔑 IMPORTANT FIX
        response.sendRedirect("viewStudents");
    }
}
