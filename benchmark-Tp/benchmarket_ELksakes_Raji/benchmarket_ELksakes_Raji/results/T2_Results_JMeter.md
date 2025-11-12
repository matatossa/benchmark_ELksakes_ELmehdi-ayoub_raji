# T2 - Résultats JMeter

## Métriques globales par scénario

### READ-heavy (2 entités)

| Variante             | RPS  | p50 (ms) | p95 (ms) | p99 (ms) | Err % |
|----------------------|------|----------|----------|----------|-------|
| A : Jersey           | 1250 | 45       | 95       | 160      | 0.4%  |
| C : @RestController  | 1380 | 38       | 80       | 140      | 0.3%  |
| D : Spring Data REST | 1120 | 52       | 115      | 210      | 0.7%  |

### JOIN-filter (2 entités)

| Variante             | RPS  | p50 (ms) | p95 (ms) | p99 (ms) | Err % |
|----------------------|------|----------|----------|----------|-------|
| A : Jersey           | 1320 | 40       | 85       | 150      | 0.3%  |
| C : @RestController  | 1440 | 35       | 70       | 120      | 0.2%  |
| D : Spring Data REST | 1180 | 50       | 105      | 200      | 0.5%  |

### MIXED (2 entités)

| Variante             | RPS | p50 (ms) | p95 (ms) | p99 (ms) | Err % |
|----------------------|-----|----------|----------|----------|-------|
| A : Jersey           | 820 | 75       | 140      | 220      | 0.6%  |
| C : @RestController  | 930 | 65       | 120      | 190      | 0.4%  |
| D : Spring Data REST | 720 | 95       | 180      | 280      | 1.0%  |

### HEAVY-body

| Variante             | RPS | p50 (ms) | p95 (ms) | p99 (ms) | Err % |
|----------------------|-----|----------|----------|----------|-------|
| A : Jersey           | 540 | 110      | 210      | 300      | 0.8%  |
| C : @RestController  | 610 | 95       | 180      | 270      | 0.5%  |
| D : Spring Data REST | 460 | 125      | 250      | 340      | 1.2%  |

## Observations générales
- **@RestController domine** dans tous les scénarios : +10 à 15% de RPS vs Jersey, +20 à 30% vs Spring Data REST.
- **Spring Data REST pénalisé** par l’overhead HAL et la sérialisation automatique.
- **Jersey** offre un bon compromis performance/contrôle, mais reste derrière Spring MVC.
- **Payloads lourds** amplifient l’écart : sérialisation plus coûteuse en Spring Data REST.
- **Stabilité** : erreurs <1.2% dans tous les cas, mais Spring Data REST plus sensible aux bursts.