<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>
    <head>
        <title>EMS</title>
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
    </head>
    <body>
    <h1>WELCOME TO EMPLOYEE MANAGEMENT SYSTEM</h1>
        <div class="container-fluid">
            <div class="row">
                <div class="col-md-3">

                </div>
                <div class="col-md-6">
                    <form name="registration" method="post" action="EmployeeController" class="form-group">
                        <div class="row">
                        

                            <div class="col-md-6">
                                <input type="number" name="empid" id="empid" placeholder="Employee ID" class="form-control">
                            </div>
                            <div class="col-md-6">
                                <input type="text" name="fullname" id="fullname" placeholder="Employee Name" class="form-control">
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-md-6">
                                <input type="password" name="password" id="password" placeholder="Password" class="form-control">
                            </div>
                            <div class="col-md-6">
                                <input type="email" name="email" id="email" placeholder="Email" class="form-control">
                            </div>
                        </div>
                        <div class="row">
                                <button type="submit" class="btn btn-success">submit</button>
                        </div>
                    </form>
                </div>
                <div class="col-md-3">

                </div>
            </div>
        </div>
        <h3>Already have an account?<a href="login.jsp">login</a></h3>
        <table border=1>
        <tr>
        	<th>i</th>
        	<th>i*i</th>
        	<th>i*i*i</th>
        </tr>
        <%! private int i; %>
        <% for(i=1;i<=10;i++){%>
        <tr>
        <td><%= i %></td>
        <td><%= i*i %></td>
        <td><%= i*i*i %></td>
        </tr>
        <%}%>
        </table>
    </body>
</html>
                        
                    