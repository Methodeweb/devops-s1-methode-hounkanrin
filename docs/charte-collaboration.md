# Charte de collaboration

## 1. Convention de nommage des branches

Format : `<type>/<sujet-court-en-minuscules-avec-tirets>`

| Type | Usage | Exemple |
|------|-------|---------|
| `feature/` | nouvelle fonctionnalité ou document | `feature/charte-collaboration` |
| `fix/` | correction d'un défaut | `fix/erreur-readme` |
| `docs/` | documentation seule | `docs/guide-demarrage` |
| `chore/` | maintenance, outillage | `chore/ajout-gitignore` |

`main` est la branche stable : on n'y travaille jamais directement.

## 2. Règles de commits

- Un commit = une intention unique (commit atomique).
- Message à l'impératif, court (≈ 70 caractères), préfixé par un type : `docs:`, `feat:`, `fix:`, `chore:`.
- Le message explique le **quoi** et, si utile, le **pourquoi**.
- Aucun secret (mot de passe, token, clé) dans un commit.
- On vérifie avec `git status` et `git diff --cached` avant de valider.

## 3. Critères de revue

Le relecteur vérifie que :
- la branche respecte la convention de nommage ;
- les commits sont atomiques et leurs messages explicites ;
- le contenu est clair, sans faute et utilisable par un tiers ;
- aucun secret ni fichier inutile n'est ajouté ;
- le `git diff` ne contient que les changements annoncés.

Le relecteur laisse un avis écrit : *approuvé* ou *modifications demandées* (avec la liste des points).

## 4. Traitement des conflits

1. Récupérer les changements : `git fetch origin` puis `git pull --rebase origin main`.
2. Ouvrir les fichiers en conflit et choisir le contenu final (marqueurs `<<<<<<<`, `=======`, `>>>>>>>`).
3. Marquer comme résolu : `git add <fichier>` puis `git rebase --continue`.
4. Relancer les vérifications, puis publier la branche.
5. En cas de doute, demander à l'auteur de l'autre modification avant de trancher.

## 5. Definition of Done

Un travail est terminé lorsque :
- [ ] la branche est publiée et relue par au moins une personne ;
- [ ] les remarques de revue sont traitées ;
- [ ] la fusion dans `main` est faite avec `--no-ff` et publiée ;
- [ ] un clone neuf restitue les fichiers et l'historique ;
- [ ] la documentation concernée est à jour.
