# Estrategia de ramas

Este laboratorio usa una estrategia simple tipo Git Flow:

- `main`: rama de produccion. Solo recibe cambios estables.
- `develop`: rama de desarrollo e integracion.
- `feature/*`: ramas temporales para nuevas funcionalidades.
- `hotfix/*`: ramas temporales para correcciones urgentes desde `main`.

## Flujo recomendado

1. Crear ramas de trabajo desde `develop`:

```bash
git checkout develop
git pull origin develop
git checkout -b feature/nombre-cambio
```

2. Abrir Pull Request hacia `develop`.
3. Al aprobar el PR, integrar en `develop`.
4. Cuando `develop` este estable, crear PR hacia `main`.
5. El pipeline de CI/CD desplegara automaticamente en eventos configurados.

## Ramas base obligatorias

```bash
git branch -M main
git checkout -b develop
```

Si `develop` ya existe en remoto:

```bash
git fetch origin
git checkout develop
```
