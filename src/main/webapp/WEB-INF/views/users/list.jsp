
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
  <title>User Management</title>
  <meta charset="UTF-8">

  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
        rel="stylesheet">
</head>

<body class="bg-light">

<nav class="navbar navbar-dark bg-dark">
  <div class="container">
    <a class="navbar-brand"
       href="${pageContext.request.contextPath}/dashboard">
      User Management
    </a>

    <form method="POST"
          action="${pageContext.request.contextPath}/logout">
      <button class="btn btn-danger btn-sm">
        Logout
      </button>
    </form>
  </div>
</nav>

<div class="container mt-5">

  <div class="d-flex justify-content-between mb-3">
    <h3>User List</h3>

    <a href="${pageContext.request.contextPath}/users/create"
       class="btn btn-primary">
      + Create User
    </a>
  </div>

  <c:if test="${param.success == 'created'}">
    <div class="alert alert-success">
      User created successfully!
    </div>
  </c:if>

  <c:if test="${param.success == 'updated'}">
    <div class="alert alert-success">
      User updated successfully!
    </div>
  </c:if>

  <c:if test="${param.success == 'deleted'}">
    <div class="alert alert-success">
      User deleted successfully!
    </div>
  </c:if>

  <c:if test="${param.error == 'self-delete'}">
    <div class="alert alert-danger">
      You cannot delete your own account!
    </div>
  </c:if>

  <div class="card shadow">
    <div class="card-body">

      <table class="table table-bordered table-hover">

        <thead class="table-dark">
        <tr>
          <th>ID</th>
          <th>Username</th>
          <th>Full Name</th>
          <th>Email</th>
          <th>Role</th>
          <th>Status</th>
          <th>Actions</th>
        </tr>
        </thead>

        <tbody>

        <c:forEach var="user" items="${users}">

          <tr>

            <td>
              <c:out value="${user.id}"/>
            </td>

            <td>
              <c:out value="${user.username}"/>
            </td>

            <td>
              <c:out value="${user.fullName}"/>
            </td>

            <td>
              <c:out value="${user.email}"/>
            </td>

            <td>
              <c:forEach var="role"
                         items="${user.roles}">
                                    <span class="badge bg-info text-dark">
                                        <c:out value="${role}"/>
                                    </span>
              </c:forEach>
            </td>

            <td>
              <c:choose>
                <c:when test="${user.active}">
                                        <span class="badge bg-success">
                                            Active
                                        </span>
                </c:when>
                <c:otherwise>
                                        <span class="badge bg-secondary">
                                            Inactive
                                        </span>
                </c:otherwise>
              </c:choose>
            </td>

            <td>
              <a class="btn btn-info btn-sm"
                 href="${pageContext.request.contextPath}/users/details?id=${user.id}">
                Details
              </a>

              <a class="btn btn-warning btn-sm"
                 href="${pageContext.request.contextPath}/users/edit?id=${user.id}">
                Edit
              </a>

              <form method="POST"
                    action="${pageContext.request.contextPath}/users/delete"
                    class="d-inline"
                    onsubmit="return confirm('Are you sure you want to delete this user?');">

                <input type="hidden"
                       name="id"
                       value="${user.id}">

                <button type="submit"
                        class="btn btn-danger btn-sm">
                  Delete
                </button>
              </form>
            </td>

          </tr>

        </c:forEach>

        <c:if test="${empty users}">
          <tr>
            <td colspan="7"
                class="text-center">
              No users found.
            </td>
          </tr>
        </c:if>

        </tbody>

      </table>

    </div>
  </div>

</div>

</body>
</html>
