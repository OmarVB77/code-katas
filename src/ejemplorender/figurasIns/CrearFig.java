package ejemplorender.figurasIns;

import ejemplorender.figuras.Vertex;
import ejemplorender.figuras.Triangle;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class CrearFig {
    List<Triangle> triangulos = new ArrayList<>();

    public List<Triangle> crearTrinagulares() {
        triangulos.add(new Triangle(
                new Vertex(100, 100, 100),
                new Vertex(-100, -100, 100),
                new Vertex(-100, 100, -100),
                Color.WHITE));
        triangulos.add(
                new Triangle(new Vertex(100, 100, 100),
                new Vertex(-100, -100, 100),
                new Vertex(100, -100, -100),
                Color.RED));
        triangulos.add(
                new Triangle(new Vertex(-100, 100, -100),
                new Vertex(100, -100, -100),
                new Vertex(100, 100, 100),
                Color.GREEN));
        triangulos.add(
                new Triangle(new Vertex(-100, 100, -100),
                new Vertex(100, -100, -100),
                new Vertex(-100, -100, 100),
                Color.BLUE));
        return triangulos;
    }
}
