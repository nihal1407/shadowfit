
package com.shadowfit.hunter
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.*
import com.shadowfit.hunter.ui.ShadowViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity: ComponentActivity(){
    override fun onCreate(savedInstanceState:Bundle?){
        super.onCreate(savedInstanceState)
        setContent{
            MaterialTheme(colorScheme=darkColorScheme()){
                val nav=rememberNavController()
                val vm: ShadowViewModel = viewModel()
                Scaffold(bottomBar={
                    NavigationBar(containerColor=Color(0xFF0a0e1a)){
                        NavigationBarItem(selected=true, onClick={nav.navigate("home")}, label={Text("Home")}, icon={Text("⚔️")})
                        NavigationBarItem(selected=false, onClick={nav.navigate("workout")}, label={Text("Workout")}, icon={Text("🏋️")})
                        NavigationBarItem(selected=false, onClick={nav.navigate("quests")}, label={Text("Quests")}, icon={Text("📜")})
                        NavigationBarItem(selected=false, onClick={nav.navigate("progress")}, label={Text("Progress")}, icon={Text("📊")})
                        NavigationBarItem(selected=false, onClick={nav.navigate("profile")}, label={Text("Profile")}, icon={Text("👤")})
                    }
                }){pad->
                    NavHost(navController=nav, startDestination="home", modifier=Modifier.padding(pad)){
                        composable("home"){ Home(vm) }
                        composable("workout"){ Workout(vm) }
                        composable("quests"){ Quests(vm) }
                        composable("progress"){ Progress(vm) }
                        composable("profile"){ Profile(vm) }
                    }
                }
            }
        }
    }
}

@Composable fun Home(vm: ShadowViewModel){
    Column(Modifier.verticalScroll(rememberScrollState()).background(Color(0xFF0a0e1a)).padding(16.dp)){
        Text("SHADOWFIT", color=Color(0xFF38bdf8), fontSize=12.sp, letterSpacing=4.sp)
        Text(vm.hunterName, color=Color.White, fontSize=22.sp)
        Text("LEVEL ${vm.level} — RANK ${vm.rank}", color=Color(0xFF94a3b8))
        LinearProgressIndicator(progress = vm.xp.toFloat()/vm.xpNeed().toFloat(), modifier=Modifier.fillMaxWidth().padding(vertical=8.dp), color=Color(0xFF0ea5e9))
        Text("${vm.xp} / ${vm.xpNeed()} XP", color=Color.White)
        Card(Modifier.fillMaxWidth().padding(vertical=8.dp), colors=CardDefaults.cardColors(containerColor=Color(0xFF111a2f))){
            Column(Modifier.padding(16.dp)){
                Text("Today's Quest", color=Color.White)
                Text("• Complete workout  • 4 exercises  • Cardio 20m", color=Color(0xFF94a3b8))
                Button(onClick={vm.addXP(500)}, modifier=Modifier.fillMaxWidth().padding(top=8.dp)){ Text("Start Workout +500 XP") }
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement=Arrangement.SpaceBetween){
            Stat("Streak","${vm.streak}🔥"); Stat("Workouts","${vm.totalWorkouts}"); Stat("Volume","${vm.totalVolume/1000}T")
        }
    }
}
@Composable fun Stat(t:String,v:String){ Column{ Text(v, color=Color.White, fontSize=18.sp); Text(t, color=Color(0xFF94a3b8), fontSize=12.sp)} }
@Composable fun Workout(vm: ShadowViewModel){
    var sets by remember{ mutableStateOf(0) }
    Column(Modifier.padding(16.dp).background(Color(0xFF0a0e1a)).fillMaxSize()){
        Text("Workout — Chest & Triceps", color=Color.White, fontSize=18.sp)
        Text("Bench Press — Last: 65kg × 8", color=Color(0xFF94a3b8))
        repeat(3){ i->
            Button(onClick={ sets++; vm.addXP(10); if(i==2) vm.addXP(150) }, modifier=Modifier.fillMaxWidth().padding(top=8.dp)){
                Text("Set ${i+1}: 65kg × 8 ✓  +10 XP")
            }
        }
        Button(onClick={ vm.addXP(300) }, modifier=Modifier.fillMaxWidth().padding(top=16.dp), colors=ButtonDefaults.buttonColors(containerColor=Color(0xFF7c3aed))){
            Text("Finish Workout — DUNGEON CLEARED +300 XP")
        }
        Text("Sets: $sets  XP: ${vm.xp}", color=Color.White, modifier=Modifier.padding(top=12.dp))
    }
}
@Composable fun Quests(vm: ShadowViewModel){
    Column(Modifier.padding(16.dp)){
        Text("Daily Quests", color=Color.White, fontSize=18.sp)
        listOf("Complete workout +100 XP","4 exercises +80 XP","20m cardio +60 XP","8k steps +40 XP").forEach{ q->
            var done by remember{ mutableStateOf(false) }
            Card(Modifier.fillMaxWidth().padding(vertical=4.dp), colors=CardDefaults.cardColors(containerColor=Color(0xFF111a2f))){
                Row(Modifier.padding(12.dp).fillMaxWidth(), horizontalArrangement=Arrangement.SpaceBetween){
                    Text(q, color=if(done) Color.Gray else Color.White)
                    Button(onClick={ if(!done){ done=true; vm.addXP(100)} }, enabled=!done){ Text(if(done) "Done" else "Complete") }
                }
            }
        }
    }
}
@Composable fun Progress(vm: ShadowViewModel){
    Column(Modifier.padding(16.dp).verticalScroll(rememberScrollState())){
        Text("Progress", color=Color.White, fontSize=18.sp)
        Text("Total Volume: ${vm.totalVolume} kg", color=Color(0xFF94a3b8))
        Text("Strength ████████████ 78", color=Color.White); Text("Discipline ██████████████ 94", color=Color.White)
        Card(Modifier.fillMaxWidth().padding(top=8.dp)){ Column(Modifier.padding(12.dp)){ Text("Hunter Records"); Text("Bench 80kg ×5  Squat 120kg ×5  Deadlift 150kg") } }
    }
}
@Composable fun Profile(vm: ShadowViewModel){
    Column(Modifier.padding(16.dp)){
        Text(vm.hunterName, color=Color.White, fontSize=22.sp); Text("Lv.${vm.level} ${vm.rank}-Rank Hunter", color=Color(0xFF38bdf8))
        Text("Achievements: FIRST BLOOD ✓  AWAKENED ✓  S-RANK ○", color=Color(0xFF94a3b8), modifier=Modifier.padding(top=8.dp))
        Button(onClick={ vm.hunterName="Hunter "+(100..999).random() }, modifier=Modifier.padding(top=12.dp)){ Text("Change Hunter Name") }
    }
}
