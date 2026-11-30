package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ps extends os {
    public final is[] a;
    public int b = -1;
    public int c = -1;
    public boolean d = false;

    public ps(is... isVarArr) {
        this.a = isVarArr;
    }

    @Override // defpackage.os
    public os a(int i) {
        this.c = i;
        return this;
    }

    @Override // defpackage.os
    public os b(int i) {
        this.b = i;
        return this;
    }

    @Override // defpackage.os
    public os e() {
        this.d = true;
        return this;
    }

    public is[] f() {
        return this.a;
    }

    public int g() {
        return this.c;
    }

    public int h() {
        return this.b;
    }

    public boolean i() {
        return this.d;
    }
}
