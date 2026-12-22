
<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">

    <title>Registration Successful</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <style>

        body {
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .success-card {
            max-width: 500px;
            width: 100%;
            border: none;
            border-radius: 20px;
        }

        .success-icon {
            width: 80px;
            height: 80px;
            border-radius: 50%;
            margin: 0 auto 20px;

            display: flex;
            align-items: center;
            justify-content: center;

            font-size: 40px;
        }

        .welcome-name {
            font-weight: 600;
        }

    </style>

</head>

<body class="bg-light">

<div class="container">

    <div class="card success-card shadow-lg mx-auto">

        <div class="card-body text-center p-5">

            <!-- Success Icon -->
            <div class="success-icon bg-success text-white">
                ✓
            </div>

            <!-- Heading -->
            <h2 class="text-success mb-3">
                Registration Successful!
            </h2>

            <!-- Welcome Message -->
            <h4 class="mb-3">
                Welcome, <span class="welcome-name">${user.name}</span>!
            </h4>

            <p class="text-muted mb-4">
                Your account has been registered successfully.
                We're happy to have you with us.
            </p>

            <!-- Button -->
            <a href="register" class="btn btn-primary px-4">
                Register Another User
            </a>

        </div>

    </div>

</div>

</body>
</html>

