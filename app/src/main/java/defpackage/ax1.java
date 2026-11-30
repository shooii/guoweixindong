package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ax1 {
    public static final Pattern c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int a = -1;
    public int b = -1;

    public static /* synthetic */ boolean a(xf0 xf0Var) {
        return xf0Var.c.equals("iTunSMPB");
    }

    public static /* synthetic */ boolean b(ia2 ia2Var) {
        return ia2Var.b.equals("com.apple.iTunes") && ia2Var.c.equals("iTunSMPB");
    }

    public boolean c() {
        return (this.a == -1 || this.b == -1) ? false : true;
    }

    public final boolean d(String str) {
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i = Integer.parseInt((String) f85.h(matcher.group(1)), 16);
            int i2 = Integer.parseInt((String) f85.h(matcher.group(2)), 16);
            if (i <= 0 && i2 <= 0) {
                return false;
            }
            this.a = i;
            this.b = i2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean e(wx2 wx2Var) {
        e65 it = wx2Var.i(xf0.class, new yw1()).iterator();
        while (it.hasNext()) {
            if (d(((xf0) it.next()).d)) {
                return true;
            }
        }
        e65 it2 = wx2Var.i(ia2.class, new zw1()).iterator();
        while (it2.hasNext()) {
            if (d(((ia2) it2.next()).d)) {
                return true;
            }
        }
        return false;
    }
}
