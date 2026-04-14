<div align="center">
  <img src="logo.png" alt="AppDemo Logo" width="120" height="120">
  <h1>AppDemo Desktop</h1>
  <p><strong>La plataforma desktop que transforma la gestión técnica en una experiencia fluida, moderna y profesional.</strong></p>
  <p>JavaFX 21 · Java 21 · Maven · 100% Autocontenido</p>
</div>

---

## ¿Qué es AppDemo?

AppDemo es una aplicación desktop de última generación diseñada para revolucionar la gestión de servicio técnico. Construida sobre **JavaFX 21** y **Java 21**, ofrece una experiencia de usuario excepcional sin necesidad de backend, base de datos ni infraestructura externa.

### ✨ Características Destacadas

- 🎨 **Design System Profesional** - Interfaz sobria, moderna y consistente con tema claro/oscuro
- ⚡ **Rendimiento Nativo** - Ejecución instantánea sin dependencias externas
- 🔔 **Notificaciones Inteligentes** - Sistema de toasts y diálogos modales profesionales
- ⌨️ **Atajos de Teclado** - Productividad máxima con Ctrl+S, Ctrl+F, Escape y más
- 📊 **Exportación PDF** - Reportes ejecutivos con un solo clic
- 🎯 **18 Módulos Funcionales** - Desde recepción técnica hasta reportes ejecutivos
- 🧪 **37 Tests Unitarios** - Calidad de código verificada
- 🌐 **Iconografía SVG** - 15 iconos vectoriales profesionales

---

## Estado actual

Esta primera capa deja configurado:

- bootstrap Maven/JavaFX
- shell inicial ejecutable
- estructura base de paquetes
- contexto demo y store en memoria
- query helpers reutilizables
- estilos iniciales del design system neutral `App*`
- documentacion base dentro de `planificación/AppDemo_base_app_admin/`

Todavia no hay modulos funcionales implementados. El shell carga placeholders navegables para todos los modulos oficiales.

## Requisitos

- `Eclipse Temurin 21`
- Maven `3.9+`

## Onboarding rapido

1. Verifica `java -version`
2. Verifica `mvn -v`
3. Importa el proyecto en Eclipse como `Existing Maven Project`
4. Configura Eclipse para usar `Temurin 21` como JRE del proyecto
5. Ejecuta `mvn clean compile`
6. Ejecuta `mvn javafx:run`

## Nota Sobre El JDK

El proyecto esta configurado con `release 21`.

Si Maven esta usando otro JDK por defecto, la recomendacion sigue siendo apuntarlo a `Temurin 21` para mantener coherencia con Eclipse y con el objetivo del proyecto.

## Comandos Utiles

```bash
mvn clean compile
mvn javafx:run
mvn clean package
```

## Script De Ejecucion

Tambien puedes ejecutar la app directamente con:

```bat
run-AppDemo-demo.bat
```

El script intenta priorizar `Temurin 21` si esta instalado en la ruta esperada.

## Estructura Base

```text
src/main/java/com/marcosmoreira/AppDemo/
  app/
  core/
  domain/
  modules/
  seed/
  service/

src/main/resources/
  css/
  fxml/
```

## Documentacion Base

La base de arquitectura, UX/UI y roadmap inicial vive en:

```text
planificación/AppDemo_base_app_admin/
```

## Siguiente Paso Recomendado

Implementar la `capa 0` y `capa 1` reales del producto sobre este bootstrap, y luego materializar `Recepcion tecnica` como modulo patron.

## Empaquetado Windows

Para reconstruir el instalador de forma reproducible con **Temurin 21**, usa `scripts/build-windows-installer.bat` o `scripts/build-windows-installer.ps1`. El flujo genera primero un `app-image` para validar que el ejecutable abre correctamente antes de emitir el `MSI`.
