<%-- 
    Document   : payroll_view
    Created on : 29 Apr 2026, 2:03:39 pm
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Employee Payroll System</title>
        <style>
            table { width: 60%; border-collapse: collapse; margin-top: 20px; }
            th, td { border: 1px solid black; padding: 10px; text-align: left; }
            th { background-color: #f2f2f2; }
            .senior { color: blue; font-weight: bold; }
            .junior { color: orange; }
        </style>
    </head>
    <body>
        <h2>Employee Payroll List</h2>
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Department</th>
                    <th>Basic Salary (RM)</th>
                    <th>Status</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${employeeList}" var="emp">
                    <tr>
                        <td>${emp.empId}</td>
                        <td>${emp.name}</td>
                        <td>${emp.department}</td>
                        <td>
                            <%-- Gabungkan format di sini --%>
                            <fmt:formatNumber value="${emp.basicSalary}" type="number" minFractionDigits="2" />
                        </td>
                        <td>
                            <c:choose>
                                <c:when test="${emp.basicSalary >= 3000}">
                                    <span class="senior">Senior</span>
                                </c:when>
                                <c:otherwise>
                                    <span class="junior">Junior</span>
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </body>
</html>