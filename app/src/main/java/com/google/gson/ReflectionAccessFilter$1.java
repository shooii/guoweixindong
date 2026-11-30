package com.google.gson;

import com.google.gson.internal.ReflectionAccessFilterHelper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ReflectionAccessFilter$1 implements ReflectionAccessFilter {
    @Override // com.google.gson.ReflectionAccessFilter
    public ReflectionAccessFilter$FilterResult check(Class<?> cls) {
        return ReflectionAccessFilterHelper.isJavaType(cls) ? ReflectionAccessFilter$FilterResult.BLOCK_INACCESSIBLE : ReflectionAccessFilter$FilterResult.INDECISIVE;
    }

    public String toString() {
        return "ReflectionAccessFilter#BLOCK_INACCESSIBLE_JAVA";
    }
}
