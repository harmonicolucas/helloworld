# Arquitectura

O programa tem duas faces que nao partilham codigo em execucao.

| Pasta | Papel |
| --- | --- |
| `src/main/java/mz/harmonicolucas/ola` | Classes Java. `Saudacao` monta o texto, `Relogio` escreve uma data por extenso, `Aplicacao` e o ponto de entrada. |
| `src/test/java` | Um teste sem biblioteca externa. Corre como um `main`. |
| `web` | Pagina estatica. O browser formata a data sozinho. |
| `docs` | Esta nota e o modo de correr. |

`Saudacao` nao imprime. Quem imprime e `Aplicacao`, para o teste poder ler o texto sem capturar a consola.

A pagina nao chama a JVM. Em 2022 o objectivo era ver o mesmo cumprimento nos dois sitios.
