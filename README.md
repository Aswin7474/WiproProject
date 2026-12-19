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

