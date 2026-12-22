<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>

<html lang="en">

<head>

```
<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Student Registration Form</title>

<!-- Bootstrap CSS -->
<link
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
        rel="stylesheet">

<style>

    body {
        margin: 0;
        background: linear-gradient(135deg, #eef2ff, #fdf4ff, #ecfeff);
        font-family: Arial, sans-serif;
    }

    .form-container {
        max-width: 1000px;
        margin: 50px auto;
    }

    .form-card {
        border: none;
        border-radius: 20px;
        overflow: hidden;
        background: white;
        box-shadow: 0 15px 40px rgba(0, 0, 0, 0.15);
    }

    .form-header {
        background: linear-gradient(135deg, #6a11cb, #2575fc);
        color: white;
        padding: 35px;
        text-align: center;
    }

    .form-header h1 {
        margin-bottom: 10px;
        font-weight: bold;
    }

    .form-header p {
        margin: 0;
        opacity: 0.9;
    }

    .form-body {
        padding: 35px;
    }

    .section-title {
        color: #5b21b6;
        font-weight: bold;
        margin-bottom: 20px;
        padding-bottom: 8px;
        border-bottom: 2px solid #e9d5ff;
    }

    .form-label {
        font-weight: 600;
    }

    .form-control,
    .form-select {
        border-radius: 10px;
        padding: 11px;
    }

    .form-control:focus,
    .form-select:focus {
        border-color: #7c3aed;
        box-shadow: 0 0 0 0.2rem rgba(124, 58, 237, 0.15);
    }

    .skill-box {
        background: #f8f5ff;
        border-radius: 10px;
        padding: 15px;
    }

    .btn-submit {
        background: linear-gradient(135deg, #6a11cb, #2575fc);
        border: none;
        color: white;
        padding: 12px 35px;
        border-radius: 10px;
        font-weight: bold;
    }

    .btn-submit:hover {
        opacity: 0.9;
        color: white;
    }

    .btn-reset {
        padding: 12px 35px;
        border-radius: 10px;
    }

    .required {
        color: red;
    }

</style>
```

</head>

<body>

<div class="container form-container">

```
<div class="card form-card">

    <!-- HEADER -->

    <div class="form-header">

        <h1>Student Registration Form</h1>

        <p>Complete your details carefully</p>

    </div>


    <!-- FORM BODY -->

    <div class="form-body">

        <form action="${pageContext.request.contextPath}/submit-form"
              method="post">


            <!-- ================= PERSONAL INFORMATION ================= -->

            <h4 class="section-title">
                Personal Information
            </h4>

            <div class="row g-4">


                <!-- First Name -->

                <div class="col-md-6">

                    <label class="form-label">
                        First Name <span class="required">*</span>
                    </label>

                    <input type="text"
                           name="firstName"
                           class="form-control"
                           placeholder="Enter first name"
                           required>

                </div>


                <!-- Last Name -->

                <div class="col-md-6">

                    <label class="form-label">
                        Last Name <span class="required">*</span>
                    </label>

                    <input type="text"
                           name="lastName"
                           class="form-control"
                           placeholder="Enter last name"
                           required>

                </div>


                <!-- Email -->

                <div class="col-md-6">

                    <label class="form-label">
                        Email <span class="required">*</span>
                    </label>

                    <input type="email"
                           name="email"
                           class="form-control"
                           placeholder="example@gmail.com"
                           required>

                </div>


                <!-- Phone -->

                <div class="col-md-6">

                    <label class="form-label">
                        Phone Number
                    </label>

                    <input type="tel"
                           name="phone"
                           class="form-control"
                           placeholder="Enter phone number">

                </div>


                <!-- Date of Birth -->

                <div class="col-md-6">

                    <label class="form-label">
                        Date of Birth
                    </label>

                    <input type="date"
                           name="dob"
                           class="form-control">

                </div>


                <!-- Password -->

                <div class="col-md-6">

                    <label class="form-label">
                        Password <span class="required">*</span>
                    </label>

                    <input type="password"
                           name="password"
                           class="form-control"
                           placeholder="Create password"
                           required>

                </div>

            </div>


            <!-- ================= GENDER ================= -->

            <div class="mt-5">

                <h4 class="section-title">
                    Gender
                </h4>

                <div class="d-flex gap-4">


                    <div class="form-check">

                        <input class="form-check-input"
                               type="radio"
                               name="gender"
                               value="Male"
                               id="male">

                        <label class="form-check-label"
                               for="male">
                            Male
                        </label>

                    </div>


                    <div class="form-check">

                        <input class="form-check-input"
                               type="radio"
                               name="gender"
                               value="Female"
                               id="female">

                        <label class="form-check-label"
                               for="female">
                            Female
                        </label>

                    </div>


                    <div class="form-check">

                        <input class="form-check-input"
                               type="radio"
                               name="gender"
                               value="Other"
                               id="other">

                        <label class="form-check-label"
                               for="other">
                            Other
                        </label>

                    </div>

                </div>

            </div>


            <!-- ================= EDUCATION ================= -->

            <div class="mt-5">

                <h4 class="section-title">
                    Education Information
                </h4>

                <div class="row g-4">


                    <!-- Course -->

                    <div class="col-md-6">

                        <label class="form-label">
                            Course
                        </label>

                        <select name="course"
                                class="form-select">

                            <option value="">
                                Select Course
                            </option>

                            <option value="BTech">
                                B.Tech
                            </option>

                            <option value="MCA">
                                MCA
                            </option>

                            <option value="BCA">
                                BCA
                            </option>

                            <option value="BBA">
                                BBA
                            </option>

                            <option value="MBA">
                                MBA
                            </option>

                        </select>

                    </div>


                    <!-- Current Year -->

                    <div class="col-md-6">

                        <label class="form-label">
                            Current Year
                        </label>

                        <select name="year"
                                class="form-select">

                            <option value="">
                                Select Year
                            </option>

                            <option value="1">
                                First Year
                            </option>

                            <option value="2">
                                Second Year
                            </option>

                            <option value="3">
                                Third Year
                            </option>

                            <option value="4">
                                Fourth Year
                            </option>

                        </select>

                    </div>

                </div>

            </div>


            <!-- ================= SKILLS ================= -->

            <div class="mt-5">

                <h4 class="section-title">
                    Skills
                </h4>

                <div class="skill-box">

                    <div class="row">


                        <!-- Java -->

                        <div class="col-md-3">

                            <div class="form-check">

                                <input class="form-check-input"
                                       type="checkbox"
                                       name="skills"
                                       value="Java"
                                       id="java">

                                <label class="form-check-label"
                                       for="java">
                                    Java
                                </label>

                            </div>

                        </div>


                        <!-- Spring -->

                        <div class="col-md-3">

                            <div class="form-check">

                                <input class="form-check-input"
                                       type="checkbox"
                                       name="skills"
                                       value="Spring"
                                       id="spring">

                                <label class="form-check-label"
                                       for="spring">
                                    Spring
                                </label>

                            </div>

                        </div>


                        <!-- SQL -->

                        <div class="col-md-3">

                            <div class="form-check">

                                <input class="form-check-input"
                                       type="checkbox"
                                       name="skills"
                                       value="SQL"
                                       id="sql">

                                <label class="form-check-label"
                                       for="sql">
                                    SQL
                                </label>

                            </div>

                        </div>


                        <!-- Python -->

                        <div class="col-md-3">

                            <div class="form-check">

                                <input class="form-check-input"
                                       type="checkbox"
                                       name="skills"
                                       value="Python"
                                       id="python">

                                <label class="form-check-label"
                                       for="python">
                                    Python
                                </label>

                            </div>

                        </div>

                    </div>

                </div>

            </div>


            <!-- ================= ADDRESS ================= -->

            <div class="mt-5">

                <h4 class="section-title">
                    Address Information
                </h4>

                <div class="row g-4">


                    <!-- Address -->

                    <div class="col-12">

                        <label class="form-label">
                            Address
                        </label>

                        <textarea name="address"
                                  class="form-control"
                                  rows="3"
                                  placeholder="Enter your complete address"></textarea>

                    </div>


                    <!-- City -->

                    <div class="col-md-4">

                        <label class="form-label">
                            City
                        </label>

                        <input type="text"
                               name="city"
                               class="form-control"
                               placeholder="Enter city">

                    </div>


                    <!-- State -->

                    <div class="col-md-4">

                        <label class="form-label">
                            State
                        </label>

                        <input type="text"
                               name="state"
                               class="form-control"
                               placeholder="Enter state">

                    </div>


                    <!-- Pincode -->

                    <div class="col-md-4">

                        <label class="form-label">
                            Pincode
                        </label>

                        <input type="text"
                               name="pincode"
                               class="form-control"
                               placeholder="Enter pincode">

                    </div>

                </div>

            </div>


            <!-- ================= ABOUT ================= -->

            <div class="mt-5">

                <h4 class="section-title">
                    About Yourself
                </h4>

                <textarea name="about"
                          class="form-control"
                          rows="5"
                          placeholder="Tell us something about yourself..."></textarea>

            </div>


            <!-- ================= ADDITIONAL INFORMATION ================= -->

            <div class="mt-5">

                <h4 class="section-title">
                    Additional Information
                </h4>

                <div class="row g-4">

                    <!-- Website -->

                    <div class="col-md-6">

                        <label class="form-label">
                            Personal Website
                        </label>

                        <input type="url"
                               name="website"
                               class="form-control"
                               placeholder="https://example.com">

                    </div>

                </div>

            </div>


            <!-- ================= TERMS ================= -->

            <div class="mt-5">

                <div class="form-check">

                    <input class="form-check-input"
                           type="checkbox"
                           name="terms"
                           value="accepted"
                           id="terms"
                           required>

                    <label class="form-check-label"
                           for="terms">

                        I agree to the terms and conditions.

                    </label>

                </div>

            </div>


            <!-- ================= BUTTONS ================= -->

            <div class="text-center mt-5">

                <button type="submit"
                        class="btn btn-submit me-2">

                    Submit Registration

                </button>


                <button type="reset"
                        class="btn btn-outline-secondary btn-reset">

                    Reset

                </button>

            </div>


        </form>

    </div>

</div>
```

</div>

<!-- Bootstrap JavaScript -->

<script
        src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
</script>

</body>

</html>
