
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="/styles.css">
    <link rel="stylesheet" href="/customer.css">
    <title>${media.title} | LibraryPal</title>
</head>

<body class="app-page">

<div class="container">

    <#include "/customer/customer-nav.ftlh">

    <main>
        <section class="section">

            <h1>${media.title}</h1>

            <#if media.imageUrl?? && media.imageUrl?has_content>
                <img src="${media.imageUrl?html}"
                     alt="${media.title?html}"
                     style="max-width:200px;">
            </#if>

            <p><strong>Type:</strong> ${media.mediaType}</p>
            <p><strong>Creator:</strong> ${media.creator!"Not specified"}</p>
            <p><strong>Category:</strong> ${media.category!"Not specified"}</p>
            <p><strong>Description:</strong> ${media.description}</p>
            <p><strong>Library:</strong> ${media.localLibrary.name}</p>

            <p>
                <strong>Availability:</strong>
                ${media.availableCopies} of ${media.totalCopies} copies
            </p>

            <#if successMessage??>
                <p class="success-message">${successMessage}</p>
            </#if>

            <#if errorMessage??>
                <p class="error-message">${errorMessage}</p>
            </#if>

            <#if media.availableCopies gt 0>

                <h2>Request This Media</h2>

                <form method="post"
                      action="/customer/media/${media.id?c}/request">

                    <label for="requestType">Request Type</label>

                    <select id="requestType" name="requestType" required>
                        <option value="">Choose request type</option>
                        <option value="PICKUP">Pickup</option>
                        <option value="DROP_OFF">Drop-off</option>
                    </select>

                    <label for="scheduleDate">Scheduled Date</label>

                    <input type="date"
                           id="scheduleDate"
                           name="scheduleDate"
                           min="${today}"
                           required>

                    <button type="submit" class="btn btn-primary">
                        Submit Request
                    </button>

                </form>

            <#else>

                <p>Sorry, this media item is currently unavailable.</p>

            </#if>

            <a href="/customer/books">Back to Browse</a>

        </section>
    </main>
</div>

</body>
</html>
