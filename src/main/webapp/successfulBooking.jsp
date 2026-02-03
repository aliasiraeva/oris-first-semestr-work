<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ page import="ru.itis.backend.dto.BookingResultDto" %>

<!DOCTYPE html>
<html>
<head>
    <title>Успешное бронирование</title>
</head>
<body>
<h1>Успешное бронирование</h1>
<p>Для вашего питомца забронирован номер: <%= ((BookingResultDto) request.getAttribute("bookingResult")).getRoomName() %></p>
<p>Стоимость проживания: <%= ((BookingResultDto) request.getAttribute("bookingResult")).getPrice() %> руб.</p>
<a href="index">Вернуться на главную</a>

</body>
</html>