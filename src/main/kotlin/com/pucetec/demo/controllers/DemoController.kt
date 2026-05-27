package com.pucetec.demo.controllers

import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class DemoController {

    private val logger = LoggerFactory.getLogger(DemoController::class.java)

    @GetMapping("/api/hello")
    fun sayHello(): String {
        return "Hello World!"
    }

    @GetMapping("/api/hello-object")
    fun sayHelloObject(): Response {
        return Response(
            message = "Hello World!",
            from = "Spring Framework"
            )

    }

    //Esxisten difernectes tipos de log
    //Se conocen como NIVELES de log
    // INFO, WANR, ERROR

    @GetMapping("/api/info")
    fun info(): Response {
        val message: String = "Este es un mensaje informativo"
        logger.info(message)
        return Response(
            message = message,
            from = "Spring Framework"
        )
    }

    @GetMapping("/api/warn")
    fun warn(): Response {
        val message: String = "Este es un mensaje de WANRNING"
        logger.warn(message)
        return Response(
            message = message,
            from = "Spring Framework"
        )
    }

    @GetMapping("/api/error")
    fun error(): Response {
        val message: String = "Este es un mensaje de ERROR"
        logger.error(message)
        return Response(
            message = message,
            from = "Spring Framework"
        )
    }


    }


data class Response(
    val message: String,
    val from: String
)