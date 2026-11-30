package androidx.media;

import android.media.AudioAttributes;
import defpackage.c95;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(c95 c95Var) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) c95Var.r(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = c95Var.p(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, c95 c95Var) {
        c95Var.x(false, false);
        c95Var.H(audioAttributesImplApi21.a, 1);
        c95Var.F(audioAttributesImplApi21.b, 2);
    }
}
