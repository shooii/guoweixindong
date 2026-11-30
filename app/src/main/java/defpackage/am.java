package defpackage;

import android.window.BackEvent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class am {
    public static final am$a e = new am$a(null);
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    /* JADX WARN: Illegal instructions before constructor call */
    public am(BackEvent backEvent) {
        backEvent.getClass();
        qa qaVar = qa.a;
        this(qaVar.c(backEvent), qaVar.d(backEvent), qaVar.a(backEvent), qaVar.b(backEvent));
    }

    public String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }

    public am(float f, float f2, float f3, int i) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = i;
    }
}
