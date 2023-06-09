//*******************************************************************
// Power Manager
//
// Description:
// Controller to balance the remaining solarpower
//
// © Power-Manager Team:
//      Fraefel Robert
//      Steiner Daniel
//      Bartholdi Andreas
//*******************************************************************


package powerManager;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.Environment;
import org.springframework.scheduling.annotation.EnableScheduling;
import powerManager.Util.HasLogger;
import java.util.Arrays;


@SpringBootApplication
@EnableScheduling
public class Main implements HasLogger {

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
        String openApiInfo="";

        if (hasDevProfile) {
            openApiInfo = """
                         http://localhost:8080/v3/api-docs
                         http://localhost:8080/v3/api-docs.yaml -> yaml file is downloaded -> 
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
        String h2ConsoleInfo="";

        if (hasH2Database) {
            h2ConsoleInfo= "http://localhost:8080/h2-console " + "" +
                    "-> mit Generic H2 (Embedded), org.h2.Driver, jdbc:h2:mem:testdb und sa \n";

            System.out.println(h2ConsoleInfo + "\n");
        }

    }

}

