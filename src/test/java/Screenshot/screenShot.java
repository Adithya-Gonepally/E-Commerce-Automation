package Screenshot;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.devtools.v85.io.IO;

import java.io.File;
import java.io.IOException;

public class screenShot {
    public static int flag = 1;
    //captures a screenshot
    public static void screenShotCapture(WebDriver driver)throws IOException {
        File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

        try{
            FileUtils.copyFile(src,new File("C:/Users/2457219/IdeaProjects/MiniProject/src/test/java/captures/"+flag+".png"));
        }
        catch (IOException e){
            e.printStackTrace();
        }
        ++flag;

    }

}
