package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nf$c {
    public static nf a(AudioManager audioManager, gf gfVar) {
        return new nf(nf.a(audioManager.getDirectProfilesForAttributes(gfVar.a())), null);
    }

    public static AudioDeviceInfo b(AudioManager audioManager, gf gfVar) {
        List<AudioDeviceInfo> audioDevicesForAttributes = ((AudioManager) fw3.n(audioManager)).getAudioDevicesForAttributes(gfVar.a());
        if (audioDevicesForAttributes.isEmpty()) {
            return null;
        }
        return audioDevicesForAttributes.get(0);
    }
}
