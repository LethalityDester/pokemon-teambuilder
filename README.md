# PokéBuilder — Gestor y Teambuilder Pokémon

Aplicación web interactiva con backend en **Java 21** (sin dependencias externas) y soporte completo para **GitHub Pages** para crear, analizar y gestionar equipos Pokémon adaptados a cada juego de la saga.

## Características
- **8 juegos incluidos**: *Rojo Fuego / Verde Hoja*, *Esmeralda*, *Platino*, *HeartGold / SoulSilver*, *Negro 2 / Blanco 2*, *X / Y*, *Espada / Escudo* y *Escarlata / Púrpura*.
- **Tabla de tipos por generación**: aplica automáticamente las reglas con o sin tipo Hada según el juego elegido.
- **Generador Inteligente de Equipos**:
  - Prioriza iniciales nativos de cada región (*Cualquiera*, *Fuego*, *Agua*, *Planta* o *Sin inicial*).
  - Estilos de construcción: *Equilibrado (Aventura)*, *Hiper-Ofensivo*, *Defensivo / Bulky* y *Aleatorio Inteligente*.
  - Candado (**🔒**) para fijar tus Pokémon favoritos y generar el resto alrededor de ellos.
- **Análisis en tiempo real**: puntuación de sinergia (0–100 y rango `S`–`D`), estadísticas medias, balance Físico/Especial, matriz defensiva de debilidades/resistencias, cobertura ofensiva y emparejamientos contra cada Líder de Gimnasio y Alto Mando.
- **Gestor de equipos**: guarda, carga, edita, elimina y exporta tus equipos al portapapeles.

## Cómo ejecutar en local (Java 21)
1. Asegúrate de tener instalado **Java 21** (o superior).
2. Haz doble clic en `run.bat` (Windows) o ejecuta:
   ```bash
   javac -encoding UTF-8 -d out $(find src -name "*.java")
   java -Dfile.encoding=UTF-8 -cp out com.teambuilder.Main 8080
   ```
3. Abre `http://localhost:8080` en tu navegador.

## Publicar en GitHub Pages (para compartir con amigos)
La carpeta `docs/` contiene la versión web lista para GitHub Pages (funciona 100% en el navegador sin necesidad de instalar Java):
1. Sube este repositorio a GitHub.
2. Ve a **Settings → Pages**.
3. En **Build and deployment → Source**, elige **Deploy from a branch**.
4. Selecciona la rama `main` y la carpeta `/docs`, y pulsa **Save**.
5. En ~1 minuto tendrás tu enlace público listo para compartir.
