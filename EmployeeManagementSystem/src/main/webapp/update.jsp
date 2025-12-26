<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>EMS</title>
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
    </head>
    <body>
    
        <div class="container-fluid">
            <div class="row">
                <div class="col-md-3">

                </div>
                <div class="col-md-6">
                    <form name="registration" method="post" action="UpdateController" class="form-group">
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
                                <button type="submit" class="btn btn-success">update</button>
                        </div>
                    </form>
                </div>
                <div class="col-md-3">

                </div>
            </div>
        </div>
     
    </body>
</html>