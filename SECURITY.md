# Política de Segurança — ViblyHz

## Versões suportadas

| Versão | Suporte a correções de segurança |
| :--- | :--- |
| `0.0.1` (branch `main` / release mais recente) | Sim |
| Builds antigos não publicados | Não |

## Como relatar uma vulnerabilidade

Não abra uma Issue pública para falhas de segurança, exposição de dados locais ou problemas de assinatura do APK.

Reporte em privado pelo **GitHub Security Advisories** do repositório:
https://github.com/evrtzz7/ViblyHz/security/advisories/new

Inclua, se possível:
- Descrição clara do problema e impacto.
- Passos para reproduzir.
- Versão do APK (`versionName` / `versionCode`) e versão do Android.
- Prova de conceito mínima, sem enviar tokens, credenciais ou dados pessoais.

## Escopo de segurança do projeto

- Proteção de preferências, histórico local e backups/sincronização do aplicativo.
- Segurança de requisições de rede e reprodução de mídia de fontes externas.
- Integridade do pipeline de build e assinatura (nenhuma keystore, senha ou token deve ser commitado no repositório).
