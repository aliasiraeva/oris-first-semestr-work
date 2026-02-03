<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Форма бронирования номера</title>
</head>
<body>
<h2>*Форма бронирования номера для питомца*</h2>
<form id="bookingForm" action="booking" method="post">

    <label for="petName">Имя питомца:</label>
    <input type="text" id="petName" name="petName" required><br><br>

    <label for="category">Категория:</label>
    <select id="category" name="petCategory" required>
        <option value="large">Крупные породы (рост больше 60 см; вес больше 25 кг)</option>
        <option value="medium">Средние породы (рост 40-60 см; вес 13-25 кг)</option>
        <option value="small">Маленькие породы (рост меньше 40 см; вес меньше 13 кг)</option>
    </select><br><br>

    <label>Стерилизован ли питомец?</label>
    <input type="radio" name="isSpayed" value="true" required> Да
    <input type="radio" name="isSpayed" value="false" required> Нет<br><br>

    <label for="petPassport">Прикрепите файл паспорта питомца:</label>
    <input id="petPassport" name="passportFile" type="file" required><br><br>

    <label for="additionalInfo">Дополнительная информация:</label>
    <textarea id="additionalInfo" name="additionalInfo"></textarea><br><br>

    <label for="bookingStart">Дата и время начала бронирования:</label>
    <input id="bookingStart" name="bookingStart" type="date" required><br><br>

    <label for="bookingEnd">Дата и время конца бронирования:</label>
    <input id="bookingEnd" name="bookingEnd" type="date" required><br><br>

    <input id="csrfToken" name="csrfToken" type="hidden" value="<%=request.getAttribute("csrfToken")%>">

    <input type="submit" value="Забронировать">
</form>
</body>
</html>