package com.india.math.billing

enum class Entitlement { STEPS, HINTS, PACKS }

object EntitlementManager {
    fun has(entitlement: Entitlement): Boolean {
        // TODO: query purchases and cache; MVP stub returns false
        return false
    }
}


