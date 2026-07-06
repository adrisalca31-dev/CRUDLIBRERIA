<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>

    <title>Mensaje</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

</head>

<body>

<div class="container mt-5">

    <div class="alert alert-success">

        <h3>${mensaje}</h3>

    </div>

    <a href="formulario.jsp"
       class="btn btn-primary">
       Registrar otro libro
    </a>

    <a href="LibroServlet"
       class="btn btn-success">
       Ver Libros
    </a>

</div>

</body>
</html>