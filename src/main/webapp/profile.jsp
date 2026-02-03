<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Редактирование профиля</title>
    <style>
        body { font-family: Arial, sans-serif; }
        .container { width: 300px; margin: auto; }
        .form-group { margin-bottom: 15px; }
        button { width: 100%; }
    </style>
</head>
<body>

<div class="container">
    <h2>*Редактирование профиля*</h2>
    <form action="profile" method="post">
        <div class="form-group">
            <label for="phoneNumber">Номер телефона:</label>
            <input type="text" id="phoneNumber" name="phoneNumber" value="<%=request.getAttribute("phoneNumber")%>" readonly>
        </div>
        <div class="form-group">
            <label for="password">Пароль:</label>
            <input type="password" id="password" name="password">
        </div>
        <div class="form-group">
            <label for="firstName">Имя:</label>
            <input type="text" id="firstName" name="firstName" value="<%=request.getAttribute("firstName")%>">
        </div>
        <div class="form-group">
            <label for="lastName">Фамилия:</label>
            <input type="text" id="lastName" name="lastName" value="<%=request.getAttribute("lastName")%>">
        </div>
        <div class="form-group">
            <label for="birthDate">Дата рождения:</label>
            <input type="date" id="birthDate" name="birthDate" value="<%=request.getAttribute("birthDate")%>">
        </div>
        <div class="form-group">
            <label for="email">Почта:</label>
            <input type="text" id="email" name="email" value="<%=request.getAttribute("email")%>">
        </div>
        <input id="id" name="id" type="hidden" value="<%=request.getAttribute("id")%>">
        <input id="csrfToken" name="csrfToken" type="hidden" value="<%=request.getAttribute("csrfToken")%>">

        <button type="submit">Сохранить изменения</button>
    </form>

    <button id="deleteButton">Удалить профиль</button>
    <script>
        document.getElementById("deleteButton").onclick = function() {
            fetch('profile?id=' + <%=request.getAttribute("id")%>, {method: 'DELETE'})
        };
    </script>
</div>
</body>
</html>
