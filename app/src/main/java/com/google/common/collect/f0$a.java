package com.google.common.collect;

import defpackage.ci3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class f0$a extends e0$a {
    public final Object a;
    public int b;
    public final /* synthetic */ f0 c;

    public f0$a(f0 f0Var, int i) {
        this.c = f0Var;
        this.a = f0Var.a[i];
        this.b = i;
    }

    public void a() {
        int i = this.b;
        if (i == -1 || i >= this.c.C() || !ci3.a(this.a, this.c.a[this.b])) {
            this.b = this.c.m(this.a);
        }
    }

    @Override // com.google.common.collect.d0$a
    public int getCount() {
        a();
        int i = this.b;
        if (i == -1) {
            return 0;
        }
        return this.c.b[i];
    }

    @Override // com.google.common.collect.d0$a
    public Object getElement() {
        return this.a;
    }
}
