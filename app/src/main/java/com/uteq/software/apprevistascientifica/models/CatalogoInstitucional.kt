package com.uteq.software.apprevistascientifica.models

object CatalogoInstitucional {
    const val CAMPUS = "https://www.uteq.edu.ec/assets/images/news/pagina/bienvenidos-a-la-uteq-guia-practica-para-estudiantes-nuevos-portada-uteq.jpg"
    private const val BASE = "https://revistas.uteq.edu.ec/public/journals/"

    fun portada(id: String, original: String): String = revistas().firstOrNull { it.id == id }?.portada ?: original

    fun revistas() = listOf(
        Revista("3", "Revista de Ciencias Sociales y Económicas", "CSYE", BASE + "3/journalThumbnail_es_ES.jpg", "Investigación social, educación y economía."),
        Revista("2", "Ciencia y Tecnología", "CYT", BASE + "2/cover_issue_125_en_US.jpg", "Investigaciones en ciencias agrarias, ambientales y de la vida."),
        Revista("1", "Revista InGenio", "InGenio", BASE + "1/cover_issue_124_en_US.jpg", "Investigación científica en las áreas de ingeniería.")
    )
}
