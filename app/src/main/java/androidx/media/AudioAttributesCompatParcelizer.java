package androidx.media;

import defpackage.c95;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(c95 c95Var) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.a = (AudioAttributesImpl) c95Var.v(audioAttributesCompat.a, 1);
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, c95 c95Var) {
        c95Var.x(false, false);
        c95Var.M(audioAttributesCompat.a, 1);
    }
}
