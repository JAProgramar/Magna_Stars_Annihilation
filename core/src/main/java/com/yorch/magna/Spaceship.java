package com.yorch.magna;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.List;

/**
 * Nave del jugador (Magna). Guarda su posición, se mueve con el teclado,
 * dispara su ataque activo y se dibuja.
 */
public class Spaceship
{
    /** Posición horizontal de la esquina inferior izquierda de la nave, en píxeles. */
    private float x;

    /** Posición vertical de la esquina inferior izquierda de la nave, en píxeles. */
    private float y;

    /** Velocidad de desplazamiento, en píxeles por segundo (no por frame). */
    private final float speed = 300f;

    /** Imagen con la que se dibuja la nave. Es de GameScreen, que se encarga de liberarla. */
    private final Texture texture;

    /** Ataque que la nave usa al presionar el botón de disparo. */
    private final Attack attackActive;

    /**
     * Crea la nave en una posición inicial.
     *
     * @param texture imagen de la nave (por ahora, un marcador de posición)
     * @param attack  ataque con el que empieza equipada
     * @param startX  posición inicial en X
     * @param startY  posición inicial en Y
     */
    public Spaceship(Texture texture, Attack attack, float startX, float startY)
    {
        this.texture = texture;
        this.attackActive = attack;
        this.x = startX;
        this.y = startY;
    }

    /**
     * Actualiza la nave en cada frame: la mueve, avanza la cadencia de su
     * arma y dispara si el jugador presiona ESPACIO y el arma está lista.
     *
     * @param delta       tiempo en segundos desde el frame anterior
     * @param proyectiles lista de GameScreen donde se agregan los disparos nuevos
     */
    public void update(float delta, List<Proyectil> proyectiles)
    {
        movement(delta);
        attackActive.update(delta);

        if (Gdx.input.isKeyPressed(Input.Keys.SPACE) && attackActive.canShoot()) {
            shoot(proyectiles);
        }
    }

    /**
     * Lee el teclado y mueve la nave. Multiplica por delta para que la
     * velocidad sea igual en cualquier dispositivo, y mantiene la nave
     * dentro de los límites de la pantalla.
     *
     * @param delta tiempo en segundos desde el frame anterior
     */
    public void movement(float delta)
    {
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT))  x -= speed * delta;
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) x += speed * delta;
        if (Gdx.input.isKeyPressed(Input.Keys.UP))    y += speed * delta;
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN))  y -= speed * delta;

        x = Math.max(0, Math.min(x, GameConfig.World_width - texture.getWidth()));
        y = Math.max(0, Math.min(y, GameConfig.World_height - texture.getHeight()));
    }

    /**
     * Dispara el ataque activo desde la punta de la nave (centro del borde superior).
     *
     * @param proyectiles lista donde se agrega el proyectil nuevo
     */
    public void shoot(List<Proyectil> proyectiles)
    {
        float centerX = x + texture.getWidth() / 2f;
        float topY = y + texture.getHeight();
        proyectiles.add(attackActive.makeProyectil(centerX, topY));
    }

    /**
     * Dibuja la nave en su posición actual. Debe llamarse entre
     * batch.begin() y batch.end().
     *
     * @param batch el SpriteBatch con el que se dibuja
     */
    public void draw(SpriteBatch batch)
    {
        batch.draw(texture, x, y);
    }
}
