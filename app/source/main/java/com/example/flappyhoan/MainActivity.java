package com.example.flappyhoan;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

public class MainActivity extends Activity {
    private GameView gameView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Khởi tạo view game thay vì dùng layout tĩnh
        gameView = new GameView(this);
        setContentView(gameView);
    }

    @Override
    protected void onPause() {
        super.onPause();
        gameView.pause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        gameView.resume();
    }

    // Inner class chứa logic Flappy Bird
    class GameView extends SurfaceView implements Runnable {
        private Thread thread;
        private boolean isPlaying;
        private Paint paint;
        private float birdX, birdY, birdVelocity;
        private float gravity = 2.5f;
        private int screenWidth, screenHeight;

        public GameView(Context context) {
            super(context);
            paint = new Paint();
            birdX = 200;
            birdY = 400;
        }

        @Override
        public void run() {
            while (isPlaying) {
                update();
                draw();
                sleep();
            }
        }

        private void update() {
            // Logic rớt xuống của chim
            birdVelocity += gravity;
            birdY += birdVelocity;
            
            // TODO: Thêm logic tạo ống nước và kiểm tra va chạm ở đây
        }

        private void draw() {
            if (getHolder().getSurface().isValid()) {
                Canvas canvas = getHolder().lockCanvas();
                
                // Vẽ bầu trời
                canvas.drawColor(Color.parseColor("#70C5CE"));
                
                // Vẽ chim (hoặc avatar)
                paint.setColor(Color.YELLOW);
                canvas.drawCircle(birdX, birdY, 50, paint);
                
                // Vẽ mặt đất
                paint.setColor(Color.parseColor("#DED895"));
                canvas.drawRect(0, getHeight() - 200, getWidth(), getHeight(), paint);

                getHolder().unlockCanvasAndPost(canvas);
            }
        }

        private void sleep() {
            try {
                Thread.sleep(17); // Giả lập ~60 FPS
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        public void pause() {
            try {
                isPlaying = false;
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        public void resume() {
            isPlaying = true;
            thread = new Thread(this);
            thread.start();
        }

        @Override
        public boolean onTouchEvent(MotionEvent event) {
            if (event.getAction() == MotionEvent.ACTION_DOWN) {
                // Chim nhảy lên khi chạm màn hình
                birdVelocity = -30; 
            }
            return true;
        }
    }
}