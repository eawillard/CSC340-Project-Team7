<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="/styles.css">
    <link rel="stylesheet" href="/customer.css">
    <title>Find a Library | LibraryPal</title>
</head>
<body class="app-page">
<div class="container">

    <#include "/customer/customer-nav.ftlh">

    <main>
        <section>
            <h1>Find a Library</h1>
            <p>Search for a local library and connect to it.</p>
        </section>

        <#if successMessage??>
            <p class="success-message">${successMessage}</p>
        </#if>

        <#if errorMessage??>
            <p class="error-message">${errorMessage}</p>
        </#if>

        <section>
            <form method="get" action="/customer/libraries">
                <label for="q">Search by name or address:</label>
                <input type="search" id="q" name="q" value="${q}">
                <button type="submit">Search</button>
            </form>
        </section>

        <section>
            <h2>Libraries</h2>

            <#if libraries?has_content>
                <#list libraries as library>
                    <article>
                        <h3>${library.name}</h3>
                        <p>${library.address}</p>
                        <p><strong>Books:</strong> ${bookCounts[library.id?c]!0}</p>

                        <#if customer.localLibrary?? && customer.localLibrary.id == library.id>
                            <p><strong>You are connected to this library.</strong></p>
                        </#if>

                        <a href="/customer/libraries/${library.id?c}">View Library</a>
                    </article>
                </#list>
            <#else>
                <p class="muted">
                    <#if q?has_content>
                        No libraries match "${q}".
                    <#else>
                        No libraries have been added yet.
                    </#if>
                </p>
            </#if>
        </section>
    </main>
</div>
</body>
</html>
