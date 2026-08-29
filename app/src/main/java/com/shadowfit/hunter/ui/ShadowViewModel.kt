
package com.shadowfit.hunter.ui
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class ShadowViewModel: ViewModel(){
    var level by mutableStateOf(27)
    var xp by mutableStateOf(7420)
    var rank by mutableStateOf("A")
    var streak by mutableStateOf(21)
    var totalWorkouts by mutableStateOf(342)
    var totalVolume by mutableStateOf(845000L)
    var hunterName by mutableStateOf("Shadow Hunter")
    fun xpNeed()= level*1000
    fun addXP(v:Int){
        xp+=v
        while(xp>=xpNeed()){ xp-=xpNeed(); level++; updateRank() }
    }
    fun updateRank(){
        rank = when{
            level<5->"E"; level<10->"D"; level<15->"C"; level<25->"B"; level<35->"A"; level<50->"S"; else->"SS"
        }
    }
}
