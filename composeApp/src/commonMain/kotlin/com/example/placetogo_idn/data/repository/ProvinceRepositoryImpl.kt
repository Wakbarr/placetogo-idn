package com.example.placetogo_idn.data.repository

import com.example.placetogo_idn.data.local.SeedData
import com.example.placetogo_idn.data.local.db.PlaceToGoDatabase
import com.example.placetogo_idn.domain.model.Province
import com.example.placetogo_idn.domain.repository.ProvinceRepository
import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class ProvinceRepositoryImpl(private val db: PlaceToGoDatabase) : ProvinceRepository {

    private val queries = db.placeToGoDatabaseQueries

    override fun getAllProvinces(): Flow<List<Province>> {
        return queries.selectAllProvinces()
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { list ->
                list.map { row ->
                    Province(
                        id = row.id,
                        name = row.name,
                        imageUrl = row.imageUrl,
                        description = row.description,
                        placeCount = row.placeCount.toInt()
                    )
                }
            }
    }

    override suspend fun getProvinceById(id: String): Province? = withContext(Dispatchers.IO) {
        queries.selectProvinceById(id).executeAsOneOrNull()?.let { row ->
            Province(
                id = row.id,
                name = row.name,
                imageUrl = row.imageUrl,
                description = row.description,
                placeCount = row.placeCount.toInt()
            )
        }
    }

    override suspend fun seedIfEmpty() = withContext(Dispatchers.IO) {
        val count = queries.selectAllProvinces().executeAsList().size
        if (count == 0) {
            SeedData.provinces.forEach { province ->
                queries.insertProvince(
                    id = province.id,
                    name = province.name,
                    imageUrl = province.imageUrl,
                    description = province.description,
                    placeCount = province.placeCount.toLong()
                )
            }
        }
    }
}
