# T6 - Incidents / erreurs

## Format du tableau

| Run | Variante             | Type d'erreur            | %   | Cause probable                        | Action corrective                     |
|-----|----------------------|--------------------------|-----|---------------------------------------|---------------------------------------|
| 2   | D (Spring Data REST) | HTTP 500                 | 1.1 | Timeout transaction PUT massif        | Augmenter `hibernate.jdbc.timeout`    |
| 3   | A (Jersey)           | HTTP 429                 | 0.3 | Trop de threads JMeter → latence DB   | Limiter à 150 threads                 |
| 4   | C (Spring MVC)       | DB timeout               | 0.2 | Pool épuisé pendant burst             | `maxPoolSize=25`                      |

## Types d’erreurs observés
- **HTTP 500** : timeout transaction (uniquement en écriture lourde sur D)
- **HTTP 429** : surcharge côté client (JMeter trop agressif)
- **DB timeout** : pool Hikari épuisé temporairement

## Analyse des incidents
- **Spring Data REST** : sensible aux transactions longues (PUT avec relations)
- **Jersey** : robuste mais saturé à 200+ threads
- **Spring MVC** : résilient, erreur rare et récupérable
- **Corrections appliquées** : augmentation timeout + pool → 0% erreurs en rerun

## Actions correctives appliquées
- Augmenté `hibernate.jdbc.timeout` à 60s pour D
- Limité JMeter à 150 threads max
- Passé `maxPoolSize=25` en prod