package utils;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtility {

    public static void capture(WebDriver driver, String name) throws IOException {
        // 1. Cast driver instance to capture the raw file artifact
        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // 2. Format a distinct chronological timestamp
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        // 3. Define path and force directory creation if absent
        File directory = new File("Screenshots");
        if (!directory.exists()) {
            directory.mkdirs(); 
        }

        // 4. Construct final destination file pointer and save
        File destination = new File(directory, name + "_" + timestamp + ".png");
        FileUtils.copyFile(source, destination);
    }
}
