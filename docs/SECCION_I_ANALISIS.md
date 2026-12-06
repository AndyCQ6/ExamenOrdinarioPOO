# Sección I. Análisis de la problemática

## a) Clasificación de términos

| Término | Clase / Atributo / Método | Justificación (solo ambiguos) |
|---|---|---|
| Jugador | Ninguno (actor externo) | Ambiguo. Es la persona que controla al personaje desde fuera del sistema; el enunciado no le da datos ni comportamiento propios. Si se necesitara (cuentas, login), sería una clase. |
| Nombre | Atributo | — |
| Daño | Método (`calcularDanio`, `recibirDanio`) y atributo de `RegistroCombate` | Ambiguo. Es una acción (calcular y recibir daño) y también un dato que se guarda en el historial. En `Arma` aparece como atributo `danioBase`. |
| Equipo | Clase | — |
| Poción | Clase (subclase de `Objeto`) | — |
| Mazmorra | Clase | — |
| Fuerza | Atributo (de `Guerrero`) | — |
| Historial | Atributo (`List<RegistroCombate>` en `Mazmorra`) | Ambiguo. Podría ser clase, pero solo es una lista de registros; lo que sí es clase es cada `RegistroCombate`. |
| Enemigo | Clase (abstracta) | — |
| Capacidad | Atributo (de `Inventario`) | — |

## b) ¿Jerarquía entre Personaje y Enemigo?

Comparten atributos (nombre, vida, nivel) y comportamiento (atacar, recibir daño), pero **no** propongo que uno herede del otro, porque no se cumple el criterio **"es un"**: un Enemigo no es un Personaje, ya que no tiene inventario ni puede pertenecer a un equipo. Si heredara de Personaje, cargaría con atributos y métodos que no le corresponden.

La solución es una **interfaz común `Combatiente`** que declara solo lo que comparten al pelear: `calcularDanio()`, `recibirDanio(int)`, `estaVivo()` y `getNombre()`. Así, la Mazmorra trata a todos como `Combatiente`, y cualquiera puede atacar a cualquiera sin `instanceof` ni casting.

**Elementos abstractos:**
- `Personaje` y `Enemigo` son clases abstractas: no existe un personaje o enemigo "genérico".
- `calcularDanio()` es abstracto, porque cada subtipo (Guerrero, Mago, Arquero, Orco, Dragón) lo calcula distinto.
- `Objeto` también es abstracta, con el método abstracto `usar(Personaje)`.

Costo de esta decisión: `recibirDanio` y `estaVivo` se repiten en `Personaje` y `Enemigo`. Se acepta porque es más importante que el modelo sea fiel al dominio.

## c) Ambigüedades

1. **"Los objetos caen al suelo del mapa".** No se dice si el mapa es una clase con varias zonas. Se interpreta como un único suelo (`Mapa`) que guarda los objetos soltados. Afecta al diseño porque la relación Inventario–Objeto pasa a ser **agregación**: los objetos sobreviven aunque el inventario desaparezca.
2. **¿Qué hace usar un arma?** El enunciado solo dice que tiene daño base. Se interpreta como "equiparla", sin modificar las fórmulas obligatorias de ataque.
3. **¿A quién ataca cada combatiente?** No se especifica. En cada ronda, cada personaje vivo ataca al primer enemigo vivo, y luego cada enemigo vivo ataca al primer personaje vivo.
4. **"Jugador".** Se menciona, pero no tiene datos. Se trata como actor externo, no como clase.

## Sección II. Justificación Inventario–Objeto

Entre `Personaje` e `Inventario` hay **composición**: el personaje crea su inventario y, cuando es eliminado, el inventario deja de existir. Entre `Inventario` y `Objeto` hay **agregación**: los objetos tienen vida propia, porque al eliminarse el personaje caen al suelo del mapa y siguen existiendo.

El diagrama de clases está en `UML_Examen_Ordinario_POO.png`.
