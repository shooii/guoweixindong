package defpackage;

import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class zi4 implements up2 {
    public static final Bitmap$Config[] d;
    public static final Bitmap$Config[] e;
    public static final Bitmap$Config[] f;
    public static final Bitmap$Config[] g;
    public static final Bitmap$Config[] h;
    public final zi4$c a = new zi4$c();
    public final xy1 b = new xy1();
    public final Map c = new HashMap();

    static {
        Bitmap$Config[] bitmap$ConfigArr = (Bitmap$Config[]) Arrays.copyOf(new Bitmap$Config[]{Bitmap$Config.ARGB_8888, null}, 3);
        bitmap$ConfigArr[bitmap$ConfigArr.length - 1] = Bitmap$Config.RGBA_F16;
        d = bitmap$ConfigArr;
        e = bitmap$ConfigArr;
        f = new Bitmap$Config[]{Bitmap$Config.RGB_565};
        g = new Bitmap$Config[]{Bitmap$Config.ARGB_4444};
        h = new Bitmap$Config[]{Bitmap$Config.ALPHA_8};
    }

    public static String h(int i, Bitmap$Config bitmap$Config) {
        return "[" + i + "](" + bitmap$Config + ")";
    }

    public static Bitmap$Config[] i(Bitmap$Config bitmap$Config) {
        if (Bitmap$Config.RGBA_F16.equals(bitmap$Config)) {
            return e;
        }
        int i = zi4$a.a[bitmap$Config.ordinal()];
        if (i == 1) {
            return d;
        }
        if (i == 2) {
            return f;
        }
        if (i != 3) {
            return i != 4 ? new Bitmap$Config[]{bitmap$Config} : h;
        }
        return g;
    }

    @Override // defpackage.up2
    public String a(Bitmap bitmap) {
        return h(b85.g(bitmap), bitmap.getConfig());
    }

    @Override // defpackage.up2
    public String b(int i, int i2, Bitmap$Config bitmap$Config) {
        return h(b85.f(i, i2, bitmap$Config), bitmap$Config);
    }

    @Override // defpackage.up2
    public void c(Bitmap bitmap) {
        zi4$b zi4_bE = this.a.e(b85.g(bitmap), bitmap.getConfig());
        this.b.d(zi4_bE, bitmap);
        NavigableMap navigableMapJ = j(bitmap.getConfig());
        Integer num = (Integer) navigableMapJ.get(Integer.valueOf(zi4_bE.b));
        navigableMapJ.put(Integer.valueOf(zi4_bE.b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // defpackage.up2
    public Bitmap d(int i, int i2, Bitmap$Config bitmap$Config) {
        zi4$b zi4_bG = g(b85.f(i, i2, bitmap$Config), bitmap$Config);
        Bitmap bitmap = (Bitmap) this.b.a(zi4_bG);
        if (bitmap != null) {
            f(Integer.valueOf(zi4_bG.b), bitmap);
            bitmap.reconfigure(i, i2, bitmap$Config);
        }
        return bitmap;
    }

    @Override // defpackage.up2
    public int e(Bitmap bitmap) {
        return b85.g(bitmap);
    }

    public final void f(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapJ = j(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapJ.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapJ.remove(num);
                return;
            } else {
                navigableMapJ.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        StringBuilder sb = new StringBuilder("Tried to decrement empty size, size: ");
        sb.append(num);
        String strA = a(bitmap);
        sb.append(", removed: ");
        sb.append(strA);
        sb.append(", this: ");
        sb.append(this);
        throw new NullPointerException(sb.toString());
    }

    public final zi4$b g(int i, Bitmap$Config bitmap$Config) {
        zi4$b zi4_bE = this.a.e(i, bitmap$Config);
        for (Bitmap$Config bitmap$Config2 : i(bitmap$Config)) {
            Integer num = (Integer) j(bitmap$Config2).ceilingKey(Integer.valueOf(i));
            if (num != null && num.intValue() <= i * 8) {
                if (num.intValue() == i && (bitmap$Config2 != null ? bitmap$Config2.equals(bitmap$Config) : bitmap$Config == null)) {
                    break;
                    break;
                }
                this.a.c(zi4_bE);
                return this.a.e(num.intValue(), bitmap$Config2);
            }
        }
        return zi4_bE;
    }

    public final NavigableMap j(Bitmap$Config bitmap$Config) {
        NavigableMap navigableMap = (NavigableMap) this.c.get(bitmap$Config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.c.put(bitmap$Config, treeMap);
        return treeMap;
    }

    @Override // defpackage.up2
    public Bitmap removeLast() {
        Bitmap bitmap = (Bitmap) this.b.f();
        if (bitmap != null) {
            f(Integer.valueOf(b85.g(bitmap)), bitmap);
        }
        return bitmap;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.b);
        sb.append(", sortedSizes=(");
        for (Map$Entry map$Entry : this.c.entrySet()) {
            sb.append(map$Entry.getKey());
            sb.append('[');
            sb.append(map$Entry.getValue());
            sb.append("], ");
        }
        if (!this.c.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }
}
