package com.example.databaserepo.uicontroller.route

import com.example.databaserepo.R

object DestinasiDetail: DestinasiNavigasi {
    override val route= "item_detail"
    override val titleRes = R.string.detail_siswa
    const val itemIdArg = "idSiswa"
    val routeWithArgs = "${route}/{$itemIdArg}"
}