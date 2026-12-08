<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Book Donations | LibraryPal</title>
    <link rel="stylesheet" href="/styles.css">

    <style>
        .donations-container {
            max-width: 1200px;
            margin: 0 auto;
            padding: 20px;
        }

        .donations-header {
            margin-bottom: 25px;
        }

        .donations-header h1 {
            margin-bottom: 10px;
        }

        .donation-summary {
            background: #f5f7fa;
            padding: 18px 22px;
            border-radius: 8px;
            margin-bottom: 25px;
        }

        .donation-summary h3 {
            margin: 0;
        }

        .donation-section {
            background: white;
            border-radius: 8px;
            padding: 22px;
            margin-bottom: 25px;
            border: 1px solid #e5e7eb;
        }

        .donation-section h2 {
            margin-top: 0;
            margin-bottom: 20px;
        }

        .donation-table-wrapper {
            width: 100%;
            overflow-x: auto;
        }

        .donation-table {
            width: 100%;
            border-collapse: collapse;
        }

        .donation-table th,
        .donation-table td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #e5e7eb;
        }

        .donation-table th {
            background: #f5f7fa;
        }

        .donation-table td {
            vertical-align: middle;
        }

        .donation-actions {
            display: flex;
            flex-wrap: wrap;
            gap: 8px;
        }

        .donation-actions form {
            margin: 0;
        }

        .donation-status {
            font-weight: 600;
        }

        .donation-back {
            margin-top: 20px;
        }

        .donation-back a {
            text-decoration: none;
        }

        .donation-message {
            margin-bottom: 20px;
        }

        @media (max-width: 700px) {
            .donations-container {
                padding: 12px;
            }

            .donation-section {
                padding: 14px;
            }

            .donation-table th,
            .donation-table td {
                padding: 9px;
                white-space: nowrap;
            }
        }
    </style>
</head>

<body class="app-page">

<div class="container">

    <#include "/provider/provider-nav.ftlh">

    <main class="donations-container">

        <section class="section donations-header">

            <h1>Book Donations</h1>

            <p>
                Welcome, ${coordinator.name}
            </p>

            <p>
                Review book donations submitted to your libraries
                and accept or reject pending donations.
            </p>

        </section>

        <#if successMessage??>
            <p class="success-message donation-message">
                ${successMessage}
            </p>
        </#if>

        <#if errorMessage??>
            <p class="error-message donation-message">
                ${errorMessage}
            </p>
        </#if>

        <section class="section">

            <div class="donation-summary">
                <h3>Pending Donations: ${pendingCount}</h3>
            </div>

        </section>

        <section class="section donation-section">

            <h2>Submitted Donations</h2>

            <#if donations?has_content>

                <div class="donation-table-wrapper">

                    <table class="donation-table">

                        <thead>
                            <tr>
                                <th>Book Title</th>
                                <th>Author</th>
                                <th>ISBN</th>
                                <th>Condition</th>
                                <th>Notes</th>
                                <th>Date Submitted</th>
                                <th>Library</th>
                                <th>Status</th>
                                <th>Actions</th>
                            </tr>
                        </thead>

                        <tbody>

                            <#list donations as donation>

                                <tr>

                                    <td>${donation.title!""}</td>

                                    <td>${donation.author!""}</td>

                                    <td>${donation.isbn!""}</td>

                                    <td>${donation.bookCondition!""}</td>

                                    <td>${donation.notes!""}</td>

                                    <td>${donation.dateSubmitted!""}</td>

                                    <td>${(donation.localLibrary.name)!""}</td>

                                    <td>
                                        <span class="donation-status">
                                            ${donation.status!""}
                                        </span>
                                    </td>

                                    <td>

                                        <#if donation.status == "SUBMITTED">

                                            <div class="donation-actions">

                                                <form action="/provider/donations/${donation.id}/status"
                                                      method="post">

                                                    <input type="hidden"
                                                           name="status"
                                                           value="ACCEPTED">

                                                    <button type="submit"
                                                            class="btn btn-primary">
                                                        Accept
                                                    </button>

                                                </form>

                                                <form action="/provider/donations/${donation.id}/status"
                                                      method="post">

                                                    <input type="hidden"
                                                           name="status"
                                                           value="REJECTED">

                                                    <button type="submit"
                                                            class="btn btn-outline">
                                                        Reject
                                                    </button>

                                                </form>

                                            </div>

                                        <#else>

                                            <span>Already Reviewed</span>

                                        </#if>

                                    </td>

                                </tr>

                            </#list>

                        </tbody>

                    </table>

                </div>

            <#else>

                <p>No book donations have been submitted to your libraries yet.</p>

            </#if>

        </section>

        <div class="donation-back">
            <a href="/provider/dashboard" class="btn btn-outline">
                Back to Dashboard
            </a>
        </div>

    </main>

    <footer>
        <p>&copy; 2026 LibraryPal. All rights reserved.</p>
    </footer>

</div>

</body>
</html>
