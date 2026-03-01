package com.example.woof.viewmodel

import com.example.woof.model.DataBukuTamu
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class DataTamuRepository : ViewModel() {

    var repo = DataRepository()

    var stateList = mutableStateListOf<DataBukuTamu>().apply {
        addAll(repo.getListTamu())
    }

    fun addNewBukuTamu(bukuTamu : DataBukuTamu) {
        repo.addTamu(bukuTamu.nama, bukuTamu.nomerHp, bukuTamu.alamat)
        stateList.add(bukuTamu)
    }
}