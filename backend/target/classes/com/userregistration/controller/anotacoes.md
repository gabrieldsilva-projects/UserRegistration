# 📚 Área para anotações

## Função do UserController

Será reponsável pela ponte entre sa interfaces HTML e o UserDAO

Por exemplo, quando alguém preencher o formulário de cadastro:

1. O HTML enviará os dados por uma requisição POST.
2. O UserController receberá esses dados.
3. O Controller verificará se as informações são válidas.
4. Chamará o método cadastrar() do UserDAO.
5. Devolverá uma resposta ao navegador.