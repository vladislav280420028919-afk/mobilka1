package com.example.mo_32_1_daniil_list.data

import java.util.UUID
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.ForeignKey

@Entity(tableName = "groups",
    indices = [Index("id"), Index("faculty_id")],
    foreignKeys = [
        ForeignKey(
            entity = Faculty::class,
            parentColumns = ["id"],
            childColumns = ["faculty_id"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Group(
    @PrimaryKey val id : UUID = UUID.randomUUID(),
    @ColumnInfo(name="group_name")var name : String = "",
    @ColumnInfo(name="faculty_id") var facultyID : UUID?=null
)
