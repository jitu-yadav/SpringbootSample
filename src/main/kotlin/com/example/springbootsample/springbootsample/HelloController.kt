package com.example.springbootsample.springbootsample

import org.springframework.web.bind.annotation.RestController
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import java.util.concurrent.atomic.AtomicLong

@RestController
class HelloContoller {

    companion object {
        private const val template = "Hello %s"
    }

    private val counter = AtomicLong()

    @GetMapping("/greeting")
    fun greeting(@RequestParam param: String = "Jisha") = Greeting(counter.incrementAndGet(), String.format(template, param))
}