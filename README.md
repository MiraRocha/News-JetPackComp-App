# NewsApp - Guia de Estudo Android (MVVM + Retrofit + Compose)

Este projeto é uma aplicação Android nativa desenvolvida para fins de aprendizagem, focada no consumo de APIs REST e na implementação da arquitetura recomendada pela Google.

## 🚀 Tecnologias Utilizadas

- **[Kotlin](https://kotlinlang.org/)**: Linguagem de programação oficial para Android.
- **[Jetpack Compose](https://developer.android.com/jetpack/compose)**: Toolkit moderno para construir UI nativa declarativa.
- **[Retrofit](https://square.github.io/retrofit/)**: Cliente HTTP type-safe para interagir com APIs.
- **[Gson](https://github.com/google/gson)**: Conversor para transformar JSON em objetos Kotlin.
- **[Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)**: Para chamadas assíncronas (Network) sem bloquear a UI thread.
- **[ViewModel & LiveData](https://developer.android.com/topic/libraries/architecture/viewmodel)**: Gestão de estado e ciclo de vida.

---

## 🏗️ Arquitetura (MVVM)

O projeto segue o padrão **MVVM (Model-View-ViewModel)** para garantir a separação de responsabilidades:

1.  **Model**: Representa os dados (`Post.kt`).
2.  **Remote Data Source**: O Retrofit configura a ligação à API (`RetrofitInstance.kt` e `ApiService.kt`).
3.  **Repository**: Atua como mediador entre a fonte de dados e o ViewModel (`PostRepository.kt`).
4.  **ViewModel**: Gere o estado da UI e comunica com o repositório utilizando Coroutines (`PostViewModel.kt`).
5.  **View (UI)**: Componentes Compose que reagem às alterações de estado (`PostScreen.kt`, `PostList.kt`).

---

## 📝 Conceitos Chave para Estudo

### 1. Retrofit & API Service
A interface `ApiService` define os *endpoints*. Utilizamos a anotação `@GET("posts")` e funções `suspend` para que a rede seja consultada de forma assíncrona.

### 2. O Padrão Singleton
No `RetrofitInstance`, utilizamos um `object` (Singleton em Kotlin) e `by lazy`. Isto garante que o objeto Retrofit só é criado quando for necessário e apenas uma vez durante a execução da app.

### 3. Gestão de Cores no Compose
Ao contrário do sistema antigo de Views, no Compose as cores devem ser do tipo `androidx.compose.ui.graphics.Color`. Se gerares cores aleatórias, deves usar valores `Float` (0.0f a 1.0f) para os canais RGB.

### 4. Listas Eficientes com LazyColumn
Para mostrar os posts, usamos o `LazyColumn`, que é o equivalente ao antigo `RecyclerView`. Ele apenas renderiza os itens que estão visíveis no ecrã, otimizando a performance e memória.

---

## 🛠️ Como Configurar

1.  **Permissões**: Verifica sempre se o `INTERNET` está declarado no `AndroidManifest.xml`.
2.  **Dependências**: O ficheiro `build.gradle.kts` deve conter as bibliotecas do Retrofit, Gson e as extensões do Lifecycle para Compose.
3.  **SDK Version**: Este projeto foi configurado para compilar com o **Android SDK 36**.

---

## 📖 Endpoints Utilizados
A API utilizada para este estudo é a [JSONPlaceholder](https://jsonplaceholder.typicode.com/):
- `GET /posts`: Retorna uma lista de posts.

<img width="462" height="932" alt="Captura de ecrã 2026-04-15 152057" src="https://github.com/user-attachments/assets/3ecd7369-0c57-48b7-a599-76d3d5e30753" />

