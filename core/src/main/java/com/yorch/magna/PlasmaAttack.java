
package com.yorch.magna;

import com.badlogic.gdx.graphics.Texture;

/**
 * Ataque principal de Magna: disparos de plasma en línea recta.
 * Daño base de 10, según el documento de diseño. La sobrecarga todavía
 * no está implementada.
 */
public class PlasmaAttack extends Attack
{
    /** Velocidad de los disparos, en píxeles por segundo (valor provisional). */
    private static final float PROYECTIL_SPEED = 600f;

    /** Imagen que usarán todos los proyectiles de plasma. */
    private final Texture proyectilTexture;

    /**
     * @param proyectilTexture imagen de los proyectiles (por ahora, un rectángulo)
     */
    public PlasmaAttack(Texture proyectilTexture)
    {
        super("Disparos de Plasma", 10, 0.25f); // 0.25 s de cadencia: valor provisional
        this.proyectilTexture = proyectilTexture;
    }

    @Override
    protected Proyectil createProyectil(float centerX, float y)
    {
        return new Proyectil(proyectilTexture, centerX, y, PROYECTIL_SPEED, damageAttack);
    }
}
