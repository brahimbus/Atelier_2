# Application E-commerce JPA/MVC2

Cette application est un site e-commerce développé avec Java EE, utilisant JPA pour la persistance et le pattern MVC2 pour l'architecture.

## Technologies utilisées

- Java EE 8
- JPA/Hibernate
- Maven
- MySQL
- WildFly
- Bootstrap 5
- JSTL
- CDI

## Structure du projet

```
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── ecommerce/
│   │           ├── controller/
│   │           │   ├── PanierServlet.java
│   │           │   └── VitrineServlet.java
│   │           └── model/
│   │               ├── Categorie.java
│   │               ├── Internaute.java
│   │               ├── LignePanier.java
│   │               ├── Panier.java
│   │               └── Produit.java
│   ├── resources/
│   │   └── META-INF/
│   │       └── persistence.xml
│   └── webapp/
│       └── WEB-INF/
│           ├── panier.jsp
│           ├── vitrine.jsp
│           └── web.xml
```

## Fonctionnalités

- Affichage des produits dans une vitrine
- Gestion du panier (ajout/suppression de produits)
- Catégorisation des produits
- Gestion des utilisateurs (internantes)

## Configuration requise

1. JDK 11 ou supérieur
2. Maven 3.6 ou supérieur
3. WildFly 24 ou supérieur
4. MySQL 8.0 ou supérieur

## Installation

1. Clonez le dépôt
2. Configurez la base de données MySQL
3. Configurez la source de données dans WildFly avec le JNDI name "java:/MySqlDS"
4. Construisez le projet :
   ```bash
   mvn clean package
   ```
5. Déployez le fichier WAR généré sur WildFly

## Configuration de la base de données

1. Créez une base de données MySQL
2. La structure de la base de données sera générée automatiquement par JPA/Hibernate

## Architecture

- **Pattern MVC2** : Utilisation de servlets comme contrôleurs centralisés
- **JPA** : Utilisation de JPA pour la persistance des données
- **CDI** : Injection de dépendances pour le couplage faible
- **JSP/JSTL** : Vues avec utilisation de JSTL pour la logique de présentation

## Note de développement

- Les pages JSP utilisent JSTL pour une meilleure maintenabilité
- Bootstrap est utilisé pour le design responsive
- L'application suit le pattern MVC2 avec une servlet par fonctionnalité
- La persistance est gérée via JPA avec Hibernate comme implémentation
