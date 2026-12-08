package com.example.ucp2.uicontroller.route

import com.example.ucp2.R

object DestinasiEdit : DestinasiNavigasi {
    override val route = "edit"
    override val titleRes = R.string.title_edit
    const val ID_ARG = "idHewan"
    val routeWithArgs = "$route/{$ID_ARG}"
    fun buatRoute(id: Int) = "$route/$id"
}