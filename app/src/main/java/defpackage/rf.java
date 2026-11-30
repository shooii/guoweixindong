package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rf {
    public final mr4 a;
    public final Handler b;
    public rf$a c;
    public gf d;
    public int f;
    public sf h;
    public boolean i;
    public float g = 1.0f;
    public int e = 0;

    public rf(Context context, Looper looper, rf$a rf_a) {
        this.a = pr4.a(new qf(context));
        this.c = rf_a;
        this.b = new Handler(looper);
    }

    public static /* synthetic */ void a(rf rfVar, int i) {
        rfVar.g(i);
    }

    public static /* synthetic */ AudioManager b(Context context) {
        return ig.c(context);
    }

    public static int d(gf gfVar) {
        if (gfVar == null) {
            return 0;
        }
        switch (gfVar.c) {
            case 0:
                nn2.h("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 11:
                if (gfVar.a == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                nn2.h("AudioFocusManager", "Unidentified audio usage: " + gfVar.c);
                return 0;
            case 16:
                return 4;
        }
    }

    public final void c() {
        int i = this.e;
        if (i == 1 || i == 0 || this.h == null) {
            return;
        }
        ig.b((AudioManager) this.a.get(), this.h);
    }

    public final void e(int i) {
        rf$a rf_a = this.c;
        if (rf_a != null) {
            rf_a.e(i);
        }
    }

    public float f() {
        return this.g;
    }

    public final void g(int i) {
        if (i == -3 || i == -2) {
            if (i != -2 && !o()) {
                l(4);
                return;
            } else {
                e(0);
                l(3);
                return;
            }
        }
        if (i == -1) {
            e(-1);
            c();
            l(1);
        } else if (i == 1) {
            l(2);
            e(1);
        } else {
            nn2.h("AudioFocusManager", "Unknown focus change type: " + i);
        }
    }

    public void h() {
        this.c = null;
        c();
        l(0);
    }

    public final int i() {
        if (this.e == 2) {
            return 1;
        }
        if (j() == 1) {
            l(2);
            return 1;
        }
        l(1);
        return -1;
    }

    public final int j() {
        sf sfVar = this.h;
        if (sfVar == null || this.i) {
            this.h = (sfVar == null ? new sf$b(this.f) : sfVar.a()).b((gf) fw3.n(this.d)).d(o()).c(new pf(this), this.b).a();
            this.i = false;
        }
        return ig.h((AudioManager) this.a.get(), this.h);
    }

    public void k(gf gfVar) {
        if (Objects.equals(this.d, gfVar)) {
            return;
        }
        this.d = gfVar;
        int iD = d(gfVar);
        this.f = iD;
        boolean z = true;
        if (iD != 1 && iD != 0) {
            z = false;
        }
        fw3.e(z, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public final void l(int i) {
        if (this.e == i) {
            return;
        }
        this.e = i;
        float f = i == 4 ? 0.2f : 1.0f;
        if (this.g == f) {
            return;
        }
        this.g = f;
        rf$a rf_a = this.c;
        if (rf_a != null) {
            rf_a.d(f);
        }
    }

    public final boolean m(int i) {
        return i != 1 && this.f == 1;
    }

    public int n(boolean z, int i) {
        if (!m(i)) {
            c();
            l(0);
            return 1;
        }
        if (z) {
            return i();
        }
        int i2 = this.e;
        if (i2 != 1) {
            return i2 != 3 ? 1 : 0;
        }
        return -1;
    }

    public final boolean o() {
        gf gfVar = this.d;
        return gfVar != null && gfVar.a == 1;
    }
}
