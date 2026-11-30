package defpackage;

import android.content.Context;
import androidx.media3.exoplayer.ExoPlayer$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ms0$f {
    public final Context a;
    public nf b = nf.c;
    public og c;
    public boolean d;
    public boolean e;
    public boolean f;
    public ms0$d g;
    public lg h;
    public ms0$b i;
    public ExoPlayer$a j;

    public ms0$f(Context context) {
        this.a = context;
    }

    public static /* synthetic */ Context a(ms0$f ms0_f) {
        return ms0_f.a;
    }

    public static /* synthetic */ og b(ms0$f ms0_f) {
        return ms0_f.c;
    }

    public static /* synthetic */ boolean c(ms0$f ms0_f) {
        return ms0_f.d;
    }

    public static /* synthetic */ boolean d(ms0$f ms0_f) {
        return ms0_f.e;
    }

    public static /* synthetic */ lg e(ms0$f ms0_f) {
        return ms0_f.h;
    }

    public static /* synthetic */ ExoPlayer$a f(ms0$f ms0_f) {
        return ms0_f.j;
    }

    public ms0 g() {
        fw3.s(!this.f);
        this.f = true;
        if (this.c == null) {
            this.c = new ms0$h(new ng[0]);
        }
        lg lgVar = this.h;
        ms0$b ms0_b = this.i;
        if (lgVar == null) {
            if (ms0_b == null) {
                this.i = new js0(this.a);
            }
            if (this.g == null) {
                this.g = ms0$d.a;
            }
            this.h = new vh$b(this.a).h(this.a != null ? null : this.b).i(this.i).j(this.g).k(null).g();
        } else {
            fw3.s(ms0_b == null);
            fw3.s(this.g == null);
            fw3.s(true);
        }
        return new ms0(this, null);
    }

    public ms0$f h(boolean z) {
        this.e = z;
        return this;
    }

    public ms0$f i(boolean z) {
        this.d = z;
        return this;
    }
}
