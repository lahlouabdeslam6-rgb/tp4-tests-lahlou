## TP 4 — Utilisation de l’IA

### 1. Configuration de Tavily pour le test 5

**Problème rencontré**  
Le test 5 utilise Tavily pour chercher des informations sur le Web. Au lancement, le programme indiquait que la variable `TAVILY_API_KEY` était absente. Je devais trouver où récupérer cette clé et comment la rendre accessible au programme sous Windows.

**Raison de l’utilisation de l’IA**  
J’ai demandé les étapes pour accéder à la clé dans Tavily et la configurer avec le nom attendu par le programme.

**Prompt utilisé, traduit de la darija**  
« Montre-moi comment obtenir la clé Tavily pour terminer le test 5, sans modifier `IA.md`. »

**Réponse de l’IA**  
Codex m’a indiqué d’ouvrir le tableau de bord Tavily, puis d’aller dans la rubrique **API Keys**. Il m’a expliqué comment utiliser une clé existante ou en créer une. Pour Windows, il m’a montré où ajouter une variable utilisateur nommée `TAVILY_API_KEY` et y renseigner la clé.

**Ce que j’ai appris**  
Le programme cherche la clé par son nom dans les variables d’environnement. Le nom `TAVILY_API_KEY` doit correspondre à celui utilisé dans le code Java. Cette configuration me permet de garder la clé en dehors du code et du dépôt GitHub.

### 2. Vérification de ce qu’il restait à faire pour la remise

**Problème rencontré**  
Les deux projets du TP4 étaient déjà sur GitHub. Je voulais savoir si le travail était terminé et quels éléments devaient encore être préparés pour la remise à l’enseignant.

**Raison de l’utilisation de l’IA**  
J’ai demandé un point sur l’avancement du TP pour retrouver les éléments demandés pour la partie tests et pour l’application Web.

**Prompt utilisé, traduit de la darija**  
« Est-ce qu’on a terminé le TP avec tout ce qui est demandé ? »

**Réponse de l’IA**  
Codex m’a indiqué que les cinq tests avaient été exécutés et que l’application Web avait été vérifiée sous Payara avec les deux PDF. Il m’a précisé qu’il restait deux e-mails à préparer. Le premier devait contenir les extraits de logs demandés pour les tests. Le second devait présenter les fonctionnalités de l’application Web et une conversation qui montre leur utilisation. Il a aussi relevé que le fichier `IA.md` restait à renseigner.

**Ce que j’ai appris**  
Pour la partie tests, je dois retrouver dans les logs les passages qui illustrent le fonctionnement demandé et expliquer ce qu’ils montrent. Pour la partie Web, je dois présenter les fonctionnalités utilisées et choisir une conversation qui permet de voir leur effet dans l’application.
