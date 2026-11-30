package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioRouting$OnRoutingChangedListener;
import android.media.AudioTrack;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lh$d {
    public final AudioTrack a;
    public final lh$b b;
    public final Handler c;
    public AudioRouting$OnRoutingChangedListener d;

    public lh$d(AudioTrack audioTrack, lh$b lh_b) {
        this.a = audioTrack;
        this.b = lh_b;
        Handler handlerZ = f85.z();
        this.c = handlerZ;
        mh mhVar = new mh(this);
        this.d = mhVar;
        audioTrack.addOnRoutingChangedListener(mhVar, handlerZ);
    }

    public static /* synthetic */ void a(lh$d lh_d, AudioRouting audioRouting) {
        lh_d.e(audioRouting);
    }

    public static /* synthetic */ void b(lh$d lh_d, AudioRouting audioRouting) {
        lh_d.getClass();
        AudioDeviceInfo routedDevice = audioRouting.getRoutedDevice();
        if (routedDevice != null) {
            lh_d.c.post(new oh(lh_d, routedDevice));
        }
    }

    public static /* synthetic */ void c(lh$d lh_d, AudioDeviceInfo audioDeviceInfo) {
        if (lh_d.d == null) {
            return;
        }
        lh_d.b.b(audioDeviceInfo);
    }

    public static /* synthetic */ void d(lh$d lh_d) {
        lh_d.f();
    }

    public final void e(AudioRouting audioRouting) {
        if (this.d == null) {
            return;
        }
        km.a().execute(new nh(this, audioRouting));
    }

    public final void f() {
        this.a.removeOnRoutingChangedListener((AudioRouting$OnRoutingChangedListener) fw3.n(this.d));
        this.d = null;
    }

    public /* synthetic */ lh$d(AudioTrack audioTrack, lh$b lh_b, lh$a lh_a) {
        this(audioTrack, lh_b);
    }
}
