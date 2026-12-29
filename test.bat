@echo off
setlocal
set "JAVA_HOME=C:\Program Files\Android\Android Studio\jbr"
if not exist gradlew.bat (echo Gradle wrapper is missing.& exit /b 1)
call gradlew.bat :app:testDebugUnitTest
