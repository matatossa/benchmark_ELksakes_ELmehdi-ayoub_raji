# T0 – Configuration du projet

## Environnement de test
- **Système d’exploitation** : Windows 11 64-bit
- **Processeur** : Intel® Core™ i7-11800H @ 2.30GHz (8 cœurs, 16 threads)
- **RAM** : 16.0 GB (15.7 GB utilisable)
- **Java Runtime** : OpenJDK 17
- **Base de données** : PostgreSQL 15 (image Alpine via Docker)
- **Docker** : Docker 24.0 + Docker Compose v2.27
- **Outil de charge** : Apache JMeter 5.6.3
- **Monitoring** : Prometheus 2.54 + Grafana 11.3 + InfluxDB 2.7

## Paramètres des variantes

### Variante A : JAX-RS (Jersey) avec JPA/Hibernate
- **Port utilisé** : 8080
- **Framework REST** : Jersey 3.x
- **ORM** : Hibernate 6.x
- **Gestion du pool** : HikariCP (minIdle=10, maxPoolSize=20, connectionTimeout=30000)

### Variante C : Spring Boot avec @RestController
- **Port utilisé** : 8081
- **Framework** : Spring Boot 3.x
- **ORM** : Hibernate 6.x
- **Pool de connexions** : HikariCP (minIdle=10, maxPoolSize=20, connectionTimeout=30000)

### Variante D : Spring Boot + Spring Data REST
- **Port utilisé** : 8082
- **Framework** : Spring Boot 3.x + Spring Data REST
- **ORM** : Hibernate 6.x
- **Pool HikariCP** : minIdle=10, maxPoolSize=20, connectionTimeout=30000

## Paramètres JVM
- **Flags** : `-Xms512m -Xmx2048m -XX:+UseG1GC`

## Paramètres JMeter
- **Nombre de threads** : 50→200 selon scénario
- **Montée en charge (ramp-up)** : 60 secondes
- **Durée d’exécution** : 8 à 10 minutes par test
- **Backend Listener** : InfluxDB v2 pour la collecte des données

## Métriques surveillées
- **Depuis JMeter** : latence (p50 / p95 / p99), débit (RPS), taux d’échec
- **Côté JVM** : consommation CPU, mémoire heap, temps GC, threads actifs
- **Base de données** : connexions actives, latence SQL via Prometheus