package defpackage;

import android.media.AudioFormat$Builder;
import android.media.AudioTrack;
import android.os.Build$VERSION;
import com.google.common.collect.p;
import com.google.common.collect.p$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nf$b {
    public static p a(gf gfVar) {
        p$a p_aBuilder = p.builder();
        e65 it = nf.e.keySet().iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int iIntValue = num.intValue();
            if (Build$VERSION.SDK_INT >= f85.J(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat$Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), gfVar.a())) {
                p_aBuilder.j(num);
            }
        }
        p_aBuilder.j(2);
        return p_aBuilder.n();
    }

    public static int b(int i, int i2, gf gfVar) {
        for (int i3 = 10; i3 > 0; i3--) {
            int iL = f85.L(i3);
            if (iL != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat$Builder().setEncoding(i).setSampleRate(i2).setChannelMask(iL).build(), gfVar.a())) {
                return i3;
            }
        }
        return 0;
    }
}
