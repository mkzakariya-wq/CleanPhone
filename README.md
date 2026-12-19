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

![Test 1](screenshots/test1-enqueued.png)

### Test 2 – Chargeur branché

**Objectif :** vérifier le démarrage et la fin du nettoyage.

Résultat attendu :
- `ENQUEUED`
- `RUNNING`
- `SUCCEEDED`

**Capture Background Task Inspector :**

![Test 2](screenshots/test2-succeeded.png)

**Capture Logcat :**

![Logcat](screenshots/test2-logcat.png)

Exemple de résultat : `25 fichiers supprimés`.

### Test 3 – SharedPreferences et onResume

**Objectif :** vérifier que le dernier résultat est enregistré et affiché lorsque l'utilisateur revient dans l'application.

Résultat attendu :

`Dernier nettoyage : 25 fichiers supprimés`

**Capture d'écran :**

![Test 3](screenshots/test3-result.png)

### Test 4 – Annulation du travail

**Objectif :** vérifier l'annulation du Worker avant le démarrage.

Résultat attendu : le Background Task Inspector affiche `CANCELLED`.

**Capture d'écran :**

![Test 4](screenshots/test4-cancelled.png)

### Test 5 – Vérification des erreurs

**Objectif :** vérifier que l'application fonctionne sans crash.

Résultat attendu :
- Aucun `FATAL EXCEPTION` dans Logcat.
- L'application ne se ferme pas automatiquement.
- Le Worker termine son travail correctement.

**Capture d'écran :**

![Test 5](screenshots/test5-no-crash.png)

## 7. Conclusion

Ce projet m'a permis de pratiquer WorkManager dans Android, notamment la création d'un Worker, l'utilisation des contraintes, le démarrage différé, l'annulation d'un travail et la sauvegarde des résultats avec SharedPreferences.


