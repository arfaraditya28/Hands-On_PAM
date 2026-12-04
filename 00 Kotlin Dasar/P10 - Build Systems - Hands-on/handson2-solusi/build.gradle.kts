// Hands-on 2: Custom Gradle Task — Solusi

version = "1.0.0"

tasks.register("printProjectInfo") {
    group = "kotlin dasar"
    description = "Mencetak nama project, versi project, dan versi Gradle"

    doLast {
        // doLast dijalankan pada execution phase, bukan configuration phase.
        println("Nama project: " + project.name)
        println("Versi project: " + project.version)
        println("Versi Gradle: " + gradle.gradleVersion)
    }
}
