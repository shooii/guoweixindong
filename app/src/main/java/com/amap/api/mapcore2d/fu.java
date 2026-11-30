package com.amap.api.mapcore2d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class fu {
    fu a;

    public fu(fu fuVar) {
        this.a = fuVar;
    }

    private boolean d() {
        fu fuVar = this.a;
        if (fuVar != null) {
            return fuVar.c();
        }
        return true;
    }

    public void a(boolean z) {
        fu fuVar = this.a;
        if (fuVar != null) {
            fuVar.a(z);
        }
    }

    public abstract boolean a();

    public int b() {
        fu fuVar = this.a;
        return Math.min(Integer.MAX_VALUE, fuVar != null ? fuVar.b() : Integer.MAX_VALUE);
    }

    public boolean c() {
        if (d()) {
            return a();
        }
        return false;
    }

    public fu() {
    }

    public void a(int i) {
        fu fuVar = this.a;
        if (fuVar != null) {
            fuVar.a(i);
        }
    }
}
