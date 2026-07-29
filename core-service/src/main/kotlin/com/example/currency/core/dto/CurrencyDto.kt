package com.example.currency.core.dto

import com.fasterxml.jackson.annotation.JsonProperty

data class CurrencyDto(
    @field:JsonProperty("name")
    private val name: String,
    @field:JsonProperty("cents")
    private val cents: Int
) {
    override fun toString(): String {
        return "CurrencyDto(name='$name', cents=$cents)"
    }
}
