# #0003 DemoApplication fails startup: PropertyReferenceException No property existingByUsername for User

- 2026-12-10T05:29:20Z `issue`: DemoApplication fails startup: PropertyReferenceException No property existingByUsername for User [src/main/java/com/belajar/demo/repository/UserRepository.java:11]
- 2026-12-10T05:29:56Z `attempt`: Renamed existingByUsername to existsByUsername in UserRepository and AuthController; DemoApplicationTests.contextLoads passes [src/main/java/com/belajar/demo/repository/UserRepository.java:11] (worked)
- 2026-12-10T05:30:14Z `fix`: Renamed Spring Data JPA query method existingByUsername to existsByUsername; DemoApplicationTests.contextLoads passes [src/main/java/com/belajar/demo/repository/UserRepository.java:11]
