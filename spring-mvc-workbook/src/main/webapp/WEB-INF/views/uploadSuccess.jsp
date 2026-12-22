<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Upload Successful</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

</head>

<body class="bg-light">

<div class="container vh-100 d-flex justify-content-center align-items-center">

    <div class="card border-0 shadow-lg rounded-4 text-center"
         style="max-width: 500px; width: 100%;">

        <div class="card-body p-5">

            <!-- Success Icon -->
            <div class="bg-success bg-opacity-10
                        text-success rounded-circle
                        d-flex align-items-center
                        justify-content-center
                        mx-auto mb-4"
                 style="width: 100px; height: 100px;">

                <span style="font-size: 55px;">
                    ✓
                </span>

            </div>

            <h1 class="fw-bold text-success mb-3">
                Upload Successful!
            </h1>

            <p class="text-secondary fs-5 mb-4">
                Your information and file have been
                submitted successfully.
            </p>

            <div class="alert alert-success border-0 rounded-3 mb-4">

                🎉 Thank you for your submission!

            </div>

            <a href="${pageContext.request.contextPath}/upload"
               class="btn btn-primary btn-lg rounded-3 px-4">

                Upload Another File

            </a>

        </div>

    </div>

</div>

</body>

</html>