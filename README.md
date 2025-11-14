# Pizza Patterns (SQLite, Builder, Prototype, Observer) — Swing UI


**What you get**
- SQLite connection via **Singleton** (thread-safe)
- **Builder** for `Ingredient`
- **Prototype** to duplicate pizza ingredients (deep copy)
- **Observer** notified when a duplication occurs
- **Swing** GUI (English labels)


## Run (Maven)
```bash
mvn -q -DskipTests exec:java
```


## Run (Gradle)
```bash
gradle run
```


A `pizzas.db` file will appear in the working directory after saving.

