<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>
<head>

```
<meta charset="UTF-8">
<title>Complex Registration Form</title>

<!-- Bootstrap CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">

<style>

    body {
        margin: 0;
        background: linear-gradient(135deg, #eef2ff, #fdf4ff, #ecfeff);
        font-family: Arial, sans-serif;
    }

    .form-container {
        max-width: 950px;
        margin: 50px auto;
    }

    .form-card {
        border: none;
        border-radius: 20px;
        overflow: hidden;
        box-shadow: 0 15px 40px rgba(0, 0, 0, 0.12);
    }

    .form-header {
        padding: 35px;
        background: linear-gradient(
            135deg,
            #4f46e5,
            #7c3aed,
            #c026d3
        );
        color: white;
    }

    .form-header h2 {
        font-weight: 700;
    }

    .section-title {
        font-size: 19px;
        font-weight: 700;
        margin-top: 30px;
        margin-bottom: 22px;
        padding: 12px 16px;
        border-radius: 10px;
        background: linear-gradient(
            90deg,
            #eef2ff,
            #faf5ff
        );
        color: #4338ca;
        border-left: 5px solid #6366f1;
    }

    .form-label {
        font-weight: 600;
        color: #374151;
    }

    .required {
        color: #ef4444;
        font-weight: bold;
    }

    .form-control,
    .form-select {
        border-radius: 9px;
        padding: 11px 13px;
    }

    .form-control:focus,
    .form-select:focus {
        border-color: #6366f1;
        box-shadow: 0 0 0 4px rgba(99, 102, 241, 0.12);
    }

    .form-check-input:checked {
        background-color: #6366f1;
        border-color: #6366f1;
    }

    .btn-primary {
        background: linear-gradient(
            135deg,
            #4f46e5,
            #7c3aed
        );
        border: none;
        border-radius: 9px;
        padding: 11px 25px;
        font-weight: 600;
    }

    .btn-outline-secondary {
        border-radius: 9px;
        padding: 11px 25px;
        font-weight: 600;
    }

</style>
```

</head>

<body>

<div class="container form-container">

```
<div class="card form-card">

    <!-- Header -->

    <div class="form-header">

        <h2>Student Registration Form</h2>

        <p class="mb-0">
            Please enter your complete information
        </p>

    </div>


    <!-- Form -->

    <div class="card-body p-5">

        <form action="submit-form" method="post">


            <!-- Personal Information -->

            <div class="section-title">
                Personal Information
            </div>


            <div class="row">

                <div class="col-md-6 mb-3">

                    <label class="form-label">
                        First Name <span class="required">*</span>
                    </label>

                    <input type="text"
                           name="firstName"
                           class="form-control"
                           placeholder="Enter first name"
                           required>

                </div>


                <div class="col-md-6 mb-3">

                    <label class="form-label">
                        Last Name <span class="required">*</span>
                    </label>

                    <input type="text"
                           name="lastName"
                           class="form-control"
                           placeholder="Enter last name"
                           required>

                </div>

            </div>


            <div class="row">

                <div class="col-md-6 mb-3">

                    <label class="form-label">
                        Email <span class="required">*</span>
                    </label>

                    <input type="email"
                           name="email"
                           class="form-control"
                           placeholder="example@gmail.com"
                           required>

                </div>


                <div class="col-md-6 mb-3">

                    <label class="form-label">
                        Phone Number
                    </label>

                    <input type="tel"
                           name="phone"
                           class="form-control"
                           placeholder="Enter phone number">

                </div>

            </div>


            <div class="row">

                <div class="col-md-6 mb-3">

                    <label class="form-label">
                        Date of Birth
                    </label>

                    <input type="date"
                           name="dob"
                           class="form-control">

                </div>


                <div class="col-md-6 mb-3">

                    <label class="form-label">
                        Password <span class="required">*</span>
                    </label>

                    <input type="password"
                           name="password"
                           class="form-control"
                           placeholder="Enter password"
                           required>

                </div>

            </div>


            <!-- Gender -->

            <div class="section-title">
                Gender
            </div>


            <div class="mb-3">

                <div class="form-check form-check-inline">

                    <input class="form-check-input"
                           type="radio"
                           name="gender"
                           value="Male">

                    <label class="form-check-label">
                        Male
                    </label>

                </div>


                <div class="form-check form-check-inline">

                    <input class="form-check-input"
                           type="radio"
                           name="gender"
                           value="Female">

                    <label class="form-check-label">
                        Female
                    </label>

                </div>


                <div class="form-check form-check-inline">

                    <input class="form-check-input"
                           type="radio"
                           name="gender"
                           value="Other">

                    <label class="form-check-label">
                        Other
                    </label>

                </div>

            </div>


            <!-- Education -->

            <div class="section-title">
                Education Information
            </div>


            <div class="row">

                <div class="col-md-6 mb-3">

                    <label class="form-label">
                        Course
                    </label>

                    <select name="course" class="form-select">

                        <option value="">
                            Select Course
                        </option>

                        <option value="BCA">
                            BCA
                        </option>

                        <option value="BTech">
                            B.Tech
                        </option>

                        <option value="MCA">
                            MCA
                        </option>

                        <option value="MTech">
                            M.Tech
                        </option>

                    </select>

                </div>


                <div class="col-md-6 mb-3">

                    <label class="form-label">
                        Current Year
                    </label>

                    <select name="year" class="form-select">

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


            <!-- Skills -->

            <div class="section-title">
                Skills
            </div>


            <div class="row mb-3">

                <div class="col-md-3">

                    <div class="form-check">

                        <input class="form-check-input"
                               type="checkbox"
                               name="skills"
                               value="Java">

                        <label class="form-check-label">
                            Java
                        </label>

                    </div>

                </div>


                <div class="col-md-3">

                    <div class="form-check">

                        <input class="form-check-input"
                               type="checkbox"
                               name="skills"
                               value="Spring">

                        <label class="form-check-label">
                            Spring
                        </label>

                    </div>

                </div>


                <div class="col-md-3">

                    <div class="form-check">

                        <input class="form-check-input"
                               type="checkbox"
                               name="skills"
                               value="SQL">

                        <label class="form-check-label">
                            SQL
                        </label>

                    </div>

                </div>


                <div class="col-md-3">

                    <div class="form-check">

                        <input class="form-check-input"
                               type="checkbox"
                               name="skills"
                               value="Python">

                        <label class="form-check-label">
                            Python
                        </label>

                    </div>

                </div>

            </div>


            <!-- Address -->

            <div class="section-title">
                Address Information
            </div>


            <div class="mb-3">

                <label class="form-label">
                    Address
                </label>

                <textarea name="address"
                          class="form-control"
                          rows="3"
                          placeholder="Enter your complete address"></textarea>

            </div>


            <div class="row">

                <div class="col-md-4 mb-3">

                    <label class="form-label">
                        City
                    </label>

                    <input type="text"
                           name="city"
                           class="form-control"
                           placeholder="Enter city">

                </div>


                <div class="col-md-4 mb-3">

                    <label class="form-label">
                        State
                    </label>

                    <select name="state" class="form-select">

                        <option value="">
                            Select State
                        </option>

                        <option value="Rajasthan">
                            Rajasthan
                        </option>

                        <option value="Bihar">
                            Bihar
                        </option>

                        <option value="Delhi">
                            Delhi
                        </option>

                        <option value="Maharashtra">
                            Maharashtra
                        </option>

                    </select>

                </div>


                <div class="col-md-4 mb-3">

                    <label class="form-label">
                        Pincode
                    </label>

                    <input type="text"
                           name="pincode"
                           class="form-control"
                           placeholder="Enter pincode">

                </div>

            </div>


            <!-- About -->

            <div class="section-title">
                About Yourself
            </div>


            <div class="mb-3">

                <label class="form-label">
                    About
                </label>

                <textarea name="about"
                          class="form-control"
                          rows="4"
                          placeholder="Tell something about yourself"></textarea>

            </div>


            <!-- Website and Resume -->

            <div class="section-title">
                Additional Information
            </div>


            <div class="row">

                <div class="col-md-6 mb-3">

                    <label class="form-label">
                        Website
                    </label>

                    <input type="url"
                           name="website"
                           class="form-control"
                           placeholder="https://example.com">

                </div>


                <div class="col-md-6 mb-3">

                    <label class="form-label">
                        Resume
                    </label>

                    <input type="file"
                           name="resume"
                           class="form-control">

                </div>

            </div>


            <!-- Terms -->

            <div class="section-title">
                Confirmation
            </div>


            <div class="form-check mb-4">

                <input class="form-check-input"
                       type="checkbox"
                       name="terms"
                       value="accepted"
                       required>

                <label class="form-check-label">

                    I agree to the terms and conditions.

                </label>

            </div>


            <!-- Buttons -->

            <div class="text-center">

                <button type="submit"
                        class="btn btn-primary me-2">

                    Submit Form

                </button>


                <button type="reset"
                        class="btn btn-outline-secondary">

                    Reset

                </button>

            </div>


        </form>

    </div>

</div>
```

</div>

<!-- Bootstrap JavaScript -->

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
</script>

</body>
</html>
