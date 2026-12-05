# Battleship (Batalla Naval) - Equipo 2

Arquitectura de Software, ITSON. Estilos: arquitectura basada en componentes y P2P (Host/Peer).

En este repositorio solo estan:

* **Caso de uso del equipo:** Lanzar disparo (version por consola).
* **Caso de uso individual (187523):** Abandonar partida.

## Requisitos

* JDK 21 o superior (probado con la version 24).
* Maven (opcional; tambien se puede compilar con `javac` o abrir en NetBeans).

## Compilar

Con Maven:

```
cd Battleship
mvn clean package
```

Con javac (Linux / macOS):

```
cd Battleship
javac -encoding UTF-8 -d out $(find src/main/java -name "*.java")
```

Con javac (Windows, CMD):

```
cd Battleship
dir /s /b src\main\java\*.java > fuentes.txt
javac -encoding UTF-8 -d out @fuentes.txt
```

Con Maven las clases quedan en `target/classes`; con javac en `out`. En los
comandos de abajo usa la carpeta que corresponda (aqui se pone `out`).

## Ejecutar Abandonar partida (Host + Peer)

Se necesitan **dos terminales** abiertas dentro de la carpeta `Battleship`.
Las dos pueden estar en la misma computadora o en dos computadoras de la misma red.

**Terminal 1 - Host** (crea la partida y abre el puerto 4000):

```
java -cp out itson.battleship.app.MainHost
```

**Terminal 2 - Peer** (se conecta al Host; si es otra computadora, usa la IP del Host en lugar de `localhost`):

```
java -cp out itson.battleship.app.MainPeer localhost
```

Cuando los dos estan conectados la partida queda en curso y el turno es del Host (Jugador 1).

### Escenario 1: el Peer abandona (flujo basico)

En la terminal del Peer escribe `ABANDONAR` y despues `S`.
El Host muestra: *FELICIDADES Ganaste, el rival abandono la partida*. El Peer muestra que abandono y quien gano.
(En la terminal del Host presiona Enter para salir.)

### Escenario 2: el Peer se arrepiente

En la terminal del Peer escribe `ABANDONAR` y despues `N`. Muestra *Continuas en la partida* y sigue en la partida.

### Escenario 3: el Host abandona

En la terminal del Host, en su turno, escribe `ABANDONAR` y despues `S`.
El Peer muestra: *FELICIDADES Ganaste, el rival abandono la partida*.

### Otro puerto

```
java -cp out itson.battleship.app.MainHost 4500
java -cp out itson.battleship.app.MainPeer localhost 4500
```

## Ejecutar Lanzar disparo (caso de uso del equipo)

Version por consola con los dos jugadores en el mismo programa:

```
java -cp out itson.battleship.main
```

Se escribe la coordenada (por ejemplo `A1`). Tambien se puede escribir `ABANDONAR`.

## Desde NetBeans

1. Abrir el proyecto (`File > Open Project` y elegir la carpeta `Battleship`).
2. Clic derecho en `MainHost.java` > `Run File`.
3. Clic derecho en `MainPeer.java` > `Run File` (se abre otra pestana de salida).
4. Escribir en la pestana de salida de cada uno, como en los escenarios de arriba.

## Alcance de esta version

La red es una version minima: solo transporta lo necesario para Abandonar partida
(Mensaje en JSON por TCP, puerto 4000). El envio de disparos por red, la sala con codigo
de acceso y la deteccion de desconexion los define el equipo.
