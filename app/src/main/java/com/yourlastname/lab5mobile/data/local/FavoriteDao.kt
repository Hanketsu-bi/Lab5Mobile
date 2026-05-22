package com.yourlastname.lab5mobile.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {

    @Query("SELECT * FROM favorite")
    fun getFavorites(): Flow<List<FavoriteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: FavoriteEntity)

    @Query("""
        DELETE FROM favorite 
        WHERE departure_code = :departureCode 
        AND destination_code = :destinationCode
    """)
    suspend fun deleteFavorite(departureCode: String, destinationCode: String)

    @Query("""
        SELECT EXISTS(
            SELECT 1 FROM favorite 
            WHERE departure_code = :departureCode 
            AND destination_code = :destinationCode
        )
    """)
    fun isFavorite(departureCode: String, destinationCode: String): Flow<Boolean>
}