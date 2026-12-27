# Guia de Contribuição — ViblyHz

Obrigado pelo interesse em contribuir com o ViblyHz.

## Como contribuir

1. Faça um fork do repositório `evrtzz7/ViblyHz`.
2. Crie uma branch descritiva a partir de `main` (ex.: `fix/player` ou `feat/configuracoes`).
3. Faça alterações pequenas, diretas e testáveis.
4. Abra um Pull Request explicando o que mudou, por que mudou e como você testou no aparelho.

## Padrões do projeto

- **Linguagem e UI:** Kotlin com Jetpack Compose, seguindo a paleta roxa/obsidiana (`#9D6BFF`, `#C0A2FF`, `#0A0A0D`, `#14131E`, `#2D293D`, `#F5F5FA`) e os ícones `VH`.
- **Versionamento:** mantenha o `versionName` atual (`"0.0.1"`) e incremente sempre o `versionCode` em `app/build.gradle.kts` para permitir atualização por cima sem desinstalar.
- **Build e assinatura:** nunca commite arquivos `.jks`, `.keystore`, senhas ou tokens. O workflow `.github/workflows/build.yml` usa os 4 secrets fixos (`KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) e não deve voltar para assinatura `debug`.
- **Segurança:** não inclua tokens, chaves privadas ou dados pessoais no código-fonte nem nos logs.

## Licença das contribuições

Este repositório disponibiliza os arquivos `LICENSE` (GNU GPL v3.0) e `LICENSE-MIT` (MIT). Ao enviar um Pull Request, você concorda que sua contribuição pode ser distribuída sob os mesmos termos de licenciamento do projeto.

## Relato de bugs

Ao abrir uma Issue de bug, informe:
- Versão do ViblyHz (`versionName` e `versionCode`).
- Modelo do aparelho e versão do Android.
- Passos para reproduzir e captura de tela ou log (sem dados pessoais ou tokens), se houver.
