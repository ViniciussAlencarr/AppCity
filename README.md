# 🏙️ City Explorer: Adaptive UI & Clean Architecture

![Kotlin](https://img.shields.io/badge/kotlin-%237F52FF.svg?style=for-the-badge&logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=android&logoColor=white)

Uma Prova de Conceito (PoC) desenvolvida para demonstrar a implementação de **Canonical Layouts** e **UI Adaptativa** no ecossistema Android moderno. O aplicativo ajusta sua interface de forma fluida para suportar smartphones, foldables e tablets, garantindo uma experiência de usuário consistente e ergonômica independente do formato do dispositivo.

## 🎥 Demonstração

https://github.com/user-attachments/assets/fe605041-107a-4594-a8e1-1c8a16509169

## ✨ Principais Funcionalidades de UI/UX

* **Transição Ergonômica de Navegação:** Alternância automática entre `Bottom Navigation` (em telas compactas) e `Navigation Rail` lateral (em telas expandidas).
* **Padrão List-Detail:** Otimização do espaço em tablets e foldables, exibindo a lista de recomendações e os detalhes da cidade simultaneamente, eliminando navegações de tela desnecessárias.
* **Grid Layout Dinâmico:** Redimensionamento inteligente dos cards de conteúdo baseado na largura disponível da tela (Window Size Classes).

## 🏗️ Arquitetura e Decisões Técnicas

Apesar do foco visual, este projeto foi estruturado seguindo rigorosamente os princípios do **Modern Android Development (MAD)** e **Clean Architecture**, visando escalabilidade, testabilidade e separação clara de responsabilidades. 

O projeto adota o padrão **MVVM (Model-View-ViewModel)** com um fluxo de dados unidirecional (UDF).

### 1. Camada de Apresentação (UI Layer)
* **Jetpack Compose:** Utilizado para toda a construção declarativa da interface.
* **State Management:** Gerenciamento reativo de estado utilizando `StateFlow` e `MutableStateFlow` (`RecommendationDetailsUiState`), garantindo que a UI reaja instantaneamente às mudanças da camada de negócio.
* **Navigation:** Navegação declarativa com `navigation-compose` e integração com Hilt para injeção de dependências por rota.

### 2. Camada de Domínio (Domain Layer)
* Isolamento da lógica de negócio através de **Use Cases** (ex: `GetRecommendationByIdUseCase`), mantendo os ViewModels enxutos e focados apenas na orquestração do estado da tela.
* Modelagem de entidades puras, independentes de frameworks externos.

### 3. Camada de Dados (Data Layer)
* **Room Database:** Configurado para atuar como *Single Source of Truth* (Fonte Única de Verdade), suportando a persistência local dos dados.
* **Repository Pattern:** Abstração da origem dos dados, fornecendo uma interface limpa para a camada de domínio consumir as informações de forma reativa e segura.

### 4. Core Tech Stack
* **Hilt:** Injeção de Dependência (DI) nativa e otimizada para o ciclo de vida do Android.
* **Kotlin Coroutines & Flow:** Execução de operações assíncronas seguras fora da thread principal, essenciais para as chamadas de banco de dados e fluidez da UI.
* **SavedStateHandle:** Sobrevivência de estado a reconstruções de processo pelo sistema operacional, garantindo resiliência.

## 🚀 Como Executar

1. Clone este repositório:
   `git clone https://github.com/SEU_USUARIO/SEU_REPOSITORIO.git`
2. Abra o projeto no **Android Studio**.
3. Aguarde o *Gradle Sync* finalizar.
4. Execute o aplicativo em um emulador ou dispositivo físico (recomenda-se testar com emuladores de Foldables ou Tablets para visualizar a UI Adaptativa).

---
*Desenvolvido com foco em qualidade de engenharia e experiência de usuário.*
