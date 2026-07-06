<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>

    <title>Registrar Libro</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

</head>

<body>

<div class="container mt-5">

    <h2>Registrar Libro</h2>

    <form action="LibroServlet" method="post">

        <div class="mb-3">

            <label class="form-label">Título</label>

            <input type="text"
                   name="titulo"
                   class="form-control"
                   required>

        </div>

        <div class="mb-3">

            <label class="form-label">Autor</label>

            <input type="text"
                   name="autor"
                   class="form-control"
                   required>

        </div>

        <div class="mb-3">

            <label class="form-label">Precio</label>

            <input type="number"
                   step="0.01"
                   name="precio"
                   class="form-control"
                   required>

        </div>

        <div class="mb-3">

            <label class="form-label">URL de la imagen</label>

            <input type="text"
                   name="imagen"
                   class="form-control"
                   required>

        </div>

        <button type="submit"
                class="btn btn-primary">
            Guardar
        </button>

        <a href="LibroServlet"
           class="btn btn-success">
           Ver Libros
        </a>

    </form>

</div>

</body>
</html>