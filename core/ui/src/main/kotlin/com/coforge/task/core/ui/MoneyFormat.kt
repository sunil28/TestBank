package com.coforge.task.core.ui

import com.coforge.task.core.common.Money
import java.math.BigDecimal
import java.text.NumberFormat
import java.util.Currency
import java.util.Locale

fun Money.format(locale: Locale = Locale.UK): String {
    val currency = Currency.getInstance(currencyCode)
    val formatter = NumberFormat.getCurrencyInstance(locale).apply { this.currency = currency }
    return formatter.format(BigDecimal.valueOf(minorUnits, currency.defaultFractionDigits))
}
