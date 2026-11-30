package com.amap.api.col.s;

import android.text.TextUtils;
import java.util.Vector;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dj$d {
    private Vector<dj$e> a;
    private volatile dj$e b;

    private dj$d() {
        this.a = new Vector<>();
        this.b = new dj$e((byte) 0);
    }

    public final dj$e a(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.b;
        }
        for (int i = 0; i < this.a.size(); i++) {
            dj$e dj_e = this.a.get(i);
            if (dj_e != null && dj_e.a().equals(str)) {
                return dj_e;
            }
        }
        dj$e dj_e2 = new dj$e((byte) 0);
        dj_e2.b(str);
        this.a.add(dj_e2);
        return dj_e2;
    }

    public /* synthetic */ dj$d(byte b) {
        this();
    }
}
