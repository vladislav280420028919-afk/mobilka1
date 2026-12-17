package com.example.mo_32_1_daniil_list.data

import java.util.UUID
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    indices = [Index("id")]
)
data class Faculty(
    @PrimaryKey val id: UUID = UUID.randomUUID(),
    @ColumnInfo(name="faculty_name") var name: String = ""
)
