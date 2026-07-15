// Kotlin forum application (build variant 2)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Forum(val id: Int, val name: String, val rating: String? = null)

fun main() {
    val items = mutableListOf<Forum>()
    items.add(Forum(1, "first"))

    val first: Forum? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}
