package com.asadfareed.larchpurse.data.demo

import com.asadfareed.larchpurse.domain.model.CardNetwork
import com.asadfareed.larchpurse.domain.model.Category
import com.asadfareed.larchpurse.domain.model.Contact
import com.asadfareed.larchpurse.domain.model.NewTransaction
import com.asadfareed.larchpurse.domain.model.PaymentCard
import java.time.Clock
import java.time.Duration

/**
 * Deterministic demo content so the app looks alive on first launch.
 * In production this would be replaced by a remote data source.
 */
object DemoData {

    val contacts = listOf(
        Contact("c1", "Sara Khan", "@sarak"),
        Contact("c2", "Daniel Moore", "@dmoore"),
        Contact("c3", "Aisha Raza", "@aisha.r"),
        Contact("c4", "Leo Martins", "@leom"),
        Contact("c5", "Hina Malik", "@hinam"),
        Contact("c6", "Omar Siddiqui", "@omars"),
    )

    val cards = listOf(
        PaymentCard(
            id = "card_main",
            holder = "ASAD FAREED",
            last4 = "4821",
            expiry = "08/29",
            network = CardNetwork.DEBIT,
            isVirtual = false,
            monthlyLimit = 300_000,
            spentThisMonth = 128_450,
        ),
        PaymentCard(
            id = "card_virtual",
            holder = "ASAD FAREED",
            last4 = "9034",
            expiry = "11/27",
            network = CardNetwork.CREDIT,
            isVirtual = true,
            monthlyLimit = 50_000,
            spentThisMonth = 21_990,
        ),
    )

    private data class Seed(
        val title: String,
        val subtitle: String,
        val amount: Long,
        val category: Category,
        val hoursAgo: Long,
    )

    private val seeds = listOf(
        Seed("Electronics store", "Shopping · Card ••4821", -12_900, Category.SHOPPING, 3),
        Seed("Ride share", "Ride to office", -1_450, Category.TRANSPORT, 7),
        Seed("Sara Khan", "Received · Dinner split", 4_200, Category.TRANSFER, 20),
        Seed("Corner café", "Coffee", -650, Category.FOOD, 26),
        Seed("Video streaming", "Monthly subscription", -1_599, Category.ENTERTAINMENT, 40),
        Seed("Power utility", "Electricity bill", -8_730, Category.BILLS, 52),
        Seed("Food delivery", "Lunch order", -2_340, Category.FOOD, 70),
        Seed("Music streaming", "Premium family", -1_699, Category.ENTERTAINMENT, 96),
        Seed("Online marketplace", "Headphones", -6_499, Category.SHOPPING, 110),
        Seed("Fuel station", "Fuel", -5_200, Category.TRANSPORT, 130),
        Seed("Employer payroll", "Monthly salary", 540_000, Category.SALARY, 150),
        Seed("Diagnostic lab", "Annual check-up", -4_500, Category.HEALTH, 190),
        Seed("Fitness club", "Membership", -3_000, Category.HEALTH, 230),
        Seed("Clothing store", "Clothing", -9_850, Category.SHOPPING, 280),
        Seed("Internet provider", "Internet bill", -4_299, Category.BILLS, 320),
        Seed("BBQ restaurant", "Dinner with team", -7_600, Category.FOOD, 380),
        Seed("Daniel Moore", "Sent · Concert tickets", -12_000, Category.TRANSFER, 430),
        Seed("Cinema", "Movie night", -2_400, Category.ENTERTAINMENT, 500),
        Seed("Freelance client", "Mobile app milestone", 180_000, Category.SALARY, 560),
        Seed("Grocery delivery", "Groceries", -5_640, Category.FOOD, 620),
        Seed("Ride share", "Airport drop", -3_150, Category.TRANSPORT, 700),
        Seed("Bookstore", "Books", -4_380, Category.SHOPPING, 800),
        Seed("Gas utility", "Gas bill", -2_910, Category.BILLS, 900),
        Seed("Employer payroll", "Monthly salary", 540_000, Category.SALARY, 870),
        Seed("Opening deposit", "Account funded", 250_000, Category.TRANSFER, 1_400),
    )

    fun transactions(clock: Clock): List<NewTransaction> {
        val now = clock.instant()
        return seeds.map {
            NewTransaction(
                title = it.title,
                subtitle = it.subtitle,
                amount = it.amount,
                category = it.category,
                timestamp = now.minus(Duration.ofHours(it.hoursAgo)),
            )
        }
    }
}
