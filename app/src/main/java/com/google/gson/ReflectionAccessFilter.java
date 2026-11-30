package com.google.gson;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface ReflectionAccessFilter {
    public static final ReflectionAccessFilter BLOCK_INACCESSIBLE_JAVA = new ReflectionAccessFilter$1();
    public static final ReflectionAccessFilter BLOCK_ALL_JAVA = new ReflectionAccessFilter$2();
    public static final ReflectionAccessFilter BLOCK_ALL_ANDROID = new ReflectionAccessFilter$3();
    public static final ReflectionAccessFilter BLOCK_ALL_PLATFORM = new ReflectionAccessFilter$4();

    ReflectionAccessFilter$FilterResult check(Class<?> cls);
}
