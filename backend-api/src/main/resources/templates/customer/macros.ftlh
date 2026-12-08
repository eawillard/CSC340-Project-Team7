<#-- Shared pieces for the customer pages. Use with:
     <#import "/customer/macros.ftlh" as m>
     <@m.cover book=book /> and <@m.stars rating=review.rating /> -->

<#macro cover book small=false>
    <img class="book-cover<#if small> book-cover-small</#if>"
         src="${(book.imageUrl!'')?has_content?then(book.imageUrl, '/images/default-placeholder.png')}"
         onerror="this.onerror=null; this.src='/images/default-placeholder.png';"
         alt="Cover of ${book.title}">
</#macro>

<#macro stars rating>
    <span class="stars" title="${rating} out of 5 stars"><#list 1..5 as n><#if n lte rating>&#9733;<#else>&#9734;</#if></#list></span>
</#macro>
