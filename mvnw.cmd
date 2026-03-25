@IF "%__MVNW_ARG0_NAME__%"=="" (SET "BASE_DIR=%~dp0") ELSE SET "BASE_DIR=%__MVNW_ARG0_NAME__%"
@SET MAVEN_PROJECTBASEDIR=%MAVEN_BASEDIR%
@IF NOT "%MAVEN_PROJECTBASEDIR%"=="" GOTO endDetectBaseDir
@SET EXEC_DIR=%CD%
@SET WDIR=%EXEC_DIR%
:findBaseDir
@IF EXIST "%WDIR%"/.mvn GOTO baseDirFound
@cd ..
@SET WDIR=%CD%
@IF NOT "%WDIR%"=="%EXEC_DIR%" GOTO findBaseDir
@SET MAVEN_PROJECTBASEDIR=%EXEC_DIR%
@GOTO endDetectBaseDir
:baseDirFound
@SET MAVEN_PROJECTBASEDIR=%WDIR%
:endDetectBaseDir
@CD /D %EXEC_DIR%
@SET WRAPPER_JAR="%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven-wrapper.jar"
@IF NOT "%JAVA_HOME%"=="" SET JAVA_CMD="%JAVA_HOME%\bin\java.exe"
@IF "%JAVA_HOME%"=="" SET JAVA_CMD=java
%JAVA_CMD% -classpath %WRAPPER_JAR% org.apache.maven.wrapper.MavenWrapperMain %*
