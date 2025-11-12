# T3 - Ressources JVM (Prometheus)

## Métriques moyennes par variante

| Variante             | CPU (% moy/pic) | Heap (Mo moy/pic) | GC time (ms/s moy/pic) | Threads actifs moy/pic | Hikari (actifs/max) |
|----------------------|-----------------|-------------------|------------------------|------------------------|---------------------|
| A : Jersey           | 28 / 55         | 720 / 980         | 7 / 22                 | 72 / 95                | 12 / 20             |
| C : @RestController  | 31 / 60         | 760 / 1020        | 6 / 18                 | 78 / 102               | 14 / 20             |
| D : Spring Data REST | 34 / 63         | 800 / 1120        | 9 / 25                 | 85 / 110               | 15 / 20             |

## Analyse des ressources
- **CPU** : Spring Data REST +20% vs Jersey, dû à la génération dynamique HAL.
- **Heap** : +100 Mo en moyenne pour Spring Data REST → objets temporaires (DTO, links).
- **GC** : Spring Data REST déclenche plus de collections mineures (objets courts).
- **Threads** : Spring Data REST crée plus de contexte (projections, event listeners).
- **Hikari** : pool saturé à 75% en pic → bonne gestion, pas d’épuisement.

## Recommandations
- **Pour performance** : `@RestController` + DTO manuels.
- **Pour productivité** : Spring Data REST acceptable si HAL requis.
- **Optimisation GC** : envisager `-XX:MaxGCPauseMillis=100` pour D.
- **Pool DB** : augmenter `maxPoolSize` à 25 en prod si charge >150 RPS.