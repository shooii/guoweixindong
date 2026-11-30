package com.bumptech.glide;

import defpackage.by1$b;
import defpackage.uc;
import defpackage.v15;
import defpackage.z44;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$a implements by1$b {
    public boolean a;
    public final /* synthetic */ a b;
    public final /* synthetic */ List c;
    public final /* synthetic */ uc d;

    public e$a(a aVar, List list, uc ucVar) {
        this.b = aVar;
        this.c = list;
        this.d = ucVar;
    }

    public z44 a() {
        if (this.a) {
            uk5.a("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            return null;
        }
        v15.a("Glide registry");
        this.a = true;
        try {
            return e.a(this.b, this.c, this.d);
        } finally {
            this.a = false;
            v15.b();
        }
    }

    @Override // defpackage.by1$b
    public /* bridge */ /* synthetic */ Object get() {
        return a();
    }
}
