# Como contribuir com o ViblyHz

Obrigado pelo interesse em melhorar o **ViblyHz**. Qualquer ajuda com correções, desempenho, traduções e organização é bem-vinda.

## Como enviar uma contribuição

1. Faça um fork do repositório `evrtzz7/ViblyHz`.
2. Crie uma branch descritiva a partir da `main`:
   ```bash
   git checkout -b fix/descricao-curta
   ```
3. Faça suas alterações mantendo o código limpo em Kotlin e Jetpack Compose.
4. Confirme que o projeto compila no Android Studio ou no workflow do GitHub Actions.
5. Envie um Pull Request explicando o problema resolvido, o que foi alterado e, se mudar a interface, inclua capturas de tela.

## Diretrizes do projeto

- Mantenha a interface fluida, leve e em português (PT-BR).
- Não altere segredos de assinatura (`KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) nem remova o `versionCode` crescente no `app/build.gradle.kts`.
- Nunca inclua senhas, cookies pessoais, arquivos `.keystore` ou tokens no commit.
- Mantenha o código compatível com a licença **GPL-3.0**.

## Reportando bugs

Ao abrir uma issue de bug, informe:

- Modelo do celular e versão do Android.
- O que você estava fazendo antes do erro acontecer.
- Mensagem de erro, captura de tela ou log do GitHub Actions (quando for falha de compilação).
