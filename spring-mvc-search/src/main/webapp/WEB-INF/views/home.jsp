<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">

    <title>SearchHub</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <style>

        body {
            margin: 0;
            min-height: 100vh;
            font-family: Arial, sans-serif;

            background:
                radial-gradient(circle at 15% 20%, rgba(99, 102, 241, 0.35), transparent 30%),
                radial-gradient(circle at 85% 75%, rgba(168, 85, 247, 0.30), transparent 30%),
                linear-gradient(135deg, #0f172a, #111827);

            color: white;
        }


        /* Navbar */

        .navbar {
            background: rgba(15, 23, 42, 0.75) !important;
            backdrop-filter: blur(12px);
            border-bottom: 1px solid rgba(255,255,255,0.08);
        }

        .brand {
            font-size: 22px;
            font-weight: 700;
        }


        /* Main */

        .hero {
            min-height: calc(100vh - 70px);

            display: flex;
            justify-content: center;
            align-items: center;

            padding: 40px 20px;
        }


        .hero-content {
            width: 100%;
            max-width: 850px;
            text-align: center;
        }


        /* Small badge */

        .badge-custom {
            display: inline-block;

            padding: 8px 16px;

            border-radius: 50px;

            background: rgba(99, 102, 241, 0.15);

            border: 1px solid rgba(129, 140, 248, 0.35);

            color: #c7d2fe;

            font-size: 14px;

            margin-bottom: 22px;
        }


        /* Heading */

        .hero-title {

            font-size: clamp(42px, 7vw, 72px);

            font-weight: 800;

            line-height: 1.05;

            margin-bottom: 20px;
        }


        .gradient-text {

            background: linear-gradient(
                90deg,
                #818cf8,
                #c084fc,
                #f0abfc
            );

            -webkit-background-clip: text;

            -webkit-text-fill-color: transparent;
        }


        /* Description */

        .subtitle {

            color: #a7b0c0;

            font-size: 18px;

            max-width: 600px;

            margin: 0 auto 40px;

            line-height: 1.6;
        }


        /* Search box */

        .search-box {

            display: flex;

            align-items: center;

            padding: 8px;

            background: rgba(255,255,255,0.08);

            border: 1px solid rgba(255,255,255,0.15);

            border-radius: 18px;

            backdrop-filter: blur(15px);

            box-shadow:
                0 20px 60px rgba(0,0,0,0.35);

            transition: 0.3s;
        }


        .search-box:focus-within {

            border-color: #818cf8;

            box-shadow:
                0 0 0 4px rgba(129,140,248,0.12),
                0 20px 70px rgba(0,0,0,0.45);
        }


        /* Search icon */

        .search-icon {

            font-size: 24px;

            padding-left: 18px;

            color: #a5b4fc;
        }


        /* Input */

        .search-input {

            flex: 1;

            border: none;

            outline: none;

            background: transparent;

            color: white;

            padding: 17px;

            font-size: 17px;
        }


        .search-input::placeholder {
            color: #8993a6;
        }


        /* Button */

        .search-button {

            border: none;

            border-radius: 13px;

            padding: 15px 28px;

            font-weight: 600;

            font-size: 16px;

            color: white;

            background: linear-gradient(
                135deg,
                #6366f1,
                #8b5cf6
            );

            transition: 0.3s;
        }


        .search-button:hover {

            transform: translateY(-2px);

            box-shadow:
                0 10px 25px rgba(99,102,241,0.4);
        }


        /* Mobile */

        @media(max-width: 600px) {

            .search-box {
                padding: 6px;
            }

            .search-icon {
                padding-left: 10px;
            }

            .search-input {
                padding: 13px 8px;
                font-size: 15px;
            }

            .search-button {
                padding: 12px 15px;
            }

        }

    </style>

</head>


<body>


<!-- NAVBAR -->

<nav class="navbar navbar-dark">

    <div class="container">

        <a class="navbar-brand brand text-white" href="#">
            🔎 SearchHub
        </a>

    </div>

</nav>


<!-- HERO SECTION -->

<section class="hero">

    <div class="hero-content">


        <!-- Badge -->

        <div class="badge-custom">
            ✨ Smart Keyword Search
        </div>


        <!-- Main Heading -->

        <h1 class="hero-title">

            Find what you're
            <span class="gradient-text">
                looking for.
            </span>

        </h1>


        <!-- Description -->

        <p class="subtitle">

            Search through keywords and discover
            relevant information quickly and easily.

        </p>


        <!-- SEARCH FORM -->

        <form action="search" method="get">

            <div class="search-box">

                <span class="search-icon">
                    🔍
                </span>


                <input type="text"
                       name="keyword"
                       class="search-input"
                       placeholder="Search for a keyword..."
                       autocomplete="off"
                       required>


                <button type="submit"
                        class="search-button">

                    Search →

                </button>

            </div>

        </form>


    </div>

</section>


<!-- Bootstrap JS -->

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
</script>


</body>

</html>