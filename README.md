# Examen Ordinario de POO

Programa de consola en Java 17 que modela el videojuego de rol "Crónicas de Ébano".

## Cómo ejecutarlo

- **Programa principal:** `app.Main` (en IntelliJ: clic derecho → Run 'Main.main()').
- **Pruebas:** `mvn test`, o clic derecho sobre `src/test/java` → Run 'All Tests'.

## Paquetes

| Paquete | Contenido |
|---|---|
| `personaje` | `Combatiente` (interfaz), `Personaje`, `Guerrero`, `Mago`, `Arquero`, `Enemigo`, `Orco`, `Dragon` |
| `objeto` | `Objeto`, `Arma`, `Pocion`, `Inventario`, `CapacidadExcedidaException` |
| `mundo` | `Equipo`, `Mazmorra`, `RegistroCombate`, `Mapa` (suelo) |
| `app` | `Main` |

## Fórmulas de ataque

| Tipo | Fórmula | Gasto |
|---|---|---|
| Guerrero | `fuerza + 2 × nivel` | — |
| Mago | `2 × poderMagico + nivel` | 10 de maná; sin maná suficiente ataca 0 |
| Arquero | `punteria + nivel` | 1 flecha; sin flechas ataca 0 |
| Orco | `5 + 2 × nivel` | — |
| Dragón | `15 + 3 × nivel` | — (a igual nivel siempre supera al Orco) |

## Decisiones de diseño

1. **Interfaz `Combatiente` en lugar de una superclase común.** Un enemigo no "es un" personaje: no tiene inventario ni equipo. Lo único que comparten es que pelean. La interfaz declara `calcularDanio()`, `recibirDanio(int)`, `estaVivo()` y `getNombre()`, así que la `Mazmorra` hace que cualquiera ataque a cualquiera sin `instanceof` ni casting. El costo es que `recibirDanio` y `estaVivo` se repiten en `Personaje` y `Enemigo`.
2. **Composición Personaje–Inventario.** El personaje crea su propio inventario en el constructor. Al morir, el inventario deja de existir (`getInventario()` devuelve `null`).
3. **Agregación Inventario/Mapa–Objeto.** Los objetos sobreviven al inventario: al morir el personaje caen al suelo (`Mapa`).
4. **Agregación Equipo–Personaje.** Disolver el equipo no elimina a los personajes. Cambiar de equipo saca al personaje del anterior.
5. **Asociación Mazmorra–Equipo/Enemigo.** La mazmorra los usa, pero no los crea ni los destruye.
6. **`RegistroCombate` inmutable.** Atributos `final`, sin setters, y guarda nombres en lugar de objetos. El historial se entrega con `List.copyOf` (solo lectura).
7. **Sobrecarga (R6):** `Inventario.agregar(Objeto)` y `Inventario.agregar(List<Objeto>)`. La versión con lista es "todo o nada": si no caben todos, no agrega ninguno.
8. **Excepciones:** `CapacidadExcedidaException` (propia) al exceder el peso; `IllegalStateException` al agregar un cuarto miembro; `IllegalArgumentException` para datos inválidos.
9. **Ambigüedad: usar un arma.** El enunciado no dice qué hace. Se decidió que la equipa (queda como `armaEquipada`) sin cambiar las fórmulas obligatorias.
10. **Ambigüedad: a quién se ataca.** En cada ronda, cada personaje vivo ataca al primer enemigo vivo y luego cada enemigo vivo ataca al primer personaje vivo.


## Capturas de ejecución 

<img width="1746" height="963" alt="Captura de pantalla 2026-12-06 165000" src="https://github.com/user-attachments/assets/f2a48c01-ce48-49bb-be8b-3ce755bb5cd6" />
<img width="963" height="251" alt="Captura de pantalla 2026-12-06 164901" src="https://github.com/user-attachments/assets/97f00401-5959-45f3-b8fe-6d93ecfb161b" />
