package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$a extends c$c {
    public final /* synthetic */ c e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c$a(c cVar) {
        super(cVar);
        this.e = cVar;
    }

    @Override // com.google.common.collect.c$c
    public Object b(int i) {
        return this.e.backingMap.i(i);
    }
}
