package online.jutter.fkyx.net

import online.jutter.fkyx.common.ext.createWrapperResponse
import online.jutter.fkyx.net.base.BASE_API_PATH
import org.springframework.beans.factory.annotation.Value
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestMethod
import org.springframework.web.bind.annotation.RestController

@Suppress("Unused")
@RestController
@RequestMapping(
        value = ["$BASE_API_PATH/command"],
        produces = ["application/json; charset=utf-8"]
)
class ComandController {

    @Value("\${app.telescope-name}")
    private val telescopeName: String? = null

    @RequestMapping(
        value = ["info"],
        method = [RequestMethod.GET],
    )
    fun info() = createWrapperResponse {
        TelescopeInfo(
            name = telescopeName ?: "unnamed",
            lat = 0f,
            lon = 0f,
        )
    }
}

data class TelescopeInfo(
    val name: String,
    val lat: Float,
    val lon: Float,
)