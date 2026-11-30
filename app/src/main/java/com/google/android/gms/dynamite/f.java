package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class f implements DynamiteModule$b {
    @Override // com.google.android.gms.dynamite.DynamiteModule$b
    public final DynamiteModule$b$b a(Context context, String str, DynamiteModule$b$a dynamiteModule$b$a) {
        int iA;
        DynamiteModule$b$b dynamiteModule$b$b = new DynamiteModule$b$b();
        int iB = dynamiteModule$b$a.b(context, str);
        dynamiteModule$b$b.a = iB;
        int i = 1;
        int i2 = 0;
        if (iB != 0) {
            iA = dynamiteModule$b$a.a(context, str, false);
            dynamiteModule$b$b.b = iA;
        } else {
            iA = dynamiteModule$b$a.a(context, str, true);
            dynamiteModule$b$b.b = iA;
        }
        int i3 = dynamiteModule$b$b.a;
        if (i3 == 0) {
            if (iA == 0) {
                i = 0;
            }
            dynamiteModule$b$b.c = i;
            return dynamiteModule$b$b;
        }
        i2 = i3;
        if (i2 >= iA) {
            i = -1;
        }
        dynamiteModule$b$b.c = i;
        return dynamiteModule$b$b;
    }
}
