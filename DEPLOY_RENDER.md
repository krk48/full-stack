# Deploying to Render

This project deploys cleanly on Render as two services:

- `farming-connect-web`: Vite frontend as a static site
- `farming-connect-api`: Spring Boot backend as a Docker web service

## 1. Push this repo to GitHub

Render needs a GitHub, GitLab, or Bitbucket repository.

## 2. Create the Blueprint

In Render:

1. Click `New`.
2. Choose `Blueprint`.
3. Select this repository.
4. Render will read the root `render.yaml`.

## 3. Fill the backend environment variables

When Render asks for secrets, set:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

For your Aiven MySQL service, use these values:

- `DB_URL`: convert the Aiven URI from `mysql://...` to JDBC format `jdbc:mysql://...`
- Add `sslMode=REQUIRED` in the JDBC query string

Example format:

```text
jdbc:mysql://HOST:PORT/defaultdb?sslMode=REQUIRED&serverTimezone=UTC
```

Using the values from your screenshot, it should look like:

```text
jdbc:mysql://mysql-117d43cb-chaithanyakolluru-ee78.a.aivencloud.com:10304/defaultdb?sslMode=REQUIRED&serverTimezone=UTC
```

Then set:

- `DB_USERNAME=avnadmin`
- `DB_PASSWORD=your Aiven password`

## 4. Wait for both services to deploy

After the backend gets its public URL, the frontend build receives it automatically through `VITE_API_ORIGIN`.

## 5. Health check

Render checks the backend at:

```text
/api/health
```

## Notes

- Frontend local default API remains `http://localhost:8080/api`.
- Backend CORS now accepts local dev origins plus the deployed Render frontend URL.
- `JWT_SECRET` is generated automatically by Render from `render.yaml`.
