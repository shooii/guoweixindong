package defpackage;

import android.view.DisplayCutout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class n21 {
    public final DisplayCutout a;

    public n21(DisplayCutout displayCutout) {
        this.a = displayCutout;
    }

    public static n21 e(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new n21(displayCutout);
    }

    public int a() {
        return n21$a.c(this.a);
    }

    public int b() {
        return n21$a.d(this.a);
    }

    public int c() {
        return n21$a.e(this.a);
    }

    public int d() {
        return n21$a.f(this.a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n21.class != obj.getClass()) {
            return false;
        }
        return di3.a(this.a, ((n21) obj).a);
    }

    public int hashCode() {
        DisplayCutout displayCutout = this.a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.a + "}";
    }
}
