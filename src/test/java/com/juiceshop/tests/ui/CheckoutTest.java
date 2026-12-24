
    package com.juiceshop.tests.ui;

    import com.juiceshop.apis.UserManagmentAPI;
    import com.juiceshop.drivers.GUIDriver;
    import com.juiceshop.pages.*;
    import com.juiceshop.pages.components.WelcomeComponent;
    import com.juiceshop.tests.BaseTest;
    import com.juiceshop.utils.TimeManager;
    import com.juiceshop.utils.dataReader.JsonReader;
    import com.juiceshop.utils.logs.LogsManager;

    import io.qameta.allure.*;
    import org.testng.annotations.*;

    @Epic("OWASP Juice Shop")
    @Feature("UI Checkout Management")
    @Story("End-to-End Checkout")
    @Owner("Ahmed Abdelmoneim")
    @Severity(SeverityLevel.CRITICAL)
    public class CheckoutTest extends BaseTest {

        // API
        private UserManagmentAPI userManagmentAPI;

        // Test Data
        private String email;
        private String password;

        // Page Objects
         HomePage homePage;
         LoginPage loginPage;
         BasketPage basketPage;
         CheckoutPage checkoutPage;
        OrderSummaryPage orderSummaryPage;

        // Tests

        @Test(groups = {"smoke", "regression"})
        @Description("Register a new user through API before starting checkout")
        public void registerNewUser() {

            // Generate unique email
            String timeStamp = TimeManager.getSimpleTimestamp();
            email = "ahmed.checkout" + timeStamp + "@outlook.com";

            // Get test data
            password = testData.getJsonData("user.password");

            String securityQuestionId =
                    testData.getJsonData("user.securityQuestionId");

            String securityAnswer =
                    testData.getJsonData("user.securityAnswer");

            LogsManager.info("Registering new checkout user: " + email);

            // Register user through API
            userManagmentAPI
                    .createUser(
                            email,
                            password,
                            securityQuestionId,
                            securityAnswer
                    )
                    .verifyUserCreatedSuccessfully();

            LogsManager.info("User registered successfully: " + email);
        }

        @Test(dependsOnMethods = "registerNewUser")
        @Description("Verify that the newly registered user can log in")
        public void loginToAccount() {

            // Login
            loginPage
                    .navigate()
                    .login(email, password)
                    .verifyHomePageDisplayed();

            LogsManager.info("User logged in successfully: " + email);
        }

        @Test(dependsOnMethods = {"loginToAccount" , "registerNewUser"}   )
        @Description("Add a product to the basket")
        public void addProductToBasket() {

            homePage
                    .addProductToBasket(testData.getJsonData("product.name"))
                    .verifyBasketBadgeCount(testData.getJsonData("product.expectedCount"))
                    .openBasket()
                    .verifyProductDisplayed(testData.getJsonData("product.name"));


            LogsManager.info("Product added to basket successfully");
        }

        @Test(dependsOnMethods = {"loginToAccount" , "registerNewUser" , "addProductToBasket"})
        @Description("Verify product details in the basket")
        public void verifyBasketDetails() {

            basketPage.verifyProductDisplayed(testData.getJsonData("product.name"))
            .verifyProductQuantity((
                testData.getJsonData("product.name")),
                testData.getJsonData("product.quantity"));

            LogsManager.info("Basket details verified successfully");
        }

        @Test(dependsOnMethods = {"loginToAccount" , "registerNewUser" , "addProductToBasket" , "verifyBasketDetails"})
        @Description("Proceed from basket to checkout")
        public void proceedToCheckout() {

            basketPage
                    .proceedToCheckout()
                    .verifyCheckoutPageDisplayed()
                    .clickOnAddNewAddress()
                    .verifyAddNewAddressFormDisplayed()
                    .fillInNewAddressDetails(
                            testData.getJsonData("address.name"),
                            testData.getJsonData("address.country"),
                            testData.getJsonData("address.mobileNumber"),
                            testData.getJsonData("address.zipCode"),
                            testData.getJsonData("address.address"),
                            testData.getJsonData("address.city"),
                            testData.getJsonData("address.state")
                    )
                    .clickOnSaveAddress()
                    .verifyAddressAdded(testData.getJsonData("address.name"));

            LogsManager.info("Proceeding to checkout");
        }


        @Test(dependsOnMethods = {"loginToAccount" , "registerNewUser" , "addProductToBasket" , "verifyBasketDetails" , "proceedToCheckout"})
        @Description("Select added address and proceed to payment")
        public void completeCheckoutAndPlaceOrder() {

            checkoutPage
                    .selectAddress(testData.getJsonData("address.name"))
                    .continueToDeliveryMethod()
                    .selectDeliveryMethod(testData.getJsonData("delivery.method"))
                    .continueToPayment()
                    .verifyPaymentPageDisplayed(testData.getJsonData("payment.pageLabel"))
                    .addNewCard(
                            testData.getJsonData("card.nameOnCard"),
                            testData.getJsonData("card.cardNumber"),
                            testData.getJsonData("card.expirationMonth"),
                            testData.getJsonData("card.expirationYear")
                    ).verifyPaymentCardAdded(testData.getJsonData("card.nameOnCard"))
                    .selectPaymentCard(testData.getJsonData("card.nameOnCard"))
                    .continueToOrderReview();
            String expectedTotalPrice =
                    testData.getJsonData("orderSummary.expectedTotalPrice");

            LogsManager.info("Expected Total Price from JSON: " + expectedTotalPrice);

            orderSummaryPage.verifyTotalPrice(expectedTotalPrice).clickPlaceOrder()
                    .VerifyOrderConfirmationMsg(testData.getJsonData("messages.OrderConfirmationMessage"));


        }


        // Configurations


        @BeforeClass
        public void setUp() {

            testData = new JsonReader("checkoutData");

            userManagmentAPI = new UserManagmentAPI();

            driver = new GUIDriver();

            // Create Page Objects
            loginPage = new LoginPage(driver);
            homePage = new HomePage(driver);
            basketPage = new BasketPage(driver);
            checkoutPage = new CheckoutPage(driver);
            orderSummaryPage = new OrderSummaryPage(driver);

            // Open application
            homePage.navigate();

            // Handle welcome components
            WelcomeComponent welcome = new WelcomeComponent(driver);
            welcome.dismissWelcomeBanner();
            welcome.acceptCookieNotice();

            LogsManager.info("Checkout test setup completed");
        }
        @AfterClass(alwaysRun = true)
        public void tearDown() {

            if (driver != null) {
                driver.quitDriver();
                LogsManager.info("Checkout test driver closed");
            }
        }
    }

