package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class e implements DynamiteModule$b {
    /* JADX WARN: Code duplicated, block: B:7:0x001b A[DONT_INVERT, PHI: r3
  0x001b: PHI (r3v2 int) = (r3v1 int), (r3v3 int) binds: [B:3:0x0014, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    @Override // com.google.android.gms.dynamite.DynamiteModule$b
    public final DynamiteModule$b$b a(Context context, String str, DynamiteModule$b$a dynamiteModule$b$a) {
        DynamiteModule$b$b dynamiteModule$b$b = new DynamiteModule$b$b();
        dynamiteModule$b$b.a = dynamiteModule$b$a.b(context, str);
        int i = 1;
        int iA = dynamiteModule$b$a.a(context, str, true);
        dynamiteModule$b$b.b = iA;
        int i2 = dynamiteModule$b$b.a;
        if (i2 == 0) {
            i2 = 0;
            if (iA == 0) {
                i = 0;
            } else if (i2 >= iA) {
                i = -1;
            }
        } else if (i2 >= iA) {
            i = -1;
        }
        dynamiteModule$b$b.c = i;
        return dynamiteModule$b$b;
    }
}
