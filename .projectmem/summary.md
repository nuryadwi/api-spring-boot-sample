# projectmem - demo

_Last updated: 2026-12-10_

## Project purpose
Replace this placeholder with a concise description of what this project does, who it serves, and the main technologies or runtime assumptions.

## Recent issues
- [OPEN] #0006 DELETE product endpoint returns success without deleting product [src/main/java/com/belajar/demo/controller/ProductController.java] (open)
- [OPEN] #0005 Investigate project-wide IDE warnings including JWT filter [src/main/java/com/belajar/demo/security/JwtAuthenticationFilter.java] (open)
  - Partial attempt: Removed deprecated filter annotations and redundant repository annotation, used constructor injection and escaped logging map keys; checking diagnostics.
- [OPEN] #0001 Investigate unknown property warnings in application.yaml [src/main/resources/application.yaml] (open)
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

## Open questions
- None logged yet.
