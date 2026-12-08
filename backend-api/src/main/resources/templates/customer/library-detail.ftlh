<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="/styles.css">
    <link rel="stylesheet" href="/customer.css">
    <title>${library.name} | LibraryPal</title>
</head>
<body class="app-page">
<div class="container">

    <#include "/customer/customer-nav.ftlh">

    <main>
        <section>
            <h1>${library.name}</h1>
            <p><a href="/customer/libraries">&larr; Back to all libraries</a></p>
        </section>

        <#if successMessage??>
            <p class="success-message">${successMessage}</p>
        </#if>

        <#if errorMessage??>
            <p class="error-message">${errorMessage}</p>
        </#if>

        <section>
            <article>
                <p><strong>Address:</strong> ${library.address}</p>

                <#if connected>
                    <p><strong>You are connected to this library.</strong></p>
                    <form method="post" action="/customer/libraries/disconnect"
                          class="inline-form">
                        <button type="submit">Disconnect</button>
                    </form>
                <#else>
                    <form method="post"
                          action="/customer/libraries/${library.id?c}/connect"
                          class="inline-form">
                        <button type="submit">Connect to this library</button>
                    </form>
                </#if>
            </article>
        </section>

        <section>
            <h2>Books at this Library</h2>

            <#if books?has_content>
                <#list books as book>
                    <article>
                        <h3>${book.title}</h3>
                        <p><strong>Author:</strong> ${book.author}</p>
                        <p>
                            <#if book.availableCopies gt 0>
                                Available (${book.availableCopies} of ${book.totalCopies} copies)
                            <#else>
                                Unavailable
                            </#if>
                        </p>
                        <a href="/customer/books/${book.id?c}">View Book</a>
                    </article>
                </#list>
            <#else>
                <p class="muted">This library has no books yet.</p>
            </#if>
        </section>
    </main>
</div>
</body>
</html>
