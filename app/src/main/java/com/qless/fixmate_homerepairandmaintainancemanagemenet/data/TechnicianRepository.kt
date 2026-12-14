package com.qless.fixmate_homerepairandmaintainancemanagemenet.data

import android.content.Context
import com.qless.fixmate_homerepairandmaintainancemanagemenet.ui.theme.models.FeaturedTechnician
import org.json.JSONArray
import org.json.JSONObject

object TechnicianRepository {
    private const val PREFS_NAME = "fixmate_technicians_prefs"
    private const val KEY_TECHNICIANS_JSON = "technicians_json"

    val defaultTechnicians = listOf(
        FeaturedTechnician(
            id = "TECH-1001",
            name = "Alex Johnson",
            service = "Plumbing",
            rating = "4.9 ★",
            price = "$45/hr",
            phone = "+1 (555) 234-5678",
            email = "alex.plumbing@fixmate.com",
            experienceYears = 8,
            totalJobs = 142,
            emoji = "👨‍🔧",
            bio = "Master plumber specializing in pipe leaks, water heaters, and bathroom fitting installations.",
            location = "Downtown Metro",
            isVerified = true,
            isAvailable = true
        ),
        FeaturedTechnician(
            id = "TECH-1002",
            name = "Sarah Smith",
            service = "Electrical",
            rating = "4.8 ★",
            price = "$50/hr",
            phone = "+1 (555) 345-6789",
            email = "sarah.electric@fixmate.com",
            experienceYears = 6,
            totalJobs = 98,
            emoji = "👩‍🔧",
            bio = "Licensed electrician for main panel upgrades, short circuit repairs, and smart switch setups.",
            location = "North Suburbs",
            isVerified = true,
            isAvailable = true
        ),
        FeaturedTechnician(
            id = "TECH-1003",
            name = "David Miller",
            service = "AC Repair",
            rating = "4.9 ★",
            price = "$55/hr",
            phone = "+1 (555) 456-7890",
            email = "david.hvac@fixmate.com",
            experienceYears = 10,
            totalJobs = 210,
            emoji = "👨‍🏭",
            bio = "Certified HVAC specialist. Air filter replacement, refrigerant gas refill, and compressor servicing.",
            location = "Central West",
            isVerified = true,
            isAvailable = true
        ),
        FeaturedTechnician(
            id = "TECH-1004",
            name = "Emma Davis",
            service = "Painting",
            rating = "4.7 ★",
            price = "$40/hr",
            phone = "+1 (555) 567-8901",
            email = "emma.paint@fixmate.com",
            experienceYears = 5,
            totalJobs = 75,
            emoji = "👩‍🎨",
            bio = "Interior and exterior painter. Precision detail work, wall patching, and waterproofing.",
            location = "East Bay Area",
            isVerified = true,
            isAvailable = true
        ),
        FeaturedTechnician(
            id = "TECH-1005",
            name = "Marcus Vance",
            service = "Carpentry",
            rating = "4.9 ★",
            price = "$48/hr",
            phone = "+1 (555) 678-9012",
            email = "marcus.carpentry@fixmate.com",
            experienceYears = 7,
            totalJobs = 115,
            emoji = "🔨",
            bio = "Custom woodwork, door hinges, kitchen cabinets repair, and modular furniture assembly.",
            location = "South Metro",
            isVerified = true,
            isAvailable = true
        )
    )

    fun getTechnicians(context: Context): List<FeaturedTechnician> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val jsonStr = prefs.getString(KEY_TECHNICIANS_JSON, null)
            ?: return saveAndReturnDefault(context)

        return try {
            val jsonArray = JSONArray(jsonStr)
            val list = mutableListOf<FeaturedTechnician>()
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                list.add(
                    FeaturedTechnician(
                        id = obj.optString("id", "TECH-${i + 1000}"),
                        name = obj.optString("name", "Technician"),
                        service = obj.optString("service", "General Repair"),
                        rating = obj.optString("rating", "5.0 ★"),
                        price = obj.optString("price", "$45/hr"),
                        phone = obj.optString("phone", "+1 (555) 000-0000"),
                        email = obj.optString("email", ""),
                        experienceYears = obj.optInt("experienceYears", 3),
                        totalJobs = obj.optInt("totalJobs", 1),
                        emoji = obj.optString("emoji", "👨‍🔧"),
                        bio = obj.optString("bio", "Verified professional technician."),
                        location = obj.optString("location", "Metro Area"),
                        isVerified = obj.optBoolean("isVerified", true),
                        isAvailable = obj.optBoolean("isAvailable", true)
                    )
                )
            }
            if (list.isEmpty()) saveAndReturnDefault(context) else list
        } catch (_: Exception) {
            saveAndReturnDefault(context)
        }
    }

    fun registerTechnician(context: Context, technician: FeaturedTechnician) {
        val currentList = getTechnicians(context).toMutableList()
        val existingIndex = currentList.indexOfFirst {
            it.id == technician.id || (technician.email.isNotEmpty() && it.email.equals(technician.email, ignoreCase = true))
        }

        if (existingIndex >= 0) {
            currentList[existingIndex] = technician
        } else {
            currentList.add(0, technician)
        }
        saveTechnicians(context, currentList)
    }

    private fun saveTechnicians(context: Context, technicians: List<FeaturedTechnician>) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val jsonArray = JSONArray()
        for (tech in technicians) {
            val obj = JSONObject().apply {
                put("id", tech.id)
                put("name", tech.name)
                put("service", tech.service)
                put("rating", tech.rating)
                put("price", tech.price)
                put("phone", tech.phone)
                put("email", tech.email)
                put("experienceYears", tech.experienceYears)
                put("totalJobs", tech.totalJobs)
                put("emoji", tech.emoji)
                put("bio", tech.bio)
                put("location", tech.location)
                put("isVerified", tech.isVerified)
                put("isAvailable", tech.isAvailable)
            }
            jsonArray.put(obj)
        }
        prefs.edit().putString(KEY_TECHNICIANS_JSON, jsonArray.toString()).apply()
    }

    private fun saveAndReturnDefault(context: Context): List<FeaturedTechnician> {
        saveTechnicians(context, defaultTechnicians)
        return defaultTechnicians
    }
}
