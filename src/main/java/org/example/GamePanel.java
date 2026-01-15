package org.example;

import javax.swing.*;
import java.awt.*;

import static java.awt.Color.white;

public class GamePanel extends JPanel implements Runnable{
    final int originalTileSize = 16;
    final int scale = 3;
    final int tileSize = originalTileSize * scale;

    final int maxColTile = 16;
    final int maxRowTile = 12;

    final int screenWidth = maxColTile * tileSize;
    final int screenHeight = maxRowTile * tileSize;


    KeyHandler Key_H = new KeyHandler();
    int playerX = 100;
    int playerY = 100;
    int playerSpeed = 3;
    int FPS = 60;

    public GamePanel(){
        this.setPreferredSize(new Dimension(screenWidth , screenHeight));
        this.setDoubleBuffered(true);
        this.setBackground(Color.BLACK);
        this.addKeyListener(Key_H);
        this.setFocusable(true);
        this.setVisible(true);
    }

    Thread gameThread;

    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();
    }
    public void run(){

        long curTime = System.nanoTime();
        long interval = 1000000000 / FPS;
        long nextTime = System.nanoTime() + interval;
        while(gameThread != null){
            update();
            repaint();

            long remainingTime = nextTime - System.nanoTime();
            remainingTime /= 1000000;
            try {
                remainingTime = Math.max(remainingTime , 0);
                Thread.sleep(remainingTime);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            nextTime += (long) interval;
        }
    }

    public void update(){
        if(Key_H.upPressed == true)playerY -= playerSpeed;
        if(Key_H.downPressed == true)playerY += playerSpeed;
        if(Key_H.rightPressed == true)playerX += playerSpeed;
        if(Key_H.leftPressed == true)playerX -= playerSpeed;

//        System.out.println(playerX + " " + playerY);
    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g;
        g2.setColor(white);
//        System.out.println(playerX + " " + playerY);
        g2.fillRect(playerX,playerY,tileSize,tileSize);
        g2.dispose();
    }
}
