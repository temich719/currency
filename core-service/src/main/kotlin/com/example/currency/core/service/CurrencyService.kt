package com.example.currency.core.service

import com.example.currency.generator.rpc.Currency
import kotlinx.coroutines.flow.Flow

interface CurrencyService {

    fun getCurrenciesStream(): Flow<Currency>

}