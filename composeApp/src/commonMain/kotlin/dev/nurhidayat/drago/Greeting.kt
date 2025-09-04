package dev.nurhidayat.drago
import dev.nurhidayat.drago.Env
class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return "Hello ${Env.APP_NAME}, ${platform.name}!"
    }
}