<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Upload File</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

</head>

<body class="bg-light">

<div class="container py-5">

    <div class="row justify-content-center">

        <div class="col-lg-7 col-md-9">

            <div class="card border-0 shadow-lg rounded-4 overflow-hidden">

                <!-- Header -->
                <div class="bg-primary text-white text-center p-4">

                    <h2 class="fw-bold mb-1">
                        📁 File Upload
                    </h2>

                    <p class="mb-0">
                        Fill the details and upload your file
                    </p>

                </div>

                <!-- Form -->
                <div class="card-body p-4 p-md-5">

                    <form action="${pageContext.request.contextPath}/upload"
                          method="post"
                          enctype="multipart/form-data">

                        <!-- Name -->
                        <div class="mb-4">

                            <label for="name"
                                   class="form-label fw-semibold">
                                Your Name
                            </label>

                            <input type="text"
                                   class="form-control form-control-lg"
                                   id="name"
                                   name="name"
                                   placeholder="Enter your full name"
                                   required>

                        </div>

                        <!-- Email -->
                        <div class="mb-4">

                            <label for="email"
                                   class="form-label fw-semibold">
                                Email Address
                            </label>

                            <input type="email"
                                   class="form-control form-control-lg"
                                   id="email"
                                   name="email"
                                   placeholder="example@gmail.com"
                                   required>

                        </div>

                        <!-- File -->
                        <div class="mb-4">

                            <label for="file"
                                   class="form-label fw-semibold">
                                Choose File
                            </label>

                            <input type="file"
                                   class="form-control form-control-lg"
                                   id="file"
                                   name="file"
                                   required>

                            <div class="form-text">
                                Select the file you want to upload.
                            </div>

                        </div>

                        <!-- Message -->
                        <div class="mb-4">

                            <label for="message"
                                   class="form-label fw-semibold">
                                Message
                            </label>

                            <textarea class="form-control"
                                      id="message"
                                      name="message"
                                      rows="4"
                                      placeholder="Write something about your file..."></textarea>

                        </div>

                        <!-- Submit -->
                        <div class="d-grid">

                            <button type="submit"
                                    class="btn btn-primary btn-lg rounded-3 fw-semibold">

                                🚀 Upload File

                            </button>

                        </div>

                    </form>

                </div>

            </div>

        </div>

    </div>

</div>

</body>

</html>