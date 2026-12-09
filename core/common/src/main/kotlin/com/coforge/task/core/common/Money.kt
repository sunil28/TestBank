package com.coforge.task.core.common

/** Amount in minor units (pence for GBP) so no floating point is involved. */
data class Money(val minorUnits: Long, val currencyCode: String)
