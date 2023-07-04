package powerManager;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.Environment;
import org.springframework.scheduling.annotation.EnableScheduling;
import powerManager.Util.HasLogger;
import java.util.Arrays;

/**
 *<h1>Power-Manager for SmartHome application</h1>
 * Power manager for smart home application. The power manager can handle three kind of devices:
 * <pre>
 *     - consumer
 *     - producer
 *     - house consumption
 * </pre>
 * It is possible to add different devices and also different configurations.
 * Each device can be assigned to different configuration. The configuration can be loaded to the power manager.
 * All the devices and configuration will be saved in a database
 * If a configuration is loaded and activated, the loadbalancer start to work.
 * <br>
 * <br>
 *  </pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
@SpringBootApplication
@EnableScheduling
public class Main implements HasLogger {
    String openApiInfo;
    String h2ConsoleInfo;

    @Autowired
    private Environment env;

    public static void main(String[] args) {SpringApplication.run(Main.class, args);
    }
    @PostConstruct
    public void showActiveProfile() {
        getLogger().info("Active Profiles: " + Arrays.toString(env.getActiveProfiles()) + "\n");
    }
    @PostConstruct
    public void showOpenApiInfo() {
        boolean hasDevProfile = Arrays.asList(env.getActiveProfiles()).contains("dev");
        String applicationName = env.getProperty("spring.application.name");
        openApiInfo="";

        if (hasDevProfile) {
            openApiInfo = """
                         http://localhost:8080/v3/api-docs
                         http://localhost:8080/v3/api-docs.yaml -> yaml file is downloaded ->\s
                        https://editor.swagger.io/
                         http://localhost:8080/swagger-ui.html\s
                         """;
            System.out.println("\nApplication [" + applicationName + "] - Enter in Browser:\nhttp://localhost:8080 \n" +
                    openApiInfo + "\n");
        }

    }
    @PostConstruct
    public void showH2Info() {
        boolean hasH2Database = Arrays.asList(env.getActiveProfiles()).contains("h2");
        h2ConsoleInfo="";

        if (hasH2Database) {
            h2ConsoleInfo= "http://localhost:8080/h2-console " + " " +
                    "-> mit Generic H2 (Embedded), org.h2.Driver, jdbc:h2:mem:testdb und sa \n";

            System.out.println(h2ConsoleInfo + "\n");
        }

    }

}

