# Sneaker Store

A study sandbox for trying out frameworks and AI-assisted development. See
[REQUIREMENTS.md](./REQUIREMENTS.md) for the domain and scope.

Three independent apps sharing one HTTP contract:

- [`api/`](./api) — Spring Boot (Java 21, Maven). `GET /api/products` returns
  mocked product data.
- [`web/`](./web) — Vue 3 + Vite. Single view that fetches and renders the
  product list.
- [`mobile/`](./mobile) — Flutter. Same idea, native mobile screen. Needs the
  Flutter SDK installed — see [`mobile/README.md`](./mobile/README.md).

## Running locally

**API** (http://localhost:8080):
```
cd api
./mvnw spring-boot:run
```

**Web** (http://localhost:5173):
```
cd web
npm install
npm run dev
```

**Mobile**: see [`mobile/README.md`](./mobile/README.md) — needs a one-time
`flutter create` step since the Flutter SDK isn't installed yet.

Start the API first — both the web and mobile apps call
`http://localhost:8080/api/products` directly.
