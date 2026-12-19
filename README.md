# CleanPhone

## 1. Présentation du projet

CleanPhone est une application Android développée en Kotlin dans le cadre du cours M204 – WorkManager.

L'objectif de ce projet est de simuler le nettoyage des fichiers d'un dossier en utilisant WorkManager.

L'application permet de :
- Lancer un nettoyage du dossier `images`.
- Attendre 5 secondes avant le démarrage du travail.
- Exécuter le nettoyage uniquement lorsque le téléphone est en charge et que la batterie n'est pas faible.
- Annuler un travail en cours.
- Enregistrer le résultat du dernier nettoyage.
- Afficher le dernier résultat lorsque l'utilisateur revient dans l'application.

## 2. Technologies utilisées

- Android Studio
- Kotlin
- WorkManager
- SharedPreferences
- Logcat
- Background Task Inspector

## 3. Interface de l'application

L'application contient trois éléments principaux :

- **Nettoyer :** lancer le nettoyage.
- **Annuler :** annuler le travail demandé.
- **TextView :** afficher le résultat du dernier nettoyage.

## 4. Fonctionnement du Worker

La classe `CleanCacheWorker` effectue les opérations suivantes :

1. Lire le nom du dossier avec la clé `folder`.
2. Vérifier que le dossier est fourni.
3. Générer un nombre aléatoire entre 10 et 50.
4. Simuler la suppression avec un délai de 100 ms par fichier.
5. Retourner le nombre de fichiers supprimés avec la clé `deleted`.

Si le dossier n'est pas fourni, le Worker retourne `Result.failure()`.

## 5. Conditions de travail

Le nettoyage respecte les conditions suivantes :

- Le téléphone doit être en charge.
- La batterie ne doit pas être faible.
- Le travail démarre 5 secondes après le clic sur Nettoyer.

## 6. Tests et vérifications

### Test 1 – Chargeur débranché

**Objectif :** vérifier que le travail ne démarre pas lorsque le téléphone n'est pas en charge.

Résultat attendu : le Worker reste dans l'état `ENQUEUED`.

**Capture d'écran :**

<img width="962" height="766" alt="Chargeur débranché" src="https://github.com/user-attachments/assets/acba0859-2513-4f94-b14d-f9a86e1a13e4" />


### Test 2 – Chargeur branché

**Objectif :** vérifier le démarrage et la fin du nettoyage.

Résultat attendu :
- `ENQUEUED`
- `RUNNING`
- `SUCCEEDED`

**Capture Background Task Inspector :**

<img width="952" height="712" alt="Chargeur branché" src="https://github.com/user-attachments/assets/2617dad8-02b6-4fb9-984f-a3d53a9679bd" />


**Capture Logcat :**

<img width="1917" height="1020" alt="logcat chargeur branche" src="https://github.com/user-attachments/assets/cf944100-7121-4acc-acb5-eddb1bb8c279" />


Exemple de résultat : `25 fichiers supprimés`.

### Test 3 – SharedPreferences et onResume

**Objectif :** vérifier que le dernier résultat est enregistré et affiché lorsque l'utilisateur revient dans l'application.

Résultat attendu :

`Dernier nettoyage : 25 fichiers supprimés`

**Capture d'écran :**

<img width="507" height="697" alt="SharedPreferences et onResume" src="https://github.com/user-attachments/assets/6ba5eefd-a18e-4440-afbe-ec11bf382d79" />


### Test 4 – Annulation du travail

**Objectif :** vérifier l'annulation du Worker avant le démarrage.

Résultat attendu : le Background Task Inspector affiche `CANCELLED`.

**Capture d'écran :**

<img width="907" height="695" alt="annuler" src="https://github.com/user-attachments/assets/471bf9e0-38fa-47a0-b132-19d9cdf6f3cd" />


## 7. Conclusion

Ce projet m'a permis de pratiquer WorkManager dans Android, notamment la création d'un Worker, l'utilisation des contraintes, le démarrage différé, l'annulation d'un travail et la sauvegarde des résultats avec SharedPreferences.


