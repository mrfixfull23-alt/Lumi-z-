# Lumi-z - Premium Android Video Editing

A professional-grade native Android video and photo editing application combining VN Video Editor precision with CapCut's creative features.

## 🎬 Features

### Professional Editing
- Unlimited multi-track timeline (video, audio, text, stickers, effects)
- Frame-accurate trimming, splitting, speed ramping with curves
- Keyframing and non-destructive editing
- Chroma key, masks, blending modes, color grading
- Advanced text, stickers, GIFs, drawing tools

### Creative & AI
- On-device auto-captions with animated styles
- One-tap background removal & subject tracking
- Beat detection & auto-sync cuts/transitions
- Smart auto-reframe and text-to-speech
- Rich template library and effects

### Audio Tools
- Waveform trimming and keyframing
- Audio ducking and voice changer
- Royalty-free music & sound effects library

### Media Export
- Up to 4K resolution support
- Multiple format options
- Customizable quality settings

## 🏗️ Architecture

### Tech Stack
- **Language**: Kotlin
- **UI**: Jetpack Compose with Material3
- **Media**: Media3 (ExoPlayer + Transformer)
- **Database**: Room with Coroutines
- **DI**: Hilt
- **ML**: ML Kit & TensorFlow Lite
- **Graphics**: OpenGL ES / GPU shaders

### Project Structure
```
app/
├── src/main/
│   ├── kotlin/com/lumiz/editor/
│   │   ├── MainActivity.kt
│   │   ├── data/
│   │   │   ├── database/
│   │   │   │   ├── AppDatabase.kt
│   │   │   │   ├── dao/
│   │   │   │   ├── entity/
│   │   │   │   └── converters/
│   │   │   └── repository/
│   │   ├── di/
│   │   └── ui/
│   │       ├── theme/
│   │       ├── components/
│   │       ├── screens/
│   │       └── navigation/
│   └── res/
└── build.gradle.kts
```

## 🚀 Getting Started

### Prerequisites
- Android Studio Flamingo or later
- Android SDK 34
- Kotlin 1.9.20
- Java 8+

### Build
```bash
# Clone repository
git clone https://github.com/mrfixfull23-alt/Lumi-z-.git
cd Lumi-z-

# Build with Gradle
./gradlew build

# Run on emulator/device
./gradlew installDebug
```

## 📁 Database Schema

### Projects
- id (PK)
- name, description
- thumbnail path
- duration, resolution (width x height)
- fps, timestamps
- archived flag

### Timeline Items
- id (PK)
- projectId (FK)
- type (VIDEO, AUDIO, TEXT, STICKER, EFFECT)
- file path, track index
- timing (start, duration)
- speed, volume, opacity
- blend mode, properties (JSON)

## 🎨 Design System

### Colors
- **Base**: #0B0B0F (dark surface)
- **Accent**: Violet (#8B5CF6) → Cyan (#06B6D4) gradient
- **Surfaces**: Glassmorphism with semi-transparent overlays
- **Typography**: Hierarchy with semantic weight

### Components
- Glassmorphism panels with micro-animations
- Gradient buttons and interactive elements
- Material3 with custom dark theme
- Rich haptics throughout

## 📝 License

This project is proprietary and confidential.

## 👨‍💻 Development

### Key Flows
1. **Home Screen**: Project management, creation, deletion
2. **Editor**: Multi-track timeline, real-time preview
3. **Export**: Format selection, quality settings, background processing

### Navigation
- Home → Editor (by project ID)
- Editor → Export
- Templates (placeholder)

## 🔄 State Management
- ViewModel + StateFlow for reactive UI
- Repository pattern for data access
- Room for persistence
- Coroutines for async operations

---

**Status**: Under Active Development
