<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="vi">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">

  <title>Đăng nhập - User Management</title>

  <!-- Bootstrap 5.3 -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
        rel="stylesheet">

  <!-- Bootstrap Icons -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css"
        rel="stylesheet">

  <style>
    body {
      min-height: 100vh;
      background: linear-gradient(135deg, #e8f0ff, #f5f7fb);
      display: flex;
      align-items: center;
      justify-content: center;
      font-family: Arial, sans-serif;
    }

    .login-card {
      width: 100%;
      max-width: 430px;
      border: none;
      border-radius: 16px;
      box-shadow: 0 10px 35px rgba(0, 0, 0, 0.08);
    }

    .login-icon {
      width: 65px;
      height: 65px;
      display: flex;
      align-items: center;
      justify-content: center;
      margin: 0 auto 18px;
      border-radius: 50%;
      background: #e8f0ff;
      color: #0d6efd;
      font-size: 28px;
    }

    .form-control {
      min-height: 46px;
    }

    .btn-login {
      min-height: 46px;
      font-weight: 600;
    }

    .password-wrapper {
      position: relative;
    }

    .toggle-password {
      position: absolute;
      top: 50%;
      right: 14px;
      transform: translateY(-50%);
      border: none;
      background: transparent;
      color: #6c757d;
      cursor: pointer;
    }
  </style>
</head>

<body>

<div class="container px-3">

  <div class="card login-card mx-auto">

    <div class="card-body p-4 p-md-5">

      <!-- Header -->
      <div class="text-center mb-4">

        <div class="login-icon">
          <i class="bi bi-person-lock"></i>
        </div>

        <h3 class="fw-bold mb-2">Welcome Back!</h3>

        <p class="text-secondary mb-0">
          Đăng nhập vào tài khoản của bạn
        </p>

      </div>

      <!-- Success messages -->
      <c:if test="${param.registered == 'true'}">
        <div class="alert alert-success alert-dismissible fade show"
             role="alert">
          <i class="bi bi-check-circle me-2"></i>
          Đăng ký thành công. Hãy đăng nhập!
          <button type="button" class="btn-close"
                  data-bs-dismiss="alert"></button>
        </div>
      </c:if>

      <c:if test="${param.logout == 'true'}">
        <div class="alert alert-success alert-dismissible fade show"
             role="alert">
          <i class="bi bi-check-circle me-2"></i>
          Bạn đã đăng xuất thành công.
          <button type="button" class="btn-close"
                  data-bs-dismiss="alert"></button>
        </div>
      </c:if>

      <!-- Error message -->
      <c:if test="${not empty error}">
        <div class="alert alert-danger" role="alert">
          <i class="bi bi-exclamation-circle me-2"></i>
          <c:out value="${error}"/>
        </div>
      </c:if>

      <!-- Login form -->
      <form action="${pageContext.request.contextPath}/auth"
            method="post">

        <input type="hidden" name="action" value="login">

        <!-- Username -->
        <div class="mb-3">

          <label for="username" class="form-label fw-semibold">
            Username
          </label>

          <div class="input-group">
                        <span class="input-group-text bg-light">
                            <i class="bi bi-person"></i>
                        </span>

            <input type="text"
                   class="form-control"
                   id="username"
                   name="username"
                   placeholder="Nhập username"
                   autocomplete="username"
                   required>
          </div>

        </div>

        <!-- Password -->
        <div class="mb-3">

          <label for="password" class="form-label fw-semibold">
            Password
          </label>

          <div class="password-wrapper">

            <input type="password"
                   class="form-control"
                   id="password"
                   name="password"
                   placeholder="Nhập mật khẩu"
                   autocomplete="current-password"
                   required>

            <button type="button"
                    class="toggle-password"
                    id="togglePassword"
                    aria-label="Hiện mật khẩu">

              <i class="bi bi-eye" id="passwordIcon"></i>

            </button>

          </div>

        </div>

        <!-- Remember me -->
        <div class="d-flex justify-content-between align-items-center mb-4">

          <div class="form-check">
            <input class="form-check-input"
                   type="checkbox"
                   id="rememberMe">

            <label class="form-check-label text-secondary"
                   for="rememberMe">
              Remember me
            </label>
          </div>

          <a href="#" class="text-decoration-none small">
            Forgot password?
          </a>

        </div>

        <!-- Submit -->
        <button type="submit"
                class="btn btn-primary btn-login w-100">

          <i class="bi bi-box-arrow-in-right me-2"></i>
          Sign In

        </button>

      </form>

      <!-- Register -->
      <div class="text-center mt-4">

                <span class="text-secondary">
                    Chưa có tài khoản?
                </span>

        <a href="${pageContext.request.contextPath}/auth?action=register"
           class="text-decoration-none fw-semibold">
          Đăng ký ngay
        </a>

      </div>

    </div>

    <!-- Footer -->
    <div class="card-footer bg-light border-0 text-center py-3"
         style="border-radius: 0 0 16px 16px;">

      <small class="text-secondary">
        &copy; 2026 User Management System
      </small>

    </div>

  </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

<script>
  const togglePassword = document.getElementById("togglePassword");
  const passwordInput = document.getElementById("password");
  const passwordIcon = document.getElementById("passwordIcon");

  togglePassword.addEventListener("click", function () {

    const isPassword = passwordInput.type === "password";

    passwordInput.type = isPassword ? "text" : "password";

    passwordIcon.classList.toggle("bi-eye", !isPassword);
    passwordIcon.classList.toggle("bi-eye-slash", isPassword);

    togglePassword.setAttribute(
            "aria-label",
            isPassword ? "Ẩn mật khẩu" : "Hiện mật khẩu"
    );
  });
</script>

</body>
</html>