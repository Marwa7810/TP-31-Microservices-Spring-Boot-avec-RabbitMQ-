# Spring Boot Microservices avec RabbitMQ (AMQP)

Ce repository contient deux mini-projets démontrant l'implémentation d'une architecture orientée événements (Event-Driven Architecture) utilisant **Spring Boot** et **RabbitMQ**.

## 🛠 Technologies Utilisées
* **Java 17**
* **Spring Boot 3** (Web, AMQP, Data JPA)
* **RabbitMQ** (Message Broker)
* **MySQL** (Base de données)
* **Docker & Docker Compose** (Infrastructure)
* **Postman** (Tests API)

---

## 📂 Mini-Projet 1 : Communication Simple (JSON)

### Objectif
Mettre en place un système Producteur/Consommateur basique où des messages JSON sont envoyés via une API REST, routés par RabbitMQ, et affichés par le Consommateur.

### Architecture
* **Exchange Type :** `TopicExchange`
* **Nom Exchange :** `2ite_micro_message_exchange`
* **Queue :** `2ite_micro_message_queue`

### 1. Producer (Port 8123)
Expose un endpoint REST pour publier des `CustomMessage` (ID, Message, Date).

* **Endpoint :** `POST http://localhost:8123/publish`
* **Payload :**
    ```json
    {
        "message": "Hello RabbitMQ World!"
    }
    ```

### 2. Consumer (Port 8223)
Écoute la file d'attente et désérialise le JSON en objet Java grâce à `Jackson2JsonMessageConverter`.

### 📸 Captures d'écran - Projet 1

**Vue de l'Exchange et de la Queue dans RabbitMQ Management :**
<br>
<br>
<img width="955" height="353" alt="2" src="https://github.com/user-attachments/assets/9d9d0c27-3769-4ace-ae0b-aabd2d730cff" />
<img width="1294" height="140" alt="3" src="https://github.com/user-attachments/assets/a3cd0c00-5c32-48af-a7fb-c3da84bb65ff" />
<br>

<br>

**Logs de la console montrant la réception du message :**
<br>
<br>
<img width="1786" height="866" alt="4" src="https://github.com/user-attachments/assets/c761b03a-0d6e-4925-abfe-cbf0e56562fc" />
<br>
<br>

---

## 📂 Mini-Projet 2 : Persistance des Données (MySQL)

### Objectif
Étendre le concept précédent pour simuler un cas réel : création d'un utilisateur. Le message est consommé et persisté dans une base de données MySQL tournant sous Docker.

### Infrastructure (Docker)
L'environnement utilise `docker-compose` pour orchestrer :
* **MySQL 8.0**
* **PhpMyAdmin** (Interface de gestion DB)

### Architecture
* **Exchange Type :** `DirectExchange`
* **Nom Exchange :** `user.exchange`
* **Routing Key :** `user.routingkey`

### 1. Producer (Port 8081)
Envoie un objet `User` à RabbitMQ.

* **Endpoint :** `POST http://localhost:8081/api/produce`
* **Payload :**
    ```json
    {
        "userId": "U100",
        "userName": "Radouane Developer"
    }
    ```

### 2. Consumer (Port 8080)
Reçoit l'objet `User`, se connecte à MySQL via Spring Data JPA, et sauvegarde l'utilisateur dans la table `user`.

### 📸 Captures d'écran - Projet 2

**Requête Postman envoyée au Producer :**
<br>
<br>
<img width="1336" height="564" alt="10" src="https://github.com/user-attachments/assets/93ac71e7-0bc9-4c84-9650-a7e4ffa6297d" />
<br>
<br>

**Logs du Consumer confirmant la persistance :**
<br>
<br>
<img width="1495" height="360" alt="12" src="https://github.com/user-attachments/assets/46c803bd-da8e-450e-ad14-f173f5a27399" />
<br>
<br>

**Vérification des données dans PhpMyAdmin (Table User) :**
<br>
<br>
<img width="981" height="251" alt="15" src="https://github.com/user-attachments/assets/7222b21e-d282-41bf-a0ba-41599788f317" />
<br>
<br>

---

## 🚀 Comment lancer les projets

1.  **Démarrer l'infrastructure :**
    ```bash
    docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:3.12-management
    cd mysql-docker && docker-compose up -d
    ```
2.  **Lancer les applications Spring Boot :**
    * Démarrer le `Producer` via IntelliJ.
    * Démarrer le `Consumer` via IntelliJ.
3.  **Tester :** Utiliser Postman avec les payloads fournis ci-dessus.

## 📝 Auteur
Réalisé par **[Ton Nom]** dans le cadre d'un TP sur les Microservices.
