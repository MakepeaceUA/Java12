<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>История</title></head>
<body>
    <jsp:include page="menu.jsp"/>

    <h2>История развития производителя</h2>

    <p>${manufacturer.historyText}</p>

    <h3>Архивные фото:</h3>
    <c:forEach var="photo" items="${manufacturer.historyPhotos}">
        <img src="${photo}" alt="History Photo" width="300" style="margin: 5px;">
    </c:forEach>

    <br><br>
    <a href="${manufacturer.historyUrl}" target="_blank">Читать историю на официальном сайте</a>
</body>
</html>