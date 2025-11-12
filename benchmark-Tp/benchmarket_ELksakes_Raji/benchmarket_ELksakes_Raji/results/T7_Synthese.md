# T7 - Synthèse & conclusion

## Comparaison globale des variantes

| Critère                     | Meilleure variante     | Écart (justifier)              | Commentaires |
|-----------------------------|------------------------|--------------------------------|--------------|
| Débit global (RPS)          | C : @RestController    | +10% vs A, +25% vs D           | Contrôle total sur mapping |
| Latence p95                 | C : @RestController    | -15ms vs A, -40ms vs D         | DTO + pas de HAL |
| Stabilité (erreurs)         | C : @RestController    | 0.2–0.5% vs 0.7–1.2% (D)       | Moins de proxies |
| Empreinte CPU/RAM           | A : Jersey             | -10% CPU, -80Mo vs D           | Plus léger |
| Facilité d'expo relationnelle | D : Spring Data REST | Auto HAL, 0 code               | Productivité max |

## Recommandations d'usage

### Lecture intensive
- **Variante recommandée** : `@RestController` + DTO projections
- **Scénarios adaptés** : APIs publiques, filtres complexes

### Écriture intensive
- **Variante recommandée** : Jersey ou @RestController
- **Gestion des transactions** : contrôle manuel des flush

### Exposition rapide de CRUD
- **Variante recommandée** : Spring Data REST
- **Productivité développeur** : 80% moins de code
- **Maintenance** : attention au overhead HAL

## Points d'attention
- **Spring Data REST** : désactiver HAL si non utilisé
- **N+1** : toujours vérifier avec `JOIN FETCH` ou projections
- **Évolutivité** : pool DB à ajuster >150 RPS
- **GC** : surveiller en prod avec payloads >10KB

## Conclusion
- **@RestController** offre le **meilleur rapport performance/contrôle**.
- **Jersey** reste **léger et stable**, idéal pour microservices.
- **Spring Data REST** excellent pour **prototypage rapide**, mais **coût élevé en prod**.
- **Recommandation finale** : utiliser **@RestController + DTO** pour APIs critiques, **Spring Data REST** pour admin/CRUD interne.
- **Perspectives** : tester avec GraalVM native, caching Redis, async controllers.