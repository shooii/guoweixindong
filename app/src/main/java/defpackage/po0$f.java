package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class po0$f {
    public boolean a;
    public boolean b;
    public boolean c;

    public final boolean a(boolean z) {
        return (this.c || z || this.b) && this.a;
    }

    public synchronized boolean b() {
        this.b = true;
        return a(false);
    }

    public synchronized boolean c() {
        this.c = true;
        return a(false);
    }

    public synchronized boolean d(boolean z) {
        this.a = true;
        return a(z);
    }

    public synchronized void e() {
        this.b = false;
        this.a = false;
        this.c = false;
    }
}
