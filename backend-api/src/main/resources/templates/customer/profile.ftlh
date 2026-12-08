<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="/styles.css">
    <link rel="stylesheet" href="/customer.css">
    <title>My Profile | LibraryPal</title>
</head>
<body class="app-page">
<div class="container">

    <#include "/customer/customer-nav.ftlh">

    <main>
        <section>
            <h1>My Profile</h1>
            <p>View and update your LibraryPal account information.</p>
        </section>

        <#if successMessage??>
            <p class="success-message">${successMessage}</p>
        </#if>

        <#if errorMessage??>
            <p class="error-message">${errorMessage}</p>
        </#if>

        <section>
            <h2>Personal Information</h2>

            <article>
                <p><strong>Name:</strong> ${customer.name}</p>
                <p><strong>Username:</strong> ${customer.username}</p>
                <p>
                    <a href="/customer/readers/${customer.id?c}">View my public profile</a>
                    <span class="muted">(share this page with friends)</span>
                </p>
            </article>
        </section>

        <section>
            <h2>My Library</h2>

            <article>
                <#if customer.localLibrary??>
                    <p><strong>Connected library:</strong> ${customer.localLibrary.name}</p>
                    <p><strong>Address:</strong> ${customer.localLibrary.address}</p>
                    <a href="/customer/libraries/${customer.localLibrary.id?c}">View Library</a>
                    <a href="/customer/libraries">Change Library</a>
                <#else>
                    <p class="muted">You are not connected to a library yet.</p>
                    <a href="/customer/libraries">Find a Library</a>
                </#if>
            </article>
        </section>

        <section>
            <h2>My Activity</h2>
            <div class="stat-row">
                <div class="stat"><strong>${activity.currentRequests}</strong> Current requests</div>
                <div class="stat"><strong>${activity.completedPickups}</strong> Completed pickups</div>
                <div class="stat"><strong>${activity.reviewsWritten}</strong> Reviews written</div>
                <div class="stat"><strong>${activity.donations}</strong> Donations</div>
            </div>
            <p><a href="/customer/requests">View my requests</a></p>
        </section>

        <section>
            <h2>Edit Profile</h2>

            <form method="post" action="/customer/profile">
                <label for="name">Name:</label>
                <input type="text" id="name" name="name"
                       value="${editName!customer.name}" required>

                <label for="username">Username:</label>
                <input type="text" id="username" name="username"
                       value="${editUsername!customer.username}" required>

                <button type="submit">Save Changes</button>
            </form>
        </section>

        <section>
            <h2>Change Password</h2>

            <form method="post" action="/customer/profile/password">
                <label for="currentPassword">Current password:</label>
                <input type="password" id="currentPassword"
                       name="currentPassword" required>

                <label for="newPassword">New password (at least 6 characters):</label>
                <input type="password" id="newPassword" name="newPassword" required>

                <label for="confirmPassword">Confirm new password:</label>
                <input type="password" id="confirmPassword"
                       name="confirmPassword" required>

                <button type="submit">Change Password</button>
            </form>
        </section>
    </main>
</div>
</body>
</html>
