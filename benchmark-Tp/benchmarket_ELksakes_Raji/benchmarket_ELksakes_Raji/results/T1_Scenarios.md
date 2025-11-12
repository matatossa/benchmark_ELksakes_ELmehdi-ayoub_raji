# T1 - Scénarios de charge

## Scénario 1: READ-heavy
- **Objectif**: Évaluer les performances en lecture intensive
- **Distribution des requêtes**:
  - 50% GET /items
  - 20% GET /items?categoryId={id}
  - 20% GET /categories/{id}/items
  - 10% GET /categories
- **Charge**: 50 → 100 → 200 threads
- **Ramp-up**: 60 s
- **Durée**: 10 minutes
- **Payload**: –

## Scénario 2: JOIN-filter
- **Objectif**: Tester les performances des filtres avec jointures
- **Distribution des requêtes**:
  - 70% GET /items?categoryId={id}
  - 30% GET /items/{id}
- **Charge**: 60 → 120 threads
- **Ramp-up**: 60 s
- **Durée**: 8 minutes
- **Payload**: –

## Scénario 3: MIXED (2 entités)
- **Objectif**: Simuler un usage réel avec CRUD sur items et categories
- **Distribution des requêtes**:
  - GET/POST/PUT/DELETE sur /items et /categories
- **Charge**: 50 → 100 threads
- **Ramp-up**: 60 s
- **Durée**: 10 minutes
- **Payload**: 1 KB

## Scénario 4: HEAVY-body
- **Objectif**: Évaluer l’impact de payloads volumineux
- **Distribution des requêtes**:
  - 100% POST/PUT /items (payload ~5KB)
- **Charge**: 30 → 60 threads
- **Ramp-up**: 60 s
- **Durée**: 8 minutes
- **Payload**: 5 KB

## Paramètres communs
- **Ramp-up time**: 60 secondes
- **Think time**: Non utilisé (tests de charge maximale)
- **Assertion**: Response time < 5000ms, HTTP 2xx/4xx/5xx capturés
- **Backend listener**: InfluxDB pour métriques temps réel