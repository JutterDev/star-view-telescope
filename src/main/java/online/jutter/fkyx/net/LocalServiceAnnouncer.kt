package online.jutter.fkyx.net

import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component
import java.net.*

@Component
class LocalServiceAnnouncer : CommandLineRunner {

    @Value("\${app.telescope-name}")
    private val telescopeName: String? = null

    @Throws(Exception::class)
    override fun run(vararg args: String?) {
        val message = "APP_NAME:${telescopeName};PORT:8080"
        val buffer = message.toByteArray()

        val broadcastAddress = InetAddress.getByName(BROADCAST_ADDRESS)

        Thread(Runnable {
            try {
                DatagramSocket().use { socket ->

                    socket.broadcast = true

                    while (!Thread.currentThread().isInterrupted()) {

                        val packet = DatagramPacket(
                            buffer, buffer.size, broadcastAddress, PORT
                        )
                        socket.send(packet)

                        Thread.sleep(5000)
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }).start()
    }

    companion object {
        private const val BROADCAST_ADDRESS = "255.255.255.255"
        private const val PORT = 8888
    }
}