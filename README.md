# 🧠 Evaluación Formativa Semana 4 - Desarrollo Orientado a Objetos I

---

## 👤 Autor del proyecto
- **Nombre completo:**  Catalina Zapata
- **Carrera:** Analista Programador
- **Nombre del Proyecto:** LLanquihueTour2
---
## 📘 Descripción general del proyecto
Este proyecto corresponde a la evaluación Formativa de la semana 4 de la asignatura *Desarrollo Orientado a Objetos I*. Se trata de un sistema orientado a objetos desarrollado en Java, cuyo objetivo es modelar y gestionar entidades la información de usuarios y empleados de la empresa LLanquihue Tour, aplicando los principios de colecciones, métodos y lectura de archivor txt.

El proyecto fue desarrollado a partir de un caso contextualizado, abordando problemáticas reales y proponiendo una solución estructurada, modular y reutilizable.

---
## 🧱 Estructura general del proyecto

```plaintext
    📁 src/
    ├── data/                      # Paquete encargado de la lectura, procesamiento y gestión de datos.
        ├── funcionGestorDatos/    # Clase encargada de leer el archivo tours.txt, procesar la información y cargar los datos en una colección ArrayList.
    ├── model/                     # Paquete que contiene el formato del objeto.
        ├── objetoFormatoTour/     # Clase que representa un Tour, almacenando atributos como nombre, tipo y precio, junto con sus métodos de acceso.  
    ├── resouces/                  # Paquete que almacena los recursos externos utilizados por la aplicación (tours.txt).
        ├── tours.txt/             # Archivo de texto que contiene los datos de los tours en formato Nombre; Tipo; Precio.  
    ├── ui/                        # Paquete que contiene la clase principal (Main) y controla la ejecución del programa.      
        ├── Main/                  # Clase principal que inicia la aplicación, carga los datos y muestra los resultados en consola.
    └── README.md                  # Documento con la descripción e instrucciones del proyecto.
```

---
## ⚙️ Instrucciones para compilar y ejecutar `Main`
1. Abrir el proyecto en IntelliJ IDEA.
2. Esperar a que IntelliJ cargue las dependencias del proyecto.
3. Navegar hasta la clase `Main` ubicada en el paquete `ui`.
4. Ejecutar el método `main()` presionando el botón **Run** (▶).
5. Verificar los resultados en la consola de ejecución.

---

**Repositorio GitHub:** https://github.com/CatalinaZapata/LlanquihueTour2.git |
**Fecha de entrega:** 15/06/2026

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Evaluación Formativa Semana 4