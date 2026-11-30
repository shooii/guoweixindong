package androidx.media;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AudioAttributesCompat$a {
    public final AudioAttributesImpl$a a;

    public AudioAttributesCompat$a() {
        if (AudioAttributesCompat.c) {
            this.a = new AudioAttributesImplBase$a();
        } else {
            this.a = new AudioAttributesImplApi26$a();
        }
    }

    public AudioAttributesCompat a() {
        return new AudioAttributesCompat(this.a.build());
    }

    public AudioAttributesCompat$a b(int i) {
        this.a.a(i);
        return this;
    }
}
