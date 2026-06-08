package online.jutter.fkyx.net

import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component
import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress
import java.net.MulticastSocket

@Component
class LocalServiceAnnouncer : CommandLineRunner {

    @Value("\${app.telescope-name}")
    private val telescopeName: String? = null

    @Throws(Exception::class)
    override fun run(vararg args: String?) {
        val message = "APP_NAME:${telescopeName};PORT:8080"
        val buffer = message.toByteArray()

        val group = InetAddress.getByName(MULTICAST_ADDRESS)

        Thread(Runnable {
            try {
                MulticastSocket().use { socket ->

                    val localhost = InetAddress.getLocalHost()
                    val networkInterface = java.net.NetworkInterface.getByInetAddress(localhost)

                    socket.networkInterface = networkInterface
                    while (!Thread.currentThread().isInterrupted()) {
                        val packet = DatagramPacket(
                            buffer, buffer.size, group, PORT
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
        private const val MULTICAST_ADDRESS = "224.0.0.1"
        private const val PORT = 8888
    }
}