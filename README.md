# TP Kahoot

## Objectifs
- Comprendre le fonctionnement et les mécanismes de **JPA (Java Persistence API)**.  
- Développer une application utilisant **JPA**, dans un cadre classique de développement sans serveur d’application initial.  
- Comprendre les principes et le fonctionnement des **Servlets** en Java.  
- Créer une application web combinant **JPA et les Servlets** pour gérer la persistance et la logique métier.  
- Comprendre les concepts fondamentaux d’une **architecture REST** et la manière de concevoir des services RESTful.  
- Identifier les avantages et bénéfices d’un **framework comme Jersey** pour simplifier le développement de services RESTful.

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
On souhaite développer un clone de cette application de quiz en tout cas se concentrer sur la partie
backend d’une telle application.
Un utilisateur souhaitant créer des quiz pourra aussi se créer un compte, se loguer et consulter la
liste des quiz, les réponses...

## Utilisation
### 1. Lancer Docker
- **Windows / Mac** : Ouvrez Docker Desktop.  
- **Linux** : 
```bash
sudo systemctl status docker
```

### 2. Démarrer les services Docker
L'application utilise **MySQL** et **phpMyAdmin** via Docker. Pour lancer les services :
```bash
docker-compose up -d
```
Vérifiez que les conteneurs fonctionnent correctement :
```bash
docker-compose ps
```

### 3. Accéder à la base de données
Ouvrez phpMyAdmin : [http://localhost:8080/](http://localhost:8080/)
   - Utilisateur : `testuser`
   - Mot de passe : `testpass`

### 4. Lancer l’application web avec Jetty
Pour exécuter le fichier `pom.xml` :
```bash
jetty:run -f pom.xml
```
### 5. Accéder au Kahoot
Pour tester la partie Kahoot de l’application : [http://localhost:8070/](http://localhost:8070/)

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
## Auteurs
- [Enzo Leroyer](https://gitlab2.istic.univ-rennes1.fr/eleroyer)
- [Arthur Morand](https://gitlab2.istic.univ-rennes1.fr/amorand)