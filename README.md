![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Evaluación Final Transversal – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto
- **Nombre completo:** Catalina Raguiman
- **Sección:** 2026_202_OL_PRY2202_24613388_PCT
- **Carrera:** Analista Programador Computacional
- **Sede:** Campus Virtual

---

## 📘 Descripción general del sistema

Este proyecto corresponde a la evaluación final transversal de la asignatura Desarrollo Orientado a Objetos I. El proyecto se construye a partir de los requerimientos levantados por la Agencia de Turismo "Llanquihue Tour", planteando problemáticas vinculadas a la necesidad de disponer de un sistema estructurado para gestionar sus operaciones. Problemáticas como información duplicada y desorganizada, gestión manual de reservas, ausencia de categorización de personas, falta de trazabilidad y la poca reutilización de estructuras son las bases sobre las cuales se construyó el proyecto. Para ello, el proyecto se desarrolló una aplicación en Java orientada a objetos que permite a la agencia administrar sus turistas, guías turísticos, proveedores turísticos, paquetes y reservas, aplicando principios de encapsulamiento, herencia (o jerarquía de clases), persistencia de datos (archivos de texto), con el propósito de ofrecer una solución organizada, modular, reutilizable y escalable en el futuro. 
---

## 🧱 Estructura general del proyecto

```plaintext
📁 LlantquihueTourEFT/
├── 📁 resources/                  # Archivos de persistencia de datos (.txt).
│   ├── guiasturisticos.txt
│   ├── paquetesturisticos.txt
│   ├── proveedoresturisticos.txt
│   ├── reservas.txt
│   └── turistas.txt
│
├── 📁 src/
│   ├── 📁 app/                    # Interfaz gráfica y clase principal del sistema.
│   │   ├── Main.java
│   │   ├── VentanaBuscarReserva.java
│   │   ├── VentanaGuiaTuristico.java
│   │   ├── VentanaPaqueteTuristico.java
│   │   ├── VentanaProveedorTuristico.java
│   │   ├── VentanaReserva.java
│   │   └── VentanaTurista.java
│   │
│   ├── 📁 data/                   # Gestión de lectura, escritura y administración de datos.
│   │   ├── GestorPersona.java
│   │   └── GestorReservas.java
│   │
│   └── 📁 model/                  # Clases del dominio del negocio e interfaz.
│       ├── Persona.java
│       ├── Turista.java
│       ├── GuiaTuristico.java
│       ├── ProveedorTuristico.java
│       ├── PaqueteTuristico.java
│       ├── Reserva.java
│       └── Registrable.java
│
├── 📁 out/                        # Archivos compilados del proyecto.
└── 📁 .idea/                      # Configuración del proyecto IntelliJ IDEA.

---



## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```bash
git clone https://github.com/cataraguiman/LlanquihueTourEFT.git
```

2. Abre el proyecto en IntelliJ IDEA.

3. Ejecuta el archivo `Main.java` desde el paquete `app`.




---

**Repositorio GitHub:**https://github.com/cataraguiman/LlanquihueTourEFT
**Fecha de entrega:** 19/07/2026.

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Evaluación Final Transversal: Programación Orientada a Objetos.


