package com.example.pertemuan14.ui.halaman

import com.example.pertemuan14.R
import com.example.pertemuan14.navigasi.DestinasiNavigasi

object DestinasiEdit : DestinasiNavigasi {
    override val route = "edit"
    override val titleRes = R.string.edit_siswa
    const val itemIdArg = "itemId"
    val routeWithArgs = "$route/{$itemIdArg}"
}
