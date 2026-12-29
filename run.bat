@echo off
setlocal
where java >nul 2>nul || (echo Java is required.& exit /b 1)
set "JAVA_HOME=C:\Program Files\Android\Android Studio\jbr"
if not exist "%JAVA_HOME%\bin\java.exe" (echo Android Studio Java 17 was not found.& exit /b 1)
set "ANDROID_HOME=%LOCALAPPDATA%\Android\Sdk"
if not exist "%ANDROID_HOME%\platform-tools\adb.exe" (echo Android SDK not found at %ANDROID_HOME%.& exit /b 1)
if not exist "gradlew.bat" (echo Gradle wrapper is missing. Open this project in Android Studio once to generate it, or install Gradle 8.7+ and run: gradle wrapper --gradle-version 8.7& exit /b 1)
call gradlew.bat :app:testDebugUnitTest :app:assembleDebug
if errorlevel 1 (echo Build failed.& exit /b 1)
if not exist dist mkdir dist
copy /Y app\build\outputs\apk\debug\app-debug.apk dist\FocusCircle.apk >nul
echo APK: %CD%\dist\FocusCircle.apk
