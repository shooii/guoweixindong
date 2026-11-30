package com.google.common.collect;

import defpackage.u0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class p$b extends u0 {
    public final p c;

    public p$b(p pVar, int i) {
        super(pVar.size(), i);
        this.c = pVar;
    }

    @Override // defpackage.u0
    public Object a(int i) {
        return this.c.get(i);
    }
}
