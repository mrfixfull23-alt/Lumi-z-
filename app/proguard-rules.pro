# ProGuard rules for Lumi-z

# Room
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-keepclassmembers class * {
  @androidx.room.PrimaryKey <fields>;
  @androidx.room.ColumnInfo <fields>;
  @androidx.room.Embedded <fields>;
  @androidx.room.Relation <fields>;
}

# Kotlin Coroutines
-keepclassmembernames class kotlinx.coroutines.internal.MainDispatcherFactory {
    *** create(...);
}
-keepclassmembernames class kotlinx.coroutines.CoroutineExceptionHandler {
    *** handleException(...);
}

# Hilt
-keep class dagger.hilt.** { *; }
-keep class * extends dagger.hilt.android.internal.lifecycle.GeneratedComponent
-keep @dagger.hilt.android.lifecycle.HiltViewModel class * { *; }

# Media3
-keep class androidx.media3.** { *; }
-keep interface androidx.media3.** { *; }

# Preserve line numbers for debugging
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile
