# Simple Paint Application

CS2001 Object-Oriented Programming – Lab Manual 8 (GUI)

A simple Paint application written with Java Swing. Draw on the canvas with the mouse and switch between Black, Red, Blue and Green. The Clear button erases the whole drawing, and the selected color's button is outlined in that color.

## Classes

- `PaintApp` – main application window (`JFrame`), color buttons and Clear button
- `DrawingPanel` – drawing canvas (`JPanel`) using `MouseListener` and `MouseMotionListener`

## Run

```
javac DrawingPanel.java PaintApp.java
java PaintApp
```
