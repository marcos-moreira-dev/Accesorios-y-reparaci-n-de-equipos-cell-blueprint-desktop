# Empaquetado Windows

## Objetivo
Este parche agrega un flujo reproducible para construir el `app-image` y el `MSI` con **Java 21**.

## Requisitos
- Eclipse Temurin 21 instalado.
- Maven disponible en `PATH`.
- `jpackage` disponible desde el JDK 21.
- WiX Toolset solo para el paso final de `MSI`.

## Uso
Desde Windows, ejecuta:

```bat
scriptsuild-windows-installer.bat
```

O en PowerShell:

```powershell
.\scriptsuild-windows-installer.ps1
```

## Resultado
- `target\installer\TechnicellDemo\TechnicellDemo.exe`
- `target\installer\TechnicellDemo-<version>.msi` si WiX esta instalado.

## Nota
La idea es validar primero el `app-image`. Si ese `.exe` abre bien, el `MSI` ya va por el camino correcto.


## Doble clic directo

Si quieres hacerlo sin entrar a ninguna carpeta, usa `COMPILAR-E-INSTALAR.bat` en la raiz del proyecto. Ese archivo llama al build, genera el app-image/MSI y abre el instalador automaticamente cuando termina.


## Trazabilidad ampliada

Ahora el build genera logs en `target/installer-logs/` y muestra el comando exacto, el directorio de trabajo y la etapa donde ocurre cada fallo.
