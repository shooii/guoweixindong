package defpackage;

import android.media.AudioFocusRequest;
import android.media.AudioFocusRequest$Builder;
import android.media.AudioManager$OnAudioFocusChangeListener;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sf {
    public final int a;
    public final AudioManager$OnAudioFocusChangeListener b;
    public final Handler c;
    public final gf d;
    public final boolean e;
    public final Object f;

    public sf(int i, AudioManager$OnAudioFocusChangeListener audioManager$OnAudioFocusChangeListener, Handler handler, gf gfVar, boolean z) {
        this.a = i;
        this.c = handler;
        this.d = gfVar;
        this.e = z;
        this.b = audioManager$OnAudioFocusChangeListener;
        this.f = new AudioFocusRequest$Builder(i).setAudioAttributes(gfVar.a()).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(audioManager$OnAudioFocusChangeListener, handler).build();
    }

    public sf$b a() {
        return new sf$b(this, null);
    }

    public gf b() {
        return this.d;
    }

    public AudioFocusRequest c() {
        return (AudioFocusRequest) fw3.n(this.f);
    }

    public Handler d() {
        return this.c;
    }

    public int e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sf)) {
            return false;
        }
        sf sfVar = (sf) obj;
        return this.a == sfVar.a && this.e == sfVar.e && Objects.equals(this.b, sfVar.b) && Objects.equals(this.c, sfVar.c) && Objects.equals(this.d, sfVar.d);
    }

    public AudioManager$OnAudioFocusChangeListener f() {
        return this.b;
    }

    public boolean g() {
        return this.e;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), this.b, this.c, this.d, Boolean.valueOf(this.e));
    }
}
