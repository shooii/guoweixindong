package com.amap.api.mapcore2d;

import android.text.TextUtils;
import java.util.Vector;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class eu$a {
    private Vector<eu$b> a;
    private volatile eu$b b;

    private eu$a() {
        this.a = new Vector<>();
        this.b = new eu$b(null);
    }

    public eu$b a(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.b;
        }
        for (int i = 0; i < this.a.size(); i++) {
            eu$b eu_b = this.a.get(i);
            if (eu_b != null && eu_b.a().equals(str)) {
                return eu_b;
            }
        }
        eu$b eu_b2 = new eu$b(null);
        eu_b2.b(str);
        this.a.add(eu_b2);
        return eu_b2;
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.b.a(str);
    }

    public /* synthetic */ eu$a(eu$1 eu_1) {
        this();
    }

    public eu$b a() {
        return this.b;
    }
}
