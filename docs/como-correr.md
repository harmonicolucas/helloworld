# Como correr

Na raiz do repositorio:

```
javac -encoding UTF-8 -d out $(find src/main/java src/test/java -name '*.java')
java -cp out mz.harmonicolucas.ola.SaudacaoTeste
java -cp out mz.harmonicolucas.ola.Aplicacao Lucas
```

A pagina abre em `web/index.html`.

O teste confirma o cumprimento com nome, com texto vazio, com nulo, e que marco de 2022 aparece na data por extenso.
