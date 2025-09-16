# 🎬 PhpStorm / IntelliJ Video Mini Player

Um **plugin para IDEs JetBrains (PhpStorm, IntelliJ, etc.)** que adiciona um mini-player de vídeo embutido na barra lateral.  
Suporta:
- Reprodução de vídeos locais com **JavaFX** ou **vlcj (VLC)**.
- Fluxos de rede (HLS `.m3u8`, RTSP, HTTP/HTTPS) usando **vlcj**.
- Painel lateral (Tool Window) personalizável, com controles básicos de navegação.

---

## 🚀 Recursos
- 📂 **Player embutido**: veja vídeos sem sair da IDE.
- 🌐 **Streams de rede**: reproduza links HLS/RTSP/HTTP (ex.: transmissões internas).
- 🛠 **Compatível** com PhpStorm **2025.1.3** e outras IDEs JetBrains baseadas na plataforma IntelliJ.

---

## 📥 Instalação (para usuários)
1. Baixe o arquivo `.zip` mais recente em [Releases](../../releases).
2. Abra sua IDE JetBrains (PhpStorm/IntelliJ).
3. Vá em **Settings → Plugins → ⚙ → Install Plugin from Disk**.
4. Selecione o `.zip` e clique em **OK**.
5. Reinicie a IDE.
6. Abra um projeto e vá em **View → Tool Windows → Video Player** para usar o mini-player.

---

## 🧑‍💻 Uso
- **Abrir vídeo local:** edite o caminho no código ou adicione um campo de URL.
- **Abrir fluxo de rede:** altere `streamUrl` em `VLCStreamToolWindowFactory` para seu link (ex.: `https://meuservidor/stream.m3u8`).
- **Controles básicos:** adicione botões para play/pause/back/home usando os métodos do `EmbeddedMediaPlayer`.

---

## 🛠 Build do plugin
> Pré-requisitos: [IntelliJ IDEA Community](https://www.jetbrains.com/idea/), Gradle, JDK 17+ e VLC instalado (para vlcj).

```bash
# Clonar o repositório
git clone https://github.com/andersonaraf/yt-miniplayer.git
cd yt-miniplayer

# Sincronizar dependências e gerar o .zip
./gradlew buildPlugin
