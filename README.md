# Steps to do before running as a new service.

1. Update `<artifactId>service-parent</artifactId>`in  root `pom.xml`
2. Update `ENV SERVICE_NAME=<<>>` in `Dockerfile`
3. Update all service names in pom files.
4. Replace `<<service>>` with service name in `.github` pipelines
5. Update deployment configurations in `config`
6. Update in `spring.application.name` in `application.yml`
7. Uncomment configurations in `application.yml`
8. Uncomment postgres config if needed
9. Remove openapi if not needed
10. Rename the root package to your services name (e.g. `web/src/main/java/com/workmotion/payroll`)
11. Update `web/src/integration-test/java/com/workmotion/service/BaseIT`
12. Rename `.github/workflows-uncomment` to `.github/workflows`
13. Update code owners in `.github/CODEOWNERS`
14. Update `docs/adrs/0001-why-does-this-service-exist.md`
15. Update this README.md
