package com.example.ucp2.uicontroller.route

import com.example.ucp2.R

object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail"
    override val titleRes = R.string.title_detail
    const val ID_ARG = "idHewan"
    val routeWithArgs = "$route/{$ID_ARG}"
    fun buatRoute(id: Int) = "$route/$id"
}