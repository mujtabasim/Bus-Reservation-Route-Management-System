# SmartBus desktop application

The JavaFX desktop client uses the existing `models`, `services`, `algorithms`, and
`datastructures` packages. It seeds four buses, passengers, routes, and tickets in
memory each time the app starts; those sample records are not persisted.

## Run on Windows

Requires JDK 21 and Maven. Download the **Binary zip archive** from the official
[Apache Maven download page](https://maven.apache.org/download.cgi) and extract it.
`run-smartbus.bat` automatically checks the Maven folder under your Downloads
directory, then checks `MAVEN_HOME` and PATH. Double-click the batch file to start
the app, or run it from PowerShell at the repository root:

```powershell
.\run-smartbus.bat
```

## Run without Maven

Install the JavaFX SDK for your platform and use its `lib` directory as the module
path. In PowerShell from the repository root:

```powershell
$javafx = "C:\path\to\javafx-sdk-21.0.2\lib"
$sources = Get-ChildItem .\src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
New-Item -ItemType Directory -Force .\out | Out-Null
javac --module-path $javafx --add-modules javafx.controls,javafx.fxml -d .\out $sources
New-Item -ItemType Directory -Force .\out\gui | Out-Null
Copy-Item .\src\gui\styles.css .\out\gui\styles.css
java --module-path $javafx --add-modules javafx.controls,javafx.fxml -cp .\out gui.SmartBusApp
```

`javafx.fxml` is included in the module list for convenience; the current UI is built
with JavaFX controls and does not load FXML files.
