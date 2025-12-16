<html>
<head><title>Apply Leave</title></head>
<body>
<h2>Apply for Leave</h2>
<form action="ApplyLeaveServlet" method="post">
    User ID: <input type="text" name="user_id" required><br>
    Reason: <input type="text" name="reason" required><br>
    From Date: <input type="date" name="from_date" required><br>
    To Date: <input type="date" name="to_date" required><br>
    <input type="submit" value="Apply">
</form>
<%
    String status = request.getParameter("status");
    if ("success".equals(status)) {
%>
<p style="color:green;">Leave application submitted successfully!</p>
<% } %>
</body>
</html>
