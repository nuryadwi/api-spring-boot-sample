# #0002 DemoApplication fails startup: PlaceholderResolutionException for ${jwt.service} in JwtService

- 2026-12-10T05:27:35Z `issue`: DemoApplication fails startup: PlaceholderResolutionException for ${jwt.service} in JwtService [src/main/java/com/belajar/demo/security/JwtService.java:16]
- 2026-12-10T05:29:04Z `attempt`: Changed @Value("${jwt.service}") to @Value("${jwt.secret}"); PlaceholderResolutionException gone [src/main/java/com/belajar/demo/security/JwtService.java:16] (worked)
- 2026-12-10T05:29:13Z `fix`: Fixed @Value placeholder typo from ${jwt.service} to ${jwt.secret} in JwtService [src/main/java/com/belajar/demo/security/JwtService.java:16]
