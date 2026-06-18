# Carteirinha SENAI — Estrutura reorganizada

## ⚠️ Antes de abrir no Android Studio

Este é um projeto Android **novo e independente** (sem nenhum vínculo com o
repositório GitHub do projeto original entregue ao professor). O pacote
(applicationId) mudou de `com.trindade.carterinhasenai` para
`com.carterinhasenai`.

**Passo único necessário antes de abrir:** falta o arquivo binário
`gradle/wrapper/gradle-wrapper.jar` (não consegui gerá-lo neste ambiente,
pois ele depende de baixar a distribuição do Gradle pela internet, e meu
ambiente de geração de arquivos não tem acesso a esse domínio). Isso é
resolvido automaticamente da seguinte forma:

- Ao abrir a pasta `CarteirinhaSenai` no Android Studio (versão 2024.x ou
  mais recente), ele detecta o wrapper incompleto e oferece para
  **regenerar/baixar automaticamente** o `gradle-wrapper.jar` na primeira
  sincronização (clique em "Sync Now" quando aparecer o aviso).
- Se preferir resolver manualmente antes mesmo de abrir: com qualquer
  instalação de Gradle no PC (ex: `gradle` instalado via SDKMAN, Chocolatey,
  ou uma instalação já existente do Android Studio), rode dentro da pasta do
  projeto:
  ```
  gradle wrapper --gradle-version 8.7
  ```
  Isso cria o `gradle-wrapper.jar` faltante sem alterar nada do resto do projeto.

Todo o restante (código Kotlin, `build.gradle.kts`, `AndroidManifest.xml`,
`settings.gradle.kts`, recursos XML) já está completo e pronto.

## O que mudou em relação à versão original

**1. Organização de arquivos**
Antes, todo o código (telas, navegação, tema, componente de QR code) estava
misturado em um único arquivo/documento. Agora cada coisa está no seu próprio
arquivo `.kt`, dentro de uma estrutura por *feature* (padrão usado em projetos
Android profissionais):

```
app/src/main/java/com/trindade/carterinhasenai/
├── app/
│   ├── App.kt                      → Composable raiz (aplica o tema)
│   ├── MainActivity.kt             → Activity única do app
│   └── navigation/
│       ├── Routes.kt                → nomes das rotas
│       └── AppNavHost.kt            → grafo de navegação
│
├── core/
│   └── theme/
│       ├── Color.kt                 → paleta de cores (vermelho/preto/branco)
│       └── Theme.kt                 → ColorScheme do Material3
│
└── feature/
    ├── auth/
    │   └── presentation/
    │       └── LoginScreen.kt       → tela de login (PROTÓTIPO, fora do fluxo)
    │
    ├── home/
    │   ├── navigation/HomeNavigation.kt
    │   └── presentation/screen/HomeScreen.kt
    │
    ├── carteirinha/
    │   ├── navigation/CarteirinhaNavigation.kt
    │   ├── component/QrCode.kt
    │   └── presentation/CarteirinhaScreen.kt
    │
    └── componentes/
        ├── navigation/ComponentesNavigation.kt
        ├── domain/
        │   ├── UnidadeCurricular.kt   → modelo de dados
        │   └── DataSource.kt          → dados mock
        └── presentation/
            ├── UnidadeCurricularCard.kt
            └── UnidadeCurricularScreen.kt
```

Cada feature carrega sua própria navegação, então `AppNavHost.kt` ficou bem
mais limpo — ele só importa e "pluga" cada `xScreen()` ao grafo, sem conter
lógica de UI.

## 2. Cores

Foi criado um arquivo central de cores (`core/theme/Color.kt`) com a paleta
oficial do app:

- **Vermelho** (`SenaiColors.Red` / `RedDark`) — cor de destaque (botões, bordas, faltas)
- **Preto** (`SenaiColors.Black` / `SurfaceBlack`) — fundo das telas e dos cards
- **Branco** (`SenaiColors.White` / `WhiteMuted`) — usado majoritariamente em textos

Todas as telas (Home, Carteirinha, Componentes Curriculares, Login) foram
ajustadas para usar essa paleta em vez de cores soltas (`MaterialTheme.colorScheme.primary`,
azul escuro hardcoded etc., que existiam na versão original).

## 3. Login

A tela de login foi **mantida como ideia/protótipo** em `feature/auth/presentation/LoginScreen.kt`,
mas **não faz mais parte do fluxo de navegação real** — o app agora abre direto
na Home (`Routes.Home` é o `startDestination`).

Dentro do protótipo de login, o campo que antes era "Email" agora é
**"Nome do Aluno"**.

## 4. Nome do Aluno na Carteirinha

Como o login não está mais no fluxo, o nome do aluno passou a ser exibido
diretamente na tela da Carteirinha (`CarteirinhaScreen.kt`), **no mesmo espaço
onde fica o QR code** — junto com curso, foto e QR code, tudo em um só lugar.
O parâmetro `nomeAluno` tem um valor padrão, mas pode futuramente vir de
qualquer fonte (preferências salvas, banco local, API) sem precisar alterar a UI.

## 5. Imagens (drawables)

Veja `res/drawable/LEIA-ME.md` — é necessário adicionar a logo do SENAI
(`senai_logo`) e a foto do aluno (`eu`, podendo usar um avatar padrão de
"sem foto de perfil" enquanto não há upload real).

## O que NÃO foi alterado

A estrutura de telas, a lógica de geração do QR code, o modelo de dados de
Unidade Curricular e o fluxo geral (Home → Carteirinha / Componentes) seguem
exatamente a mesma ideia da versão original — só foram reorganizados em
arquivos separados e com a paleta de cores ajustada.
