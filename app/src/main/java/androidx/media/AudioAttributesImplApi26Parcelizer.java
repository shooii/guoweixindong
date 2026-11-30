package androidx.media;

import android.media.AudioAttributes;
import defpackage.c95;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(c95 c95Var) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) c95Var.r(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = c95Var.p(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, c95 c95Var) {
        c95Var.x(false, false);
        c95Var.H(audioAttributesImplApi26.a, 1);
        c95Var.F(audioAttributesImplApi26.b, 2);
    }
}
