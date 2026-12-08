<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="/styles.css">
    <link rel="stylesheet" href="/customer.css">
    <title>Browse Books | LibraryPal</title>
</head>
<body class="app-page">
<#import "/customer/macros.ftlh" as m>
<div class="container">

    <#include "/customer/customer-nav.ftlh">

    <main>
        <section>
            <h1>Browse Books</h1>
            <p>Welcome, ${customer.name}. Browse books available through local libraries.</p>
        </section>

        <#if successMessage??>
            <p class="success-message">${successMessage}</p>
        </#if>

        <#if errorMessage??>
            <p class="error-message">${errorMessage}</p>
        </#if>

        <section>
            <form method="get" action="/customer/books">
                <label for="q">Search by title or author:</label>
                <input type="search" id="q" name="q" value="${q}">

                <#if customer.localLibrary??>
                    <label for="mine">
                        <input type="checkbox" id="mine" name="mine" value="1"
                               <#if onlyMine>checked</#if>>
                        Only show books from ${customer.localLibrary.name}
                    </label>
                </#if>

                <button type="submit">Search</button>
            </form>
        </section>

        <section>
            <h2>Available Books</h2>

            <#if books?has_content>
                <#list books as book>
                    <article>
                        <@m.cover book=book />
                        <h3>${book.title}</h3>
                        <p><strong>Author:</strong> ${book.author}</p>
                        <p><strong>Genre:</strong> ${book.genre}</p>
                        <p><strong>Library:</strong> ${book.localLibrary.name}</p>
                        <p>
                            <strong>Status:</strong>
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
                <p class="muted">
                    <#if q?has_content>
                        No books match "${q}".
                    <#else>
                        No books have been added yet.
                    </#if>
                </p>
            </#if>
        </section>
                </section>

        <!-- AVAILABLE MEDIA -->
        <section>
            <h2>Available Media</h2>
            <#if media?has_content>
                <#list media as item>
                    <article class="card">
                        <div class="card-content">
                            <#if item.imageUrl?? && item.imageUrl?has_content>
                                <img src="${item.imageUrl?html}" alt="${item.title?html}" style="max-width:180px; height:auto;">
                            </#if>
                            <h3>${item.title}</h3>
                            <p><strong>Media Type:</strong> ${item.mediaType}</p>
                            <p><strong>Creator:</strong> ${item.creator!"Not specified"}</p>
                            <p><strong>Category:</strong> ${item.category!"Not specified"}</p>
                            <p><strong>Library:</strong> ${item.localLibrary.name}</p>
                            <p>
                                <strong>Status:</strong>
                                <#if item.availableCopies gt 0>
                                    Available (${item.availableCopies} of ${item.totalCopies} copies)
                                <#else>
                                    Unavailable
                                </#if>
                            </p>

                            <#if item.availableCopies gt 0>
                                <a href="/customer/media/${item.id?c}" class="btn btn-primary">
                                    View & Request Media
                                </a>
                            <#else>
                                <button class="btn btn-outline" disabled>
                                    Currently Unavailable
                                </button>
                            </#if>
                        </div>
                    </article>
                </#list>
            <#else>
                <p class="muted">No media is currently available.</p>
            </#if>
        </section>
    </main>
</div>
</body>
</html>
