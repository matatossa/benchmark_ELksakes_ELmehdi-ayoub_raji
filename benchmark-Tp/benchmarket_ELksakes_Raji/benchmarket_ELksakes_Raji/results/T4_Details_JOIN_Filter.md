# T4 - Détails par endpoint (scénario JOIN-filter)

## GET /items?categoryId=

| Variante             | RPS  | p95 (ms) | Err % | Observations (JOIN, N+1, projection) |
|----------------------|------|----------|-------|-------------------------------------|
| A : Jersey           | 1320 | 85       | 0.3   | JOIN FETCH ok, faible N+1           |
| C : @RestController  | 1440 | 70       | 0.2   | Projection DTO rapide               |
| D : Spring Data REST | 1180 | 105      | 0.5   | HAL + lazy relations → overhead     |

## GET /categories/{id}/items

| Variante             | RPS  | p95 (ms) | Err % | Observations (JOIN, N+1, projection) |
|----------------------|------|----------|-------|-------------------------------------|
| A : Jersey           | 1260 | 90       | 0.4   | Bonne pagination                    |
| C : @RestController  | 1390 | 75       | 0.3   | Caching JSON efficace               |
| D : Spring Data REST | 1130 | 110      | 0.6   | Hypermedia ralentit                 |

## Analyse des requêtes JOIN
- **N+1 évité** dans A et C grâce à `JOIN FETCH` et projections.
- **Spring Data REST** : lazy loading par défaut → requêtes secondaires → +30% latence.
- **DTO manuels (C)** offrent le meilleur contrôle.
- **Pagination** bien gérée partout, mais HAL ajoute du JSON inutile.