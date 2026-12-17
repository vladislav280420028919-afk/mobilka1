package com.example.mo_32_1_daniil_list.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import com.example.mo_32_1_daniil_list.MyApplication
import com.example.mo_32_1_daniil_list.data.Faculty
import com.example.mo_32_1_daniil_list.data.Group
import com.example.mo_32_1_daniil_list.data.ListOfFaculty
import com.example.mo_32_1_daniil_list.data.Student
import com.example.mo_32_1_daniil_list.database.ListDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import java.lang.IllegalStateException

class MainRepository private constructor(){
    companion object{
        private var INSTANCE : MainRepository?=null

        fun getInstance(): MainRepository {
            if(INSTANCE==null)
            {
                INSTANCE= MainRepository()
            }
            return INSTANCE?:
            throw kotlin.IllegalStateException("Репозиторий не инициализирован")
        }
    }
    /*var listOfFaculty : MutableLiveData<ListOfFaculty?> = MutableLiveData()
    var faculty : MutableLiveData<Faculty?> = MutableLiveData()

    fun addFaculty(faculty: Faculty) {
        val listTmp = (listOfFaculty.value ?: ListOfFaculty()).apply {
            items.add(faculty)
        }
        listOfFaculty.postValue(listTmp)
        setCurrentFaculty(faculty)
    }
    fun updateFaculty(faculty: Faculty) {
        val position = getFacultyPosition(faculty)
        if (position<0) addFaculty(faculty)
        else {
            val listTmp = listOfFaculty.value!!
            listTmp.items[position]=faculty
            listOfFaculty.postValue(listTmp)
        }
    }
    fun deleteFaculty(faculty: Faculty) {
        val listTmp = listOfFaculty.value!!
        if(listTmp.items.remove(faculty)){
            listOfFaculty.postValue((listTmp))
        }
        setCurrentFaculty(0)
    }

    fun getFacultyPosition(faculty: Faculty):Int = listOfFaculty.value?.items?.indexOfFirst{
        it.id==faculty.id } ?: -1
    fun getFacultyPosition()=getFacultyPosition(faculty.value?: Faculty())

    fun setCurrentFaculty(position : Int) {
        if(listOfFaculty.value==null || position<0 || (listOfFaculty.value?.items?.size!!<=position))
            return
        setCurrentFaculty(listOfFaculty.value?.items!![position])
    }
    fun setCurrentFaculty(_faculty: Faculty){
        faculty.postValue((_faculty))
    }*/
    private val listDB by lazy {
        OfflineDBRepository(ListDatabase.getDatabase(MyApplication.context).listDAO())
    }

    private val myCoroutineScope = CoroutineScope(Dispatchers.Main)// или .IO

    fun onDestroy(){
        myCoroutineScope.cancel()
    }

    val groupStudents
        get() = listOfStudent.value?.filter {it.groupID == (group.value?.id ?: 0)}?.sortedBy {it.shortName} ?: listOf()

    val faculty : MutableLiveData<Faculty> = MutableLiveData()
    val group : MutableLiveData<Group> = MutableLiveData()
    val student : MutableLiveData<Student> = MutableLiveData()

    val listOfFaculty: LiveData<List<Faculty>> = listDB.getFaculty().asLiveData()

    fun addFaculty(faculty: Faculty) {
        myCoroutineScope.launch {
            listDB.insertFaculty(faculty)
            setCurrentFaculty(faculty)
        }
    }
    fun updateFaculty (faculty: Faculty){
        addFaculty(faculty)
    }
    fun deleteFaculty(faculty: Faculty){
        myCoroutineScope.launch {
            listDB.deleteFaculty(faculty)
            setCurrentFaculty(0)
        }
    }

    val listOfGroup: LiveData<List<Group>> = listDB.getAllGroups().asLiveData()

    fun addGroup(group:Group) {
        myCoroutineScope.launch {
            listDB.insertGroup(group)
            setCurrentGroup(group)
        }
    }
    fun updateGroup (group: Group){
        addGroup(group)
    }
    fun deleteGroup(group: Group){
        myCoroutineScope.launch {
            listDB.deleteGroup(group)
            setCurrentFaculty(0)
        }
    }


    val listOfStudent: LiveData<List<Student>> = listDB.getAllStudents().asLiveData()

    fun addStudent(student: Student) {
        myCoroutineScope.launch {
            listDB.insertStudent(student)
            setCurrentStudent(student)
        }
    }
    fun updateStudent(student: Student){
        addStudent(student)
    }
    fun deleteStudent(student: Student){
        myCoroutineScope.launch {
            listDB.deleteStudent(student)
            setCurrentStudent(0)
        }
    }

    fun getStudentPosition(student: Student):Int = listOfStudent.value?.indexOfFirst {
        it.id == student.id
    } ?:-1
    fun getStudentPosition() = getStudentPosition(student.value?: Student())

    fun setCurrentStudent(position: Int) {
        if(listOfStudent.value==null || position<0 ||
            (listOfStudent.value?.size!!<=position))
            return setCurrentStudent(listOfStudent.value!![position])
    }
    fun setCurrentStudent (_student: Student) {
        student.postValue(_student)
    }

    fun getFacultyPosition(faculty: Faculty):Int = listOfFaculty.value?.indexOfFirst {
        it.id == faculty.id
    } ?:-1
    fun getFacultyPosition() = getFacultyPosition(faculty.value?: Faculty())
    fun setCurrentFaculty(position: Int) {
        if(listOfFaculty.value==null || position<0 ||
            (listOfFaculty.value?.size!!<=position))
            return setCurrentFaculty(listOfFaculty.value!![position])
    }
    fun setCurrentFaculty(_faculty: Faculty) {
        faculty.postValue(_faculty)
    }

    fun getGroupPosition(group: Group):Int = listOfGroup.value?.indexOfFirst {
        it.id == group.id
    } ?:-1
    fun getGroupPosition() = getGroupPosition(group.value?: Group())
    fun setCurrentGroup(position: Int) {
        if(listOfGroup.value==null || position<0 ||
            (listOfGroup.value?.size!!<=position))
            return setCurrentGroup(listOfGroup.value!![position])
    }
    fun setCurrentGroup(_group: Group) {
        group.postValue(_group)
    }
}