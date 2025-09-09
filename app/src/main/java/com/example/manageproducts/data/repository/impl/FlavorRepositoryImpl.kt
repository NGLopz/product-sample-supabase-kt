package com.example.manageproducts.data.repository.impl

import android.util.Log
import com.example.manageproducts.data.network.dto.FlavorsDto
import com.example.manageproducts.data.network.dto.ProductDto
import com.example.manageproducts.data.repository.FlavorRepository
import com.example.manageproducts.domain.model.Flavor
import com.example.manageproducts.utils.TableNames
import com.example.manageproducts.utils.TableSchemas
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.storage.Storage
import javax.inject.Inject

class FlavorRepositoryImpl @Inject constructor(
    private val postgrest: Postgrest,
    private val storage: Storage,
) : FlavorRepository {

    override suspend fun createFlavor(flavor: Flavor): Boolean {
        return try {
            val flavorDto = FlavorsDto(
                name = flavor.name,
                indActive = true
            )
            postgrest.from(TableSchemas.MAESTRO,TableNames.SABORES).insert(flavorDto)
            true
        } catch (e: java.lang.Exception) {
            Log.i("Error", e.toString())
            throw e
        }
    }

    override suspend fun getFlavors(): List<FlavorsDto>? {
        val result = postgrest.from(TableSchemas.MAESTRO,TableNames.SABORES)
            .select().decodeList<FlavorsDto>()
        return result
    }

    override suspend fun getFlavor(id: String): FlavorsDto {
        return postgrest.from(TableSchemas.MAESTRO,TableNames.SABORES)
            .select {
                filter {
                    eq("uuid", id)
                }
            }.decodeSingle<FlavorsDto>()
    }

    override suspend fun deleteFlavor(id: String) {
        postgrest.from(TableSchemas.MAESTRO,TableNames.SABORES).delete {
            filter {
                eq("uuid", id)
            }
        }
    }

    override suspend fun updateFlavor(id: String, name: String) {
        postgrest.from(TableSchemas.MAESTRO,TableNames.SABORES).update({
            set("product_name", name)
        }) {
            filter {
                eq("uuId", id)
            }
        }
    }
}