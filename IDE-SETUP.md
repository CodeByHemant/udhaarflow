# UdhaarFlow — IDE Setup (first run)

Goal: open the project in IntelliJ, run ONE service, see `{"status":"UP"}`. ~15 minutes.

## 1. Install (one time)
1. **IntelliJ IDEA** — Community (free) is enough. jetbrains.com/idea
2. **JDK 21** — IntelliJ can download it for you in step 3 (pick Eclipse Temurin 21).
3. **Docker Desktop** — docker.com. Start it once so it finishes first-run setup.
4. **Git** — git-scm.com (skip if already installed).

You do NOT need to install Maven, Postgres, Redis, or Kafka separately.
IntelliJ bundles Maven; Docker runs the rest.

## 2. Open the project
1. Unzip `udhaarflow.zip` somewhere like `~/projects/udhaarflow` (not Downloads).
2. IntelliJ → **Open** → select the `udhaarflow` folder (the one with `pom.xml`).
3. Click **Trust Project** if asked.
4. Wait for the bottom progress bar: IntelliJ reads the parent `pom.xml` and
   imports all 9 modules (common-lib + 8 services) and downloads dependencies.
   First import takes a few minutes — let it finish before clicking anything.
5. If it asks for a JDK: **File → Project Structure → SDK → Download JDK →
   Eclipse Temurin 21**. Set Language level to 21.

## 3. Start infra (databases etc.)
In IntelliJ's Terminal tab (bottom), from the project root:

```bash
docker compose up -d
docker compose ps
```

You should see postgres, redis, kafka running. (Services don't need them yet
at this stage, but this proves Docker works.)

## 4. Run your first service
Don't run all 8 — RAM. Run just the ledger (the core):

1. Open `services/ledger-service/src/main/java/com/udhaarflow/ledger/LedgerServiceApplication.java`
2. Click the green ▶ next to `public class LedgerServiceApplication` → **Run**.
3. Wait for `Started LedgerServiceApplication` in the console.
4. Open in browser: http://localhost:8083/actuator/health
   → `{"status":"UP"}` means Stage 0 works on your machine. 🎉

## Port map (each service has its own, in its application.yml)
| Service | Port |
|---|---|
| api-gateway | 8080 |
| auth-service | 8081 |
| customer-service | 8082 |
| ledger-service | 8083 |
| reminder-service | 8084 |
| payment-service | 8085 |
| notification-service | 8086 |
| order-service | 8087 |

Run any service the same way: green ▶ on its `*Application.java` main class.
Day-to-day you'll run only the 2–3 you're working on.

## If something breaks
- **Red imports everywhere / "cannot resolve symbol"** → Maven import didn't
  finish. Right-click root `pom.xml` → **Maven → Reload Project**. Check the
  JDK is 21 (step 2.5).
- **"Port 8083 already in use"** → that service is already running; stop it
  with the red ■ in the Run tab, or check what's on the port.
- **Docker commands fail** → Docker Desktop isn't running; start it and retry.
- **Laptop gets slow** → you're running too many services. 2–3 max locally;
  the rest stay as code until needed.

## What is NOT wired yet (by design — comes stage-wise, see CHECKLIST.md)
Services currently have only web + actuator dependencies so they boot fast.
JPA/Postgres, Kafka, Redis, Security get added per service in their stage
(auth = Stage 2, ledger DB = Stage 4, etc.). The old single-app schema draft
is kept at `docs/schema-v1-draft.sql` as reference for per-service migrations.
