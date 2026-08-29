
package com.shadowfit.hunter.data
import androidx.room.*
@Entity
data class UserProfile(@PrimaryKey val id:Int=1, val hunterName:String="Shadow Hunter", val level:Int=1, val xp:Int=0, val rank:String="E", val streak:Int=0, val totalWorkouts:Int=0, val totalVolume:Long=0)
@Entity
data class WorkoutSession(@PrimaryKey(autoGenerate=true) val id:Long=0, val date:Long=System.currentTimeMillis(), val name:String, val durationMin:Int=0, val volume:Long=0, val xpEarned:Int=0)
@Entity
data class WorkoutSet(@PrimaryKey(autoGenerate=true) val id:Long=0, val sessionId:Long, val exercise:String, val reps:Int, val weight:Double)
@Entity
data class PersonalRecord(@PrimaryKey(autoGenerate=true) val id:Long=0, val exercise:String, val weight:Double, val reps:Int, val date:Long=System.currentTimeMillis())
@Entity
data class DailyQuest(@PrimaryKey val id:String, val title:String, val xp:Int, val done:Boolean=false)
@Dao
interface ShadowDao {
    @Query("SELECT * FROM UserProfile WHERE id=1") suspend fun getProfile(): UserProfile?
    @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun saveProfile(p:UserProfile)
    @Insert suspend fun insertSession(s:WorkoutSession): Long
    @Query("SELECT * FROM WorkoutSession ORDER BY date DESC") suspend fun allSessions(): List<WorkoutSession>
    @Insert suspend fun insertSet(s:WorkoutSet)
    @Insert suspend fun insertPR(pr:PersonalRecord)
    @Query("SELECT * FROM PersonalRecord") suspend fun allPRs(): List<PersonalRecord>
}
@Database(entities=[UserProfile::class, WorkoutSession::class, WorkoutSet::class, PersonalRecord::class, DailyQuest::class], version=1)
abstract class AppDb: RoomDatabase(){ abstract fun dao(): ShadowDao }
