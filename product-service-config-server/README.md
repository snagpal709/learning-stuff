# Product Service Config Server

Spring Cloud Config Server exposes configuration from a Git repository over HTTP. It listens on port `8888` by default.

## Git repository

The server reads configuration from Spring Cloud's public sample repository on the `main` branch by default. Set `CONFIG_REPO_URI` and `CONFIG_REPO_LABEL` to use your own configuration repository or branch. For example:

```bash
CONFIG_REPO_URI=https://github.com/your-org/product-service-config.git \
  mvn -pl product-service-config-server spring-boot:run
```

The repository should contain standard Spring configuration files, such as `application.yml`, `product-service.yml`, and profile-specific files such as `product-service-prod.yml`. Config Server resolves them by application name, profile, and label. The default label is `main`; override it with `CONFIG_REPO_LABEL`.

For private repositories, configure Git credentials using the supported Spring Cloud Config Git backend properties or your deployment's credential mechanism. Do not commit credentials to this project.

## Config endpoint

For example, `GET http://localhost:8888/product-service/default` returns the merged configuration for the `product-service` application and `default` profile. Health is available at `/actuator/health`.
