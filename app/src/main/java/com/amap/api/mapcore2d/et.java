package com.amap.api.mapcore2d;

import java.net.Proxy;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class et {
    private eu a;
    private ew b;

    public et(ew ewVar, long j, long j2, boolean z) {
        this.b = ewVar;
        Proxy proxy = ewVar.e;
        eu euVar = new eu(ewVar.c, ewVar.d, proxy == null ? null : proxy, z);
        this.a = euVar;
        euVar.b(j2);
        this.a.a(j);
    }

    public void a(et$a et_a) {
        this.a.a(this.b.h(), this.b.n(), this.b.m(), this.b.f(), this.b.g(), this.b.a_(), et_a);
    }

    public et(ew ewVar, long j, long j2) {
        this(ewVar, j, j2, false);
    }

    public et(ew ewVar) {
        this(ewVar, 0L, -1L);
    }
}
