<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="/styles.css">
    <link rel="stylesheet" href="/customer.css">
    <title>My Reviews | LibraryPal</title>
</head>
<body class="app-page">
<#import "/customer/macros.ftlh" as m>
<div class="container">

    <#include "/customer/customer-nav.ftlh">

    <main>
        <section>
            <h1>My Reviews</h1>
            <p>The books you have reviewed. To edit a review, open the book.</p>
        </section>

        <#if successMessage??>
            <p class="success-message">${successMessage}</p>
        </#if>

        <#if errorMessage??>
            <p class="error-message">${errorMessage}</p>
        </#if>

        <section>
            <#if reviews?has_content>
                <#list reviews as review>
                    <article>
                        <h3>
                            <#if review.book??>
                                <a href="/customer/books/${review.book.id?c}">${review.book.title}</a>
                            <#else>
                                Book review
                            </#if>
                        </h3>
                        <p><@m.stars rating=review.rating />
                            <#if review.dateAdded??>
                                <span class="muted">on ${review.dateAdded}</span>
                            </#if>
                        </p>
                        <p>${review.comment}</p>
                        <#if review.replyText?has_content>
                            <p class="reply"><strong>Library reply:</strong> ${review.replyText}</p>
                        </#if>

                        <form method="post"
                              action="/customer/reviews/${review.id?c}/delete"
                              class="inline-form">
                            <button type="submit">Delete Review</button>
                        </form>
                    </article>
                </#list>
            <#else>
                <p class="muted">
                    You have not written any reviews yet.
                    <a href="/customer/books">Browse books</a> to review one.
                </p>
            </#if>
        </section>
    </main>
</div>
</body>
</html>
