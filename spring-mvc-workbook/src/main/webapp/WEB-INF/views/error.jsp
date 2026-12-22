<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Something Went Wrong</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

</head>

<body class="bg-light">

<div class="container vh-100 d-flex justify-content-center align-items-center">

    <div class="card border-0 shadow-lg rounded-4 text-center"
         style="max-width: 600px; width: 100%;">

        <div class="card-body p-5">

            <!-- Error Icon -->

            <div class="bg-danger bg-opacity-10
                        text-danger rounded-circle
                        d-flex align-items-center
                        justify-content-center
                        mx-auto mb-4"
                 style="width: 110px; height: 110px;">

                <span style="font-size: 55px;">⚠️</span>

            </div>


            <!-- Heading -->

            <h1 class="fw-bold text-danger mb-3">
                Oops! Something Went Wrong
            </h1>


            <p class="text-secondary fs-5 mb-4">
                We couldn't process your request.
            </p>


            <!-- Error Message -->

            <div class="alert alert-danger border-0 rounded-4 text-start">

                <div class="fw-bold mb-2">
                    Error Message
                </div>

                <div>
                    ${errorMessage}
                </div>

            </div>


            <!-- Status -->

            <div class="mb-4">

                <span class="badge bg-danger rounded-pill px-3 py-2">
                    HTTP 400 - Bad Request
                </span>

            </div>


            <!-- Button -->

            <a href="${pageContext.request.contextPath}/student/1"
               class="btn btn-primary btn-lg rounded-3 px-4">

                ↩ Try Again

            </a>

        </div>

    </div>

</div>

</body>

</html>