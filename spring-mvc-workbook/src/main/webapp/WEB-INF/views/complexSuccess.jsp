<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Registration Successful</title>

    <style>

        * {
            box-sizing: border-box;
            margin: 0;
            padding: 0;
        }

        body {
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;

            font-family: Arial, sans-serif;

            background: linear-gradient(
                    135deg,
                    #eef2ff,
                    #fdf4ff,
                    #ecfeff
            );
        }

        .success-card {
            width: 420px;
            padding: 45px 35px;

            background: white;

            border-radius: 22px;

            text-align: center;

            box-shadow:
                    0 20px 50px rgba(0, 0, 0, 0.12);
        }

        .check-circle {
            width: 95px;
            height: 95px;

            margin: 0 auto 25px;

            border-radius: 50%;

            background: #22c55e;

            display: flex;
            justify-content: center;
            align-items: center;

            color: white;

            font-size: 55px;
            font-weight: bold;

            box-shadow:
                    0 10px 25px rgba(34, 197, 94, 0.30);
        }

        h1 {
            color: #1f2937;
            font-size: 30px;
            margin-bottom: 12px;
        }

        .message {
            color: #6b7280;
            font-size: 16px;
            line-height: 1.6;

            margin-bottom: 30px;
        }

        .success-text {
            color: #16a34a;
            font-weight: bold;
        }

        .btn {
            display: inline-block;

            padding: 13px 28px;

            background: #4f46e5;
            color: white;

            text-decoration: none;

            border-radius: 10px;

            font-size: 15px;
            font-weight: bold;

            transition: 0.2s;
        }

        .btn:hover {
            background: #3730a3;
            transform: translateY(-2px);
        }

        .small-text {
            margin-top: 22px;

            color: #9ca3af;

            font-size: 13px;
        }

    </style>

</head>

<body>

<div class="success-card">

    <div class="check-circle">
        ✓
    </div>

    <h1>Registration Successful!</h1>

    <p class="message">
        Your registration form has been
        <span class="success-text">successfully submitted.</span>
    </p>

    <a href="${pageContext.request.contextPath}/complex"
       class="btn">
        Back to Registration
    </a>

    <p class="small-text">
        Thank you for registering with us.
    </p>

</div>

</body>

</html>