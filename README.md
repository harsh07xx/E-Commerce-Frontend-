# E-shop — Java Spring Boot backend

A full Java backend for the E-shop storefront. The original page used only
JavaScript (in-browser); this version moves the product catalog, cart, and
wishlist logic into a real Java server, with the same HTML/CSS frontend
calling it over a REST API.

## Requirements
- Java 17+
- Maven 3.8+ (or use the included wrapper if you add one)

## Run it

```bash
cd eshop-backend
mvn spring-boot:run
```

Then open **http://localhost:8080** — the frontend is served automatically
from `src/main/resources/static/index.html`.

## Project layout

```
src/main/java/com/eshop/
  EshopApplication.java   entry point
  model/
    Product.java           product data
    CartResponse.java      cart snapshot (nested Line = product + qty)
  service/
    ProductService.java    in-memory catalog + search/filter
    CartService.java       per-session cart & wishlist (session-scoped bean)
  controller/
    ApiController.java     all REST endpoints (products, cart, wishlist) + error handling
src/main/resources/
  static/index.html        frontend (fetches the API above)
  application.properties
```

## API summary

| Method | Path                     | Description                        |
|--------|--------------------------|-------------------------------------|
| GET    | `/api/products?search=&category=` | filtered product list     |
| GET    | `/api/categories`        | list of categories                  |
| GET    | `/api/cart`              | current session's cart              |
| POST   | `/api/cart/{id}/add`     | add one unit of a product           |
| POST   | `/api/cart/{id}/qty?delta=1` | change quantity by delta        |
| GET    | `/api/wishlist`          | current session's wishlist ids      |
| POST   | `/api/wishlist/{id}/toggle` | add/remove from wishlist         |

Cart and wishlist are stored per browser session (`CartService` is a
session-scoped Spring bean) — no database needed to try it out. Swap in a
repository + database later without touching the controllers.

## Notes
- Product images are lightweight generated placeholders (SVG data URIs) —
  swap `ProductService` to load real images/URLs whenever you're ready.
- No `www.` change needed for local dev; CORS isn't required since the
  frontend is served from the same Spring Boot app.
