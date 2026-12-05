# Système Bancaire Distribué avec Oracle Database

\<p align="center">   \*\*Conception et réalisation d'un système bancaire multi-agences\*\*   \<br/>   Projet académique — Module Oracle Database \</p>

---

## 1. Présentation du projet

Ce projet consiste à concevoir et à développer un **système de gestion bancaire distribué**, basé sur Oracle Database et Spring Boot.

Il s'inscrit dans le contexte d'une banque disposant de plusieurs agences réparties dans différentes villes. Chaque agence possède ses propres clients et comptes bancaires, tout en devant pouvoir échanger des informations avec les autres agences.

L'objectif principal est de mettre en place un système permettant de gérer les données de plusieurs agences réparties sur des bases de données indépendantes, tout en assurant la cohérence des opérations bancaires entre elles.

Pour illustrer cette architecture, nous avons retenu deux agences :

- **Agence de Casablanca**
- **Agence de Marrakech**

Le projet met ainsi en pratique les concepts liés aux bases de données distribuées dans l'environnement Oracle Database.

## 2. Contexte et problématique

### Contexte

Dans une organisation bancaire composée de plusieurs agences, les données peuvent être réparties géographiquement afin de permettre à chaque agence de gérer ses propres opérations et ses clients.

Cependant, cette répartition soulève plusieurs défis, notamment lorsqu'une opération implique des données provenant de plusieurs agences.

### Problématique

**Comment répartir les données bancaires sur plusieurs bases de données Oracle indépendantes, tout en permettant leur consultation à distance et en garantissant la cohérence des opérations bancaires entre les différentes agences ?**

Cette problématique soulève deux enjeux essentiels :

- **L'accès aux données distribuées :** permettre à une agence de consulter les informations gérées par une autre agence.
- **La cohérence des transactions :** garantir qu'un virement entre deux agences ne provoque pas d'incohérence dans les soldes des comptes concernés.

## 3. Solution proposée

Pour répondre à cette problématique, nous avons développé une solution bancaire distribuée reposant sur deux agences, Casablanca et Marrakech, chacune disposant de sa propre base de données Oracle.

L'application utilise Spring Boot pour exposer les fonctionnalités de gestion bancaire et permettre les interactions avec les bases de données.

La solution vise à offrir deux fonctionnalités principales :

### 3.1. Consultation des données inter-agences

Le système permet de consulter les informations bancaires des deux agences, même lorsque les données sont réparties sur des bases de données distinctes.

Cette fonctionnalité permet de dépasser les limites d'une gestion centralisée des informations et de faciliter l'accès aux données à l'échelle du réseau bancaire.

### 3.2. Virements entre agences

Le système permet d'effectuer des virements entre des comptes appartenant à deux agences différentes.

Lorsqu'un client souhaite transférer de l'argent d'un compte situé à Casablanca vers un compte situé à Marrakech, l'opération doit prendre en compte les deux bases de données concernées.

L'enjeu est de garantir la cohérence des soldes et la fiabilité de l'opération bancaire.

## 4. Architecture et technologies

Le projet repose sur les technologies suivantes :

| Technologie     | Rôle                                      |
| --------------- | ----------------------------------------- |
| Oracle Database | Stockage et gestion des données bancaires |
| Spring Boot     | Développement de l'application backend    |
| Java            | Langage de programmation du backend       |

### Organisation logique

Le système est organisé autour de deux agences indépendantes :

- **Casablanca :** gestion des données de ses clients et de leurs comptes.
- **Marrakech :** gestion des données de ses clients et de leurs comptes.

Ces deux environnements doivent pouvoir collaborer pour permettre les consultations et les opérations inter-agences.

## 5. Objectifs pédagogiques

Ce projet a pour objectif de mettre en pratique plusieurs notions étudiées dans le cadre du module Oracle Database :

- La conception d'une architecture de bases de données distribuées.
- La gestion de données réparties sur plusieurs bases Oracle.
- L'accès aux données entre différentes agences.
- La gestion des opérations bancaires impliquant plusieurs bases de données.
- La cohérence et la fiabilité des transactions dans un environnement distribué.

## 6. Démonstration du projet

La présentation du projet s'articule autour des étapes suivantes :

1. Présentation du contexte bancaire et de la problématique.
2. Présentation de l'organisation des deux agences : Casablanca et Marrakech.
3. Explication du principe de répartition des données.
4. Démonstration de la consultation des données des deux agences.
5. Démonstration d'un virement entre deux agences.
6. Vérification de la cohérence des données après l'opération.

## 7. Équipe du projet

Projet réalisé en équipe par :

| Nom et prénom    |
| ---------------- |
| KICH Yassin      |
| KHABOU Omar      |
| NABGHA Abd Latif |

---

**Projet académique — Oracle Database**

*Conception et réalisation d'un système bancaire distribué avec Spring Boot et Oracle Database.*
