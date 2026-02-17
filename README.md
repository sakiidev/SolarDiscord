# 💬 SolarDiscord

**SolarDiscord** é um poderoso plugin de integração entre seu servidor Minecraft e o Discord. Conecte sua comunidade de forma simples e eficiente!

![Version](https://img.shields.io/badge/version-1.0.0-blue)
![Minecraft](https://img.shields.io/badge/minecraft-1.8--1.20-green)
![Discord](https://img.shields.io/badge/discord-JDA-5865F2)
![License](https://img.shields.io/badge/license-Proprietary-red)

---

## ⚡ Funcionalidades

### 🔗 **Sincronização de Chat**
- Chat bidirecional Minecraft ↔ Discord
- Suporte a cores e formatação
- Diferenciação de canais (geral, staff, vip)

### 👤 **Sincronização de Contas**
- Vincular conta do Minecraft com Discord
- Sistema de verificação por código
- Sincronização de cargos por rank

### 📢 **Eventos em Tempo Real**
- Join/quit messages
- Death messages
- Achievements/conquistas
- Eventos do servidor

### 🛡️ **Sistema de Staff**
- Chat privado entre staff
- Alertas de reports
- Logs de punições

### 📊 **Status do Servidor**
- Comando `/discord status` no Discord
- Player count em tempo real
- TPS e performance

### 🎮 **Comandos via Discord**
- Executar comandos do servidor pelo Discord
- Whitelist de comandos permitidos
- Logs de execução

---

## 📥 Instalação

1. Baixe o arquivo `SolarDiscord.jar`
2. Coloque na pasta `plugins/` do seu servidor
3. Crie um bot no [Discord Developer Portal](https://discord.com/developers/applications)
4. Configure o arquivo `config.yml` com o token do bot
5. Reinicie o servidor

```yaml
# Exemplo de configuração
discord:
  token: "seu_token_aqui"
  guild_id: "123456789"
  channels:
    chat: "123456789"
    staff: "123456789"
    logs: "123456789"
    
sync:
  enabled: true
  role_sync: true
  verify_channel: "123456789"
```

---

🤖 Comandos do Discord

Comando Descrição Permissão
/status Status do servidor @everyone
/online Jogadores online @everyone
/verificar Vincular conta @everyone
/report <player> <motivo> Reportar jogador @everyone
/ban <player> <motivo> Banir jogador Staff
/kick <player> <motivo> Kickar jogador Staff
/sync Sincronizar cargos Staff

---

📋 Comandos no Minecraft

Comando Descrição Permissão
/discord Link do Discord solar.discord.use
/discord sync Sincronizar conta solar.discord.sync
/discord code Gerar código de verificação solar.discord.sync

---

🔐 Permissões

Permissão Descrição
solar.discord.* Todas as permissões
solar.discord.use Usar comandos básicos
solar.discord.sync Sincronizar conta
solar.discord.staff Acesso a comandos staff
solar.discord.admin Acesso administrativo

---

🔄 Sincronização de Cargos

O SolarDiscord pode sincronizar automaticamente os cargos do Discord com os ranks do servidor:

Rank Cargo no Discord
Admin 🛡️ Administrador
Mod 👮 Moderador
Helper 🆘 Helper
VIP ⭐ VIP
MVP 💎 MVP
Membro 👤 Membro

---

📊 Logs e Eventos

O plugin envia logs detalhados para canais específicos:

· 📝 Chat log: Todas as mensagens
· 🔨 Punishments: Banimentos, kicks, mutes
· 📈 Server status: Início/desligamento do servidor
· 👋 Join/Quit: Entradas e saídas
· 🎮 Comandos: Comandos executados

---

🛠️ Compilação

```bash
# Clone o repositório
git clone https://github.com/sakiidev/SolarDiscord.git

# Entre na pasta
cd SolarDiscord

# Compile com Maven
mvn clean package
```

O arquivo compilado estará em target/SolarDiscord-1.0.0.jar

---

📦 Dependências

· Spigot/Paper 1.8 - 1.20
· Java 8 ou superior
· JDA (Java Discord API) - inclusa no plugin
· MySQL (opcional, para dados avançados)

---

👤 Autor

Saki - Desenvolvido com 💜 para a comunidade Minecraft

· GitHub: @sakiidev
· Discord: sakiidev

---

📄 Licença

```
Copyright (c) 2025 Saki. Todos os direitos reservados.

Este software é propriedade exclusiva de Saki.
É proibida a distribuição, modificação ou venda sem autorização expressa do autor.
```

---

⭐ Suporte

Se você gostou do plugin e quer apoiar o desenvolvimento:

· Deixe uma ⭐ no GitHub
· Reporte bugs na issues page
· Compartilhe com outros administradores

---

🔗 Links Úteis

· Repositório GitHub
· Discord de Suporte

---

SolarDiscord - Unindo sua comunidade desde 2025 💬
