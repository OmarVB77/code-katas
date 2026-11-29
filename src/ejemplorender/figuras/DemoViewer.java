package ejemplorender.figuras;

import ejemplorender.figurasIns.CrearFig;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;
import java.util.List;

public class DemoViewer {
    private static int triangulosVisibles = 0;

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        Container pane = frame.getContentPane();
        pane.setLayout(new BorderLayout());

        // slider to control horizontal rotation
        JSlider headingSlider = new JSlider(0, 360, 180);
        pane.add(headingSlider, BorderLayout.SOUTH);

        // slider to control vertical rotation
        JSlider pitchSlider = new JSlider(SwingConstants.VERTICAL, -90, 90, 0);
        pane.add(pitchSlider, BorderLayout.EAST);

        CrearFig figura = new CrearFig();
        List<Triangle> triangulos = figura.crearTrinagulares();

        // panel to display render results
        JPanel renderPanel = new JPanel() {
            public void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(Color.BLACK);
                g2.fillRect(0, 0, getWidth(), getHeight());

                // rendering magic will happen here

                g2.translate(getWidth() / 2, getHeight() / 2);
                g2.setColor(Color.WHITE);

                int limite = Math.min(triangulosVisibles, triangulos.size());

                for (int i = 0; i < limite; i++) {
                    Triangle t = triangulos.get(i);
                    Path2D path = new Path2D.Double();
                    path.moveTo(t.getV1().x, t.getV1().y);
                    path.lineTo(t.getV2().x, t.getV2().y);
                    path.lineTo(t.getV3().x, t.getV3().y);
                    path.closePath();
                    g2.draw(path);
                }

            }
        };
        pane.add(renderPanel, BorderLayout.CENTER);

        // 3. Configurar el Timer: avanza 1 triángulo cada 500 milisegundos
        Timer timer = new Timer(500, e -> {
            if (triangulosVisibles < triangulos.size()) {
                triangulosVisibles++;
                renderPanel.repaint(); // Vuelve a pintar el panel con el nuevo triángulo
            } else {
                // Opcional: detiene el timer cuando termina toda la figura
                ((Timer) e.getSource()).stop();
            }
        });
        timer.start();

        // Opcional: repintar si mueves los sliders
        headingSlider.addChangeListener(e -> renderPanel.repaint());
        pitchSlider.addChangeListener(e -> renderPanel.repaint());

        frame.setSize(400, 400);
        frame.setVisible(true);
    }
}
