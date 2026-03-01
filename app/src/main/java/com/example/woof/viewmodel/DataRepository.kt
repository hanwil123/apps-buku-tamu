package com.example.woof.viewmodel

import com.example.woof.model.DataBukuTamu

class DataRepository {
    private var bukuTamu = mutableListOf<DataBukuTamu>(
        DataBukuTamu("Farhan","085155334628","cilendek timur"),
        DataBukuTamu("ujang","081821398","bandung harapan indah"),
    )

    fun getListTamu() : List<DataBukuTamu>{
        return bukuTamu
    }

    fun addTamu(nama : String, nomerHp : String, alamat : String){
        bukuTamu.add(DataBukuTamu(nama, nomerHp, alamat))

    }
}