package defpackage;

import android.content.Context;
import android.media.AudioFormat$Builder;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class jw0$g {
    public final Spatializer a;
    public final boolean b;
    public final Handler c;
    public final Spatializer$OnSpatializerStateChangedListener d;

    public jw0$g(Context context, jw0 jw0Var, Boolean bool) {
        AudioManager audioManagerC = context == null ? null : ig.c(context);
        if (audioManagerC == null || (bool != null && bool.booleanValue())) {
            this.a = null;
            this.b = false;
            this.c = null;
            this.d = null;
            return;
        }
        Spatializer spatializer = audioManagerC.getSpatializer();
        this.a = spatializer;
        this.b = spatializer.getImmersiveAudioLevel() != 0;
        jw0$g$a jw0_g_a = new jw0$g$a(this, jw0Var);
        this.d = jw0_g_a;
        Handler handler = new Handler((Looper) fw3.n(Looper.myLooper()));
        this.c = handler;
        Objects.requireNonNull(handler);
        spatializer.addOnSpatializerStateChangedListener(new qh(handler), jw0_g_a);
    }

    public boolean a(gf gfVar, zr1 zr1Var) {
        int i;
        if (Objects.equals(zr1Var.o, "audio/eac3-joc")) {
            i = zr1Var.G;
            if (i == 16) {
                i = 12;
            }
        } else if (Objects.equals(zr1Var.o, "audio/iamf")) {
            i = zr1Var.G;
            if (i == -1) {
                i = 6;
            }
        } else {
            boolean zEquals = Objects.equals(zr1Var.o, "audio/ac4");
            int i2 = zr1Var.G;
            i = (zEquals && (i2 == 18 || i2 == 21)) ? 24 : i2;
        }
        int iL = f85.L(i);
        if (iL == 0) {
            return false;
        }
        AudioFormat$Builder channelMask = new AudioFormat$Builder().setEncoding(2).setChannelMask(iL);
        int i3 = zr1Var.H;
        if (i3 != -1) {
            channelMask.setSampleRate(i3);
        }
        return kw0.a(fw3.n(this.a)).canBeSpatialized(gfVar.a(), channelMask.build());
    }

    public boolean b() {
        return kw0.a(fw3.n(this.a)).isAvailable();
    }

    public boolean c() {
        return kw0.a(fw3.n(this.a)).isEnabled();
    }

    public boolean d() {
        return this.b;
    }

    public void e() {
        Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener;
        Spatializer spatializer = this.a;
        if (spatializer == null || (spatializer$OnSpatializerStateChangedListener = this.d) == null || this.c == null) {
            return;
        }
        spatializer.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
        this.c.removeCallbacksAndMessages(null);
    }
}
