$ErrorActionPreference = "Continue"

function Compile-Module($name, $path, $cp, $srcDirs) {
    Write-Host "========================================"
    Write-Host "Compiling Module: $name"
    Write-Host "========================================"
    
    $fullPath = Resolve-Path (Join-Path "d:\from pen drive\java - Copy\DL BL PL MORE" $path)
    $classesDir = Join-Path $fullPath "build/classes/java/main"
    $distDir = Join-Path $fullPath "dist"
    $libsDir = Join-Path $fullPath "build/libs"
    
    # Create output directories
    New-Item -ItemType Directory -Force -Path $classesDir | Out-Null
    
    # Find all java files in srcDirs recursively
    $javaFiles = @()
    foreach ($srcDir in $srcDirs) {
        $resolvedSrc = Join-Path $fullPath $srcDir
        if (Test-Path $resolvedSrc) {
            $resolved = Get-ChildItem -Path $resolvedSrc -Filter *.java -Recurse | ForEach-Object { $_.FullName }
            $javaFiles += $resolved
        }
    }
    
    if ($javaFiles.Count -eq 0) {
        Write-Host "No java files found for $name"
        return
    }
    
    Write-Host "Found $($javaFiles.Count) java files."
    
    # Build classpath
    $classpathArg = @()
    if ($cp) {
        foreach ($cpItem in $cp) {
            # If item has wildcards/libs/*
            if ($cpItem.EndsWith("*")) {
                $dirPath = Resolve-Path (Join-Path $fullPath $cpItem.Substring(0, $cpItem.Length - 1))
                $classpathArg += "$dirPath\*"
            } else {
                $classpathArg += (Resolve-Path (Join-Path $fullPath $cpItem)).Path
            }
        }
    }
    
    $cmdArgs = @("-d", $classesDir, "-Xlint:unchecked", "-Xlint:deprecation")
    if ($classpathArg.Count -gt 0) {
        $cpString = $classpathArg -join ";"
        $cmdArgs += @("-classpath", $cpString)
    }
    $cmdArgs += $javaFiles
    
    $errorFile = [System.IO.Path]::GetTempFileName()
    try {
        # Run javac
        javac @cmdArgs 2>$errorFile
        $output = Get-Content $errorFile
        if ($output) {
            Write-Host "Compiler output:" -ForegroundColor Yellow
            $output | Out-String | Write-Host
        } else {
            Write-Host "Compilation successful!" -ForegroundColor Green
        }
        
        # Package jar if needed
        if ($name.EndsWith("_common")) {
            New-Item -ItemType Directory -Force -Path $distDir | Out-Null
            $jarName = if ($name.StartsWith("student")) { "hr-common.jar" } else { "hr-common.jar" }
            $jarPath = Join-Path $distDir $jarName
            jar cf $jarPath -C $classesDir .
            Write-Host "Packaged jar: $jarPath" -ForegroundColor Cyan
        }
        elseif ($name.EndsWith("_dl")) {
            New-Item -ItemType Directory -Force -Path $distDir | Out-Null
            $jarName = if ($name.StartsWith("student")) { "hr-dl-1.0.jar" } else { "hr-dl-1.0.jar" }
            $jarPath = Join-Path $distDir $jarName
            jar cf $jarPath -C $classesDir .
            Write-Host "Packaged jar: $jarPath" -ForegroundColor Cyan
        }
        elseif ($name -eq "db_dbdl") {
            New-Item -ItemType Directory -Force -Path $distDir | Out-Null
            $jarPath = Join-Path $distDir "hr-dbdl.jar"
            jar cf $jarPath -C $classesDir .
            Write-Host "Packaged jar: $jarPath" -ForegroundColor Cyan
        }
        elseif ($name.EndsWith("_bl")) {
            New-Item -ItemType Directory -Force -Path $libsDir | Out-Null
            $jarPath = Join-Path $libsDir "bl.jar"
            jar cf $jarPath -C $classesDir .
            Write-Host "Packaged jar: $jarPath" -ForegroundColor Cyan
        }
        elseif ($name.EndsWith("_netcommon")) {
            New-Item -ItemType Directory -Force -Path $libsDir | Out-Null
            $jarPath = Join-Path $libsDir "netcommon.jar"
            jar cf $jarPath -C $classesDir .
            Write-Host "Packaged jar: $jarPath" -ForegroundColor Cyan
        }
        elseif ($name.EndsWith("_netclient")) {
            New-Item -ItemType Directory -Force -Path $libsDir | Out-Null
            $jarPath = Join-Path $libsDir "netclient.jar"
            jar cf $jarPath -C $classesDir .
            Write-Host "Packaged jar: $jarPath" -ForegroundColor Cyan
        }
        elseif ($name.EndsWith("_netserver")) {
            New-Item -ItemType Directory -Force -Path $libsDir | Out-Null
            $jarPath = Join-Path $libsDir "netserver.jar"
            jar cf $jarPath -C $classesDir .
            Write-Host "Packaged jar: $jarPath" -ForegroundColor Cyan
        }
        elseif ($name.EndsWith("_proxybl")) {
            New-Item -ItemType Directory -Force -Path $libsDir | Out-Null
            $jarPath = Join-Path $libsDir "proxybl.jar"
            jar cf $jarPath -C $classesDir .
            Write-Host "Packaged jar: $jarPath" -ForegroundColor Cyan
        }
        elseif ($name.EndsWith("_hrserver")) {
            New-Item -ItemType Directory -Force -Path $libsDir | Out-Null
            $jarPath = Join-Path $libsDir "hrserver.jar"
            jar cf $jarPath -C $classesDir .
            Write-Host "Packaged jar: $jarPath" -ForegroundColor Cyan
        }
        elseif ($name.EndsWith("_pl")) {
            New-Item -ItemType Directory -Force -Path $libsDir | Out-Null
            $jarPath = Join-Path $libsDir "pl.jar"
            jar cf $jarPath -C $classesDir .
            
            # Update resources
            $resourcesDir = Join-Path $fullPath "src/main/resources"
            if (Test-Path $resourcesDir) {
                jar uf $jarPath -C $resourcesDir .
            }
            Write-Host "Packaged jar: $jarPath" -ForegroundColor Cyan
        }
    } finally {
        if (Test-Path $errorFile) { Remove-Item $errorFile }
    }
}

# 1. Compile Student Project Modules
Write-Host "--- BUILDING STUDENT HR APP ---" -ForegroundColor Magenta
Compile-Module "student_common" "studentjavaproject/hr/common" @() @("src")
Compile-Module "student_dl" "studentjavaproject/hr/dl" @("../common/dist/hr-common.jar") @("src", "testcases")
Compile-Module "student_bl" "studentjavaproject/hr/bl" @("../dl/dist/hr-dl-1.0.jar", "../common/dist/hr-common.jar") @("src", "testcases")
Compile-Module "student_pl" "studentjavaproject/hr/pl" @("../dl/dist/hr-dl-1.0.jar", "../bl/build/libs/bl.jar", "../common/dist/hr-common.jar", "libs/*") @("src/main/java")

# 2. Compile Database/Client-Server Project Modules
Write-Host "--- BUILDING DATABASE/NETWORK HR APP ---" -ForegroundColor Magenta
Compile-Module "db_common" "javaprojects/hr/common" @() @("src")
Compile-Module "db_dbdl" "javaprojects/hr/dbdl" @("../common/dist/hr-common.jar") @("src/main/java", "testcases")
Compile-Module "db_bl" "javaprojects/hr/bl" @("../dbdl/dist/hr-dbdl.jar", "../common/dist/hr-common.jar") @("src/main/java", "testcases")
Compile-Module "db_netcommon" "javaprojects/hr/netcommon" @("../common/dist/hr-common.jar") @("src/main/java")
Compile-Module "db_netclient" "javaprojects/hr/netclient" @("../netcommon/build/libs/netcommon.jar", "../common/dist/hr-common.jar") @("src/main/java")
Compile-Module "db_netserver" "javaprojects/hr/netserver" @("../netcommon/build/libs/netcommon.jar", "../common/dist/hr-common.jar") @("src/main/java")
Compile-Module "db_proxybl" "javaprojects/hr/proxybl" @("../common/dist/hr-common.jar", "../netcommon/build/libs/netcommon.jar", "../netclient/build/libs/netclient.jar") @("src/main/java")
Compile-Module "db_hrserver" "javaprojects/hr/hrserver" @("../netcommon/build/libs/netcommon.jar", "../netserver/build/libs/netserver.jar", "../bl/build/libs/bl.jar", "../common/dist/hr-common.jar") @("src/main/java")
Compile-Module "db_pl" "javaprojects/hr/pl" @("../proxybl/build/libs/proxybl.jar", "../common/dist/hr-common.jar", "../netcommon/build/libs/netcommon.jar", "../netclient/build/libs/netclient.jar", "libs/*") @("src/main/java")
