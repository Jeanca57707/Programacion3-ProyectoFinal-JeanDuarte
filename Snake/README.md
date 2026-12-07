# Juego de la Serpiente (Snake)

El juego de la serpiente hecho en javaFX. Mientras vas comiendo las frutas que aparecen en el tablero, la serpiente aumentarará su tamaño e ira ocupando más espacio. Ten cuidado chocar con los bordes o con el cuerpo de la propia serpiente, porque podrías perder la partida.

## Reglas del juego 

Empiezas el juego con una serpiente pequeña, aparecerá una fruta de forma aleatoria por el mapa el objetivo es comer la fruta. Cuando comas una fruta, la serpiente aumentará de tamaño y se generará otra fruta aleatoria, así hasta que el jugador choque contre una de los bordes del tablero o que la cabeza de la serpiente choque con su propio cuerpo.

## Cosas a tener en cuenta
-La serpiente no puede girar a 180° grados

-Las frutas se generan en un lugar totalmente aleatorio, pero nunca aparecerán encima del cuerpo de la serpiente

-El contador de puntos es de la sumatoria de los puntos de cada fruta (explicación más abajo) y no de las frutas comidas. Puedes ver la cantidad de frutas comidas de cada tipo en la pantalla de Game Over.

-Debes de ingresar un nombre en la pantalla inicial para poder jugar (No tiene que ser tu nombre real, puede ser un apodo), ya que esto servirá para tener guardadas las personas que han obtenido la mayor puntuación en el juego.

## Controles del juego

El jugador puede moverse hacia arriba, abajo, derecha e izquierda con las teclas: 

-`W o Flecha UP`: Arriba

-`S o Flecha DOWN`: Abajo

-`A o Flecha RIGHT`: Derecha

-`D o Flecha LEFT`: Izquierda

Puedes poner pausa al juego con la barra espaciadora `(SPACE)`, tambien puedes renaudar el juego con la misma.

## Frutas

Existen 3 tipos de frutas en el juego, cada una tiene una cantidad de puntos diferentes que afectará a la puntuación del juego y tienen una probabilidad diferente de aparecer en el tablero cuando una fruta haya sido comida.

-`Manzana`: Esta es la fruta más común. Te 1 un punto al comerla.

-`Piña`: Esta fruta aparece con menos probabilidad que la manzana y además estará por un tiempo específico en el tablero (5 segundos). Si no se come en el tiempo establecido, simplemente desaparece del tablero y se genera otra fruta. Te suma 3 puntos al comerla.

-`Uvas`: Esta es la fruta con menos probabilidad de aparecer y tendrá un tiempo menor en pantalla a comparación de la piña (3 segundos). Te suma 5 puntos al comerla.


## Modos de juego

Hay tres modos de juego que pueden ser activados y desactivados en la pantalla de inicio antes de jugar la partida y hasta pueden ser combinados si el jugador lo desea. Los modos de juego son:

-`Obstáculos`: Si está activo, cada 2 frutas que comas aparecerá un obstáculo de forma aleatoria en el mapa, con el cual si chocas con la cabeza de la serpiente, perderás la partida.

-`Sin paredes`: Si está activo, eliminas la condición de perder la partida chocando con los bordes del tablero. En su lugar, cuando llegues a alguno de los 4 bordes, la serpiente empezará a salir del lado contrario al que estabas.

-`Frutas envenenadas`: Si está activo, cada dos manzanas que comas aparecerá una fruta envenenada. Esta se quedará en el tablero toda la partida, a menos que la comas. Si comes una de estas manzanas, perderás dos puntos. En caso de llegar a comer 5 frutas envenenadas, perderás la partida automáticamente, así que trata de evitarlas lo mayor posible.

## Dificultades

Existen 3 niveles de dificultad en el juego que pueden ser seleccionados en la pantalla de inicio.

-Fácil

-Normal

-Difícil

Lo que hace cada uno es modificar la velocidad a la que se moverá la serpiente durante la partida

## Skins 

En el menú puedes cambiar el color de la serpiente por los colores que se le ofrecen en el juego


# Datos del estudiante

## Nombre
Jean Carlos Duarte Inoa

## Matrícula
1000-4342

## Técnologías usadas

-Java v25.0.5, JavaFX v25.0.5, Visual Studio Code, SceneBuilder
