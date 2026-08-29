package com.shadowfit.hunter.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0005J\u0010\u0010\b\u001a\u0004\u0018\u00010\tH\u00a7@\u00a2\u0006\u0002\u0010\u0005J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H\u00a7@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\u0017\u00a8\u0006\u0018"}, d2 = {"Lcom/shadowfit/hunter/data/ShadowDao;", "", "allPRs", "", "Lcom/shadowfit/hunter/data/PersonalRecord;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "allSessions", "Lcom/shadowfit/hunter/data/WorkoutSession;", "getProfile", "Lcom/shadowfit/hunter/data/UserProfile;", "insertPR", "", "pr", "(Lcom/shadowfit/hunter/data/PersonalRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertSession", "", "s", "(Lcom/shadowfit/hunter/data/WorkoutSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertSet", "Lcom/shadowfit/hunter/data/WorkoutSet;", "(Lcom/shadowfit/hunter/data/WorkoutSet;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveProfile", "p", "(Lcom/shadowfit/hunter/data/UserProfile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
@androidx.room.Dao()
public abstract interface ShadowDao {
    
    @androidx.room.Query(value = "SELECT * FROM UserProfile WHERE id=1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getProfile(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.shadowfit.hunter.data.UserProfile> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object saveProfile(@org.jetbrains.annotations.NotNull()
    com.shadowfit.hunter.data.UserProfile p, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertSession(@org.jetbrains.annotations.NotNull()
    com.shadowfit.hunter.data.WorkoutSession s, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM WorkoutSession ORDER BY date DESC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object allSessions(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.shadowfit.hunter.data.WorkoutSession>> $completion);
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertSet(@org.jetbrains.annotations.NotNull()
    com.shadowfit.hunter.data.WorkoutSet s, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertPR(@org.jetbrains.annotations.NotNull()
    com.shadowfit.hunter.data.PersonalRecord pr, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM PersonalRecord")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object allPRs(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.shadowfit.hunter.data.PersonalRecord>> $completion);
}