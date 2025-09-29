# Rick and Morty KMP App 🛸

A modern **Kotlin Multiplatform** application showcasing the Rick and Morty universe, built with **Compose Multiplatform** and following **Clean Architecture** principles.

<div align="center">

![Kotlin](https://img.shields.io/badge/Kotlin-2.2.20-7F52FF?style=flat&logo=kotlin)
![Compose Multiplatform](https://img.shields.io/badge/Compose%20Multiplatform-1.9.0-4285F4?style=flat&logo=jetpackcompose)
![Platforms](https://img.shields.io/badge/Platforms-Android%20%7C%20iOS-green?style=flat)
![License](https://img.shields.io/badge/License-MIT-blue?style=flat)

</div>

## ✨ Features

- 📱 **Cross-platform**: Runs natively on Android and iOS
- 🎨 **Modern UI**: Material Design 3 with beautiful character cards
- 🏗️ **Clean Architecture**: Organized in data/domain/presentation layers
- 🔄 **Reactive**: StateFlow-based MVVM pattern
- 🌐 **Networking**: Ktor client with robust error handling
- 🖼️ **Image Loading**: Coil 3 for efficient image caching
- 🧪 **Testing**: Unit tests with KMP-compatible fake repositories
- 🎯 **Type Safety**: Result<T> wrapper for error handling
- 🧭 **Navigation**: Type-safe Compose Navigation

## 🏗️ Architecture

### Clean Architecture Layers

```
📦 Rick and Morty App
├── 🎨 presentation/          # UI Layer (Compose, ViewModels)
│   ├── character/
│   │   ├── view/             # Composable screens
│   │   ├── viewmodel/        # StateFlow-based ViewModels
│   │   ├── uistate/          # UI state wrappers
│   │   └── router/           # Type-safe navigation
│   └── common/
│       ├── di/               # Dependency injection
│       ├── view/component/   # Reusable UI components
│       └── util/             # UI utilities & dimensions
├── 🔧 domain/                # Business Logic Layer
│   ├── character/
│   │   ├── model/            # Domain models
│   │   ├── repository/       # Repository interfaces
│   │   └── usecase/          # Business logic
│   └── common/
│       ├── exception/        # Domain exceptions
│       └── util/             # Result<T> wrapper
└── 💾 data/                  # Data Layer
    ├── character/
    │   ├── dto/              # API response models
    │   ├── mapper/           # Data ↔ Domain mappers
    │   ├── repository/       # Repository implementations
    │   └── client/           # API endpoints
    └── common/
        ├── client/           # HTTP client configuration
        └── util/             # JSON serialization
```

### Tech Stack

| Category | Technology |
|----------|------------|
| **Language** | Kotlin 2.2.20 |
| **UI Framework** | Compose Multiplatform 1.9.0 |
| **Networking** | Ktor 3.3.0 |
| **DI** | Koin 4.1.1 |
| **Image Loading** | Coil 3.3.0 |
| **Serialization** | Kotlinx Serialization |
| **Testing** | Kotlin Test + Coroutines Test |

## 🚀 Getting Started

### Prerequisites

- **Android Studio** Arctic Fox or newer
- **Xcode** 15+ (for iOS development)
- **JDK** 11 or higher
- **Kotlin** 2.2.20+

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/FelipeVelasquez1802/rickandmortyapp.git
   cd rickandmortyapp
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an existing project"
   - Navigate to the cloned repository

### 🤖 Running on Android

**Option 1: Android Studio**
- Select the `composeApp` configuration
- Click the "Run" button or press `Ctrl+R`

**Option 2: Command Line**
```bash
# Debug build
./gradlew :composeApp:assembleDebug

# Install on connected device
./gradlew :composeApp:installDebug
```

### 🍎 Running on iOS

**Option 1: Android Studio (Recommended)**
- Select the `iosApp` configuration
- Click the "Run" button

**Option 2: Xcode**
- Open `iosApp/iosApp.xcodeproj` in Xcode
- Select your target device or simulator
- Press `Cmd+R` to build and run

## 🧪 Testing

Run the comprehensive test suite:

```bash
# Run all tests
./gradlew test

# Run specific test
./gradlew :composeApp:testDebugUnitTest
```

### Test Coverage

- ✅ **Domain Layer**: Use Cases, Result wrapper, Models
- ✅ **Repository**: Fake implementations for KMP compatibility
- ✅ **Error Handling**: Network, parsing, and domain exceptions

## 🔄 Error Handling

The app implements a robust error handling system:

```kotlin
sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val exception: Throwable) : Result<Nothing>()
    data object Loading : Result<Nothing>()
}
```

**Specific Exception Types:**
- `NetworkException` - Connection/timeout errors
- `NotFoundException` - 404 responses
- `ParseException` - JSON parsing failures
- `ServerException` - 5xx server errors

## 🎯 Key Features Implementation

### 🌐 API Integration
- **Rick and Morty API**: https://rickandmortyapi.com/
- **Fallback Strategy**: Mock data when API fails
- **Error Recovery**: Automatic retry mechanisms

### 🎨 UI Components
- **Material Design 3**: Modern, accessible design
- **Status Chips**: Visual character status indicators
- **Hero Images**: Large, prominent character photos
- **Smooth Animations**: Fade and slide transitions

## 🤝 Contributing

1. **Fork** the repository
2. **Create** a feature branch (`git checkout -b feature/amazing-feature`)
3. **Commit** your changes (`git commit -m 'feat: add amazing feature'`)
4. **Push** to the branch (`git push origin feature/amazing-feature`)
5. **Open** a Pull Request

### Commit Convention

This project follows [Conventional Commits](https://www.conventionalcommits.org/):

```bash
feat: add new feature
fix: bug fix
docs: documentation changes
style: formatting changes
refactor: code refactoring
test: adding tests
chore: maintenance tasks
```

## 📄 License

This project is licensed under the **MIT License** - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- **Rick and Morty API** for providing the awesome API
- **JetBrains** for Kotlin Multiplatform and Compose Multiplatform
- **Adult Swim** for creating Rick and Morty

## 📞 Contact

**Your Name** - Felipe Velásquez - pipeandres1010@gmail.com

**Project Link**: [https://github.com/FelipeVelasquez1802/rickandmortyapp.git](https://github.com/FelipeVelasquez1802/rickandmortyapp.git)

---

<div align="center">

**Made with ❤️ using Kotlin Multiplatform**

</div>