# Retour d'expérience — Activité S1 : Git collaboratif

**Difficulté rencontrée.** La principale difficulté a été de comprendre pourquoi le dépôt central bare ne montrait aucun fichier : je cherchais README.md dans son dossier et je n'y trouvais que objects, refs et hooks. J'ai d'abord cru que le push avait échoué.

**Méthode de résolution.** J'ai relu la définition d'un dépôt bare, puis j'ai vérifié son contenu autrement, avec `git --git-dir=... log --oneline main` et `ls-tree -r --name-only main`. Les chemins et le commit sont apparus, ce qui confirmait la réussite du push. J'ai ensuite cloné le dépôt dans un nouveau répertoire pour constater que les fichiers et l'historique étaient bien restitués.

**Pratique DevOps retenue.** Je retiens la branche courte avec revue avant fusion. En isolant chaque changement dans une branche, avec des commits atomiques et des messages explicites, on obtient un historique lisible, une relecture facile par un pair et un retour arrière possible. La fusion avec `--no-ff` garde la trace de la fonctionnalité dans le graphe. Cette discipline favorise la collaboration, le feedback rapide et l'amélioration continue, qui sont au cœur de la culture DevOps.
