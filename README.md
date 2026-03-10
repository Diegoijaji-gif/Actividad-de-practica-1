# Actividad de Práctica 1 - Arreglos Unidimensionales en Java

**Autor:** Diego Fernando Daza Ijaji  
**Institución:** IU DIGITAL ANTIOQUIA

## Objetivo del Proyecto

Implementar un programa en Java que demuestre el manejo de arreglos unidimensionales con las siguientes funcionalidades:

- Definir dos arreglos unidimensionales capaces de almacenar 7 números ingresados por el usuario
- Calcular las diferencias entre los elementos de ambos arreglos en un tercer arreglo
- Calcular y mostrar el promedio de todas las diferencias
- Presentar todos los datos del tercer arreglo en una tabla formateada

## Instrucciones de Ejecución

### Requisitos Previos
- Tener instalado **Java Development Kit (JDK)** versión 8 o superior
- Un editor de código o IDE (IntelliJ IDEA, Eclipse, NetBeans) o terminal/cmd

### Pasos para Compilar y Ejecutar

#### Opción 1: Desde Terminal/PowerShell

```bash
# Navegar a la carpeta src del proyecto
cd "C:\IU DIGITAL-ANTIOQUIA\JAVA - IntelliJ IDEA\Actividad de practica 1\src"

# Compilar el archivo Java
javac Main.java

# Ejecutar el programa
java Main
```

#### Opción 2: Desde IntelliJ IDEA

1. Abre el proyecto en IntelliJ IDEA
2. Haz clic derecho en el archivo `Main.java`
3. Selecciona **"Run 'Main.main()'"** o presiona `Shift + F10`

## Funcionamiento del Programa

El programa realiza los siguientes pasos:

1. **Solicita 7 números para el primer arreglo** mediante entrada del usuario
2. **Solicita 7 números para el segundo arreglo** mediante entrada del usuario
3. **Calcula la diferencia** entre cada par de elementos (Arreglo1[i] - Arreglo2[i])
4. **Calcula el promedio** de todas las diferencias
5. **Muestra una tabla** con:
   - Número de posición (1-7)
   - Valor del Arreglo 1
   - Valor del Arreglo 2
   - Diferencia calculada
   - Promedio de las diferencias

## Capturas de Pantalla de la Ejecución

### Ejecución del Programa

```
=== INGRESE LOS DATOS PARA EL PRIMER ARREGLO ===
![img.png](img.png)


=== INGRESE LOS DATOS PARA EL SEGUNDO ARREGLO ===
![img_1.png](img_1.png)

=== CÁLCULO DE DIFERENCIAS ===
Promedio de las diferencias: 25.0

![img_2.png](img_2.png)

#

## Estructura del Proyecto

```
Actividad de practica 1/
├── src/
│   ├── Main.java          (Código fuente)
│   └── Main.class         (Programa compilado)
├── README.md              (Este archivo)
└── Actividad de practica 1.iml
```


