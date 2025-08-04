package com.nanda.pertemuan12tugas1.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Update
import androidx.room.Delete
import androidx.room.Query
import com.nanda.pertemuan12tugas1.Friend

@Dao
interface FriendDao {
    @Query("SELECT * FROM friends")
    fun getAllFriends(): List<Friend>

    @Insert
    fun insert(friend: Friend)

    @Update
    fun update(friend: Friend)

    @Delete
    fun delete(friend: Friend)
}