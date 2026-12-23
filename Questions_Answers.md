
### 1. Which scenarios would you not automate here, and why?

I would not automate visual design checks, usability testing, or Google login because they require human decision
### 2. How did you handle flakiness?

I used explicit waits instead of Thread.sleep(), reliable locators, and unique test data. I also made tests independent so they could run in any order.

### 3. What would you add with another 2 days?

I would expand API test coverage, add negative and boundary test scenarios, improve test data management and improve the Allure reports to make test results and failures easier to analyze.