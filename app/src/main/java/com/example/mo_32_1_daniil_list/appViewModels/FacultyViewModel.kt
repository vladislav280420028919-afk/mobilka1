package com.example.mo_32_1_daniil_list.appViewModels;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel
import com.example.mo_32_1_daniil_list.data.Faculty;
import com.example.mo_32_1_daniil_list.data.ListOfFaculty;
import com.example.mo_32_1_daniil_list.repository.MainRepository;

class FacultyViewModel : ViewModel() {
    var facultyList :MutableLiveData<ListOfFaculty?> = MutableLiveData();
    private var _faculty :Faculty? = null;
    val faculty
        get()=_faculty;

    private val facultyListObserver = Observer<ListOfFaculty?>{
            list ->
        facultyList.postValue(list)
    }
    init {
        MainRepository.getInstance().listOfFaculty.observeForever(facultyListObserver)
        MainRepository.getInstance().faculty.observeForever{
            _faculty=it
        }
    }
    fun deleteFaculty(){
        if(faculty!=null)
            MainRepository.getInstance().deleteFaculty(faculty!!)
    }
    fun appendFaculty(facultyName : String)
    {
        val faculty=Faculty();
        faculty.name=facultyName;
        MainRepository.getInstance().updateFaculty(faculty);
    }
    fun updatefaculty(facultyName : String)
    {
        if(_faculty!=null)
        {
            _faculty!!.name=facultyName;
            MainRepository.getInstance().updateFaculty(_faculty!!);
        }
    }
    fun setCurrentFaculty(faculty: Faculty)
    {
        MainRepository.getInstance().setCurrentFaculty(faculty);
    }
}
