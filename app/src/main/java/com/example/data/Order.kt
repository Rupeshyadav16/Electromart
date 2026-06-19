package com.example.data

import java.util.UUID

data class UserAddress(
    val id: String = UUID.randomUUID().toString(),
    val fullName: String,
    val phoneNumber: String,
    val addressLine1: String,
    val addressLine2: String = "",
    val landmark: String = "",
    val city: String,
    val state: String,
    val pincode: String,
    val type: String = "Home", // e.g., "Home", "Office"
    val isDefault: Boolean = false
)

data class CartItem(
    val product: Product,
    val selectedVariant: ProductVariant?,
    val quantity: Int
) {
    val totalPrice: Double
        get() = (product.salePrice + (selectedVariant?.priceDelta ?: 0.0)) * quantity
}

enum class OrderStatus(val label: String) {
    PENDING("Pending"),
    CONFIRMED("Confirmed"),
    SHIPPED("Shipped"),
    OUT_FOR_DELIVERY("Out for Delivery"),
    DELIVERED("Delivered"),
    CANCELLED("Cancelled")
}

data class Order(
    val id: String = UUID.randomUUID().toString().substring(0, 8).uppercase(),
    val orderNumber: String = "ORD-${System.currentTimeMillis().toString().takeLast(6)}",
    val date: String,
    val address: UserAddress,
    val items: List<CartItem>,
    val subtotal: Double,
    val shippingFee: Double,
    val tax: Double,
    val discount: Double,
    val finalTotal: Double,
    val paymentMethod: String,
    val status: OrderStatus,
    val deliveryPersonName: String = "Vikram Sharma",
    val deliveryPhone: String = "+91 98765-43210",
    val expectedDeliveryDate: String = "Next Business Day",
    val otp: String = "4815"
)

enum class SenderType {
    USER, AI
}

data class ChatMessage(
    val sender: SenderType,
    val message: String,
    val timestamp: Long = System.currentTimeMillis()
)
