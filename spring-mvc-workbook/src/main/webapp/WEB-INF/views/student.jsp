<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Student Details</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

<div class="container vh-100 d-flex justify-content-center align-items-center">

    <div class="card border-0 shadow-lg rounded-4 text-center"
         style="max-width: 550px; width: 100%;">

        <div class="card-body p-5">

            <!-- Icon -->
            <div class="bg-primary bg-opacity-10
                        text-primary rounded-circle
                        d-flex align-items-center
                        justify-content-center
                        mx-auto mb-4"
                 style="width: 100px; height: 100px;">

                <span style="font-size: 50px;">🎓</span>

            </div>

            <h1 class="fw-bold text-primary mb-3">
                Student Found!
            </h1>

            <p class="text-secondary fs-5 mb-4">
                The student request was processed successfully.
            </p>

            <div class="alert alert-success border-0 rounded-3">
                <strong>✓ Request Successful</strong>
                <br>
                Student details are available.
            </div>

            <a href="${pageContext.request.contextPath}/student/1"
               class="btn btn-primary btn-lg rounded-3 px-4 mt-2">

                🔍 Search Another Student

            </a>

        </div>

    </div>

</div>

</body>
</html>