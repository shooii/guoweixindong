package androidx.media;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AudioAttributesImplBase$a implements AudioAttributesImpl$a {
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public int d = -1;

    @Override // androidx.media.AudioAttributesImpl$a
    public /* bridge */ /* synthetic */ AudioAttributesImpl$a a(int i) {
        return c(i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final AudioAttributesImplBase$a b(int i) {
        switch (i) {
            case 0:
                this.b = 1;
                break;
            case 1:
                this.b = 4;
                break;
            case 2:
                this.b = 4;
                break;
            case 3:
                this.b = 2;
                break;
            case 4:
                this.b = 4;
                break;
            case 5:
                this.b = 4;
                break;
            case 6:
                this.b = 1;
                this.c |= 4;
                break;
            case 7:
                this.c = 1 | this.c;
                this.b = 4;
                break;
            case 8:
                this.b = 4;
                break;
            case 9:
                this.b = 4;
                break;
            case 10:
                this.b = 1;
                break;
            default:
                Log.e("AudioAttributesCompat", "Invalid stream type " + i + " for AudioAttributesCompat");
                break;
        }
        this.a = AudioAttributesImplBase.e(i);
        return this;
    }

    @Override // androidx.media.AudioAttributesImpl$a
    public AudioAttributesImpl build() {
        return new AudioAttributesImplBase(this.b, this.c, this.a, this.d);
    }

    public AudioAttributesImplBase$a c(int i) {
        if (i != 10) {
            this.d = i;
            return b(i);
        }
        xm5.a("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
        return null;
    }
}
