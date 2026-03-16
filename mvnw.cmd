@REM ----------------------------------------------------------------------------
@REM Maven Wrapper Startup Script for Windows
@REM ----------------------------------------------------------------------------
@echo off
setlocal

set BASE_DIR=%~dp0

set WRAPPER_JAR=%BASE_DIR%\.mvn\wrapper\maven-wrapper.jar

if not exist "%WRAPPER_JAR%" (
  echo Baixando Maven Wrapper...
  if "%JAVA_HOME%"=="" (
    set JAVA_EXE=java
    set JAVAC_EXE=javac
  ) else (
    set JAVA_EXE=%JAVA_HOME%\bin\java.exe
    set JAVAC_EXE=%JAVA_HOME%\bin\javac.exe
  )

  "%JAVAC_EXE%" "%BASE_DIR%\.mvn\wrapper\MavenWrapperDownloader.java"
  if errorlevel 1 (
    echo Falha ao compilar MavenWrapperDownloader.java. Verifique o JDK.
    exit /b 1
  )

  "%JAVA_EXE%" -cp "%BASE_DIR%\.mvn\wrapper" MavenWrapperDownloader "%BASE_DIR%"
  if errorlevel 1 (
    echo Falha ao baixar maven-wrapper.jar
    exit /b 1
  )
)

if "%JAVA_HOME%"=="" (
  set JAVA_EXE=java
) else (
  set JAVA_EXE=%JAVA_HOME%\bin\java.exe
)

"%JAVA_EXE%" -classpath "%WRAPPER_JAR%" -Dmaven.multiModuleProjectDirectory="%BASE_DIR%" org.apache.maven.wrapper.MavenWrapperMain %*
