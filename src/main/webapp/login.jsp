<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Авторизация</title>
    <style>
        body { font-family: Arial, sans-serif; }
        .container { width: 300px; margin: auto; }
        .form-group { margin-bottom: 15px; }
        button { width: 100%; }
    </style>
</head>
<body>

<div class="container">
    <h2>*Авторизация*</h2>
    <form action="login" method="post">
        <div class="form-group">
            <label for="phoneNumber">Номер телефона:</label>
            <input type="text" id="phoneNumber" name="phoneNumber" placeholder="+7" required>
        </div>
        <div class="form-group">
            <label for="password">Пароль:</label>
            <input type="password" id="password" name="password" required>
        </div>
        <div class="form-group">
            <input type="checkbox" id="rememberUser" name="rememberUser">
            <label for="rememberUser">Запомнить меня</label>
        </div>
        <button type="submit">Войти</button>
        <br>
        <a href="registration">Зарегистрироваться</a>
    </form>
</div>

</body>
</html>