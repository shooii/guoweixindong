package androidx.media3.exoplayer;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f$b$a extends AudioDeviceCallback {
    public final /* synthetic */ f$b a;

    public f$b$a(f$b f_b) {
        this.a = f_b;
    }

    @Override // android.media.AudioDeviceCallback
    public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        f$b.h(this.a).g(Boolean.valueOf(f$b.g(this.a)));
    }

    @Override // android.media.AudioDeviceCallback
    public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        f$b.h(this.a).g(Boolean.valueOf(f$b.g(this.a)));
    }
}
