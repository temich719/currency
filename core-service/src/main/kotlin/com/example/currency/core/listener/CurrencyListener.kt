package com.example.currency.core.listener

import com.example.currency.core.service.CurrencyService
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.springframework.boot.context.event.ApplicationReadyEvent
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Component

@Component
class CurrencyListener(
    private val currencyService: CurrencyService
) {

    private val applicationScope = CoroutineScope(Dispatchers.Default)

    @EventListener(ApplicationReadyEvent::class)
    fun listenCurrencies() {
        applicationScope.launch {
            currencyService.getCurrenciesStream().collect { response ->
                println("Received response name = ${response.name} cents = ${response.cents}")
            }
        }
    }

}