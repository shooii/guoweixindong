package com.amap.api.col.s;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ca$1 extends el {
    final /* synthetic */ Context a;

    public ca$1(Context context) {
        this.a = context;
    }

    @Override // com.amap.api.col.s.el
    public final void a() {
        ArrayList arrayListA = ca.a(ca.a(this.a));
        int size = arrayListA.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListA.get(i);
            i++;
            ca.a(this.a, ((File) obj).getName());
        }
        ca.b(this.a);
    }
}
