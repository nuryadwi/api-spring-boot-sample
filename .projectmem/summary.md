# projectmem - demo

_Last updated: 2026-12-11_

## Project purpose
Replace this placeholder with a concise description of what this project does, who it serves, and the main technologies or runtime assumptions.

## Recent issues
- [OPEN] #0011 VS Code Java debug fails with UnsupportedClassVersionError (class file 71.0 vs runtime 69.0) [.vscode/settings.json] (open)
  - Partial attempt: Added JavaSE-27 runtime in .vscode/settings.json and javaExec in .vscode/launch.json pointing to Homebrew OpenJDK 27 (class version 71.0); pending user VS Code Debug confirmation [.vscode/settings.json]
- [OPEN] #0008 Maven compile fails because Lombok-generated methods and log fields are missing [pom.xml] (open)
- [OPEN] #0007 Investigate unauthorized create order request despite bearer token [src/main/java/com/belajar/demo/controller/OrderController.java] (open)
  - Partial attempt: Permit ERROR dispatcher so Spring error responses are not replaced by authentication failures; verification pending [src/main/java/com/belajar/demo/security/SecurityConfig.java]
- [OPEN] #0006 DELETE product endpoint returns success without deleting product [src/main/java/com/belajar/demo/controller/ProductController.java] (open)
- [OPEN] #0005 Investigate project-wide IDE warnings including JWT filter [src/main/java/com/belajar/demo/security/JwtAuthenticationFilter.java] (open)
  - Partial attempt: Removed deprecated filter annotations and redundant repository annotation, used constructor injection and escaped logging map keys; checking diagnostics.
- [OPEN] #0001 Investigate unknown property warnings in application.yaml [src/main/resources/application.yaml] (open)
- [DONE] #0010 Investigate application cannot run [src/main/java/com/belajar/demo/entity/OrderItem.java] (fixed)
- [DONE] #0009 POST/GET /api/orders returns 500 Internal Server Error [src/main/java/com/belajar/demo/controller/OrderController.java] (fixed)
- [DONE] #0004 Investigate IDE warnings in ProductService [src/main/java/com/belajar/demo/service/ProductService.java] (fixed)
- [DONE] #0003 DemoApplication fails startup: PropertyReferenceException No property existingByUsername for User [src/main/java/com/belajar/demo/repository/UserRepository.java:11] (fixed)
- [DONE] #0002 DemoApplication fails startup: PlaceholderResolutionException for ${jwt.service} in JwtService [src/main/java/com/belajar/demo/security/JwtService.java:16] (fixed)

## Decisions
- No decisions logged yet.

## Notes
- No notes logged yet.

## Key files
- `application.yaml`
- `jwt.service`
- `jwt.secret`
- `DemoApplicationTests.contextLoads`
- `maven.compiler.proc`
- `71.0`
- `69.0`
- `.vscode/settings.json`
- `.vscode/launch.json`

## Open questions
- None logged yet.
