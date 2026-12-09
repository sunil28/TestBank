# Retrofit, OkHttp and Hilt ship their own consumer rules.
# kotlinx.serialization: keep generated serializers for our DTOs
# (rules from the kotlinx.serialization documentation).
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt

-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}
-keepclasseswithmembers class kotlinx.serialization.json.** {
    kotlinx.serialization.KSerializer serializer(...);
}

-keep,includedescriptorclasses class com.coforge.task.**$$serializer { *; }
-keepclassmembers class com.coforge.task.** {
    *** Companion;
}
-keepclasseswithmembers class com.coforge.task.** {
    kotlinx.serialization.KSerializer serializer(...);
}
