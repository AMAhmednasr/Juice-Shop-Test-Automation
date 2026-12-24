# OWASP Juice Shop – Bug Reports

## Bug 01: Name Field Accepts Numeric-Only Values in Add New Address

**Environment:**
- Application: OWASP Juice Shop
- Browser: Google Chrome 159
- OS: Windows 11

**Steps to Reproduce:**
1. Open OWASP Juice Shop.
2. Log in using a registered account.
3. Add Product to Cart.
4. Proceed to Checkout.
5. Click on "Add New Address".
6. Enter a numeric-only value (e.g., `11111111111111111111111111111`) in the Name field.
7. Fill Other required fields and submit the form.
8. Click **Submit**.
9. Observe the Name field 

**Expected Result:**

The Name field should reject numeric-only values and display an appropriate validation message.

**Actual Result:**

The Name field accepts numeric-only values without displaying a validation message.

**Severity:** Medium

**Priority:** P2 (Medium)

**Evidence:**

| Evidence | ![Bug 01](evidence/bug-01-address.png) |

---

## Bug 02: Cardholder Name Field Accepts Numeric Values in Add New Card

**Environment:**
- Application: OWASP Juice Shop
- Browser: Google Chrome 159
- OS: Windows 11

**Steps to Reproduce:**
1. Open OWASP Juice Shop.
2. Log in using a registered account.
3. Add Product to Cart.
4. Proceed to Checkout.
5. select address and click on continue.
6. Click **Add New Card**.
7. Enter a numeric-only value (e.g., `23233333333333333333333333`) in the Cardholder Name field.
8. Enter valid test data in the Card Number field.
9. Select a valid Expiry Month and Expiry Year.
10. Click **Submit**.
11. Observe the Cardholder Name field 

**Expected Result:**

The Cardholder Name field should reject numeric-only values and display an appropriate validation message.

**Actual Result:**

The Cardholder Name field accepts numeric-only values without displaying a validation message.

**Severity:** Medium

**Priority:** P2 (Medium)

**Evidence:**

![Bug 01 - Add Address](evidence/bug-01-address.png)

---

## Bug 03: Forgot Password Does Not Display Validation Message for Unregistered Email

**Environment:**
- Application: OWASP Juice Shop
- Browser: Google Chrome 159
- OS: Windows 11

**Steps to Reproduce:**
1. Open OWASP Juice Shop.
2. Navigate to the Login page.
3. Click **Forgot Password**.
4. Enter an unregistered email address (e.g., `ahmed@test.com`).
6. Observe the form.
7. Check whether the application displays a validation message indicating that the email address is not registered.
8. Check whether the Security Question or password reset fields become available.

**Expected Result:**

The application should display an appropriate validation message indicating that the entered email address is not registered.

**Actual Result:**صص

The application does not allow the user to enter the security answer or new password and does not display a validation message explaining that the email address is not registered.

**Severity:** Medium

**Priority:** P2 (Medium)

| Evidence | ![Bug 03](evidence/bug-03-forgot-password.png) |
| Evidence | ![Bug 03](evidence/bug-03-forgot-password.mp4) |

---

## Bug 04: Browser Back Button Redirects to Home Page Instead of Login Page After Clicking Login with Google

**Environment:**
- Application: OWASP Juice Shop
- Browser: Google Chrome 159
- OS: Windows 11

**Steps to Reproduce:**
1. Open OWASP Juice Shop.
2. Navigate to the Login page.
3. Click on the **Login with Google** button.
4. Click the browser's **Back** button.
5. Observe the page.

**Expected Result:**

The application should navigate back to the Login page, where the user initiated the Google login process.

**Actual Result:**

The application redirects the user to the Home page instead of returning to the Login page.

**Severity:** Low

**Priority:** P3 (Low)

**Evidence:**

![Bug 04 - Google Login Navigation](evidence/bug-04-google-login.mp4)

