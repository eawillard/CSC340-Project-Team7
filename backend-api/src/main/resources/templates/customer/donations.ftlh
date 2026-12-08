<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="/styles.css">
    <link rel="stylesheet" href="/customer.css">
    <title>My Donations | LibraryPal</title>
</head>
<body class="app-page">
<div class="container">

    <#include "/customer/customer-nav.ftlh">

    <main>
        <section>
            <h1>My Donations</h1>
            <p>Books you have offered to local libraries.</p>
        </section>

        <#if successMessage??>
            <p class="success-message">${successMessage}</p>
        </#if>

        <#if errorMessage??>
            <p class="error-message">${errorMessage}</p>
        </#if>

        <section>
            <#if donations?has_content>
                <#list donations as donation>
                    <article>
                        <h3>${donation.title}</h3>
                        <p><strong>Author:</strong> ${donation.author}</p>
                        <p><strong>Library:</strong> ${donation.localLibrary.name}</p>
                        <p><strong>Condition:</strong> ${donation.bookCondition}</p>
                        <p><strong>Submitted:</strong> ${donation.dateSubmitted}</p>
                        <p><strong>Status:</strong> ${donation.status}</p>
                        <a href="/customer/donations/${donation.id?c}">View steps</a>
                    </article>
                </#list>
            <#else>
                <p class="muted">
                    You have not donated any books yet.
                    <a href="/customer/donate">Donate a book</a>
                </p>
            </#if>
        </section>
    </main>
</div>
</body>
</html>
