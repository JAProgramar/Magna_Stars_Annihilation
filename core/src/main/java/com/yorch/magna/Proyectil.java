package com.yorch.magna;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/**
 * Proyectil disparado por la nave. Avanza en línea recta hacia arriba y
 * se desactiva solo cuando sale de la pantalla. GameScreen es quien lo
 * elimina de la lista una vez desactivado.
 */
public class Proyectil
{
    /** Posición horizontal de la esquina inferior izquierda, en píxeles. */
    private float x;

    /** Posición vertical de la esquina inferior izquierda, en píxeles. */
    private float y;

    /** Velocidad hacia arriba, en píxeles por segundo. */
    private final float velocity;

    /** Daño que causa al impactar a un enemigo. */
    private final int damage;

    /** Si es false, el proyectil ya no se mueve, no se dibuja y será eliminado. */
    private boolean active = true;

    /** Imagen compartida del proyectil. No se libera aquí: es de GameScreen. */
    private final Texture texture;

    /**
     * @param texture  imagen del proyectil
     * @param centerX  posición X del centro del proyectil (se centra solo)
     * @param y        posición Y inicial
     * @param velocity velocidad en píxeles por segundo
     * @param damage   daño que causa al impactar
     */
    public Proyectil(Texture texture, float centerX, float y, float velocity, int damage)
    {
        this.texture = texture;
        this.x = centerX - texture.getWidth() / 2f;
        this.y = y;
        this.velocity = velocity;
        this.damage = damage;
    }

    /**
     * Mueve el proyectil hacia arriba. Si sale por el borde superior
     * de la pantalla, se desactiva.
     *
     * @param delta tiempo en segundos desde el frame anterior
     */
    public void mov(float delta)
    {
        y += velocity * delta;
        if (y > GameConfig.World_height) {
            active = false;
        }
    }

    /**
     * Dibuja el proyectil. Debe llamarse entre batch.begin() y batch.end().
     *
     * @param batch el SpriteBatch con el que se dibuja
     */
    public void draw(SpriteBatch batch)
    {
        batch.draw(texture, x, y);
    }

    /** @return true si el proyectil sigue en juego */
    public boolean isActive()
    {
        return active;
    }

    /** Marca el proyectil como fuera de juego (salió de pantalla o impactó). */
    public void desactivated()
    {
        active = false;
    }

    /** @return el daño que causa al impactar */
    public int getDamage()
    {
        return damage;
    }
}
