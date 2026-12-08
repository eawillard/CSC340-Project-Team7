<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Manage Requests | LibraryPal</title>

    <link rel="stylesheet" href="/styles.css">
</head>

<body class="app-page">

<div class="container">

    <#include "/provider/provider-nav.ftlh">

    <main>

        <section class="section">

            <h1>Customer Requests</h1>

            <p>
                Review, approve and manage customer pickup
                and drop-off requests.
            </p>

            <a href="/provider/dashboard"
               class="btn btn-outline">
                Back to Dashboard
            </a>

        </section>

        <section class="section">

            <div class="dashboard-grid">

                <div class="stat-card">
                    <div class="stat-number">
                        ${pendingCount!0}
                    </div>
                    <div class="stat-label">
                        Pending Requests
                    </div>
                </div>

                <div class="stat-card">
                    <div class="stat-number">
                        ${requestList?size}
                    </div>
                    <div class="stat-label">
                        Total Requests
                    </div>
                </div>

            </div>

        </section>

        <section class="section">

            <h2>Incoming Requests</h2>

            <#assign requestList = requests![]>

            <#if requestList?has_content>

                <#list requestList as r>

                    <article class="card"
                             style="margin-bottom: 1.5rem;">

                        <div class="card-content">

                            <h3>
                                <#if r.book??>
                                    ${r.book.title}
                                <#else>
                                    Book request
                                </#if>
                            </h3>

                            <p>
                                <strong>Customer:</strong>

                                <#if r.customer??>
                                    ${r.customer.name}
                                <#else>
                                    Customer information unavailable
                                </#if>
                            </p>

                            <p>
                                <strong>Request Type:</strong>
                                ${r.requestType}
                            </p>

                            <p>
                                <strong>Library:</strong>
                                ${r.location}
                            </p>

                            <p>
                                <strong>Requested Date:</strong>
                                ${r.dateAdded}
                            </p>

                            <p>
                                <strong>Scheduled Date:</strong>
                                ${r.scheduleDate}
                            </p>

                            <p>
                                <strong>Status:</strong>

                                <#if r.status == "PENDING">
                                    <span class="error-message">
                                        Pending
                                    </span>
                                <#elseif r.status == "APPROVED">
                                    <span class="success-message">
                                        Approved
                                    </span>
                                <#elseif r.status == "DENIED">
                                    <span class="error-message">
                                        Denied
                                    </span>
                                <#else>
                                    ${r.status}
                                </#if>

                            </p>

                            <#if r.status == "PENDING">

                                <div style="display:flex; gap:1rem; flex-wrap:wrap; margin-top:1rem;">

                                    <form method="post"
                                          action="/provider/requests/${r.id?c}/approve"
                                          onsubmit="return confirm('Approve this customer request?');">

                                        <button type="submit"
                                                class="btn btn-primary">
                                            Approve Request
                                        </button>

                                    </form>

                                    <form method="post"
                                          action="/provider/requests/${r.id?c}/deny"
                                          onsubmit="return confirm('Are you sure you want to deny this request?');">

                                        <button type="submit"
                                                class="btn btn-outline">
                                            Deny Request
                                        </button>

                                    </form>

                                </div>

                            </#if>

                        </div>

                    </article>

                </#list>

            <#else>

                <div class="card">
                    <div class="card-content">

                        <h3>No Requests Yet</h3>

                        <p>
                            You currently have no customer requests
                            associated with your libraries.
                        </p>

                    </div>
                </div>

            </#if>

        </section>

    </main>

    <footer>
        <p>&copy; 2026 LibraryPal. All rights reserved.</p>
    </footer>

</div>

</body>
</html>
