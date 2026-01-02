package com.jetpackcomposeexecise.woofdoglist.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp


val Shapes = Shapes(
    small = RoundedCornerShape(50.dp),  //设置为圆形
    medium = RoundedCornerShape(topEnd = 16.dp, bottomStart = 16.dp)  //设置右上、左下为圆角
)