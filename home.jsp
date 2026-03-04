<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Производитель</title></head>
<body>
    <jsp:include page="menu.jsp"/>

    <h1>${manufacturer.name}</h1>
    <img src="${manufacturer.logoUrl}" alt="Logo" width="200"><br>

    <p><strong>Страна штаб-квартиры:</strong> ${manufacturer.country}</p>
    <p><strong>Количество сотрудников:</strong> ${manufacturer.employees}</p>

    <h3>О компании:</h3>
    <p>${manufacturer.description}</p>
</body>
</html>