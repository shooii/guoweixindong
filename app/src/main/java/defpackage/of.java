package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class of {
    public final Context a;
    public final of$e b;
    public final Handler c;
    public final of$b d;
    public final BroadcastReceiver e;
    public final of$c f;
    public nf g;
    public AudioDeviceInfo h;
    public gf i;
    public boolean j;

    public of(Context context, of$e of_e, gf gfVar, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = (of$e) fw3.n(of_e);
        this.i = gfVar;
        this.h = audioDeviceInfo;
        Handler handlerB = f85.B();
        this.c = handlerB;
        this.d = new of$b(this, null);
        this.e = new of$d(this, null);
        Uri uriJ = nf.j();
        this.f = uriJ != null ? new of$c(this, handlerB, applicationContext.getContentResolver(), uriJ) : null;
    }

    public static /* synthetic */ gf a(of ofVar) {
        return ofVar.i;
    }

    public static /* synthetic */ AudioDeviceInfo b(of ofVar) {
        return ofVar.h;
    }

    public static /* synthetic */ AudioDeviceInfo c(of ofVar, AudioDeviceInfo audioDeviceInfo) {
        ofVar.h = audioDeviceInfo;
        return audioDeviceInfo;
    }

    public static /* synthetic */ void d(of ofVar, nf nfVar) {
        ofVar.f(nfVar);
    }

    public static /* synthetic */ Context e(of ofVar) {
        return ofVar.a;
    }

    public final void f(nf nfVar) {
        if (!this.j || nfVar.equals(this.g)) {
            return;
        }
        this.g = nfVar;
        this.b.a(nfVar);
    }

    public void g(nf nfVar) {
        f(nfVar);
    }

    public nf h() {
        if (this.j) {
            return (nf) fw3.n(this.g);
        }
        this.j = true;
        of$c of_c = this.f;
        if (of_c != null) {
            of_c.a();
        }
        ig.c(this.a).registerAudioDeviceCallback(this.d, this.c);
        nf nfVarG = nf.g(this.a, this.a.registerReceiver(this.e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, this.c), this.i, this.h);
        this.g = nfVarG;
        return nfVarG;
    }

    public void i(gf gfVar) {
        if (Objects.equals(gfVar, this.i)) {
            return;
        }
        this.i = gfVar;
        f(nf.f(this.a, gfVar, this.h));
    }

    public void j(AudioDeviceInfo audioDeviceInfo) {
        if (Objects.equals(audioDeviceInfo, this.h)) {
            return;
        }
        this.h = audioDeviceInfo;
        f(nf.f(this.a, this.i, audioDeviceInfo));
    }

    public void k() {
        if (this.j) {
            this.g = null;
            ig.c(this.a).unregisterAudioDeviceCallback(this.d);
            this.a.unregisterReceiver(this.e);
            of$c of_c = this.f;
            if (of_c != null) {
                of_c.b();
            }
            this.j = false;
        }
    }
}
