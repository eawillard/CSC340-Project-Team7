<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="/styles.css">
    <link rel="stylesheet" href="/customer.css">
    <title>Donate a Book | LibraryPal</title>
</head>
<body class="app-page">
<div class="container">

    <#include "/customer/customer-nav.ftlh">

    <main>
        <section>
            <h1>Donate a Book</h1>
            <p>Help improve your local library by donating a book you no longer need.</p>
        </section>

        <#if errorMessage??>
            <p class="error-message">${errorMessage}</p>
        </#if>

        <section>
            <#if libraries?has_content>
                <#assign selectedId = "">
                <#if formLibraryId??>
                    <#assign selectedId = formLibraryId>
                <#elseif customer.localLibrary??>
                    <#assign selectedId = customer.localLibrary.id?c>
                </#if>

                <form method="post" action="/customer/donate">
                    <label for="libraryId">Library receiving the book:</label>
                    <select id="libraryId" name="libraryId" required>
                        <option value="">Choose a library...</option>
                        <#list libraries as library>
                            <option value="${library.id?c}"
                                    <#if selectedId == library.id?c>selected</#if>>
                                ${library.name}
                            </option>
                        </#list>
                    </select>

                    <label for="title">Book title:</label>
                    <input type="text" id="title" name="title"
                           value="${formTitle!""}" maxlength="255" required>

                    <label for="author">Author:</label>
                    <input type="text" id="author" name="author"
                           value="${formAuthor!""}" maxlength="255" required>

                    <label for="isbn">ISBN (optional):</label>
                    <input type="text" id="isbn" name="isbn"
                           value="${formIsbn!""}" maxlength="255">

                    <label for="condition">Condition:</label>
                    <select id="condition" name="condition" required>
                        <option value="">Choose...</option>
                        <#list conditions as c>
                            <option value="${c}"
                                    <#if (formCondition!"") == c>selected</#if>>
                                ${c}
                            </option>
                        </#list>
                    </select>

                    <label for="notes">Notes (optional):</label>
                    <textarea id="notes" name="notes" rows="3"
                              maxlength="1000">${formNotes!""}</textarea>

                    <button type="submit">Submit Donation</button>
                </form>
            <#else>
                <p class="muted">
                    There are no libraries to donate to yet. Please check back soon.
                </p>
            </#if>

            <p><a href="/customer/donations">View my donations</a></p>
        </section>
    </main>
</div>
</body>
</html>
