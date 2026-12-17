package com.example.pertemuan14.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pertemuan14.modeldata.Siswa
import com.example.pertemuan14.repositori.RepositorySiswa
import com.example.pertemuan14.ui.halaman.DestinasiDetail
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface DetailUiState {
    data class Success(val siswa: Siswa) : DetailUiState
    object Error : DetailUiState
    object Loading : DetailUiState
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {
    private val itemId: Long = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        getSiswaById()
    }

    fun getSiswaById() {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading
            _uiState.value = try {
                val siswa = repositorySiswa.getSatuSiswa(itemId)
                if (siswa != null) {
                    DetailUiState.Success(siswa)
                } else {
                    DetailUiState.Error
                }
            } catch (e: Exception) {
                DetailUiState.Error
            }
        }
    }

    fun deleteSiswa() {
        viewModelScope.launch {
            try {
                repositorySiswa.hapusSatuSiswa(itemId)
            } catch (e: Exception) {
                // handle error
            }
        }
    }
}
