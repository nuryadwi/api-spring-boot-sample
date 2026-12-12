# #0009 POST/GET /api/orders returns 500 Internal Server Error

- 2026-12-10T23:51:09Z `issue`: POST/GET /api/orders returns 500 Internal Server Error [src/main/java/com/belajar/demo/controller/OrderController.java]
- 2026-12-11T00:10:27Z `attempt`: Added @ExceptionHandler in OrderController, null productId guard in OrderService, Lombok @ToString/@EqualsAndHashCode excludes on Order/OrderItem, and Bearer/UsernameNotFound guards in JwtAuthenticationFilter; 12/12 tests pass [src/main/java/com/belajar/demo/controller/OrderController.java] (worked)
- 2026-12-11T00:12:54Z `fix`: Fixed /api/orders 500s: map IllegalArgumentException (400) & NoSuchElementException (404), validate null productId, exclude bidirectional Order/OrderItem from Lombok toString/equals, guard Bearer prefix & missing user in JwtAuthenticationFilter; 12/12 Maven tests pass [src/main/java/com/belajar/demo/controller/OrderController.java]
