package com.example.pertemuan14.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pertemuan14.modeldata.DetailSiswa
import com.example.pertemuan14.modeldata.UIStateSiswa
import com.example.pertemuan14.modeldata.toDataSiswa
import com.example.pertemuan14.repositori.RepositorySiswa
import kotlinx.coroutines.launch

class EntryViewModel(private val repositorySiswa: RepositorySiswa) : ViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa =
            UIStateSiswa(detailSiswa = detailSiswa, isEntryValid = validateInput(detailSiswa))
    }

    private fun validateInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    fun saveSiswa() {
        viewModelScope.launch {
            if (validateInput()) {
                val newId = if (uiStateSiswa.detailSiswa.id == 0L) System.currentTimeMillis() else uiStateSiswa.detailSiswa.id
                val siswaToSave = uiStateSiswa.detailSiswa.copy(id = newId).toDataSiswa()
                try {
                    repositorySiswa.postDataSiswa(siswaToSave)
                } catch (e: Exception) {
                    // handle error
                }
            }
        }
    }
}
