@REM ----------------------------------------------------------------------------
@REM Licensed to the Apache Software Foundation (ASF) under one
@REM or more contributor license agreements.  See the NOTICE file
@REM distributed with this work for additional information
@REM regarding copyright ownership.  The ASF licenses this file
@REM to you under the Apache License, Version 2.0 (the
@REM "License"); you may not use this file except in compliance
@REM with the License.  You may obtain a copy of the License at
@REM
@REM    http://www.apache.org/licenses/LICENSE-2.0
@REM
@REM Unless required by applicable law or agreed to in writing,
@REM software distributed under the License is distributed on an
@REM "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
@REM KIND, either express or implied.  See the License for the
@REM specific language governing permissions and limitations
@REM under the License.
@REM ----------------------------------------------------------------------------

@REM ----------------------------------------------------------------------------
@REM Maven Start Up Batch script
@REM
@REM Required ENV vars:
@REM JAVA_HOME - location of a JDK home dir
@REM
@REM Optional ENV vars
@REM M2_HOME - location of maven2's installed home (default is your user install directory)
@REM MAVEN_BATCH_ECHO - set to 'on' to enable the echoing of the batch commands
@REM MAVEN_BATCH_PAUSE - set to 'on' to wait for a keystroke before ending
@REM MAVEN_OPTS - parameters passed to the Java VM when running Maven
@REM     e.g. to debug Maven itself, use
@REM set MAVEN_OPTS=-Xdebug -Xrunjdwp:transport=dt_socket,server=y,suspend=y,address=8000
@REM MAVEN_SKIP_RC - flag to disable loading of mavenrc files
@REM

@setlocal

set ERROR_CODE=0

@REM To isolate internal variables from possible post scripts, we use another setlocal
@setlocal

@REM ==== START VALIDATION ====
if not "%JAVA_HOME%" == "" goto OkJHome

echo.
echo Error: JAVA_HOME not found in your environment. >&2
echo Please set the JAVA_HOME variable in your environment to match the >&2
echo location of your Java installation. >&2
echo.
goto error

:OkJHome
if exist "%JAVA_HOME%\bin\java.exe" goto init

echo.
echo Error: JAVA_HOME is set to an invalid directory. >&2
echo JAVA_HOME = "%JAVA_HOME%" >&2
echo Please set the JAVA_HOME variable in your environment to match the >&2
echo location of your Java installation. >&2
echo.
goto error

@REM ==== END VALIDATION ====

:init

@REM Find the project basedir, i.e. the directory that contains the folder ".mvn".
@REM Fallback to current working directory if not found.

set MAVEN_PROJECTBASEDIR=%MAVEN_BASEDIR%
IF "%MAVEN_PROJECTBASEDIR%"=="" (
	set MAVEN_PROJECTBASEDIR=%CD%
)

@REM

if "%MAVEN_SKIP_RC%" == "" goto runRc
@REM skip the rc file
goto skipRc
:runRc
@REM check for post script, e.g. after.cmd
if exist "%MAVEN_PROJECTBASEDIR%\maven_postinstall.cmd" call "%MAVEN_PROJECTBASEDIR%\maven_postinstall.cmd"
:skipRc

@REM pause the script if MAVEN_BATCH_PAUSE is set to 'on'
if "%MAVEN_BATCH_PAUSE%"=="on" goto pauseExecution

:resumeExecution
@setlocal enabledelayedexpansion
for /F "usebackq delims== tokens=*" %%A in ('findstr /b /v "#" "%MAVEN_PROJECTBASEDIR%\.mvn\maven.config"') do set MAVEN_CONFIG=!MAVEN_CONFIG! %%A
@endlocal & set MAVEN_CONFIG=%MAVEN_CONFIG%

set MAVEN_JAVA_EXE="%JAVA_HOME%\bin\java.exe"

set WRAPPER_JAR="%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven-wrapper.jar"
set WRAPPER_LAUNCHER=org.apache.maven.wrapper.MavenWrapperMain

set DOWNLOAD_URL="https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.1.0/maven-wrapper-3.1.0.jar"

for /F "tokens=1,2 delims==" %%A in ("%MAVEN_CONFIG%") do (
	if "%%A"=="wrapperUrl" (
		set DOWNLOAD_URL=%%B
	)
)

@REM Extension to allow automatically downloading the maven-wrapper.jar from Maven-central
@REM This allows using the maven wrapper in projects that prohibit checking in binary data.
if exist %WRAPPER_JAR% (
    if "%MVNW_VERBOSE%" == "true" (
        echo Found %WRAPPER_JAR%
    )
) else (
    if not "%MVNW_REPOURL%" == "" (
        set DOWNLOAD_URL="%MVNW_REPOURL%/org/apache/maven/wrapper/maven-wrapper/3.1.0/maven-wrapper-3.1.0.jar"
    )
    if "%MVNW_VERBOSE%" == "true" (
        echo Couldn't find %WRAPPER_JAR%, downloading it ...
        echo Downloading from: %DOWNLOAD_URL%
    )

    powershell -Command "&{"^
		"$webclient = new-object System.Net.WebClient;"^
		"if (-not ([string]::IsNullOrEmpty('%MVNW_USERNAME%') -and [string]::IsNullOrEmpty('%MVNW_PASSWORD%'))) {"^
		"$webclient.Credentials = new-object System.Net.NetworkCredential('%MVNW_USERNAME%', '%MVNW_PASSWORD%');"^
		"}"^
		"[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; $webclient.DownloadFile('%DOWNLOAD_URL%', '%WRAPPER_JAR%')"^
		"}"
    if "%ERRORLEVEL%" == "0" (
        if "%MVNW_VERBOSE%" == "true" (
            echo Finished downloading %WRAPPER_JAR%
        )
    ) else (
        echo Error downloading %WRAPPER_JAR%
        echo.
        echo Please download the file in the link below and save it under the .mvn\wrapper folder:
        echo - URL: %DOWNLOAD_URL%
        echo.
        echo or if using curl:
        echo for /f %%%%i in ('cd .mvn\wrapper ^& curl -O %DOWNLOAD_URL%') do exit %%%%i
        echo.
        echo Please refer to the download page https://maven.apache.org/download.cgi for more details.
        echo.
        goto error
    )
)
@REM End of extension

@REM Provide a "standardized" way to retrieve the CLI args that will
@REM work with both Windows and non-Windows executions.
if ERRORLEVEL 1 goto error
goto skipErrorFile

:skipErrorFile
@REM Fallback to using the .cmd file if we don't have a good java executable.
if not exist "%JAVA_HOME%\bin\java.exe" goto noJavaHome

if "%MAVEN_PROJECTBASEDIR%"=="" (
	set MAVEN_PROJECTBASEDIR=%CD%
)

if exist "%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven.properties" (
    for /f "delims=" %%i in ("%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven.properties") do set %%i
)

set MAVEN_JAVA_EXE=%JAVA_HOME%\bin\java.exe

goto runM2

:noJavaHome
echo.
echo Error: JAVA_HOME environment variable is not set and no Java executable could be found in PATH. >&2
echo Please set the JAVA_HOME variable in your environment to match the location of your Java installation. >&2
echo.
goto error

@REM ==== START RUN ====
:runM2
@REM Encode arguments
setlocal
for /F "tokens=*" %%a in ('findstr /v "^@echo off$" ^"%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven.properties"') do (
    echo %%a
)

cd /d "%MAVEN_PROJECTBASEDIR%"

@REM check if mvn exists
where mvn >nul 2>nul
if %ERRORLEVEL% == 0 (
    call mvn %*
) else (
    echo Maven is not in your PATH. Please install Maven or add it to your PATH.
    exit /b 1
)

goto end

:error
set ERROR_CODE=1

:end
@endlocal & exit /b %ERROR_CODE%
