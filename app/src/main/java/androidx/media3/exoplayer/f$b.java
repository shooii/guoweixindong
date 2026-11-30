package androidx.media3.exoplayer;

import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build$VERSION;
import android.os.Handler;
import android.os.Looper;
import defpackage.f85;
import defpackage.jc0;
import defpackage.sm;
import defpackage.tu0;
import defpackage.uu0;
import defpackage.vu0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class f$b implements s {
    public AudioManager a;
    public AudioDeviceCallback b;
    public sm c;

    public f$b() {
    }

    public static /* synthetic */ void c(s$a s_a, Boolean bool, Boolean bool2) {
        s_a.a(bool2.booleanValue());
    }

    public static /* synthetic */ void d(f$b f_b, Context context) {
        AudioManager audioManager;
        fw3.n(f_b.c);
        if (f85.K0(context) && (audioManager = (AudioManager) context.getSystemService("audio")) != null) {
            f_b.a = audioManager;
            f$b$a f_b_a = new f$b$a(f_b);
            f_b.b = f_b_a;
            audioManager.registerAudioDeviceCallback(f_b_a, new Handler((Looper) fw3.n(Looper.myLooper())));
            f_b.c.g(Boolean.valueOf(f_b.i()));
        }
    }

    public static /* synthetic */ void f(f$b f_b) {
        AudioManager audioManager = f_b.a;
        if (audioManager != null) {
            audioManager.unregisterAudioDeviceCallback((AudioDeviceCallback) fw3.n(f_b.b));
        }
    }

    public static /* synthetic */ boolean g(f$b f_b) {
        return f_b.i();
    }

    public static /* synthetic */ sm h(f$b f_b) {
        return f_b.c;
    }

    @Override // androidx.media3.exoplayer.s
    public boolean a() {
        sm smVar = this.c;
        if (smVar == null) {
            return true;
        }
        return ((Boolean) smVar.d()).booleanValue();
    }

    @Override // androidx.media3.exoplayer.s
    public void b(s$a s_a, Context context, Looper looper, Looper looper2, jc0 jc0Var) {
        sm smVar = new sm(Boolean.TRUE, looper2, looper, jc0Var, new uu0(s_a));
        this.c = smVar;
        smVar.e(new vu0(this, context));
    }

    @Override // androidx.media3.exoplayer.s
    public void e() {
        ((sm) fw3.n(this.c)).e(new tu0(this));
    }

    public final boolean i() {
        for (AudioDeviceInfo audioDeviceInfo : ((AudioManager) fw3.n(this.a)).getDevices(2)) {
            if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 5 || audioDeviceInfo.getType() == 6 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 22 || audioDeviceInfo.getType() == 23) {
                return true;
            }
            int i = Build$VERSION.SDK_INT;
            if (i >= 31 && (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 27)) {
                return true;
            }
            if (i >= 33 && audioDeviceInfo.getType() == 30) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ f$b(f$a f_a) {
        this();
    }
}
