package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.net.Uri;
import android.os.Build;
import android.os.Build$VERSION;
import android.provider.Settings$Global;
import android.util.Pair;
import android.util.SparseArray;
import com.google.common.collect.p;
import com.google.common.collect.p$a;
import com.google.common.collect.r;
import com.google.common.collect.r$b;
import com.google.common.collect.v;
import com.google.common.collect.v$a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nf {
    public static final nf c = new nf(p.of(nf$d.d));
    public static final p d = p.of(2, 5, 6);
    public static final r e = new r$b().h(5, 6).h(17, 6).h(7, 6).h(30, 10).h(18, 6).h(6, 8).h(8, 8).h(14, 8).d();
    public final SparseArray a;
    public final int b;

    public nf(List list) {
        this.a = new SparseArray();
        for (int i = 0; i < list.size(); i++) {
            nf$d nf_d = (nf$d) list.get(i);
            this.a.put(nf_d.a, nf_d);
        }
        int iMax = 0;
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            iMax = Math.max(iMax, ((nf$d) this.a.valueAt(i2)).b);
        }
        this.b = iMax;
    }

    public static /* synthetic */ p a(List list) {
        return d(list);
    }

    public static boolean b() {
        String str = Build.MANUFACTURER;
        return str.equals("Amazon") || str.equals("Xiaomi");
    }

    public static v c() {
        v$a v_aK = new v$a().k(new Integer[]{8, 7});
        int i = Build$VERSION.SDK_INT;
        if (i >= 31) {
            v_aK.k(new Integer[]{26, 27});
        }
        if (i >= 33) {
            v_aK.j(30);
        }
        return v_aK.o();
    }

    public static p d(List list) {
        HashMap map = new HashMap();
        map.put(2, new HashSet(qc2.c(new int[]{12})));
        for (int i = 0; i < list.size(); i++) {
            AudioProfile audioProfileA = mf.a(list.get(i));
            if (audioProfileA.getEncapsulationType() != 1) {
                int format = audioProfileA.getFormat();
                if (f85.E0(format) || e.containsKey(Integer.valueOf(format))) {
                    if (map.containsKey(Integer.valueOf(format))) {
                        ((Set) fw3.n((Set) map.get(Integer.valueOf(format)))).addAll(qc2.c(audioProfileA.getChannelMasks()));
                    } else {
                        map.put(Integer.valueOf(format), new HashSet(qc2.c(audioProfileA.getChannelMasks())));
                    }
                }
            }
        }
        p$a p_aBuilder = p.builder();
        for (Map$Entry map$Entry : map.entrySet()) {
            p_aBuilder.j(new nf$d(((Integer) map$Entry.getKey()).intValue(), (Set) map$Entry.getValue()));
        }
        return p_aBuilder.n();
    }

    public static p e(int[] iArr, int i) {
        p$a p_aBuilder = p.builder();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p_aBuilder.j(new nf$d(i2, i));
        }
        return p_aBuilder.n();
    }

    public static nf f(Context context, gf gfVar, AudioDeviceInfo audioDeviceInfo) {
        return g(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), gfVar, audioDeviceInfo);
    }

    public static nf g(Context context, Intent intent, gf gfVar, AudioDeviceInfo audioDeviceInfo) {
        AudioManager audioManagerC = ig.c(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build$VERSION.SDK_INT >= 33 ? nf$c.b(audioManagerC, gfVar) : null;
        }
        if (Build$VERSION.SDK_INT >= 33 && (f85.J0(context) || f85.B0(context))) {
            return nf$c.a(audioManagerC, gfVar);
        }
        if (k(audioManagerC, audioDeviceInfo)) {
            return c;
        }
        v$a v_a = new v$a();
        v_a.j(2);
        if (f85.J0(context) || f85.B0(context)) {
            v_a.l(nf$b.a(gfVar));
            return new nf(e(qc2.n(v_a.o()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings$Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z || b()) && Settings$Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            v_a.l(d);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new nf(e(qc2.n(v_a.o()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            v_a.l(qc2.c(intArrayExtra));
        }
        return new nf(e(qc2.n(v_a.o()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    public static int h(int i) {
        return f85.L(i);
    }

    public static Uri j() {
        if (b()) {
            return Settings$Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    public static boolean k(AudioManager audioManager, AudioDeviceInfo audioDeviceInfo) {
        AudioDeviceInfo[] devices = audioDeviceInfo == null ? ((AudioManager) fw3.n(audioManager)).getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo};
        v vVarC = c();
        for (AudioDeviceInfo audioDeviceInfo2 : devices) {
            if (vVarC.contains(Integer.valueOf(audioDeviceInfo2.getType()))) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nf)) {
            return false;
        }
        nf nfVar = (nf) obj;
        return f85.r(this.a, nfVar.a) && this.b == nfVar.b;
    }

    public int hashCode() {
        return this.b + (f85.s(this.a) * 31);
    }

    public Pair i(zr1 zr1Var, gf gfVar) {
        int iD = vz2.d((String) fw3.n(zr1Var.o), zr1Var.k);
        if (!e.containsKey(Integer.valueOf(iD))) {
            return null;
        }
        if (iD == 18 && !m(18)) {
            iD = 6;
        } else if ((iD == 8 && !m(8)) || (iD == 30 && !m(30))) {
            iD = 7;
        }
        if (!m(iD)) {
            return null;
        }
        nf$d nf_d = (nf$d) fw3.n((nf$d) this.a.get(iD));
        int iB = zr1Var.G;
        if (iB == -1 || iD == 18) {
            int i = zr1Var.H;
            if (i == -1) {
                i = 48000;
            }
            iB = nf_d.b(i, gfVar);
        } else if (!zr1Var.o.equals("audio/vnd.dts.uhd;profile=p2") || Build$VERSION.SDK_INT >= 33) {
            if (!nf_d.c(iB)) {
                return null;
            }
        } else if (iB > 10) {
            return null;
        }
        int iH = h(iB);
        if (iH == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iD), Integer.valueOf(iH));
    }

    public boolean l(zr1 zr1Var, gf gfVar) {
        return i(zr1Var, gfVar) != null;
    }

    public boolean m(int i) {
        return f85.p(this.a, i);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + "]";
    }

    public /* synthetic */ nf(List list, nf$a nf_a) {
        this(list);
    }
}
