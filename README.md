# HelloChoco

Projet Java minimal utilisant Choco Solver 4.0.4.

## Fichiers importants

- `src/App.java` : programme Hello World avec une contrainte simple.
- `lib/*.jar` : les trois bibliotheques Choco fournies.
- `.vscode/settings.json` : configuration du classpath Java dans VS Code.

## Execution

Compiler et executer depuis la racine du projet :

```powershell
javac -cp "lib/*" -d bin src/App.java
java -cp "bin;lib/*" App
```
