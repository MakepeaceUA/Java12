<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>Модели</title></head>
<body>
    <jsp:include page="menu.jsp"/>

    <h2>Модельный ряд ноутбуков</h2>

    <table border="1" cellpadding="10">
        <tr>
            <th>Фото</th>
            <th>Название</th>
            <th>Описание</th>
        </tr>
        <c:forEach var="laptop" items="${laptops}">
            <tr>
                <td><img src="${laptop.mainPhotoUrl}" width="150"></td>
                <td><a href="?page=model_detail&id=${laptop.id}">${laptop.name}</a></td>
                <td>${laptop.shortDesc}</td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>