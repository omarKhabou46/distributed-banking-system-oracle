# Système Bancaire Distribué avec Oracle Database

**Projet académique — Module Oracle Database**

### Réalisé par

- KICH Yassin
- KHABOU Omar
- NABGHA Abd Latif

## 1. Présentation

Ce projet réalise un système bancaire distribué pour les agences de Casablanca et Marrakech.

Chaque agence possède sa propre base Oracle. Spring Boot permet la gestion des données et des opérations bancaires.

<img src="./imgs/img.png" alt="Présentation générale du projet">

### Réalisé par

- KICH Yassin
- KHABOU Omar
- NABGHA Abd Latif

## 2. Technologies

| Technologie | Utilisation |
|---|---|
| Oracle Database | Stockage des données |
| Spring Boot | Application backend |
| Java | Développement |

## 3. Objectifs

Permettre aux agences :

- de consulter les données inter-agences ;
- d'effectuer des virements entre Casablanca et Marrakech ;
- de préserver la cohérence des soldes.

## 4. Architecture logique

<img src="./imgs/img_1.png" alt="Architecture du système">

L'application Spring Boot centralise les demandes bancaires et communique avec les bases Oracle de chaque agence.

## 5. Virement inter-agences

<img src="./imgs/img_2.png" alt="Virement entre Casablanca et Marrakech">

Lors d'un virement, Spring Boot retire le montant du compte source à Casablanca et l'ajoute au compte destinataire à Marrakech. L'objectif est de garantir la cohérence des deux opérations.

## 6. Démonstration

1. Présenter le contexte et les deux agences.
2. Montrer l'architecture des bases Oracle.
3. Consulter les données inter-agences.
4. Effectuer un virement Casablanca vers Marrakech.
5. Vérifier les soldes après la transaction.
