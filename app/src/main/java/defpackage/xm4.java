package defpackage;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Range;
import android.util.Size;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xm4 {
    public final xm4$a a;
    public final lo3 b;
    public final Map c = new HashMap();
    public final Map d = new HashMap();
    public final Map e = new HashMap();

    public xm4(StreamConfigurationMap streamConfigurationMap, lo3 lo3Var) {
        this.a = new ym4(streamConfigurationMap);
        this.b = lo3Var;
    }

    public static xm4 h(StreamConfigurationMap streamConfigurationMap, lo3 lo3Var) {
        return new xm4(streamConfigurationMap, lo3Var);
    }

    public Size[] a(int i) {
        if (this.d.containsKey(Integer.valueOf(i))) {
            if (((Size[]) this.d.get(Integer.valueOf(i))) == null) {
                return null;
            }
            return (Size[]) ((Size[]) this.d.get(Integer.valueOf(i))).clone();
        }
        Size[] sizeArrG = this.a.g(i);
        if (sizeArrG != null && sizeArrG.length > 0) {
            sizeArrG = this.b.b(sizeArrG, i);
        }
        this.d.put(Integer.valueOf(i), sizeArrG);
        if (sizeArrG != null) {
            return (Size[]) sizeArrG.clone();
        }
        return null;
    }

    public Range[] b(Size size) {
        return this.a.f(size);
    }

    public Size[] c() {
        return this.a.e();
    }

    public int[] d() {
        int[] iArrD = this.a.d();
        if (iArrD == null) {
            return null;
        }
        return (int[]) iArrD.clone();
    }

    public long e(int i, Size size) {
        try {
            return this.a.b(i, size);
        } catch (RuntimeException e) {
            wn2.m("StreamConfigurationMapCompat", "Failed to get min frame duration for format = " + i + " and size = " + size, e);
            return 0L;
        }
    }

    public Size[] f(int i) {
        Size[] sizeArrC = null;
        if (this.c.containsKey(Integer.valueOf(i))) {
            if (((Size[]) this.c.get(Integer.valueOf(i))) == null) {
                return null;
            }
            return (Size[]) ((Size[]) this.c.get(Integer.valueOf(i))).clone();
        }
        try {
            sizeArrC = this.a.c(i);
        } catch (Throwable th) {
            wn2.m("StreamConfigurationMapCompat", "Failed to get output sizes for " + i, th);
        }
        if (sizeArrC != null && sizeArrC.length != 0) {
            Size[] sizeArrB = this.b.b(sizeArrC, i);
            this.c.put(Integer.valueOf(i), sizeArrB);
            return (Size[]) sizeArrB.clone();
        }
        wn2.l("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i);
        return sizeArrC;
    }

    public StreamConfigurationMap g() {
        return this.a.a();
    }
}
