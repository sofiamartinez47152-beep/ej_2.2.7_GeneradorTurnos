# Ejercicio 2.2.7 - Generador Central de Números de Atención
## Contexto del Problema
- La recepción de un hospital dispone de tres terminales que entregan números para trámites administrativos. Cada terminal utiliza un contador independiente, por lo que se generan números repetidos y se producen confusiones en la atención.
## Objetivo
- Mantener un contador único mediante Singleton y compartirlo entre diferentes componentes.
### Requisitos funcionales:
* Generar números de atención consecutivos a partir de uno.
* Registrar desde qué terminal se solicitó cada número.
* Consultar el último número emitido sin incrementar el contador.
* Mostrar el historial de números entregados.
### Restricciones técnicas:
* El contador debe pertenecer a una única instancia Singleton.
* Las terminales no deben poder modificar directamente el contador.
* Las tres terminales deben ejecutarse en el mismo proceso y solicitar números de forma secuencial.
* Se deben simular al menos veinte solicitudes alternadas sin generar números repetidos.
# Salida por Consola
<img width="1011" height="584" alt="image" src="https://github.com/user-attachments/assets/d70e2e17-8dc2-488e-b10f-9851b8a56dbd" />
<img width="1025" height="511" alt="image" src="https://github.com/user-attachments/assets/ecc6de08-4638-4796-b0f9-febdd73930d9" />
<img width="1021" height="152" alt="image" src="https://github.com/user-attachments/assets/71610f22-da2e-4214-a9dc-5d452c957817" />
