package com.mycompany.interfaztorres;

import javax.swing.*;
import java.awt.*;
import java.util.Stack;

public class HanoiPanel extends JPanel {
    private Stack<Integer>[] torres;

    public HanoiPanel(int n) {
        @SuppressWarnings("unchecked")
        Stack<Integer>[] t = new Stack[3];
        torres = t;
        for (int i = 0; i < 3; i++) {
            torres[i] = new Stack<>();
        }
        for (int i = n; i >= 1; i--) {
            torres[0].push(i);
        }
    }

    HanoiPanel() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void mover(int origen, int destino) {
        if (!torres[origen].isEmpty()) {
            torres[destino].push(torres[origen].pop());
            repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int baseY = getHeight() - 50;
        int torreWidth = 10;
        int torreHeight = 150;
        int spacing = 200;
        int startX = (getWidth() - (2 * spacing)) / 2;

        // Dibujar postes
        for (int i = 0; i < 3; i++) {
            int x = startX + i * spacing;
            g.fillRect(x, baseY - torreHeight, torreWidth, torreHeight);
        }

        // Dibujar discos
        for (int t = 0; t < 3; t++) {
            Stack<Integer> torre = torres[t];
            int x = startX + t * spacing + torreWidth / 2;
            for (int i = 0; i < torre.size(); i++) {
                int disco = torre.get(i);
                int ancho = 20 + disco * 20;
                int posX = x - ancho / 2;
                int posY = baseY - 20 * (i + 1);
                g.setColor(new Color(50 * disco % 255, 100, 200));
                g.fillRect(posX, posY, ancho, 15);
            }
        }
    }

    void setNumDiscos(int discos) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void moverDisco(int i, int i0) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
