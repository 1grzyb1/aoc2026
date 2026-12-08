package day3

import org.openrndr.application
import org.openrndr.color.ColorRGBa
import org.openrndr.shape.Rectangle

fun main() = application {
    val day = Day3()
    val grid = day.grid("simpleSquare")
    val size = 40.0
    val gap = 2.0
    configure {
        width = ( grid.width * (size + gap) ).toInt()
        height = (grid.height * (size + gap)).toInt()
    }
    program {
        extend {
            drawer.clear(ColorRGBa.BLACK)

            drawer.fill = ColorRGBa.WHITE
            drawer.stroke = null
            drawer.rectangles {
                for (y in 0 until grid.height) {
                    for (x in 0 until grid.width) {
                        val rect = Rectangle(x * (size + gap), y * (size + gap), size, size)
                        fill = if (grid.at(x, y) == '#') ColorRGBa.GREEN else ColorRGBa.WHITE
                        rectangle(rect)
                    }
                }
            }


        }
    }
}