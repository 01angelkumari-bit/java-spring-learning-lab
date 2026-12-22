<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <title>Help Page</title>
</head>

<body>

<h1>Help Page</h1>

<hr>

<h2>
    <%= request.getAttribute("timeOfDay") %>
</h2>

<p>
    Today is:
    <%= request.getAttribute("day") %>
</p>

<p>
    Date:
    <%= request.getAttribute("date") %>
</p>

<p>
    Current Time:
    <%= request.getAttribute("time") %>
</p>

</body>

</html>