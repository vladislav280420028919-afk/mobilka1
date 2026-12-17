package com.example.mo_32_1_daniil_list.repository

import com.example.mo_32_1_daniil_list.data.Faculty
import com.example.mo_32_1_daniil_list.data.Group
import com.example.mo_32_1_daniil_list.data.Student
import com.example.mo_32_1_daniil_list.database.ListDAO
import kotlinx.coroutines.flow.Flow
import java.util.UUID

class OfflineDBRepository(val dao: ListDAO): DBRepository {
    override fun getFaculty(): Flow<List<Faculty>> = dao.getFaculty()
    override suspend fun insertFaculty(faculty: Faculty) = dao.insertFaculty(faculty)
    override suspend fun updateFaculty(faculty: Faculty) = dao.updateFaculty(faculty)
    override suspend fun insertAllFaculty(facultyList: List<Faculty>) = dao.insertAllFaculty(facultyList)
    override suspend fun deleteFaculty(faculty: Faculty) = dao.deleteFaculty(faculty)
    override suspend fun deleteAllFaculties() = dao.deleteAllFaculties()

    override fun getAllGroups(): Flow<List<Group>> = dao.getAllGroups()
    override fun getFacultyGroups(facultyID: UUID): Flow<List<Group>> = dao.getFacultyGroups(facultyID)
    override suspend fun insertGroup(group: Group) = dao.insertGroup(group)
    override suspend fun deleteGroup(group: Group) = dao.deleteGroup(group)
    override suspend fun deleteAllGroups() = dao.deleteAllGroups()

    override fun getAllStudents(): Flow<List<Student>> = dao.getAllStudents()
    override suspend fun getGroupStudents(groupID: UUID): Flow<List<Student>> = dao.getGroupStudents(groupID)
    override suspend fun insertStudent(student: Student) = dao.insertStudent(student)
    override suspend fun deleteStudent(student: Student) = dao.deleteStudent(student)
    override suspend fun deleteAllStudents() = dao.deleteAllStudents()
}