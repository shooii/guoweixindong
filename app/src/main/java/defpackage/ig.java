package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ig {
    public static AudioManager a;
    public static Context b;

    public static /* synthetic */ void a(Context context, ai0 ai0Var) {
        a = (AudioManager) context.getSystemService("audio");
        ai0Var.f();
    }

    public static int b(AudioManager audioManager, sf sfVar) {
        return audioManager.abandonAudioFocusRequest(sfVar.c());
    }

    public static synchronized AudioManager c(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (b != applicationContext) {
                a = null;
            }
            AudioManager audioManager = a;
            if (audioManager != null) {
                return audioManager;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
                ai0 ai0Var = new ai0();
                km.a().execute(new hg(applicationContext, ai0Var));
                ai0Var.b();
                return (AudioManager) fw3.n(a);
            }
            AudioManager audioManager2 = (AudioManager) applicationContext.getSystemService("audio");
            a = audioManager2;
            return (AudioManager) fw3.n(audioManager2);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static int d(AudioManager audioManager, int i) {
        return audioManager.getStreamMaxVolume(i);
    }

    public static int e(AudioManager audioManager, int i) {
        return audioManager.getStreamMinVolume(i);
    }

    public static int f(AudioManager audioManager, int i) {
        try {
            return audioManager.getStreamVolume(i);
        } catch (RuntimeException e) {
            nn2.i("AudioManagerCompat", "Could not retrieve stream volume for stream type " + i, e);
            return audioManager.getStreamMaxVolume(i);
        }
    }

    public static boolean g(AudioManager audioManager, int i) {
        return audioManager.isStreamMute(i);
    }

    public static int h(AudioManager audioManager, sf sfVar) {
        return audioManager.requestAudioFocus(sfVar.c());
    }
}
