package com.example.currency.core.service.impl

import com.example.currency.core.service.CurrencyService
import com.example.currency.generator.rpc.Currency
import com.example.currency.generator.rpc.CurrencyServiceGrpcKt
import com.google.protobuf.Empty
import kotlinx.coroutines.flow.Flow
import net.devh.boot.grpc.client.inject.GrpcClient
import org.springframework.stereotype.Service

@Service
class CurrencyServiceImpl : CurrencyService {

    @GrpcClient("currency-generator")
    private lateinit var currencyStub: CurrencyServiceGrpcKt.CurrencyServiceCoroutineStub

    override fun getCurrenciesStream(): Flow<Currency> {
        return currencyStub.sendCurrencies(Empty.getDefaultInstance())
    }

}