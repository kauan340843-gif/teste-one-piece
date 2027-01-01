# Mares Indômitos — Fase 1

RPG de piratas em um mundo original. Minecraft 1.21.1, NeoForge 21.1.265, Java 21, GeckoLib 4.9.2.

## Compilar
Com JDK 21 e internet:  `./gradlew build` (Windows: `gradlew.bat build`). O jar sai em `build/libs/`.
Para testar: `./gradlew runClient`. No jogo, instale também o GeckoLib.

## Testar no jogo
Aba criativa "Mares Indômitos": 3 espadas, Dobrão, Tônico de Bordo e o ovo do Corsário Rubro.
Verifique: andar, respirar e atacar do Corsário; espadas em 1ª e 3ª pessoa; saque de Dobrões; surgimento em praias.

## Arquitetura
Pacotes atuais: config/, items/, entities/, animations/. Os demais (combat/, fruits/, haki/, quests/ etc.)
serão criados quando tiverem código real.
Regra: o servidor decide dano, recargas e recompensas; o cliente só desenha.
Dados do jogador (Fase 2): Data Attachments + pacotes CustomPacketPayload.

## Limitações reais
- Animar o corpo do jogador não é nativo. Exige uma biblioteca (ex.: Player Animator) ou renderizador próprio.
- Combate novo exige interceptar o ataque vanilla e validar cada golpe no servidor; latência será perceptível.
- Luz dinâmica e distorção de tela não são nativas e podem conflitar com shaders.
- Texturas 1024/2048 em personagens gastam muita memória sem ganho proporcional; aqui a base é 512x512.
- Navios como entidades não permitem andar no convés sem um sistema próprio de colisão.
- MCreator não importa um projeto Gradle externo como workspace. Este projeto se edita em IntelliJ/VS Code.

## Plano
2 personagem, raças, facções · 3 combate e atributos · 4 frutos de poder · 5 estilos de espada
6 energias espirituais · 7 missões e NPCs · 8 chefes · 9 navios e ilhas · 10 HUD e roleta
11 VFX e sons · 12 multiplayer e otimização
