<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${title}</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<div class="container">
    <div class="movie-card">

        <h1>${title}</h1>

        <!-- Movie Info (from controller) -->
        <h2>${movieName}</h2>

        <p>${description}</p>

        <div class="details">
            <p><span>Rating:</span> ${rating}</p>
            <p><span>Genre:</span> ${genre}</p>
            <p><span>Year:</span> ${year}</p>
        </div>

        <hr style="margin: 20px 0;">

       
        <h3>Add User (Form + Validation + File Upload)</h3>

        <form action="/submit" method="post" enctype="multipart/form-data">

            <!-- Username -->
            <input type="text" name="username" placeholder="Enter username">
            <br>

            <!-- Email -->
            <input type="email" name="email" placeholder="Enter email">
            <br>

            <!-- File upload -->
            <input type="file" name="file">
            <br>

            <button class="watch-btn" type="submit">Submit</button>

        </form>

    
        <div style="color:red; margin-top:15px;">

            <!-- validation error 1 -->
            <#if usernameError??>
                <p>${usernameError}</p>
            </#if>

            <!-- validation error 2 -->
            <#if emailError??>
                <p>${emailError}</p>
            </#if>

        </div>

    </div>
</div>

</body>
</html>