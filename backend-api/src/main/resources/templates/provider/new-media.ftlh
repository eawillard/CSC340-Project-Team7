<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add New Media | LibraryPal</title>
    <link rel="stylesheet" href="/styles.css">
</head>

<body class="app-page">

<div class="container">

    <#include "/provider/provider-nav.ftlh">

    <main>

        <section class="section">
            <h1>Add New Media</h1>
            <p>Add CDs, DVDs and other items to your library collection.</p>

            <a href="/provider/books/new" class="btn btn-outline">
                Add a Book Instead
            </a>
        </section>

        <#if errorMessage??>
            <p class="error-message">${errorMessage}</p>
        </#if>

        <section class="section">

            <div class="card">
                <div class="card-content">

                    <form action="/provider/media/new" method="post">

                        <div class="form-group">
                            <label for="title">Media Title *</label>
                            <input
                                type="text"
                                id="title"
                                name="title"
                                value="${formTitle!''}"
                                maxlength="255"
                                required>
                        </div>

                        <div class="form-group">
                            <label for="mediaType">Media Type *</label>
                            <select id="mediaType" name="mediaType" required>
                                <option value="">Select media type</option>
                                <option value="CD"<#if formMediaType?? && formMediaType == "CD"> selected</#if>>CD</option>
                                <option value="DVD"<#if formMediaType?? && formMediaType == "DVD"> selected</#if>>DVD</option>
                                <option value="Other"<#if formMediaType?? && formMediaType == "Other"> selected</#if>>Other</option>
                            </select>
                        </div>

                        <div class="form-group">
                            <label for="creator">Artist / Director / Creator</label>
                            <input
                                type="text"
                                id="creator"
                                name="creator"
                                value="${formCreator!''}">
                        </div>

                        <div class="form-group">
                            <label for="isbn">ISBN / Identifier (optional)</label>
                            <input
                                type="text"
                                id="isbn"
                                name="isbn"
                                value="${formIsbn!''}">
                        </div>

                        <div class="form-group">
                            <label for="category">Category / Genre</label>
                            <input
                                type="text"
                                id="category"
                                name="category"
                                value="${formCategory!''}"
                                placeholder="e.g. Music, Film, Documentary">
                        </div>

                        <div class="form-group">
                            <label for="totalCopies">Number of Copies *</label>
                            <input
                                type="number"
                                id="totalCopies"
                                name="totalCopies"
                                min="1"
                                value="${formTotalCopies!'1'}"
                                required>
                        </div>

                        <div class="form-group">
                            <label for="description">Description *</label>
                            <textarea
                                id="description"
                                name="description"
                                rows="5"
                                maxlength="2000"
                                required>${formDescription!''}</textarea>
                        </div>

                        <div class="form-group">
                            <label for="imageUrl">Media Image URL</label>
                            <input
                                type="url"
                                id="imageUrl"
                                name="imageUrl"
                                maxlength="1000"
                                placeholder="https://example.com/media-cover.jpg"
                                value="${formImageUrl!''}">
                            <small>Optional: Paste an image URL for this media item.</small>
                        </div>

                        <div class="form-group">
                            <label for="libraryId">Library Location *</label>
                            <select id="libraryId" name="libraryId" required>
                                <option value="">Select a library</option>

                                <#list libraries as library>
                                    <option value="${library.id}"<#if formLibraryId?? && formLibraryId?string == library.id?string> selected</#if>>
                                        ${library.name}
                                    </option>
                                </#list>

                            </select>
                        </div>

                        <button type="submit" class="btn btn-primary">
                            Save Media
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
