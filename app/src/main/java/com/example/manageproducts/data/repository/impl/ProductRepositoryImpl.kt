package com.example.manageproducts.data.repository.impl

import android.util.Log
import com.example.manageproducts.BuildConfig
import com.example.manageproducts.data.network.dto.ProductDto
import com.example.manageproducts.data.repository.ProductRepository
import com.example.manageproducts.domain.model.Product
import com.example.manageproducts.utils.TableNames
import com.example.manageproducts.utils.TableSchemas
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.storage.Storage
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val postgrest: Postgrest,
    private val storage: Storage,
) : ProductRepository {
    override suspend fun createProduct(product: Product): Boolean {
        return try {
            val productDto = ProductDto(
                name = product.name,
                indActive = true
            )
            postgrest.from(TableSchemas.MAESTRO,TableNames.PRODUCTOS).insert(productDto)
            true
        } catch (e: java.lang.Exception) {
            Log.i("Error", e.toString())
            throw e
        }
    }

    override suspend fun getProducts(): List<ProductDto>? {
        val result = postgrest.from(TableSchemas.MAESTRO,TableNames.PRODUCTOS)
            .select().decodeList<ProductDto>()
        return result
    }


    override suspend fun getProduct(id: String): ProductDto {
        return postgrest.from(TableSchemas.MAESTRO,TableNames.PRODUCTOS)
            .select {
            filter {
                eq("uuid", id)
            }
        }.decodeSingle<ProductDto>()
    }

    override suspend fun deleteProduct(id: String) {
        postgrest.from(TableSchemas.MAESTRO,TableNames.PRODUCTOS).delete {
            filter {
                eq("uuid", id)
            }
        }
    }

    override suspend fun updateProduct(
        id: String,
        name: String,
        price: Double,
        imageName: String,
        imageFile: ByteArray
    ) {
        if (imageFile.isNotEmpty()) {
            val imagePath =
                storage["product_snack_bucket"].upload(
                    path = "$imageName.png",
                    data = imageFile,
                ).path
            //val imageUrl = storage.from("product_snack_bucket").publicUrl(imagePath)
            val imageUrl = storage.from("product_snack_bucket").publicUrl(imagePath)



            postgrest.from(TableSchemas.MAESTRO,TableNames.PRODUCTOS).update({
                set("product_name", name)
                set("price", price)
                set("image", imageUrl)
            }) {
                filter {
                    eq("uuId", id)
                }
            }
        } else {
            postgrest.from(TableSchemas.MAESTRO,TableNames.PRODUCTOS).update({
                set("product_name", name)
                set("price", price)
            }) {
                filter {
                    eq("uuId", id)
                }
            }
        }
    }

    private fun buildImageUrla(imageFileName: String) =
        "${BuildConfig.SUPABASE_URL}/storage/v1/object/public/${imageFileName}".replace(" ", "%20")

    private fun buildImageUrl(imagePath: String) =
        "${BuildConfig.SUPABASE_URL}/storage/v1/object/public/$imagePath".replace(" ", "%20")

}