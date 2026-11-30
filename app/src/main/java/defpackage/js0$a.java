package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class js0$a {
    public static jg a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z) {
        return !AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes) ? jg.d : new jg$b().e(true).g(z).d();
    }
}
