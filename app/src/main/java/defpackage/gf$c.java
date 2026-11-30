package defpackage;

import android.media.AudioAttributes$Builder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gf$c {
    public static void a(AudioAttributes$Builder audioAttributes$Builder, boolean z) {
        audioAttributes$Builder.setIsContentSpatialized(z);
    }

    public static void b(AudioAttributes$Builder audioAttributes$Builder, int i) {
        audioAttributes$Builder.setSpatializationBehavior(i);
    }
}
