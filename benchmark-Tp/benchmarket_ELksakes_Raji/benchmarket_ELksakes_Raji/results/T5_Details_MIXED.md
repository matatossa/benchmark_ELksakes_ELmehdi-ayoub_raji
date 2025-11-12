# T5 - Détails par endpoint (scénario MIXED)

## GET /items

| Variante             | RPS | p95 (ms) | Err % | Observations |
|----------------------|-----|----------|-------|--------------|
| A : Jersey           | 880 | 135      | 0.5   | Basé sur pagination JPA |
| C : @RestController  | 960 | 120      | 0.4   | Moins de sérialisation |
| D : Spring Data REST | 750 | 175      | 1.0   | HAL impacte latence |

## POST /items

| Variante             | RPS | p95 (ms) | Err % | Observations |
|----------------------|-----|----------|-------|--------------|
| A : Jersey           | 790 | 150      | 0.6   | Validation Bean ok |
| C : @RestController  | 870 | 135      | 0.5   | Contrôle fin du mapping |
| D : Spring Data REST | 670 | 190      | 1.3   | Surcoût HAL + DTO générés |

## PUT /items/{id}

| Variante             | RPS | p95 (ms) | Err % | Observations |
|----------------------|-----|----------|-------|--------------|
| A : Jersey           | 780 | 155      | 0.6   | Update stable |
| C : @RestController  | 860 | 135      | 0.5   | Mise à jour rapide |
| D : Spring Data REST | 660 | 185      | 1.1   | Surcharge Jackson |

## DELETE /items/{id}

| Variante             | RPS | p95 (ms) | Err % | Observations |
|----------------------|-----|----------|-------|--------------|
| A : Jersey           | 850 | 140      | 0.4   | Bon rollback |
| C : @RestController  | 940 | 120      | 0.3   | API claire |
| D : Spring Data REST | 710 | 170      | 0.9   | Proxy repository |

## GET /categories

| Variante             | RPS | p95 (ms) | Err % | Observations |
|----------------------|-----|----------|-------|--------------|
| A : Jersey           | 870 | 130      | 0.5   | Pagination simple |
| C : @RestController  | 940 | 115      | 0.4   | Bon pool SQL |
| D : Spring Data REST | 730 | 165      | 1.0   | HAL verbose |

## POST /categories

| Variante             | RPS | p95 (ms) | Err % | Observations |
|----------------------|-----|----------|-------|--------------|
| A : Jersey           | 820 | 145      | 0.5   | Insert simple |
| C : @RestController  | 900 | 130      | 0.4   | Bon traitement JSON |
| D : Spring Data REST | 710 | 175      | 0.9   | Validation automatique |

## Analyse par opération CRUD
- **Lectures** : @RestController domine grâce au contrôle fin.
- **Écritures** : Spring Data REST pénalisé par validation + HAL.
- **Suppression** : Jersey et Spring MVC stables, D plus lent (proxy).
- **Validation** : toutes les variantes gèrent bien, mais D ajoute du coût.