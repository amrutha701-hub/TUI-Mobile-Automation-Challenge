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
                    + e.getClass().getSimpleName()
                );
            }

            if (driver != null && scenario.isFailed()) {

                // Preserve existing failure screenshot capture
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

                // Collect filtered Android locator diagnostics
                try {
                    String pageSource = driver.getPageSource();

                    DocumentBuilderFactory factory =
                        DocumentBuilderFactory.newInstance();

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
                        document.getElementsByTagName("*");

                    StringBuilder diagnostics =
                        new StringBuilder();

                    diagnostics.append(
                        "DOB LOCATOR DIAGNOSTICS\n\n"
                    );

                    int matchedElements = 0;

                    for (int i = 0; i < nodes.getLength(); i++) {

                        Element element =
                            (Element) nodes.item(i);

                        String className =
                            element.getAttribute("class");

                        // Some Appium XML nodes use the tag name
                        // as the Android class.
                        if (className.isBlank()) {
                            className = element.getTagName();
                        }

                        String resourceId =
                            element.getAttribute("resource-id");

                        String contentDesc =
                            element.getAttribute("content-desc");

                        String identifier =
                            resourceId.toLowerCase(Locale.ROOT);

                        boolean isDobElement =
                            identifier.contains("date_of_birth")
                            || identifier.contains("date_picker");

                        boolean isEditText =
                            className.equals(
                                "android.widget.EditText"
                            );

                        if (isDobElement || isEditText) {

                            matchedElements++;

                            // Only print IDs matching an expected
                            // Android resource identifier format.
                            String safeResourceId =
                                resourceId.matches(
                                    "(?:[a-zA-Z][a-zA-Z0-9_.]*:id/)?[a-zA-Z_][a-zA-Z0-9_]*"
                                )
                                ? resourceId
                                : "[REDACTED OR EMPTY]";

                            diagnostics.append("Element: ")
                                .append(matchedElements)
                                .append("\n");

                            diagnostics.append("Class: ")
                                .append(className)
                                .append("\n");

                            diagnostics.append("Resource ID: ")
                                .append(safeResourceId)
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
                                    contentDesc
                                        .toLowerCase(Locale.ROOT)
                                        .contains("date")
                                )
                                .append("\n\n");
                        }
                    }

                    diagnostics.append("Matched elements: ")
                        .append(matchedElements)
                        .append("\n");

                    // Attach filtered metadata, not full XML.
                    scenario.attach(
                        diagnostics.toString()
                            .getBytes(StandardCharsets.UTF_8),
                        "text/plain",
                        "DOB locator diagnostics"
                    );

                    // Print filtered metadata to CI logs.
                    System.out.println(
                        "DOB LOCATOR DIAGNOSTICS:\n"
                        + diagnostics
                    );

                } catch (Exception e) {
                    System.err.println(
                        "DOB diagnostics failed: "
                        + e.getClass().getSimpleName()
                    );
                }
            }

        } finally {
            DriverManager.quitDriver();
        }
    }
}