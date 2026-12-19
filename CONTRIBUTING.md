# Contributing

## Build and test

Use JDK 25 for Fabric 26.3. From the repository root in PowerShell, run

```powershell
cd 26.3
.\gradlew.bat clean build
```

The wrapper runs the configured tests and writes the mod JAR to `build/libs/` in the Gradle project.

The sample must be readable from the classpath. Generate test schematics in temporary directories. To run the optional large-file regression, set `SHHH_AXE_FIXTURES` to a directory containing both matching axe fixtures (`axe.litematic` and `axe.schem`, each with 23,578 cobblestone blocks).
