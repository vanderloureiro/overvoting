package dev.vanderloureiro.overvoting

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class OvervotingApplication

fun main(args: Array<String>) {
	runApplication<OvervotingApplication>(*args)
}
