# ITC Campus Library System (Lab 07)

- **Name:** Sok Vireak
- **Tool:** PlantUML (`tools/plantuml.jar`)

## How to Render Diagrams

Render any `.puml` diagram to PNG using the bundled PlantUML JAR with the built-in Smetana layout engine (no Graphviz required):

```bash
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/hello.puml
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/context.puml
```

## Repository Structure

- `actors.md` — Task 1: actors, boundary, and out-of-scope decisions
- `diagrams/` — PlantUML sources (`.puml`) and exported PNGs (`.png`)
- `specs/` — Task 4: use case specifications and Gherkin `.feature` files
- `traceability.md` — Task 5: requirements-to-use-cases traceability matrix
- `review.md` — Task 5: diagram review
