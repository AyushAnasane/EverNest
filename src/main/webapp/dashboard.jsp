<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
  <title>Dashboard</title>
</head>
<body>
<h1>Welcome to EverNest 🎉</h1>

<%
  Object user = session.getAttribute("user");
  if (user == null) {
    response.sendRedirect("login.jsp");
  }
%>
</body>
</html>
