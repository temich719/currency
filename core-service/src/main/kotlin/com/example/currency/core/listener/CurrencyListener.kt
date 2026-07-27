package com.example.currency.core.listener

import com.example.currency.core.service.CurrencyService
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.retryWhen
import kotlinx.coroutines.launch
import org.springframework.boot.context.event.ApplicationReadyEvent
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Component
import java.io.IOException

@Component
class CurrencyListener(
    private val currencyService: CurrencyService
) {

    private val applicationScope = CoroutineScope(Dispatchers.Default + SupervisorJob())

    companion object {
        private const val WAIT_NETWORK_DELAY = 3000L
    }

    @EventListener(ApplicationReadyEvent::class)
    fun listenCurrencies() {
        applicationScope.launch {
            currencyService.getCurrenciesStream()
                .retryWhen { cause, attempt ->
                    println("Стрим упал из-за ${cause.message}. Попытка переподключения #$attempt")
                    delay(WAIT_NETWORK_DELAY)
                    cause is IOException // явно указываем что retry только при сетевых ошибках должен быть
                }.collect { response ->
                    println("Received response name = ${response.name} cents = ${response.cents}")
                }
        }
    }

}