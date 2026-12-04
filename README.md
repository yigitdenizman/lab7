# Lab 7 – Browser History Management System (Stack)

CPE102 Computer Programming II – Yiğit Denizman (25242687)

## Soru

In this lab, you will practice the LIFO (Last In, First Out) principle using Java's built-in `LinkedList` as a stack. Use `push()`, `pop()`, `peek()`, `isEmpty()`, `size()`, and `clear()` where appropriate. Do not implement your own Stack or Node class.

### Q1 – Browser History Management System

A web browser keeps track of visited pages. The most recently visited page is at the top of the history stack. When the user goes back, the current page is removed and the previous page becomes the current page.

#### Part 1 – WebPage Class
Create a `WebPage` class with private instance variables `String title` and `String url`. Provide a constructor, getters, setters, and a `toString()` method.

#### Part 2 – BrowserHistory Class
Create a `BrowserHistory` class with a private `LinkedList<WebPage> history`. Initialize it in the constructor and implement the following methods:

| Method | Return Type | Description |
|---|---|---|
| `visitPage(WebPage page)` | void | Adds a new page to the top. |
| `goBack()` | void | Removes the current page if at least two pages exist; otherwise displays a message. |
| `getCurrentPage()` | WebPage | Returns the current page, or null if empty. |
| `printHistory()` | void | Displays pages from newest to oldest without modifying the list. |
| `getHistorySize()` | int | Returns the number of pages. |
| `clearHistory()` | void | Removes all pages, including the current page. |

#### Part 3 – Testing in Main

| Page Title | URL |
|---|---|
| Google | google.com |
| Wikipedia | wikipedia.org |
| Stack Overflow | stackoverflow.com |
| GitHub | github.com |

Visit the four pages in the given order. Print the history and current page. Go back twice, then display the current page and history size. Visit YouTube (youtube.com) and print the updated history. Clear the history, print it, attempt to go back, and display the current page. Also test `goBack()` when only one page exists.

#### Example Output
For the single-page test, visit Google again after clearing the history. Exact message wording may vary.

```
GitHub - github.com
Stack Overflow - stackoverflow.com
Wikipedia - wikipedia.org
Google - google.com
Current: GitHub - github.com
Current: Wikipedia - wikipedia.org
Size: 2
YouTube - youtube.com
Wikipedia - wikipedia.org
Google - google.com
History is empty.
No previous page available.
Current: null
No previous page available.
Current: Google - google.com
```

## Dosyalar

- `src/WebPage.java` – sayfa sınıfı (title, url)
- `src/BrowserHistory.java` – `LinkedList` ile stack olarak tutulan tarayıcı geçmişi
- `src/App.java` – test (main)
