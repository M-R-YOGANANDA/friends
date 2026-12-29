@echo off
setlocal
set "ANDROID_HOME=%LOCALAPPDATA%\Android\Sdk"
set "ADB=%ANDROID_HOME%\platform-tools\adb.exe"
if not exist "%ADB%" (echo Android SDK ADB not found.& exit /b 1)
for /f "skip=1 tokens=1,2" %%a in ('"%ADB%" devices') do if "%%b"=="device" set /a COUNT+=1 & set "SERIAL=%%a"
if not defined COUNT (echo No authorized Android device found. Enable USB debugging and authorize this computer.& exit /b 1)
if %COUNT% GTR 1 (echo Multiple devices found. Disconnect all but one and retry.& exit /b 1)
if not exist dist\FocusCircle.apk (echo dist\FocusCircle.apk is missing. Run run.bat first.& exit /b 1)
"%ADB%" -s %SERIAL% install -r dist\FocusCircle.apk
