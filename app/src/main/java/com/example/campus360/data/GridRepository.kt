package com.example.campus360.data

class GridRepository {

    fun getGrid(floor: Int): Array<IntArray> {
        val base = CampusMapData.getGridForFloor(floor)
        return base.map { it.clone() }.toTypedArray()
    }
}