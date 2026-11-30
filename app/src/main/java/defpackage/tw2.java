package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tw2 {
    public final int a;
    public final int b;
    public final Context c;
    public final int d;

    public tw2(tw2$a tw2_a) {
        this.c = tw2_a.a;
        boolean zE = e(tw2_a.b);
        int i = tw2_a.h;
        i = zE ? i / 2 : i;
        this.d = i;
        int iC = c(tw2_a.b, tw2_a.f, tw2_a.g);
        float fB = tw2_a.c.b() * tw2_a.c.a() * 4;
        int iRound = Math.round(tw2_a.e * fB);
        int iRound2 = Math.round(fB * tw2_a.d);
        int i2 = iC - i;
        if (iRound2 + iRound <= i2) {
            this.b = iRound2;
            this.a = iRound;
        } else {
            float f = i2;
            float f2 = tw2_a.e;
            float f3 = tw2_a.d;
            float f4 = f / (f2 + f3);
            int iRound3 = Math.round(f3 * f4);
            this.b = iRound3;
            int iRound4 = Math.round(f4 * tw2_a.e);
            this.a = iRound4;
            iRound = iRound4;
            iRound2 = iRound3;
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            f(iRound2);
            f(iRound);
            f(i);
            f(iC);
            tw2_a.b.getMemoryClass();
            e(tw2_a.b);
        }
    }

    public static int c(ActivityManager activityManager, float f, float f2) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (e(activityManager)) {
            f = f2;
        }
        return Math.round(memoryClass * f);
    }

    public static boolean e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    public int a() {
        return this.d;
    }

    public int b() {
        return this.a;
    }

    public int d() {
        return this.b;
    }

    public final String f(int i) {
        return Formatter.formatFileSize(this.c, i);
    }
}
