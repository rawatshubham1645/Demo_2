# Personal Portfolio (Full Stack)

Simple full-stack starter with:
- Frontend: HTML/CSS/JS
- Backend: Java (Spring Boot REST API)
- Contact form posts to a real backend and stores messages on disk

## Structure
- `frontend/` static site
- `backend/` Java API server

## Run Backend (Java)
Requirements: JDK 17+

```
cd backend
mvn spring-boot:run
```

API runs at `http://localhost:8080`

## Run Frontend
Open `frontend/index.html` in your browser, or use a static server:

```
cd frontend
python3 -m http.server 5500
```

Then visit `http://localhost:5500`

## API Endpoints
- `POST /api/contact` body: `{ "name": "", "email": "", "message": "" }`
- `GET /api/messages` to view stored messages (dev helper)

Messages are stored in `backend/data/messages.jsonl`.

