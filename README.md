# Copa App Android

Aplicativo Android desenvolvido em Kotlin para acompanhar as partidas da Copa 2022.  
O projeto utiliza **Clean Architecture**, **Jetpack Compose**, **ViewModel**, **WorkManager** e **Notificações locais**.

---

## 📂 Estrutura do Projeto

- **domain/**  
  - Casos de uso (Use Cases)  
    - `GetMatchesUseCase.kt`  
    - `EnableNotificationUseCase.kt`  
    - `DisableNotificationUseCase.kt`

- **app/src/main/kotlin/me/dio/copa/catar/ui/**  
  - `MainActivity.kt` → Activity principal  
  - `MainViewModel.kt` → Orquestra lógica de negócios e estados da UI  
  - `MainScreen.kt` → Tela construída com Jetpack Compose

- **notification-scheduler/**  
  - `MatchNotificationWorker.kt` → Worker responsável por disparar notificações locais

---

## ✅ Funcionalidades Implementadas

1. **Buscar Partidas**  
   - Caso de uso `GetMatchesUseCase` que consulta o repositório de partidas.

2. **Gerenciar Notificações**  
   - `EnableNotificationUseCase` para habilitar notificações periódicas.  
   - `DisableNotificationUseCase` para desabilitar notificações.

3. **ViewModel Principal**  
   - `MainViewModel` expõe estado da tela (`MainUiState`) e integra casos de uso.

4. **Interface com Jetpack Compose**  
   - `MainScreen` exibe lista de partidas e toggle para notificações.

5. **Integração Activity ↔ ViewModel**  
   - `MainActivity` observa estados do ViewModel e renderiza a UI.

6. **WorkManager**  
   - `MatchNotificationWorker` dispara notificações locais com ícone `ic_notification.xml`.

---

## 🚀 Como Executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/seuusuario/copa-app-android.git
   cd copa-app-android


2. Abra no Android Studio ou VS Code com extensões Kotlin/Gradle.

3. Certifique-se de ter o Android SDK configurado.

4. Execute o app em um emulador ou dispositivo físico:

./gradlew installDebug


### 🔔 Notificações

- O app cria um canal de notificações (matches_channel).

- Ícone usado: res/drawable/ic_notification.xml.

- Permissão necessária em Android 13+:

<uses-permission android:name="android.permission.POST_NOTIFICATIONS" />


### 📌 Próximos Passos

- Implementar repositório real de partidas (API ou banco local).

- Melhorar UI com Material Design 3.

- Adicionar testes unitários para casos de uso e ViewModel.

- Internacionalização (i18n) para múltiplos idiomas.