<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Media | LibraryPal</title>
    <link rel="stylesheet" href="/styles.css">
</head>

<body class="app-page">

<div class="container">

    <#include "/provider/provider-nav.ftlh">

    <main>

        <section class="section">
            <h1>Edit Media</h1>
            <p>Update the details of your CD, DVD or other media.</p>
        </section>

        <#if errorMessage??>
            <p class="error-message">${errorMessage}</p>
        </#if>

        <section class="section">

            <div class="card">
                <div class="card-content">

                    <form action="/provider/media/${media.id}/edit" method="post">

                        <div class="form-group">
                            <label for="title">Media Title *</label>
                            <input
                                type="text"
                                id="title"
                                name="title"
                                value="${media.title}"
                                maxlength="255"
                                required>
                        </div>

                        <div class="form-group">
                            <label for="mediaType">Media Type *</label>
                            <select id="mediaType" name="mediaType" required>
                                <option value="CD"<#if media.mediaType == "CD"> selected</#if>>CD</option>
                                <option value="DVD"<#if media.mediaType == "DVD"> selected</#if>>DVD</option>
                                <option value="Other"<#if media.mediaType == "Other"> selected</#if>>Other</option>
                            </select>
                        </div>

                        <div class="form-group">
                            <label for="creator">Artist / Director / Creator</label>
                            <input
                                type="text"
                                id="creator"
                                name="creator"
                                value="${media.creator!''}">
                        </div>

                        <div class="form-group">
                            <label for="isbn">ISBN / Identifier</label>
                            <input
                                type="text"
                                id="isbn"
                                name="isbn"
                                value="${media.isbn!''}">
                        </div>

                        <div class="form-group">
                            <label for="category">Category / Genre</label>
                            <input
                                type="text"
                                id="category"
                                name="category"
                                value="${media.category!''}">
                        </div>

                        <div class="form-group">
                            <label for="totalCopies">Total Copies *</label>
                            <input
                                type="number"
                                id="totalCopies"
                                name="totalCopies"
                                min="1"
                                value="${media.totalCopies}"
                                required>
                        </div>

                        <div class="form-group">
                            <label for="description">Description *</label>
                            <textarea
                                id="description"
                                name="description"
                                rows="5"
                                maxlength="2000"
                                required>${media.description}</textarea>
                        </div>
                        
                        <div class="form-group">
                            <label for="imageUrl">Media Image URL</label>
                            <input
                                type="url"
                                id="imageUrl"
                                name="imageUrl"
                                maxlength="1000"
                                placeholder="https://example.com/media-cover.jpg"
                                value="${media.imageUrl!''}">
                            <small>Optional: Paste an image URL for this media item.</small>
                        </div>

                        <div class="form-group">
                            <label for="libraryId">Library *</label>
                            <select id="libraryId" name="libraryId" required>
                                <#list libraries as library>
                                    <option value="${library.id}"
                                        <#if media.localLibrary.id == library.id>
                                            selected
                                        </#if>>
                                        ${library.name}
                                    </option>
                                </#list>
                            </select>
                        </div>

                        <button type="submit" class="btn btn-primary">
                            Save Changes
                        </button>

                        <a href="/provider/media" class="btn btn-outline">
                            Cancel
                        </a>

                    </form>

                </div>
            </div>

        </section>

    </main>

    <footer>
        <p>&copy; 2026 LibraryPal. All rights reserved.</p>
    </footer>

</div>

</body>
</html>
