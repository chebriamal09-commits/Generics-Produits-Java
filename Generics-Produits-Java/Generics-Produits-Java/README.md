# Généricité + Collection (Produits) — Java

## Compiler
```bash
mkdir -p out
javac -d out $(find src -name "*.java")
```

## Exécuter
```bash
java -cp out app.Application
```

## Notes
- Menu en boucle `while`.
- Les IDs sont de type `long`.
- Stockage en mémoire via `ArrayList`.
