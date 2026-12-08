package com.badlogic.drop;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

/**
 * {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms.
 */
// Всю гру було взято з сайту https://libgdx.com/wiki/start/a-simple-game
public class Main implements ApplicationListener {
    // Оголошення текстур й звуків та пісень
    Texture backgroundTexture; // Текстура фона
    Texture bucketTexture; // Текстура відра
    Texture dropTexture; // Текстура краплини
    Sound dropSound; // Звук краплини
    Music music; // Фонова Музика
    SpriteBatch spriteBatch; // Об'ект для обробки спрайтів
    FitViewport viewport; // Область огляду

    // Перший метод програми, в ньому інацілізуємо ресурси
    @Override
    public void create() {
        backgroundTexture = new Texture("background.png"); // Інацілізуємо текстуру фона
        bucketTexture = new Texture("bucket.png"); // Інацілізуємо текстуру відра
        dropTexture = new Texture("drop.png"); // Інацілізуємо текстуру краплини
        dropSound = Gdx.audio.newSound(Gdx.files.internal("drop.mp3")); // Інацілізуємо звук краплини
        music = Gdx.audio.newMusic(Gdx.files.internal("music.mp3")); // Інацілізуємо музику на задньому фоні
        spriteBatch = new SpriteBatch(); // Інітіалізуємо об'ект для обробки спрайта
        viewport = new FitViewport(8, 5); // Інітіалізуємо область огладу
    }

    @Override
    public void resize(int width, int height) {
        // If the window is minimized on a desktop (LWJGL3) platform, width and height are 0, which causes problems.
        // In that case, we don't resize anything, and wait for the window to be a normal size before updating.
        viewport.update(width, height, true);
        if (width <= 0 || height <= 0) return;

        // Resize your application here. The parameters represent the new window size.
    }

    @Override
    public void render() {
        // Draw your application here.
        input();
        logic();
        draw();
    }

    private void draw() {
        ScreenUtils.clear(Color.BLACK); // На початку кожного кадру очищено екран
        viewport.apply();
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);
        spriteBatch.begin();
        float worldWidth = viewport.getWorldWidth();
        float worldHeight = viewport.getWorldHeight();
        spriteBatch.draw(backgroundTexture,0,0,worldWidth,worldHeight);
        spriteBatch.draw(bucketTexture,0,0,1,1);
        spriteBatch.end();
    }

    private void logic() {

    }

    private void input() {

    }

    @Override
    public void pause() {
        // Invoked when your application is paused.
    }

    @Override
    public void resume() {
        // Invoked when your application is resumed after pause.
    }

    @Override
    public void dispose() {
        // Destroy application's resources here.
    }
}
