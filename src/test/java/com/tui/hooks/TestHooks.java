package com.tui.hooks;

import com.tui.framework.driver.DriverFactory;
import com.tui.framework.driver.DriverManager;

import io.appium.java_client.AppiumDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import org.openqa.selenium.OutputType;

import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import org.xml.sax.InputSource;

public class TestHooks {

    @Before(order = 0)
    public void start() {
        DriverManager.setDriver(DriverFactory.createDriver());
    }

    @After(order = 100)
    public void stop(Scenario scenario) {

        try {
            AppiumDriver driver = null;

            try {
                driver = DriverManager.getDriver();

            } catch (IllegalStateException e) {
                System.err.println(
                    "Driver was not initialized: "
                    + e.getMessage()
                );
            }

            if (driver != null && scenario.isFailed()) {

                // Capture failure screenshot
                try {
                    byte[] screenshot =
                        driver.getScreenshotAs(OutputType.BYTES);

                    scenario.attach(
                        screenshot,
                        "image/png",
                        "Failure screenshot"
                    );

                } catch (Exception e) {
                    System.err.println(
                        "Screenshot capture failed: "
                        + e.getClass().getSimpleName()
                    );
                }

                // Capture DOB-related locator diagnostics
                try {
                    String pageSource = driver.getPageSource();

                    DocumentBuilderFactory factory =
                        DocumentBuilderFactory.newInstance();

                    // Secure XML parsing
                    factory.setFeature(
                        "http://apache.org/xml/features/disallow-doctype-decl",
                        true
                    );

                    factory.setFeature(
                        "http://xml.org/sax/features/external-general-entities",
                        false
                    );

                    factory.setFeature(
                        "http://xml.org/sax/features/external-parameter-entities",
                        false
                    );

                    factory.setXIncludeAware(false);
                    factory.setExpandEntityReferences(false);

                    Document document =
                        factory.newDocumentBuilder().parse(
                            new InputSource(
                                new StringReader(pageSource)
                            )
                        );

                    NodeList nodes =
                        document.getElementsByTagName("node");

                    StringBuilder diagnostics =
                        new StringBuilder();

                    diagnostics.append(
                        "DOB locator diagnostics\n\n"
                    );

                    for (int i = 0; i < nodes.getLength(); i++) {

                        Element element =
                            (Element) nodes.item(i);

                        String resourceId =
                            element.getAttribute("resource-id");

                        String contentDesc =
                            element.getAttribute("content-desc");

                        String className =
                            element.getAttribute("class");

                        String identifier =
                            resourceId.toLowerCase(Locale.ROOT);

                        boolean isDobElement =
                            identifier.contains("date_of_birth")
                            || identifier.contains("date_picker");

                        // Include all Android EditText elements
                        boolean isDateInput =
                            className.equals(
                                "android.widget.EditText"
                            );

                        if (isDobElement || isDateInput) {

                            diagnostics.append("Class: ")
                                .append(className)
                                .append("\n");

                            diagnostics.append("Resource ID: ")
                                .append(resourceId)
                                .append("\n");

                            diagnostics.append("Clickable: ")
                                .append(
                                    element.getAttribute("clickable")
                                )
                                .append("\n");

                            diagnostics.append("Enabled: ")
                                .append(
                                    element.getAttribute("enabled")
                                )
                                .append("\n");

                            diagnostics.append("Focusable: ")
                                .append(
                                    element.getAttribute("focusable")
                                )
                                .append("\n");

                            diagnostics.append(
                                "Content description contains date: "
                            )
                                .append(
                                    contentDesc.toLowerCase(Locale.ROOT)
                                        .contains("date")
                                )
                                .append("\n\n");
                        }
                    }

                    scenario.attach(
                        diagnostics.toString()
                            .getBytes(StandardCharsets.UTF_8),
                        "text/plain",
                        "DOB locator diagnostics"
                    );

                } catch (Exception e) {
                    System.err.println(
                        "DOB diagnostics failed: "
                        + e.getClass().getSimpleName()
                    );
                }
            }

        } finally {

            // Always close the Appium session
            DriverManager.quitDriver();
        }
    }
}