package com.example.pertemuan14.ui.halaman

import com.example.pertemuan14.R
import com.example.pertemuan14.navigasi.DestinasiNavigasi

object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail"
    override val titleRes = R.string.detail_siswa
    const val itemIdArg = "itemId"
    val routeWithArgs = "$route/{$itemIdArg}"
}
