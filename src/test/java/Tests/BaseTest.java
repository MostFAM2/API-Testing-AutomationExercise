package Tests;

import org.testng.annotations.BeforeSuite;
import utils.PropertiesReader;

/**
 * Base test class to configure environment settings before all tests.
 */
public class BaseTest
{

    protected static String browser;
    protected static String env;

    @BeforeSuite
    public void setupEnvironment()
    {
        browser = PropertiesReader.getEnvProperty("browser");
        env     = PropertiesReader.getEnvProperty("env");

        System.out.println("=============================================================");
        System.out.println("  ENVIRONMENT CONFIGURATION");
        System.out.println("  Browser : " + browser);
        System.out.println("  Env     : " + env);
        System.out.println("=============================================================");
    }
}