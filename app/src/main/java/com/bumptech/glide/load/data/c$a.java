package com.bumptech.glide.load.data;

import defpackage.od;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c$a implements a$a {
    public final od a;

    public c$a(od odVar) {
        this.a = odVar;
    }

    @Override // com.bumptech.glide.load.data.a$a
    public Class a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.a$a
    public /* bridge */ /* synthetic */ a b(Object obj) {
        return c((InputStream) obj);
    }

    public a c(InputStream inputStream) {
        return new c(inputStream, this.a);
    }
}
