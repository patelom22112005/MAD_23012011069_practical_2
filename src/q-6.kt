import kotlin.math.PI
import kotlin.math.sqrt
abstract class Shape {
    abstract fun area(): Double
    abstract fun perimeter(): Double
}
class Circle(private val radius: Double) : Shape() {
    override fun area(): Double = PI * radius * radius
    override fun perimeter(): Double = 2 * PI * radius
}
class Rectangle(private val width: Double, private val height: Double) : Shape() {
    override fun area(): Double = width * height
    override fun perimeter(): Double = 2 * (width + height)
}
class Triangle(private val a: Double, private val b: Double, private val c: Double) : Shape() {
    override fun area(): Double {
        val s = (a + b + c) / 2 // semi-perimeter
        return sqrt(s * (s - a) * (s - b) * (s - c))
    }

    override fun perimeter(): Double = a + b + c
}
fun printShapeMetrics(shape: Shape) {
    println("Area: ${shape.area()}")
    println("Perimeter: ${shape.perimeter()}")
}

fun main() {
    val circle = Circle(5.0)
    val rectangle = Rectangle(4.0, 6.0)
    val triangle = Triangle(3.0, 4.0, 5.0)

    println("Circle:")
    printShapeMetrics(circle)
    println("\nRectangle:")
    printShapeMetrics(rectangle)
    println("\nTriangle:")
    printShapeMetrics(triangle)
}
