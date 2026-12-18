package com.yorch.magna;

/**
 * Clase base de todos los ataques de la nave (principal, secundario,
 * especial y definitivo). Controla la cadencia de disparo; cada tipo de
 * ataque define cómo es el proyectil que crea.
 */
public abstract class Attack
{
    /** Nombre del arma, para mostrarlo en la interfaz. */
    protected final String nameGun;

    /** Daño base de cada proyectil de este ataque. */
    protected final int damageAttack;

    /** Segundos mínimos entre un disparo y el siguiente. */
    private final float cooldown;

    /** Segundos acumulados desde el último disparo. */
    private float timeSinceLastShot;

    /**
     * @param nameGun      nombre del arma
     * @param damageAttack daño de cada proyectil
     * @param cooldown     segundos mínimos entre disparos
     */
    protected Attack(String nameGun, int damageAttack, float cooldown)
    {
        this.nameGun = nameGun;
        this.damageAttack = damageAttack;
        this.cooldown = cooldown;
        this.timeSinceLastShot = cooldown; // permite disparar desde el inicio
    }

    /**
     * Avanza el reloj interno de la cadencia. Debe llamarse en cada frame.
     *
     * @param delta tiempo en segundos desde el frame anterior
     */
    public void update(float delta)
    {
        timeSinceLastShot += delta;
    }

    /** @return true si ya pasó el tiempo mínimo desde el último disparo */
    public boolean canShoot()
    {
        return timeSinceLastShot >= cooldown;
    }

    /**
     * Crea un proyectil y reinicia el reloj de la cadencia.
     *
     * @param centerX posición X desde donde sale el proyectil
     * @param y       posición Y desde donde sale el proyectil
     * @return el proyectil nuevo
     */
    public Proyectil makeProyectil(float centerX, float y)
    {
        timeSinceLastShot = 0f;
        return createProyectil(centerX, y);
    }

    /** Cada tipo de ataque decide cómo es su proyectil. */
    protected abstract Proyectil createProyectil(float centerX, float y);

    /** @return el nombre del arma */
    public String getNameGun()
    {
        return nameGun;
    }
}
