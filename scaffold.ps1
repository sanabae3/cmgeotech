# --- Auto-locate your Java package root (handles nested cmgeotech/cmgeotech) ---
$projectRoot = Resolve-Path "."
$candidates = @(
    (Join-Path $projectRoot 'src\main\java\com\dev\cmgeotech'),
    (Join-Path $projectRoot 'cmgeotech\src\main\java\com\dev\cmgeotech')
)

$javaDir = $null
foreach ($cand in $candidates) {
    if (Test-Path $cand) { $javaDir = $cand; break }
}

if (-not $javaDir) {
    # last-resort search
    $hit = Get-ChildItem -Path $projectRoot -Recurse -Directory -ErrorAction SilentlyContinue |
        Where-Object { Test-Path (Join-Path $_.FullName 'src\main\java\com\dev\cmgeotech') } |
        Select-Object -First 1
    if ($hit) { $javaDir = Join-Path $hit.FullName 'src\main\java\com\dev\cmgeotech' }
}

if (-not $javaDir) {
    throw "Cannot locate 'src\main\java\com\dev\cmgeotech'. Run this script from the project root."
}

Set-Location $javaDir
Write-Host "Scaffolding at: $javaDir"

# --- Create base directories ---
$folders = @("entity","repository","service","controller")
foreach ($folder in $folders) {
    if (-not (Test-Path $folder)) {
        New-Item -ItemType Directory -Path $folder | Out-Null
        Write-Host "Created folder: $folder"
    }
}

# --- Entity classes (stubs) ---
$entities = @(
    "User","Role","UserRole","RefreshToken",
    "Project","Location","Method","Material","Technician",
    "Sample","TestGnt","Sieve","TestGntResult","TestGntSummary",
    "ColumnMapping","Todo"
)

foreach ($entity in $entities) {
    $file = ".\entity\$entity.java"
    if (-not (Test-Path $file)) {
        $content = @"
package com.dev.cmgeotech.entity;

import jakarta.persistence.*;

@Entity
public class $entity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // TODO: add fields and relationships
    // NOTE: Add @Table(name="...") if you need an exact table name
}
"@
        $content | Out-File -Encoding utf8 $file
        Write-Host "Created entity: $entity.java"
    }
}

# --- Repository stubs (map Repo -> Entity automatically) ---
$repositories = @(
    "UserRepository","RoleRepository","ProjectRepository",
    "SampleRepository","TestGntRepository","TodoRepository"
)

foreach ($repo in $repositories) {
    $file = ".\repository\$repo.java"
    if (-not (Test-Path $file)) {
        $entityName = ($repo -replace 'Repository$','')
        $content = @"
package com.dev.cmgeotech.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.dev.cmgeotech.entity.$entityName;

public interface $repo extends JpaRepository<$entityName, Long> {
}
"@
        $content | Out-File -Encoding utf8 $file
        Write-Host "Created repository: $repo.java (for $entityName)"
    }
}

# --- Service stubs ---
$services = @("UserService","AuthService","ProjectService")
foreach ($service in $services) {
    $file = ".\service\$service.java"
    if (-not (Test-Path $file)) {
        $content = @"
package com.dev.cmgeotech.service;

import org.springframework.stereotype.Service;

@Service
public class $service {
    // TODO: implement service logic
}
"@
        $content | Out-File -Encoding utf8 $file
        Write-Host "Created service: $service.java"
    }
}

# --- Controller stubs (safe quoting) ---
$controllers = @("AuthController","ProjectController","SampleController","TestGntController","TodoController")
foreach ($controller in $controllers) {
    $file = ".\controller\$controller.java"
    if (-not (Test-Path $file)) {
        $route = (($controller -replace 'Controller$','').ToLower())
        $content = @"
package com.dev.cmgeotech.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/$route")
public class $controller {
    // TODO: implement endpoints
}
"@
        $content | Out-File -Encoding utf8 $file
        Write-Host "Created controller: $controller.java -> /api/$route"
    }
}
