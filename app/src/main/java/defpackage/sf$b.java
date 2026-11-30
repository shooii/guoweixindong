package defpackage;

import android.media.AudioManager$OnAudioFocusChangeListener;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sf$b {
    public int a;
    public AudioManager$OnAudioFocusChangeListener b;
    public Handler c;
    public gf d;
    public boolean e;

    public sf$b(sf sfVar) {
        this.a = sfVar.e();
        this.b = sfVar.f();
        this.c = sfVar.d();
        this.d = sfVar.b();
        this.e = sfVar.g();
    }

    public sf a() {
        AudioManager$OnAudioFocusChangeListener audioManager$OnAudioFocusChangeListener = this.b;
        if (audioManager$OnAudioFocusChangeListener != null) {
            return new sf(this.a, audioManager$OnAudioFocusChangeListener, (Handler) fw3.n(this.c), this.d, this.e);
        }
        uk5.a("Can't build an AudioFocusRequestCompat instance without a listener");
        return null;
    }

    public sf$b b(gf gfVar) {
        fw3.n(gfVar);
        this.d = gfVar;
        return this;
    }

    public sf$b c(AudioManager$OnAudioFocusChangeListener audioManager$OnAudioFocusChangeListener, Handler handler) {
        fw3.n(audioManager$OnAudioFocusChangeListener);
        fw3.n(handler);
        this.b = audioManager$OnAudioFocusChangeListener;
        this.c = handler;
        return this;
    }

    public sf$b d(boolean z) {
        this.e = z;
        return this;
    }

    public sf$b(int i) {
        this.d = gf.i;
        this.a = i;
    }

    public /* synthetic */ sf$b(sf sfVar, sf$a sf_a) {
        this(sfVar);
    }
}
