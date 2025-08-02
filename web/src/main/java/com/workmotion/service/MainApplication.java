package com.workmotion.service;

import java.util.Arrays;
import java.util.Optional;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class MainApplication {

  private enum Stage {
    Beta,
    Prod,
    QA
  }

  @AllArgsConstructor
  @Getter
  private enum ConfigKeys {
    StageName("STAGE_NAME"),
    TrustStorePath("TRUST_STORE_PATH"),
    TrustStorePassword("TRUST_STORE_PASSWORD"),
    RDSURL("RDS_URL"),
    RDSPassword("RDS_PASSWORD");

    private String key;
  }

  public static void main(String[] args) throws Exception {
    copyEnv();
    try {
      SpringApplication.run(MainApplication.class, args);
    } catch (Exception ex) {
      log.error("Failed to start app. Wait 5 sec", ex);
      Thread.sleep(5000);
      log.error("Failed to start app. Exit...");
      System.exit(1);
    }
  }

  private static void copyEnv() {
    // TODO: Get from AWS Secret Manager
    final Optional<Stage> stage = getStage();

    if (stage.isPresent()) {
      System.setProperty("spring.profiles.active", stage.get().name().toLowerCase());
      System.setProperty("javax.net.ssl.trustStore", System.getenv(ConfigKeys.TrustStorePath.key));
      System.setProperty(
          "javax.net.ssl.trustStorePassword", System.getenv(ConfigKeys.TrustStorePassword.key));

      Arrays.stream(ConfigKeys.values())
          .map(ConfigKeys::getKey)
          .forEach(
              key -> {
                System.setProperty(key, System.getenv(key));
              });
    }
  }

  private static Optional<Stage> getStage() {
    final String stageName = System.getenv(ConfigKeys.StageName.key);

    return Optional.ofNullable(stageName).map(Stage::valueOf);
  }
}
