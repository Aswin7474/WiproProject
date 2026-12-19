# Wipro Hybrid Test Automation Framework

Java 17, Maven, Selenium, Cucumber, TestNG, REST Assured, Appium, ExtentReports and Logback share one configuration and reporting setup.

## Architecture

Feature files in src/test/resources/features drive Cucumber steps. Steps call web, mobile and API components under src/test/java. TestNG runners select tags through Maven profiles. The web and mobile sessions are created per scenario.

## Setup

Install JDK 17 and Maven 3.9. Install Chrome for web tests. Selenium Manager resolves the browser driver when network access is available.

Run from the repository root.

    mvn clean compile
    mvn clean test -Papi
    $env:WEB_PASSWORD = 'secret_sauce'
    mvn clean test -Pweb

The password above is SauceDemo's public demonstration password. Override web.user with WEB_USER if needed. Configuration precedence is Java system properties, environment variables, then config.properties. For example use -Dweb.headless=false to show Chrome.

## Android

Install Node.js, Android Studio, Android SDK platform tools and an Android emulator. Set ANDROID_HOME to the SDK directory and add platform-tools and emulator to PATH. Start an emulator in Android Studio Device Manager.

    node --version
    adb devices
    npm install -g appium
    appium driver install uiautomator2
    appium driver list --installed
    appium

Download the APK from https://github.com/saucelabs/my-demo-app-android/releases . Set its absolute path in MOBILE_APP. Set MOBILE_DEVICE and MOBILE_URL if needed.

    $env:MOBILE_APP = 'C:\apps\demo.apk'
    mvn clean test -Pmobile

## Execution and reports

    mvn clean test -Pregression

Regression includes mobile and requires the Android setup. Reports are under target/reports and target/cucumber-*.html. Logs are under target/logs. Failure screenshots are attached to Cucumber and Extent reports when a session exists.

SauceDemo provides the web shopping workflow. DummyJSON provides independent product and cart API examples. The Android app is a separate demo. Comparing catalog and cart behavior across these suites demonstrates framework integration; the applications have separate backends. DummyJSON writes are simulated and do not persist.

## Limitations

Mobile tests cover catalog, product details, cart and checkout. The Android mobile tests workflow runs an emulator on GitHub Actions and uploads screenshots, Appium logs and reports as android-test-results. Run it manually from Actions or push changes to the mobile tests. Results depend on the emulator workflow succeeding. Web covers login and a cart addition. API covers basic shopping operations and schema validation. Additional checkout, authentication and mobile navigation coverage remains to be implemented. Execution results require a working Maven installation and network access.

## Author

Wipro training capstone project. Replace this section with your name before submission.
