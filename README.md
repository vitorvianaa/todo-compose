# Todo Compose ✅

> App Android de lista de tarefas, feito para praticar arquitetura e boas práticas no desenvolvimento mobile nativo.

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=flat&logo=kotlin&logoColor=white) ![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=flat&logo=jetpackcompose&logoColor=white) ![Android](https://img.shields.io/badge/Android-3DDC84?style=flat&logo=android&logoColor=white)

## Funcionalidades

- Criar, editar e excluir tarefas
- Marcar tarefas como concluídas
- Dados salvos localmente (funciona offline)

## Arquitetura

O app segue **MVVM** com separação em camadas e fluxo de eventos unidirecional:

```text
UI (Compose)  ──eventos──►  ViewModel  ──►  Repository  ──►  Room (SQLite)
     ▲                          │
     └────── estado (Flow) ─────┘
```

| Camada | Arquivos | Responsabilidade |
|---|---|---|
| `ui/feature` | `ListScreen`, `AddEditScreen` + ViewModels e Events | telas e estado de cada fluxo |
| `navigation` | `TodoNavHost` | navegação type-safe entre telas |
| `domain` | `Todo` | modelo de domínio |
| `data` | `TodoRepository`, `TodoDao`, `TodoEntity`, `TodoDataBase` | persistência com Room |

## Tecnologias

- **Jetpack Compose** + Material 3
- **Room** para persistência
- **Hilt** para injeção de dependência
- **Navigation Compose** com kotlinx.serialization
- **Coroutines / Flow** para estado reativo

## Como rodar

1. Abra o projeto no **Android Studio**.
2. Aguarde a sincronização do Gradle.
3. Rode no emulador ou num aparelho com Android.
