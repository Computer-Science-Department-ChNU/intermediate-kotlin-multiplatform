package ua.edu.chnu.kkn.organise

import ua.edu.chnu.kkn.organise.data.about.Platform

class JsPlatform: Platform {
    override val name: String = "Web with Kotlin/JS"
}

actual fun getPlatform(): Platform = JsPlatform()