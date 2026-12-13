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
