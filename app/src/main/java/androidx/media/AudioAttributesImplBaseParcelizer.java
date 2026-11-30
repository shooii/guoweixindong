package androidx.media;

import defpackage.c95;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(c95 c95Var) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = c95Var.p(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = c95Var.p(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = c95Var.p(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = c95Var.p(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, c95 c95Var) {
        c95Var.x(false, false);
        c95Var.F(audioAttributesImplBase.a, 1);
        c95Var.F(audioAttributesImplBase.b, 2);
        c95Var.F(audioAttributesImplBase.c, 3);
        c95Var.F(audioAttributesImplBase.d, 4);
    }
}
