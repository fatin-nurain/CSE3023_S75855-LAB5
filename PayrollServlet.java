/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.lab.controller;

import com.lab.bean.Employee;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class PayrollServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Membuat senarai pekerja 
        List<Employee> employeeList = new ArrayList<>();
        
        // Menambah data contoh (Sekurang-kurangnya 5 pekerja) [cite: 282]
        employeeList.add(createEmployee("E001", "Ahmad Zaki", "IT", 4500.00));
        employeeList.add(createEmployee("E002", "Siti Nurul", "HR", 2800.00));
        employeeList.add(createEmployee("E003", "Ravi Kumar", "Marketing", 3200.00));
        employeeList.add(createEmployee("E004", "Mei Ling", "Finance", 5000.00));
        employeeList.add(createEmployee("E005", "John Doe", "Operations", 2500.00));

        // Kongsi senarai ke JSP 
        request.setAttribute("employeeList", employeeList);
        
        // Forward ke payroll_view.jsp 
        RequestDispatcher rd = request.getRequestDispatcher("payroll_view.jsp");
        rd.forward(request, response);
    }

    // Helper method untuk memudahkan pengisian data
    private Employee createEmployee(String id, String name, String dept, double salary) {
        Employee e = new Employee();
        e.setEmpId(id);
        e.setName(name);
        e.setDepartment(dept);
        e.setBasicSalary(salary);
        return e;
    }
}