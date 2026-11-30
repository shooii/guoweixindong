package androidx.media;

import android.media.AudioAttributes$Builder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AudioAttributesImplApi21$a implements AudioAttributesImpl$a {
    public final AudioAttributes$Builder a = new AudioAttributes$Builder();

    @Override // androidx.media.AudioAttributesImpl$a
    public /* bridge */ /* synthetic */ AudioAttributesImpl$a a(int i) {
        return b(i);
    }

    public AudioAttributesImplApi21$a b(int i) {
        this.a.setLegacyStreamType(i);
        return this;
    }
}
