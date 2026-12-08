<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="/styles.css">
    <link rel="stylesheet" href="/customer.css">
    <title>Donation Submitted | LibraryPal</title>
</head>
<body class="app-page">
<div class="container">

    <#include "/customer/customer-nav.ftlh">

    <main>
        <section>
            <h1>Thank you for your donation!</h1>
            <p>Your donation was recorded. Here is what to do next.</p>
        </section>

        <section>
            <h2>Next Steps</h2>
            <article>
                <ol>
                    <li>Write down your donation number: <strong>#${donation.id?c}</strong>.</li>
                    <li>Bring the book to <strong>${donation.localLibrary.name}</strong>, ${donation.localLibrary.address}.</li>
                    <li>Hand it to a library staff member and give them your donation number.</li>
                    <li>The library will review the book and may add it to its collection.</li>
                </ol>
            </article>
        </section>

        <section>
            <h2>Donation Details</h2>
            <article>
                <p><strong>Title:</strong> ${donation.title}</p>
                <p><strong>Author:</strong> ${donation.author}</p>
                <#if donation.isbn?has_content>
                    <p><strong>ISBN:</strong> ${donation.isbn}</p>
                </#if>
                <p><strong>Condition:</strong> ${donation.bookCondition}</p>
                <#if donation.notes?has_content>
                    <p><strong>Notes:</strong> ${donation.notes}</p>
                </#if>
                <p><strong>Submitted:</strong> ${donation.dateSubmitted}</p>
                <p><strong>Status:</strong> ${donation.status}</p>
            </article>
        </section>

        <p>
            <a href="/customer/donations">View all my donations</a>
            <a href="/customer/donate">Donate another book</a>
        </p>
    </main>
</div>
</body>
</html>
