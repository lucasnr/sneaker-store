# Sneaker Store — Requirements

## Purpose

This is a personal study project, not a product. The goal is to practice
multiple frameworks and AI-assisted development workflows by building the
same simple domain three times: a backend API, a web app, and a mobile app.

Domain: a fictional sneaker/streetwear store selling outfits and sneakers
from brands like Adidas, Nike, and Puma.

## Scope philosophy

- Start as simple as possible. One endpoint, one view, mocked data.
- Expand iteratively — each iteration should add one small capability
  (real persistence, auth, cart, search, etc.) rather than building
  everything up front.
- Each subproject (`api`, `web`, `mobile`) should stay independently
  runnable and only loosely coupled through the HTTP API contract.

## Subprojects

| Folder    | Stack                         | Purpose                          |
|-----------|--------------------------------|-----------------------------------|
| `api/`    | Spring Boot (Java)             | REST API, source of truth for data |
| `web/`    | Vue.js (Vite)                   | Browser storefront                |
| `mobile/` | Flutter                         | Mobile storefront                 |

## Domain model (v1)

A `Product` represents either a sneaker or an outfit item:

- `id`: unique identifier
- `name`: e.g. "Ultraboost 22"
- `brand`: `adidas` | `nike` | `puma`
- `category`: `sneakers` | `outfit`
- `price`: decimal, in USD
- `imageUrl`: link to a product image

## v1 scope (current)

- API exposes `GET /api/products` returning a hardcoded/mocked list of
  products (no database yet).
- Web app has a single view that calls the API and renders the products
  (name, brand, price, image).
- Mobile app has a single screen that does the same.
- No auth, no cart, no persistence, no tests yet — those are future
  iterations.

## Future ideas (not built yet)

- Persist products in a real database (Postgres) instead of mocked data.
- Product detail endpoint/view (`GET /api/products/{id}`).
- Filtering by brand/category.
- Cart and checkout flow.
- Auth (login/register).
- Automated tests per subproject.
- Containerize with Docker Compose for local dev.
- Try different state-management/AI-assisted approaches per iteration as
  a learning exercise (e.g. Pinia vs. plain composables on the Vue side,
  Provider vs. Riverpod on the Flutter side, plain Spring MVC vs. WebFlux
  on the API side).

## Non-goals

- Production readiness, scaling, security hardening — this is a sandbox.
- Design polish — functional UI is enough for now.
