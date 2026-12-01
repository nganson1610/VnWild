
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
  <title>Create User</title>
  <meta charset="UTF-8">

  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
        rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">

  <div class="card shadow">

    <div class="card-header bg-primary text-white">
      <h4>Create New User</h4>
    </div>

    <div class="card-body">

      <c:if test="${not empty error}">
        <div class="alert alert-danger">
          <c:out value="${error}"/>
        </div>
      </c:if>

      <form method="POST"
            action="${pageContext.request.contextPath}/users/create">

        <div class="mb-3">
          <label class="form-label">
            Username
          </label>

          <input type="text"
                 name="user_name"
                 class="form-control"
                 minlength="3"
                 maxlength="50"
                 pattern="[a-zA-Z0-9_]+"
                 required>
        </div>

        <div class="mb-3">
          <label class="form-label">
            Password
          </label>

          <input type="password"
                 name="password"
                 class="form-control"
                 minlength="6"
                 maxlength="72"
                 required>
        </div>

        <div class="mb-3">
          <label class="form-label">
            Full Name
          </label>

          <input type="text"
                 name="full_name"
                 class="form-control"
                 maxlength="100"
                 required>
        </div>

        <div class="mb-3">
          <label class="form-label">
            Email
          </label>

          <input type="email"
                 name="email"
                 class="form-control"
                 maxlength="100"
                 required>
        </div>



        <button type="submit"
                class="btn btn-primary">
          Create
        </button>

        <a href="${pageContext.request.contextPath}/users"
           class="btn btn-secondary">
          Cancel
        </a>

      </form>

    </div>
  </div>

</div>

</body>
</html>
