<p align="center">
  <img src="viblyhz_banner_v3.svg" alt="ViblyHz Banner" width="100%" />
</p>

<div align="center">

# ViblyHz

### Player de vídeo leve para Android com reprodução em alta qualidade, busca rápida e foco em fluidez.

<p>
  <a href="https://github.com/evrtzz7/ViblyHz/releases/latest">
    <img src="https://img.shields.io/github/v/release/evrtzz7/ViblyHz?label=RELEASE&style=for-the-badge&color=9D6BFF" alt="Release" />
  </a>
  <a href="https://github.com/evrtzz7/ViblyHz/releases">
    <img src="https://img.shields.io/github/downloads/evrtzz7/ViblyHz/total?label=DOWNLOADS&style=for-the-badge&color=9D6BFF" alt="Downloads" />
  </a>
</p>

<p>
  <img src="https://img.shields.io/badge/ANDROID-8.0%2B-22c55e?style=for-the-badge&logo=android&logoColor=white" alt="Android 8.0+" />
  <img src="https://img.shields.io/badge/ABI-ARM64--V8A-374151?style=for-the-badge" alt="ARM64-v8a" />
  <img src="https://img.shields.io/badge/KOTLIN-COMPOSE-9D6BFF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin e Compose" />
</p>

<p>
  <a href="https://github.com/evrtzz7/ViblyHz/releases/latest">
    <img src="https://img.shields.io/badge/BAIXAR_APK_MAIS_RECENTE-9D6BFF?style=for-the-badge&logo=github&logoColor=white" alt="Baixar APK mais recente" />
  </a>
</p>

<p>
  <a href="#destaques">Destaques</a> ·
  <a href="#fontes-integradas">Fontes</a> ·
  <a href="#recursos">Recursos</a> ·
  <a href="#download-e-instalação">Download</a> ·
  <a href="#aviso-legal">Aviso legal</a>
</p>

</div>

> [!IMPORTANT]
> O **ViblyHz** é um projeto independente e não é afiliado, patrocinado ou endossado pelo Google ou YouTube. Use por sua conta e risco e respeite os termos de serviço e direitos autorais aplicáveis na sua região.

## Destaques

- **Reprodução confiável e rápida**: combina **NewPipeExtractor** (HLS adaptativo, MP4 e **1080p/1440p/4K**) com **InnerTube** para busca ágil em português e failover automático para **Piped** e **Invidious**.
- **Conta Google opcional (local)**: login pela página oficial da Google dentro do app para ver seu feed **For You**, inscrições reais e histórico, com sessão salva apenas no aparelho.
- **Busca estruturada**: vídeo em destaque, **cartão de canal** (`Seguir` / `Ir para canal`), **prateleira horizontal de Shorts**, filtros e carregamento com shimmer animado.
- **Player fluido e sem poluição**: capa instantânea antes do primeiro frame, **segurar para 2x**, toque duplo configurável, brilho/volume por gesto, trava de tela em paisagem e Picture-in-Picture (PiP).
- **Leve e responsivo**: interface em português (PT-BR), tema escuro e **Preto Puro (AMOLED)**, com abertura instantânea pelo feed salvo em cache local.

## Fontes integradas

| Fonte | Função / Formato | Observação |
| :--- | :--- | :--- |
| **NewPipeExtractor** | HLS, MP4, 1080p/4K, áudio e legendas | Motor principal de reprodução |
| **InnerTube** | Busca PT-BR, card de canal, Shorts, For You e Inscrições | Fonte principal de descoberta |
| **Piped** | HLS / MP4 / comentários | Fallback automático com múltiplos espelhos |
| **Invidious** | HLS / MP4 / comentários | Fallback automático com instâncias públicas |
| **PeerTube** | HLS / MP4 | Catálogo federado aberto |
| **SponsorBlock** | Pulo de trechos patrocinados | Opcional nas configurações |

## Recursos

- **Configurações em subpáginas**: tema escuro/AMOLED, ícone na barra, barra inferior personalizável, perfil de buffer, qualidade, toque duplo e backup/importação JSON.
- **Biblioteca local**: vídeos salvos, histórico, notas pessoais por vídeo e comentários salvos.
- **Canais e inscrições**: página de canal com banner, avatar, abas (`Vídeos`, `Shorts`, `Sobre`) e feed via RSS ou conta Google.
- **Downloads diretos** e reprodução de mídia local do aparelho.

## Download e instalação

1. Acesse a página de [Releases](https://github.com/evrtzz7/ViblyHz/releases/latest).
2. Baixe o arquivo `.apk` (`arm64-v8a`).
3. Instale normalmente (as atualizações instalam por cima sem precisar desinstalar nem perder seus dados).

**Requisitos mínimos:** Android 8.0 ou superior, arquitetura `arm64-v8a`.

## Aviso legal

O ViblyHz não hospeda, distribui nem armazena arquivos de vídeo ou áudio protegidos por direitos autorais em servidores próprios. O aplicativo atua apenas como cliente para reproduzir fluxos públicos e locais acessados diretamente pelo dispositivo do usuário.
