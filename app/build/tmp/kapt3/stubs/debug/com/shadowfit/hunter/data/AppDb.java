package com.shadowfit.hunter.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&\u00a8\u0006\u0005"}, d2 = {"Lcom/shadowfit/hunter/data/AppDb;", "Landroidx/room/RoomDatabase;", "()V", "dao", "Lcom/shadowfit/hunter/data/ShadowDao;", "app_debug"})
@androidx.room.Database(entities = {com.shadowfit.hunter.data.UserProfile.class, com.shadowfit.hunter.data.WorkoutSession.class, com.shadowfit.hunter.data.WorkoutSet.class, com.shadowfit.hunter.data.PersonalRecord.class, com.shadowfit.hunter.data.DailyQuest.class}, version = 1)
public abstract class AppDb extends androidx.room.RoomDatabase {
    
    public AppDb() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.shadowfit.hunter.data.ShadowDao dao();
}