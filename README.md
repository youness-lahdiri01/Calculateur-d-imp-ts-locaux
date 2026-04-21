# Calculateur d’impôts locaux 📱

## 📌 Description

Cette application Android permet de calculer le montant total des impôts locaux en fonction de plusieurs paramètres saisis par l’utilisateur :

* la surface de la maison (en m²)
* le nombre de pièces
* la présence ou non d’une piscine

Elle a été développée en Java dans le cadre d’un laboratoire de programmation mobile.

---

## 🎯 Objectifs du projet

* Manipuler les composants de saisie (EditText, CheckBox)
* Gérer les événements utilisateurs (clic bouton)
* Implémenter une logique de calcul
* Afficher dynamiquement un résultat

---

## 🛠️ Technologies utilisées

* Java
* Android Studio
* Android SDK (API 24+)

---

## 📂 Structure du projet

```
Calculateur-d-imp-ts-locaux/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/taxcalculator/
│   │   │   │   └── MainActivity.java
│   │   │   ├── res/layout/
│   │   │   │   └── activity_main.xml
│   │   │   └── AndroidManifest.xml
├── gradle/
├── build.gradle
└── settings.gradle
```

---

## ⚙️ Fonctionnalités

* Saisie de la surface en m²
* Saisie du nombre de pièces
* Option pour indiquer la présence d’une piscine
* Calcul du montant total des impôts
* Affichage du résultat à l’écran

---

## 🔢 Logique de calcul

* Surface : 2 MAD / m²
* Pièces : 100 MAD / pièce
* Piscine : +500 MAD

Formule :

```
Montant = (surface × 2) + (pièces × 100) + (500 si piscine)
```

---

## ▶️ Installation et exécution

1. Cloner le projet :

```bash
git clone https://github.com/youness-lahdiri01/Calculateur-d-imp-ts-locaux.git
```

2. Ouvrir le projet avec Android Studio

3. Lancer l’application sur :

* un émulateur Android
  ou
* un appareil réel (USB Debugging activé)

---

## 📸 Aperçu

<img width="502" height="947" alt="Screenshot 2026-04-21 191210" src="https://github.com/user-attachments/assets/f99aa939-6a5f-4857-92b0-dacd87c6e00c" />

---

## 👨‍💻 Auteur

Youness Lahdiri

---

## 📜 Licence

Projet académique – usage éducatif uniquement.
