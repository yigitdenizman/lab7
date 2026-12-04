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

### Q2 – Smart Parking Management System

A parking lot has a single entrance and exit and a capacity of five cars. Cars are parked in a single lane, so the last car to enter is the first car that can leave. If a car in the middle needs to leave, the cars blocking it must be temporarily moved and then returned in their original order.

#### Part 1 – Car Class
Create a `Car` class with private instance variables `String plateNumber`, `String brand`, and `String color`. Provide a constructor, getters, setters, and a `toString()` method.

#### Part 2 – ParkingLot Class
Create a `ParkingLot` class with private `LinkedList<Car> cars` and `int capacity`. Provide a constructor `ParkingLot(int capacity)` that initializes an empty list. Assume valid input and unique plate numbers.

| Method | Return Type | Description |
|---|---|---|
| `parkCar(Car car)` | void | Adds a car to the top if space is available; otherwise displays a message. |
| `removeLastCar()` | Car | Removes and returns the top car, or null if empty. |
| `getLastCar()` | Car | Returns the top car without removing it, or null if empty. |
| `isFull()` | boolean | Checks whether capacity has been reached. |
| `removeCar(String plateNumber)` | Car | Removes and returns the specified car, or null if not found. |
| `printCars()` | void | Displays cars from entrance to back without changing their order. |
| `getAvailableSpaces()` | int | Returns the number of free spaces. |

For `removeCar()`, use a temporary `LinkedList<Car>` as a second stack. Move blocking cars using `push()` and `pop()`, remove the requested car, and restore all temporarily moved cars in their original order. If the requested car is not found, restore the entire parking lot. Do not use indexed access, `remove(Object)`, or indexed removal for this method.

#### Part 3 – Testing in Main

| Plate Number | Brand | Color |
|---|---|---|
| 06 ABC 101 | Toyota | White |
| 06 ABC 102 | Honda | Black |
| 06 ABC 103 | Ford | Blue |
| 06 ABC 104 | BMW | Gray |
| 06 ABC 105 | Renault | Red |

Create a parking lot with capacity 5. Park the five cars in the given order. Print the cars, last car, and available spaces. Attempt to park a sixth car. Remove car 06 ABC 102 and print the updated parking lot. Attempt to remove a nonexistent plate and verify that the order is unchanged. Remove the last car and display the remaining cars and available spaces. Test removal from an empty parking lot.

#### Example Output
Sixth car: 06 ABC 106 (Fiat, Green). Nonexistent plate: 06 ABC 999.

```
06 ABC 105 - Renault - Red
06 ABC 104 - BMW - Gray
06 ABC 103 - Ford - Blue
06 ABC 102 - Honda - Black
06 ABC 101 - Toyota - White
Last: 06 ABC 105 - Renault - Red
Free: 0
Parking lot is full.
Removed: 06 ABC 102 - Honda - Black
06 ABC 105 - Renault - Red
06 ABC 104 - BMW - Gray
06 ABC 103 - Ford - Blue
06 ABC 101 - Toyota - White
Missing: null
06 ABC 105 - Renault - Red
06 ABC 104 - BMW - Gray
06 ABC 103 - Ford - Blue
06 ABC 101 - Toyota - White
Removed last: 06 ABC 105 - Renault - Red
06 ABC 104 - BMW - Gray
06 ABC 103 - Ford - Blue
06 ABC 101 - Toyota - White
Free: 2
Empty pop: null
Empty search: null
```

## Dosyalar

**Q1 – Browser History**
- `src/WebPage.java` – sayfa sınıfı (title, url)
- `src/BrowserHistory.java` – `LinkedList` ile stack olarak tutulan tarayıcı geçmişi
- `src/App.java` – Q1 testi (main)

**Q2 – Smart Parking**
- `src/Car.java` – araba sınıfı (plateNumber, brand, color)
- `src/ParkingLot.java` – `LinkedList` ile stack olarak tutulan otopark; `removeCar()` ikinci bir geçici stack kullanır
- `src/ParkingApp.java` – Q2 testi (main)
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
