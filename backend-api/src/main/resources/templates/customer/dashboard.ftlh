<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="/styles.css">
    <link rel="stylesheet" href="/customer.css">
    <title>Dashboard | LibraryPal</title>
</head>
<body class="app-page">
<#import "/customer/macros.ftlh" as m>
<div class="container">

    <#include "/customer/customer-nav.ftlh">

    <main>
        <section>
            <h1>Welcome, ${customer.name}</h1>
            <p>Here is what is happening with your library activity.</p>
        </section>

        <#if successMessage??>
            <p class="success-message">${successMessage}</p>
        </#if>

        <#if errorMessage??>
            <p class="error-message">${errorMessage}</p>
        </#if>

        <section>
            <h2>My Library</h2>
            <article>
                <#if customer.localLibrary??>
                    <h3>${customer.localLibrary.name}</h3>
                    <p>${customer.localLibrary.address}</p>
                    <a href="/customer/books?mine=1">Browse this library's books</a>
                    <a href="/customer/libraries/${customer.localLibrary.id?c}">View library</a>
                <#else>
                    <p class="muted">You have not connected to a library yet.</p>
                    <a href="/customer/libraries">Find a library</a>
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
        </section>

        <section>
            <h2>Upcoming Requests</h2>
            <#if upcoming?has_content>
                <#list upcoming as r>
                    <article>
                        <h3><#if r.book??>${r.book.title}<#else>Book request</#if></h3>
                        <p>
                            <#if r.requestType == "PICKUP">Pickup<#else>Drop-off</#if>
                            on ${r.scheduleDate} at ${r.location}
                            (${r.status})
                        </p>
                    </article>
                </#list>
                <a href="/customer/requests">See all requests</a>
            <#else>
                <p class="muted">
                    No upcoming requests. <a href="/customer/books">Browse books</a> to schedule a pickup.
                </p>
            </#if>
        </section>

        <section>
            <h2>My Recent Reviews</h2>
            <#if recentReviews?has_content>
                <#list recentReviews as review>
                    <article>
                        <h3><#if review.book??>${review.book.title}<#else>Book review</#if></h3>
                        <p><@m.stars rating=review.rating /></p>
                        <p>${review.comment}</p>
                    </article>
                </#list>
                <a href="/customer/reviews">See all my reviews</a>
            <#else>
                <p class="muted">You have not written any reviews yet.</p>
            </#if>
        </section>
    </main>
</div>
</body>
</html>
