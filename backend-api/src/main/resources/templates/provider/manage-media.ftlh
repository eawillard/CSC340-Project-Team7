<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Manage Media | LibraryPal</title>
    <link rel="stylesheet" href="/styles.css">
</head>

<body class="app-page">

<div class="container">

    <#include "/provider/provider-nav.ftlh">

    <main>

        <section class="section">
            <h1>Manage Your Media</h1>
            <p>View, add, edit and manage your CDs, DVDs and other media.</p>

            <a href="/provider/media/new" class="btn btn-primary">
                + Add New Media
            </a>

            <a href="/provider/books" class="btn btn-outline">
                Manage Books
            </a>
        </section>

        <#if successMessage??>
            <p class="success-message">${successMessage}</p>
        </#if>

        <#if errorMessage??>
            <p class="error-message">${errorMessage}</p>
        </#if>

        <section class="section">

            <h2>Media Collection Statistics</h2>

            <div class="dashboard-grid">

                <div class="stat-card">
                    <div class="stat-number">${totalMedia!0}</div>
                    <div class="stat-label">Media Records</div>
                </div>

                <div class="stat-card">
                    <div class="stat-number">${totalCopies!0}</div>
                    <div class="stat-label">Total Copies</div>
                </div>

                <div class="stat-card">
                    <div class="stat-number">${availableCopies!0}</div>
                    <div class="stat-label">Available Copies</div>
                </div>

                <div class="stat-card">
                    <div class="stat-number">${checkedOutCopies!0}</div>
                    <div class="stat-label">Checked Out Copies</div>
                </div>

            </div>

        </section>

        <section class="section">

            <h2>Your Media Collection</h2>

            <#if media?? && media?has_content>

                <#list media as item>

                    <article class="card" style="margin-bottom: 1.5rem;">

                        <div class="card-content">

                            <!-- MEDIA IMAGE -->
                            <img
                                src="${(item.imageUrl!'')?has_content?then(item.imageUrl, '/images/default-placeholder.png')}"
                                onerror="this.onerror=null; this.src='/images/default-placeholder.png';"
                                alt="Image of ${item.title}"
                                style="width:150px; height:200px; object-fit:contain; border-radius:8px; background:#f5f5f5; margin-bottom:1rem;">

                            <h3>${item.title}</h3>

                            <p>
                                <strong>Media Type:</strong>
                                ${item.mediaType}
                            </p>

                            <p>
                                <strong>Creator:</strong>
                                ${item.creator!'Not provided'}
                            </p>

                            <p>
                                <strong>ISBN:</strong>
                                ${item.isbn!'Not provided'}
                            </p>

                            <p>
                                <strong>Category:</strong>
                                ${item.category!'Not provided'}
                            </p>

                            <p>
                                <strong>Library:</strong>

                                <#if item.localLibrary??>
                                    ${item.localLibrary.name}
                                <#else>
                                    Not assigned to a library
                                </#if>

                            </p>

                            <p>
                                <strong>Total Copies:</strong>
                                ${item.totalCopies}
                            </p>

                            <p>
                                <strong>Available Copies:</strong>
                                ${item.availableCopies}
                            </p>

                            <p>
                                <strong>Status:</strong>

                                <#if item.availableCopies gt 0>
                                    <span class="success-message">
                                        Available
                                    </span>
                                <#else>
                                    <span class="error-message">
                                        Checked Out
                                    </span>
                                </#if>

                            </p>

                            <p>
                                <strong>Location:</strong>
                                ${item.location}
                            </p>

                            <p>
                                <strong>Description:</strong>
                                ${item.description}
                            </p>

                            <div style="display:flex; gap:1rem; flex-wrap:wrap; margin-top:1rem;">

                                <a href="/provider/media/${item.id}/edit"
                                   class="btn btn-primary">
                                    Edit Media
                                </a>

                                <form method="post"
                                      action="/provider/media/${item.id}/delete"
                                      onsubmit="return confirm('Are you sure you want to delete this media item? This action cannot be undone.');">

                                    <button type="submit" class="btn btn-outline">
                                        Delete Media
                                    </button>

                                </form>

                            </div>

                        </div>

                    </article>

                </#list>

            <#else>

                <div class="card">
                    <div class="card-content">

                        <h3>No Media Yet</h3>

                        <p>
                            You haven't added any CDs, DVDs or other media
                            to your collection.
                        </p>

                        <a href="/provider/media/new"
                           class="btn btn-primary">
                            Add Your First Media Item
                        </a>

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
