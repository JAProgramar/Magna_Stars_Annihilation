package com.yorch.magna;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import java.util.ArrayList;
import java.util.List;

/**
 * Pantalla de juego: aquí ocurre la batalla entre la nave y los enemigos.
 * Coordina a los demás objetos (nave, enemigos, proyectiles), pero no
 * contiene su lógica interna.
 */
public class GameScreen implements Screen
{
    /** Herramienta que dibuja todas las imágenes del frame en un solo lote. */
    private SpriteBatch batch;

    /** Cámara 2D que define qué parte del mundo virtual se ve. */
    private OrthographicCamera camera;

    /** Adapta el mundo virtual (960x540) al tamaño real de la pantalla. */
    private Viewport viewport;

    /** Textura de la nave. Vive en la memoria de la GPU, por eso se libera en dispose(). */
    private Texture shipTexture;

    /** Textura compartida por todos los proyectiles de plasma. */
    private Texture plasmaTexture;

    /** Nave controlada por el jugador. */
    private Spaceship nave_x;

    /** Proyectiles que están actualmente en juego. */
    private final List<Proyectil> proyectiles = new ArrayList<>();

    /**
     * Crea una textura de un solo color. Sirve como arte provisional
     * mientras no existan los sprites reales.
     *
     * @param width  ancho en píxeles
     * @param height alto en píxeles
     * @param color  color de relleno
     * @return la textura creada (quien la pide debe liberarla con dispose())
     */
    private static Texture createBlock(int width, int height, Color color)
    {
        Pixmap pixmap = new Pixmap(width, height, Pixmap.Format.RGBA8888);
        pixmap.setColor(color);
        pixmap.fill();
        Texture texture = new Texture(pixmap);
        pixmap.dispose();
        return texture;
    }

    /**
     * Se ejecuta una vez, cuando esta pantalla se vuelve la activa.
     * Crea el batch, la cámara con su viewport, las texturas provisionales
     * (un bloque blanco de 64x64 para la nave), el ataque y la nave.
     */
    @Override
    public void show()
    {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        viewport = new FitViewport(GameConfig.World_width, GameConfig.World_height, camera);

        shipTexture = createBlock(64, 64, Color.WHITE);
        plasmaTexture = createBlock(6, 18, Color.CYAN);

        nave_x = new Spaceship(shipTexture, new PlasmaAttack(plasmaTexture), 100, 50);
    }

    /**
     * Se ejecuta ~60 veces por segundo mientras la pantalla esté activa.
     * Primero actualiza el estado del juego (nave y proyectiles), elimina
     * los proyectiles inactivos y al final dibuja todo.
     *
     * @param delta tiempo en segundos desde el frame anterior
     */
    @Override
    public void render(float delta)
    {
        // Salida de emergencia mientras no exista un menú de pausa
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            Gdx.app.exit();
        }

        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        // 1. Actualizar
        nave_x.update(delta, proyectiles);
        for (Proyectil p : proyectiles) {
            p.mov(delta);
        }
        proyectiles.removeIf(p -> !p.isActive());

        // 2. Dibujar (con la cámara del viewport)
        viewport.apply();
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        nave_x.draw(batch);
        for (Proyectil p : proyectiles) {
            p.draw(batch);
        }
        batch.end();
    }

    /**
     * Se ejecuta al iniciar y cada vez que cambia el tamaño de la ventana
     * (o la orientación en Android). Le avisa al viewport el nuevo tamaño
     * real de la pantalla para que reajuste el mundo virtual.
     *
     * @param width  el nuevo ancho de la pantalla, en píxeles
     * @param height el nuevo alto de la pantalla, en píxeles
     */
    @Override
    public void resize(int width, int height)
    {
        viewport.update(width, height, true);
    }

    /**
     * Se ejecuta automáticamente cuando la aplicación pierde el foco o pasa a
     * segundo plano. No es una pausa activada por el jugador, sino una
     * notificación del sistema operativo. libGDX no detiene el render por
     * sí solo: avisa para que aquí se decida qué hacer (pausar música,
     * guardar progreso).
     */
    @Override
    public void pause() {

    }

    /**
     * Se ejecuta automáticamente cuando la aplicación recupera el foco,
     * lo opuesto a pause(). Aquí se podría reanudar la música o restaurar
     * el estado guardado al perder el foco.
     */
    @Override
    public void resume() {

    }

    /**
     * Se ejecuta cuando esta pantalla deja de ser la activa, porque setScreen()
     * fue llamado con otra pantalla distinta. Es el opuesto a show(): los
     * elementos dejan de mostrarse, pero no se borran de memoria.
     */
    @Override
    public void hide() {

    }

    /**
     * Libera los recursos nativos que el Garbage Collector no puede
     * limpiar: el batch y las texturas de la nave y del plasma.
     */
    @Override
    public void dispose()
    {
        batch.dispose();
        shipTexture.dispose();
        plasmaTexture.dispose();
    }
}
