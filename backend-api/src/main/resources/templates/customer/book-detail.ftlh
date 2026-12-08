<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="/styles.css">
    <link rel="stylesheet" href="/customer.css">
    <title>${book.title} | LibraryPal</title>
</head>
<body class="app-page">
<#import "/customer/macros.ftlh" as m>
<div class="container">

    <#include "/customer/customer-nav.ftlh">

    <main>
        <section>
            <h1>${book.title}</h1>
            <p><a href="/customer/books">&larr; Back to all books</a></p>
        </section>

        <#if successMessage??>
            <p class="success-message">${successMessage}</p>
        </#if>

        <#if errorMessage??>
            <p class="error-message">${errorMessage}</p>
        </#if>

        <section>
            <article>
                <@m.cover book=book />
                <p><strong>Author:</strong> ${book.author}</p>
                <p><strong>Genre:</strong> ${book.genre}</p>
                <p><strong>ISBN:</strong> ${book.isbn}</p>
                <p>
                    <strong>Library:</strong>
                    <a href="/customer/libraries/${book.localLibrary.id?c}">${book.localLibrary.name}</a>
                </p>
                <p><strong>Shelf location:</strong> ${book.location}</p>
                <p>
                    <strong>Status:</strong>
                    <#if book.availableCopies gt 0>
                        Available (${book.availableCopies} of ${book.totalCopies} copies)
                    <#else>
                        Unavailable (all ${book.totalCopies} copies are checked out)
                    </#if>
                </p>
                <p>
                    <strong>Rating:</strong>
                    <#if averageRating??>
                        ${averageRating} / 5
                        (${reviewCount} <#if reviewCount == 1>review<#else>reviews</#if>)
                    <#else>
                        No reviews yet
                    </#if>
                </p>
                <p>${book.description}</p>
            </article>
        </section>

        <section>
            <h2>Schedule a Pickup or Drop-off</h2>

            <form method="post" action="/customer/books/${book.id?c}/request">
                <label for="requestType">Request type:</label>
                <select id="requestType" name="requestType" required>
                    <option value="PICKUP">Pick up this book</option>
                    <option value="DROP_OFF">Drop off this book</option>
                </select>

                <label for="scheduleDate">Date:</label>
                <input type="date" id="scheduleDate" name="scheduleDate"
                       min="${today}" required>

                <button type="submit">Schedule</button>
            </form>
        </section>

        <section>
            <h2>Reviews</h2>

            <#if reviews?has_content>
                <#list reviews as review>
                    <article>
                        <p>
                            <@m.stars rating=review.rating />
                            <strong>
                                <a href="/customer/readers/${review.customer.id?c}">${review.customer.name}</a>
                            </strong>
                            <#if review.dateAdded??>
                                <span class="muted">on ${review.dateAdded}</span>
                            </#if>
                        </p>
                        <p>${review.comment}</p>
                        <#if review.replyText?has_content>
                            <p class="reply"><strong>Library reply:</strong> ${review.replyText}</p>
                        </#if>
                    </article>
                </#list>
            <#else>
                <p class="muted">No one has reviewed this book yet. Be the first!</p>
            </#if>
        </section>

        <section>
            <h2><#if myReview??>Edit Your Review<#else>Write a Review</#if></h2>

            <form method="post" action="/customer/books/${book.id?c}/reviews">
                <label for="rating">Your rating:</label>
                <select id="rating" name="rating" required>
                    <option value="">Choose...</option>
                    <#list 1..5 as n>
                        <option value="${n}"
                                <#if myReview?? && myReview.rating == n>selected</#if>>
                            ${n} star<#if n != 1>s</#if>
                        </option>
                    </#list>
                </select>

                <label for="comment">Your review (up to 255 characters):</label>
                <textarea id="comment" name="comment" rows="4" maxlength="255"
                          required>${(myReview.comment)!""}</textarea>

                <button type="submit">Save Review</button>
            </form>
        </section>
    </main>
</div>
</body>
</html>
