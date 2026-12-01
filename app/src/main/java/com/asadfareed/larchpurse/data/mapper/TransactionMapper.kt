package com.asadfareed.larchpurse.data.mapper

import com.asadfareed.larchpurse.data.local.TransactionEntity
import com.asadfareed.larchpurse.domain.model.Category
import com.asadfareed.larchpurse.domain.model.NewTransaction
import com.asadfareed.larchpurse.domain.model.Transaction
import java.time.Instant

fun TransactionEntity.toDomain(): Transaction = Transaction(
    id = id,
    title = title,
    subtitle = subtitle,
    amount = amountMinor,
    category = runCatching { Category.valueOf(category) }.getOrDefault(Category.TRANSFER),
    timestamp = Instant.ofEpochMilli(timestamp),
)

fun NewTransaction.toEntity(): TransactionEntity = TransactionEntity(
    title = title,
    subtitle = subtitle,
    amountMinor = amount,
    category = category.name,
    timestamp = timestamp.toEpochMilli(),
)
