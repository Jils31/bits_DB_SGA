<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Author</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/style.css">
</head>
<body>
<div class="container">
    <h1>✏️ Edit Author</h1>
    <div class="nav">
        <a href="${pageContext.request.contextPath}/authors">Back to Authors</a>
    </div>

    <form action="${pageContext.request.contextPath}/authors/update/${author.id}" method="post">
        <label>Name:</label>
        <input type="text" name="name" value="${author.name}" required/>

        <label>Country:</label>
        <input type="text" name="country" value="${author.country}"/>

        <label>Birth Year:</label>
        <input type="number" name="birthYear" value="${author.birthYear}"/>

        <button type="submit" class="btn">Update Author</button>
    </form>
</div>
</body>
</html>
