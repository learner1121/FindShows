# FindShows
FindShows is an Android application that fetches movies and TV show data using the WatchMode API and presents it through a modern, responsive UI built with Jetpack Compose. The app follows MVVM architecture, performs efficient network calls using Retrofit and Coroutines, and handles loading, error, and offline states gracefully through proper UI state management, ensuring a smooth and reliable user experience.

## FindShows – Movie & TV Show App

### Tech Stack
[Kotlin](https://kotlinlang.org/docs/home.html) ·
[Jetpack Compose](https://developer.android.com/jetpack/compose) ·
[MVVM](https://developer.android.com/topic/architecture) ·
[Retrofit](https://square.github.io/retrofit/) ·
[Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) ·
[Hilt](https://developer.android.com/training/dependency-injection/hilt-android)

##Project Screenshorts
### Home – Movies
<img width="300"  alt="Screenshot_20260113_012245" src="https://github.com/user-attachments/assets/f88071c9-9f66-41ba-a7a6-81a76914d3ec" />


### Home – TV Shows
<img width="300" height="2400" alt="Screenshot_20260113_012401" src="https://github.com/user-attachments/assets/9a4d092d-3f65-4eae-9e9c-61af4057499a" />


### Details Screen
<img width="300" alt="Screenshot_20260113_012401" src="https://github.com/user-attachments/assets/6895527a-ce26-45c3-865a-2e683497b646" />


### Offline / Error State
<img width="300"  alt="Screenshot_20260113_153240" src="https://github.com/user-attachments/assets/08467438-9ef5-46d7-90a5-a1ac0dbe8c5b" />


### Features
- Movie & TV show listing
- Parallel API calls
- Shimmer loading
- Error handling (no app crash when offline)
- Details screen

### Architecture
MVVM (UI → ViewModel → Repository → API)



