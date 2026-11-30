package com.amap.api.mapcore2d;

import android.content.Context;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gr extends es {
    Map<String, String> f;
    String g;
    byte[] h;
    byte[] i;
    boolean j;
    String k;
    Map<String, String> l;
    boolean m;
    private String n;

    public gr(Context context, da daVar) {
        super(context, daVar);
        this.f = null;
        this.n = "";
        this.g = "";
        this.h = null;
        this.i = null;
        this.j = false;
        this.k = null;
        this.l = null;
        this.m = false;
    }

    public final void a(String str) {
        this.k = str;
    }

    public final void b(String str) {
        this.g = str;
    }

    @Override // com.amap.api.mapcore2d.es
    public final byte[] c() {
        return this.i;
    }

    @Override // com.amap.api.mapcore2d.es
    public final boolean e() {
        return this.j;
    }

    @Override // com.amap.api.mapcore2d.ew
    public final Map<String, String> f() {
        return this.f;
    }

    @Override // com.amap.api.mapcore2d.es, com.amap.api.mapcore2d.ew
    public final Map<String, String> g() {
        return this.l;
    }

    @Override // com.amap.api.mapcore2d.ew
    public final String h() {
        return this.g;
    }

    @Override // com.amap.api.mapcore2d.es
    public final String j() {
        return this.k;
    }

    @Override // com.amap.api.mapcore2d.es
    public final boolean k() {
        return this.m;
    }

    @Override // com.amap.api.mapcore2d.ew
    public final String m() {
        return this.n;
    }

    public final void q() {
        this.j = true;
    }

    public final void r() {
        this.m = true;
    }

    public final void a(Map<String, String> map) {
        this.l = map;
    }

    public final void b(Map<String, String> map) {
        this.f = map;
    }

    public final void b(byte[] bArr) {
        this.h = bArr;
    }

    @Override // com.amap.api.mapcore2d.es
    public final byte[] b() {
        return this.h;
    }
}
