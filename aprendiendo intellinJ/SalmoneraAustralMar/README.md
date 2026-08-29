# Mini Desafío Integrador de Kotlin - Salmonera AustralMar

**Estudiante:** Jesús [Cardenas]
**Sección:** [004V]

## Descripción

Programa de consola en Kotlin que simula el control de producción de centros de cultivo de una salmonera. Permite registrar centros, listarlos, buscarlos por ID y consultar su producción mediante una tarea asíncrona (corrutina) que simula una consulta a servidor.

## Contenidos aplicados

- Data class con null safety (`CentroCultivo`)
- Programación orientada a objetos (`GestorCentros`, `ServidorSalmonera`)
- Listas mutables
- Corrutinas (`suspend`, `delay`, `runBlocking`)
- Scope functions (`apply`, `let`, `also`)
- Manejo de errores con `toIntOrNull` / `toDoubleOrNull`

## Cómo ejecutar

1. Clonar el repositorio
2. Abrir el proyecto en IntelliJ IDEA
3. Ejecutar `Main.kt`
4. Seguir las opciones del menú en consola