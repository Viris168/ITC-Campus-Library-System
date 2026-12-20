@REM Licensed to the Apache Software Foundation (ASF) under one
@REM or more contributor license agreements.  See the NOTICE file
@REM distributed with this work for additional information
@REM regarding copyright ownership.  The ASF licenses this file
@REM to you under the Apache License, Version 2.0 (the
@REM "License"); you may not use this file except in compliance
@REM with the License.  You may obtain a copy of the License at
@REM
@REM   https://www.apache.org/licenses/LICENSE-2.0
@REM
@REM Apache Maven Wrapper startup script for Windows (only-script)

@echo off
setlocal

set "MAVEN_PROJECTBASEDIR=%~dp0"
if "%MAVEN_PROJECTBASEDIR:~-1%"=="\" set "MAVEN_PROJECTBASEDIR=%MAVEN_PROJECTBASEDIR:~0,-1%"

for /f "usebackq delims=" %%M in (`powershell -NoProfile -ExecutionPolicy Bypass -Command "$ErrorActionPreference='Stop'; $p=Join-Path $env:MAVEN_PROJECTBASEDIR '.mvn\wrapper\maven-wrapper.properties'; $u=((Get-Content $p | Where-Object {$_ -match '^distributionUrl='} | Select-Object -First 1) -replace '^distributionUrl=','' -replace '\\:',':').Trim(); $fn=($u -split '/')[-1]; $mn=$fn -replace '(-bin)?\.(zip|tar\.gz)$',''; $h=([System.Security.Cryptography.SHA256]::Create().ComputeHash([System.Text.Encoding]::UTF8.GetBytes($u)) | ForEach-Object {$_.ToString('x2')}) -join ''; $m2=if($env:MAVEN_USER_HOME){$env:MAVEN_USER_HOME}else{Join-Path $HOME '.m2'}; $d=Join-Path $m2 \"wrapper\dists\$mn\$h\"; if(-not (Test-Path (Join-Path $d 'bin\mvn.cmd')) -and -not (Test-Path (Join-Path $d \"$mn\bin\mvn.cmd\"))){ New-Item -ItemType Directory -Force -Path $d | Out-Null; $z=Join-Path ([IO.Path]::GetTempPath()) \"$h-$fn\"; $x=Join-Path ([IO.Path]::GetTempPath()) \"$h-x\"; Invoke-WebRequest -Uri $u -OutFile $z; Expand-Archive -Path $z -DestinationPath $x -Force; Get-ChildItem (Join-Path $x $mn) -Force | Move-Item -Destination $d -Force; Remove-Item $z,$x -Recurse -Force -ErrorAction SilentlyContinue }; if(Test-Path (Join-Path $d 'bin\mvn.cmd')){ Join-Path $d 'bin\mvn.cmd' } else { Join-Path $d \"$mn\bin\mvn.cmd\" }"`) do set "MVN_CMD=%%M"

if not defined MVN_CMD (
  echo Error: Failed to resolve Maven binary from .mvn\wrapper\maven-wrapper.properties 1>&2
  exit /b 1
)

call "%MVN_CMD%" %*
exit /b %ERRORLEVEL%
