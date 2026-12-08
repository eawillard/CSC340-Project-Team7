<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Book Reviews | LibraryPal</title>
    <link rel="stylesheet" href="/styles.css">
    <link rel="stylesheet" href="/customer.css">
</head>

<body class="app-page">
<#import "/customer/macros.ftlh" as m>

<div class="container">

    <#include "/provider/provider-nav.ftlh">

    <main>

        <section class="section">
            <h1>Book Reviews</h1>
            <p>See what customers are saying about the books in your libraries.</p>
            <#if averageRating??>
                <p><strong>Average rating:</strong> ${averageRating} / 5</p>
            </#if>
        </section>

        <section class="section">
            <#if reviews?has_content>
                <#list reviews as review>
                    <article class="card" style="margin-bottom: 1.5rem;">
                        <div class="card-content">
                            <h3><#if review.book??>${review.book.title}<#else>Book review</#if></h3>
                            <p><@m.stars rating=review.rating /></p>
                            <p>${review.comment}</p>
                            <p class="muted">
                                by <#if review.customer??>${review.customer.name}<#else>a reader</#if>
                            </p>
                            <form
                                method="post"
                                action="/provider/reviews/${review.id?c}/delete"
                                onsubmit="return confirm('Delete this review? This cannot be undone.');">
                                <button type="submit" class="btn btn-outline">Delete Review</button>
                            </form>
                        </div>
                    </article>
                </#list>
            <#else>
                <div class="card">
                    <div class="card-content">
                        <h3>No Reviews Yet</h3>
                        <p>Customers haven't reviewed any of your books yet.</p>
                    </div>
                </div>
            </#if>
        </section>

    </main>

    <footer>
        <p>&copy; 2026 LibraryPal. All rights