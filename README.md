# CineLog

Aplicação de console em Java puro (sem dependências externas) para catalogar filmes: cadastrar, listar, buscar, editar e remover filmes, além de gerenciar uma lista de favoritos.

## Funcionalidades (menu)

```
===== CineLog =====
[1] Cadastrar filme
[2] Listar todos os filmes
[3] Buscar filme por ID
[4] Editar filme
[5] Remover filme
--- Favoritos ---
[6] Ver favoritos
[7] Adicionar favorito(s)
[8] Remover dos favoritos
--- Extras ---
[9] Buscar filme por título
[10] Listar filmes por nota (maior para menor)
[11] Listar filmes por gênero
[0] Sair
```

- **Cadastrar**: título, diretor e gênero são obrigatórios; o ano deve estar entre 1888 e o ano atual; a nota deve estar entre 0 e 10 (aceita vírgula ou ponto).
- **Editar**: mostra os dados atuais e, para cada campo, Enter mantém o valor atual.
- **Remover**: pede confirmação (S/N) e também retira o filme dos favoritos.
- **Favoritos**: guarda apenas IDs de filmes cadastrados, sem duplicados, na ordem de inserção. Em [7] é possível informar vários IDs separados por vírgula (ex.: `1, 3, 7`); entradas vazias, não numéricas, inexistentes ou já favoritas geram um aviso sem interromper as demais. Remover dos favoritos não remove o filme do catálogo.
- **Extras**: busca por título parcial sem diferenciar maiúsculas/minúsculas, listagem por nota decrescente e filtro por gênero sem diferenciar maiúsculas/minúsculas.

## Estrutura

- `Movie.java`: modelo do filme.
- `MovieRepository.java`: armazenamento em memória, buscas e ordenações (Streams).
- `FavoritesService.java`: regras da lista de favoritos.
- `MenuHandler.java`: menu, leitura e validação da entrada do console.
- `Main.java`: ponto de entrada.

## Como compilar e executar

Requer JDK 8 ou superior. Na pasta raiz do projeto:

```bash
javac -d out src/*.java
java -cp out Main
```
