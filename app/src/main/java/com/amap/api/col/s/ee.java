package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ee extends eh {
    private Context b;
    private boolean d;
    private int e;
    private int f;
    private String a = "iKey";
    private int g = 0;

    public ee(Context context, boolean z, int i, int i2, String str, int i3) {
        a(context, z, i, i2, str, i3);
    }

    @Override // com.amap.api.col.s.eh
    public final void a(int i) {
        if (bv.n(this.b) == 1) {
            return;
        }
        String strA = cd.a(System.currentTimeMillis(), "yyyyMMdd");
        String strA2 = cq.a(this.b, this.a);
        if (!TextUtils.isEmpty(strA2)) {
            String[] strArrSplit = strA2.split("\\|");
            if (strArrSplit == null || strArrSplit.length < 2) {
                cq.b(this.b, this.a);
            } else if (strA.equals(strArrSplit[0])) {
                i += Integer.parseInt(strArrSplit[1]);
            }
        }
        cq.a(this.b, this.a, strA + "|" + i);
    }

    @Override // com.amap.api.col.s.eh
    public final int b() {
        int i;
        if ((bv.n(this.b) == 1 || (i = this.e) <= 0) && ((i = this.g) <= 0 || i >= Integer.MAX_VALUE)) {
            i = Integer.MAX_VALUE;
        }
        eh ehVar = this.c;
        return ehVar != null ? Math.max(i, ehVar.b()) : i;
    }

    @Override // com.amap.api.col.s.eh
    public final boolean a() {
        if (bv.n(this.b) == 1) {
            return true;
        }
        if (!this.d) {
            return false;
        }
        String strA = cq.a(this.b, this.a);
        if (TextUtils.isEmpty(strA)) {
            return true;
        }
        String[] strArrSplit = strA.split("\\|");
        if (strArrSplit != null && strArrSplit.length >= 2) {
            return !cd.a(System.currentTimeMillis(), "yyyyMMdd").equals(strArrSplit[0]) || Integer.parseInt(strArrSplit[1]) < this.f;
        }
        cq.b(this.b, this.a);
        return true;
    }

    private void a(Context context, boolean z, int i, int i2, String str, int i3) {
        this.b = context;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.a = str;
        this.g = i3;
    }
}
