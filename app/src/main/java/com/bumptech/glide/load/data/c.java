package com.bumptech.glide.load.data;

import defpackage.d44;
import defpackage.od;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c implements a {
    public final d44 a;

    public c(InputStream inputStream, od odVar) {
        d44 d44Var = new d44(inputStream, odVar);
        this.a = d44Var;
        d44Var.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.a
    public /* bridge */ /* synthetic */ Object a() {
        return d();
    }

    @Override // com.bumptech.glide.load.data.a
    public void b() {
        this.a.e();
    }

    public void c() {
        this.a.b();
    }

    public InputStream d() {
        this.a.reset();
        return this.a;
    }
}
