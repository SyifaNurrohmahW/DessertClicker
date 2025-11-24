package pnm.tigad.dessertclicker.data

import androidx.annotation.DrawableRes
import pnm.tigad.dessertclicker.data.Datasource.dessertList

data class DessertUI(
    val currentDessertIndex: Int = 0,
    val dessertsSold: Int = 0,
    val revenue: Int = 0,
    val currentDessertPrice: Int = dessertList[currentDessertIndex].price,
    @DrawableRes val currentDessertImageId: Int = dessertList[currentDessertIndex].imageId
)