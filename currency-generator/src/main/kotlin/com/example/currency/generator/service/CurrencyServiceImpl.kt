package com.example.currency.generator.service

import com.example.currency.generator.rpc.Currency
import com.example.currency.generator.rpc.CurrencyServiceGrpcKt
import com.example.currency.lib.model.constants.CurrencyName
import com.google.protobuf.Empty
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import net.devh.boot.grpc.server.service.GrpcService
import org.springframework.beans.factory.annotation.Value
import kotlin.random.Random
import kotlin.random.nextInt

@GrpcService
class CurrencyServiceImpl(
    @param:Value("\${currency.base.usd}") val baseUsdValue: Int,
    @param:Value("\${currency.base.eur}") val baseEurValue: Int
) : CurrencyServiceGrpcKt.CurrencyServiceCoroutineImplBase() {

    companion object {
        private const val DEVIATION: Int = 10
        private const val DELAY: Long = 5000
    }

    override fun sendCurrencies(request: Empty): Flow<Currency> = flow {
        while (true) {
            val usd = calculateCurrencyNextValue(baseUsdValue)
            val eur = calculateCurrencyNextValue(baseEurValue)
            val currencyUsd = Currency.newBuilder()
                .setName(CurrencyName.USD.name)
                .setCents(usd)
                .build()
            val currencyEur = Currency.newBuilder()
                .setName(CurrencyName.EUR.name)
                .setCents(eur)
                .build()
            emit(currencyUsd)
            emit(currencyEur)
            delay(DELAY)
        }
    }

    private fun calculateCurrencyNextValue(baseValue: Int): Int {
        return Random.nextInt((baseValue - DEVIATION)..(baseValue + DEVIATION))
    }
}