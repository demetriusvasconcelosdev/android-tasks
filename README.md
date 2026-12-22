# TaskList

Create, complete and delete offline tasks with persistent Android storage.

## Run locally

Open this directory in Android Studio with JDK 17, Gradle 8.11.1 and Android SDK 35. Sync the project and run the app module on API 26 or later.

Changes are written to private app preferences.

## Project structure

The Android activity owns the screen and events. TaskList lives in the domain package and isolates business behavior.

## Verification

Compile the app module with SDK 35 and exercise the screen on a device or emulator.

<!-- fluxo -->
## Fluxo da aplicação

Adicione duas tarefas e marque a primeira como concluída. Cada tarefa pode ser removida separadamente e a lista é salva nas preferências do dispositivo.

_Capturas da Activity com Robolectric em modo gráfico nativo, API 34._

| Lista inicial | Duas tarefas com a primeira concluída |
| --- | --- |
| <img src="docs/fluxo/1.png" width="310" alt="Lista inicial"> | <img src="docs/fluxo/2.png" width="310" alt="Duas tarefas com a primeira concluída"> |
<!-- /fluxo -->
