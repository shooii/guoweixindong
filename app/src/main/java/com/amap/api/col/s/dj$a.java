package com.amap.api.col.s;

import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dj$a implements Cloneable, Comparable {
    public int a;
    public String b;
    public String c;
    public String d;
    public String e;
    public int f;
    public int g;
    public int h;
    public long i;
    public volatile AtomicInteger j = new AtomicInteger(1);

    public dj$a(dj$c dj_c) {
        this.b = dj_c.c;
        this.c = dj_c.e;
        this.e = dj_c.d;
        this.f = dj_c.m;
        this.g = dj_c.n;
        this.h = dj_c.b.a();
        this.d = dj_c.a;
        this.i = dj_c.f;
        if (this.f == 10) {
            this.a = 0;
        }
    }

    public final dj$a a() {
        try {
            return (dj$a) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public final String b() {
        String strConcat;
        String strConcat2;
        String strConcat3;
        String strConcat4;
        try {
            String str = this.f + "#";
            if (TextUtils.isEmpty(this.e)) {
                strConcat = str.concat("-#");
            } else {
                strConcat = str + this.e + "#";
            }
            String str2 = (strConcat + this.h + "#") + this.j + "#";
            if (TextUtils.isEmpty(this.b)) {
                strConcat2 = str2.concat("-#");
            } else {
                strConcat2 = str2 + this.b + "#";
            }
            if (this.f == 1) {
                strConcat3 = strConcat2 + this.d + "#";
            } else {
                strConcat3 = strConcat2.concat("-#");
            }
            if (this.f == 1) {
                strConcat4 = strConcat3 + this.i + "#";
            } else {
                strConcat4 = strConcat3.concat("-#");
            }
            String strB = bw.b(dc.a(((strConcat4 + this.c + "#") + this.g).getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
            dj.a();
            return strB;
        } catch (Exception unused) {
            return null;
        }
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        return a();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a - ((dj$a) obj).a;
    }
}
