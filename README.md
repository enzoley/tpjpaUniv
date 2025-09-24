# TP JPA : à la découverte de JPA

## Objectifs
- Comprendre les mécanismes de JPA
- Réaliser une application en utilisant JPA en se plaçant dans un cadre classique de développement sans serveur d’application au départ. 

## Sujet
Kahoot! est une plateforme d'apprentissage en ligne qui permet de créer et de jouer à des quiz interactifs. Elle est souvent utilisée dans des contextes éducatifs, comme des écoles, des universités, mais aussi dans des environnements professionnels pour des formations ou des sessions de team building. Voici comment Kahoot! fonctionne :
- Création de Quiz : Les utilisateurs (enseignants, formateurs, etc.) peuvent créer des quiz,
sondages, ou autres types d'activités interactives appelées « kahoots ».
- Participation en Direct : Les participants rejoignent une session en utilisant un code PIN
unique sur leur smartphone, tablette ou ordinateur.
- Interactivité : Les questions sont affichées en direct sur un écran principal, et les participants
répondent en utilisant leurs appareils. Les réponses peuvent inclure des choix multiples, des
questions à réponse courte, et plus encore.
- Classements et Scores : À la fin de chaque question, un classement en direct montre les
scores des participants, rendant l'expérience compétitive et engageante.

Kahoot! est apprécié pour sa capacité à rendre l'apprentissage amusant et interactif, en créant un
environnement ludique pour les utilisateurs.
On souhaite développer un clone de cette application de quizz en tout cas se concentrer sur la partie
backend d’une telle application.
Un utilisateur souhaitant créer des quizz pourra aussi se créer un compte, se loguer et consulter la
liste des quizzs, les réponses...

## Utilisation
1. Lancer le docker-compose
2. Lancer RestServer.java
3. Tester avec Swagger UI : http://localhost:8060/api/index.html

### DTOs
| Type | But | Exemple |
|------|-----|---------|
| **Request DTO** | Représente ce que le client envoie pour créer ou mettre à jour une ressource. | `UserCreateDto`, `UserUpdateDto` |
| **Response DTO** | Représente ce que l’API renvoie au client. Contrôle les champs exposés. | `UserResponseDto` |

### Endpoints REST
| Action | Endpoint | Méthode HTTP | Request | Response                         |
|--------|---------|-------------|--------|----------------------------------|
| Créer un utilisateur | `/users` | POST | UserCreateDto | 201 Created + `UserResponseDto`  |
| Mettre à jour un utilisateur | `/users/{id}` | PUT | UserUpdateDto | 200 OK + `UserResponseDto`       |
| Récupérer un utilisateur | `/users/{id}` | GET | — | 200 OK + `UserResponseDto`       |
| Récupérer tous les utilisateurs | `/users` | GET | — | 200 OK + `List<UserResponseDto>` |
| Supprimer un utilisateur | `/users/{id}` | DELETE | — | 200 OK                           |

## Model
```mermaid
classDiagram
    class User {
        - Long id
        - String name
        - String password
        - TypeU type
        - List~Kahoot~ kahoots
    }

    class Classement {
        - Long id
        - User user
        - int score
    }

    class Kahoot {
        <<abstract>>
        - Long id
        - User owner
    }

    class Quiz {
        - List~QR~ qrs
    }

    class Sondage {
        - List~String~ questions
        - List~List~String~~ answers
        - List~User~ participants
    }

    class QR {
        - Long id
        - String question
        - List~String~ answers
        - int correctAnswerIndex
    }

    class Session {
        - long id
        - List~Classement~ participants
        - short pin
        - Quiz quiz
    }

    class TypeU {
        <<enumeration>>
        + Enseignant
        + Formateur
        + Eleve
    }

    Classement "0..*" --> "1" User : participant
    Kahoot "0..*" --> "1" User : owner
    Quiz "0..*" --> "0..*" QR : has
    Sondage "0..*" --> "0..*" User : participants
    Session "1" --> "0..*" Classement : scores
    Session "0..*" --> "1" Quiz : has
    User "0..*" --> "1" TypeU : is
    Quiz --|> Kahoot
    Sondage --|> Kahoot
```

## Séparation des responsabilités (SoC)
| Couche                                                        | Responsabilité |
|---------------------------------------------------------------|----------------|
| **Model / Entity** (`User`, ...)                              | Représentation de l’utilisateur dans la base de données, contient les champs persistés et les relations JPA. |
| **Resource / Controller** (`UserResource`)                    | Gérer les requêtes HTTP, valider les inputs, gérer les codes de réponse REST et renvoyer les DTOs. |
| **Service** (`UserService`)                                   | Logique métier liée à l’utilisateur (CRUD), orchestration des opérations. |
| **DAO** (`UserDao`)                                           | Accès aux données, communication avec la base via JPA. |
| **Mapper** (`UserMapper`)                                     | Conversion entre entités (`User`) et DTOs (`UserResponseDto`). |
| **DTO** (`UserCreateDto`, `UserUpdateDto`, `UserResponseDto`) | Transfert de données entre l’API et le client, contrôle des champs exposés. |

## Auteurs
- [Enzo Leroyer](https://gitlab2.istic.univ-rennes1.fr/eleroyer)
- [Arthur Morand](https://gitlab2.istic.univ-rennes1.fr/amorand)