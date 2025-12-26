<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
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
                    <form name="registration" method="post" action="DeleteController" class="form-group">
                        <div class="row">
                        

                            <div class="col-md-12">
                                <input type="number" name="empid" id="empid" placeholder="Employee ID" class="form-control">
                            </div>
                        </div>
                        <div class="row">
                                <button type="submit" class="btn btn-success">delete</button>
                        </div>
                    </form>
                </div>
                <div class="col-md-3">

                </div>
            </div>
        </div>
        
    </body>
</html>
                        
    