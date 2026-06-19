package com.github.clahres.valueclassdebuggererror

import java.math.BigDecimal
import kotlinx.serialization.Serializable

@JvmInline
@Serializable
value class Amount(val value: @Serializable(with = BigDecimalSerializer::class) BigDecimal) {

  companion object {
    val ONE = Amount(BigDecimal.ONE)
  }
}
