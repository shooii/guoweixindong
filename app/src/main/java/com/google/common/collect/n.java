package com.google.common.collect;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class n extends w {
    static final n INSTANCE = new n();
    private static final long serialVersionUID = 0;

    private n() {
        super(r.of(), 0, null);
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.collect.s, com.google.common.collect.d, defpackage.b33
    public /* bridge */ /* synthetic */ Map asMap() {
        return asMap();
    }

    @Override // com.google.common.collect.s, com.google.common.collect.d, defpackage.b33
    public r asMap() {
        return super.asMap();
    }
}
