<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="/styles.css">
    <link rel="stylesheet" href="/customer.css">
    <title>${reader.name} | LibraryPal</title>
</head>
<body class="app-page">
<#import "/customer/macros.ftlh" as m>
<div class="container">

    <#include "/customer/customer-nav.ftlh">

    <main>
        <section>
            <h1>${reader.name}</h1>
            <p>A LibraryPal reader.</p>
        </section>

        <#if errorMessage??>
            <p class="error-message">${errorMessage}</p>
        </#if>

        <section>
            <article>
                <#if reader.localLibrary??>
                    <p><strong>Library:</strong> ${reader.localLibrary.name}</p>
                <#else>
                    <p class="muted">Not connected to a library.</p>
                </#if>
            </article>
        </section>

        <section>
            <h2>Reviews by ${reader.name}</h2>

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
                        <p><@m.stars rating=review.rating /></p>
                        <p>${review.comment}</p>
                    </article>
                </#list>
            <#else>
                <p class="muted">No reviews yet.</p>
            </#if>
        </section>
    </main>
</div>
</body>
</html>
