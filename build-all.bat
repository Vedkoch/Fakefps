@echo off
rem Builds every version and collects the jars in dist\
cd /d "%~dp0"
if not exist dist mkdir dist
for %%v in (1.21.11 26.1 26.1.2 26.2 26.3 26.4) do (
  pushd %%v
  call gradlew.bat build || (echo Build failed for %%v & popd & exit /b 1)
  popd
  for %%f in (%%v\build\libs\*.jar) do (echo %%~nf| findstr /e /c:"-sources" >nul || copy /y "%%f" dist\ >nul)
)
echo Done. Jars are in dist\
