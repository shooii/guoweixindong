package com.amap.api.col.s;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class eh {
    eh c;

    public eh(eh ehVar) {
        this.c = ehVar;
    }

    public void a(boolean z) {
        eh ehVar = this.c;
        if (ehVar != null) {
            ehVar.a(z);
        }
    }

    public abstract boolean a();

    public int b() {
        eh ehVar = this.c;
        return Math.min(Integer.MAX_VALUE, ehVar != null ? ehVar.b() : Integer.MAX_VALUE);
    }

    public final boolean c() {
        eh ehVar = this.c;
        if (ehVar != null ? ehVar.c() : true) {
            return a();
        }
        return false;
    }

    public eh() {
    }

    public void a(int i) {
        eh ehVar = this.c;
        if (ehVar != null) {
            ehVar.a(i);
        }
    }
}
