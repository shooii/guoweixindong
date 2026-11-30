package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class of$b extends AudioDeviceCallback {
    public final /* synthetic */ of a;

    public of$b(of ofVar) {
        this.a = ofVar;
    }

    @Override // android.media.AudioDeviceCallback
    public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        of ofVar = this.a;
        of.d(ofVar, nf.f(of.e(ofVar), of.a(this.a), of.b(this.a)));
    }

    @Override // android.media.AudioDeviceCallback
    public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        if (f85.q(audioDeviceInfoArr, of.b(this.a))) {
            of.c(this.a, null);
        }
        of ofVar = this.a;
        of.d(ofVar, nf.f(of.e(ofVar), of.a(this.a), of.b(this.a)));
    }

    public /* synthetic */ of$b(of ofVar, of$a of_a) {
        this(ofVar);
    }
}
