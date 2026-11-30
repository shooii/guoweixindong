package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class k45 {
    public final String a;
    public final String b;
    public final boolean c;
    public final long d;
    public final long e;
    public final o45 f;
    public final String[] g;
    public final String h;
    public final String i;
    public final k45 j;
    public final HashMap k;
    public final HashMap l;
    public List m;

    public k45(String str, String str2, long j, long j2, o45 o45Var, String[] strArr, String str3, String str4, k45 k45Var) {
        this.a = str;
        this.b = str2;
        this.i = str4;
        this.f = o45Var;
        this.g = strArr;
        this.c = str2 != null;
        this.d = j;
        this.e = j2;
        this.h = (String) fw3.n(str3);
        this.j = k45Var;
        this.k = new HashMap();
        this.l = new HashMap();
    }

    public static k45 c(String str, long j, long j2, o45 o45Var, String[] strArr, String str2, String str3, k45 k45Var) {
        return new k45(str, null, j, j2, o45Var, strArr, str2, str3, k45Var);
    }

    public static k45 d(String str) {
        return new k45(null, n45.b(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public static void e(SpannableStringBuilder spannableStringBuilder) {
        for (gx0 gx0Var : (gx0[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gx0.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(gx0Var), spannableStringBuilder.getSpanEnd(gx0Var), "");
        }
        for (int i = 0; i < spannableStringBuilder.length(); i++) {
            if (spannableStringBuilder.charAt(i) == ' ') {
                int i2 = i + 1;
                int i3 = i2;
                while (i3 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i3) == ' ') {
                    i3++;
                }
                int i4 = i3 - i2;
                if (i4 > 0) {
                    spannableStringBuilder.delete(i, i4 + i);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i5 = 0; i5 < spannableStringBuilder.length() - 1; i5++) {
            if (spannableStringBuilder.charAt(i5) == '\n') {
                int i6 = i5 + 1;
                if (spannableStringBuilder.charAt(i6) == ' ') {
                    spannableStringBuilder.delete(i6, i5 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i7 = 0; i7 < spannableStringBuilder.length() - 1; i7++) {
            if (spannableStringBuilder.charAt(i7) == ' ') {
                int i8 = i7 + 1;
                if (spannableStringBuilder.charAt(i8) == '\n') {
                    spannableStringBuilder.delete(i7, i8);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    public static SpannableStringBuilder k(String str, Map map) {
        if (!map.containsKey(str)) {
            vl0$b vl0_b = new vl0$b();
            vl0_b.o(new SpannableStringBuilder());
            map.put(str, vl0_b);
        }
        return (SpannableStringBuilder) fw3.n(((vl0$b) map.get(str)).e());
    }

    public void a(k45 k45Var) {
        List arrayList = this.m;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.m = arrayList;
        }
        arrayList.add(k45Var);
    }

    public final void b(Map map, vl0$b vl0_b, int i, int i2, int i3) {
        o45 o45VarF = n45.f(this.f, this.g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) vl0_b.e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            vl0_b.o(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (o45VarF != null) {
            n45.a(spannableStringBuilder2, i, i2, o45VarF, this.j, map, i3);
            if ("p".equals(this.a)) {
                if (o45VarF.m() != Float.MAX_VALUE) {
                    vl0_b.m((o45VarF.m() * (-90.0f)) / 100.0f);
                }
                if (o45VarF.o() != null) {
                    vl0_b.p(o45VarF.o());
                }
                if (o45VarF.i() != null) {
                    vl0_b.j(o45VarF.i());
                }
            }
        }
    }

    public k45 f(int i) {
        List list = this.m;
        if (list != null) {
            return (k45) list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    public int g() {
        List list = this.m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List h(long j, Map map, Map map2, Map map3) {
        ArrayList arrayList = new ArrayList();
        n(j, this.h, arrayList);
        TreeMap treeMap = new TreeMap();
        p(j, false, this.h, treeMap);
        o(j, map, map2, this.h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Pair pair = (Pair) obj;
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                m45 m45Var = (m45) fw3.n((m45) map2.get(pair.first));
                arrayList2.add(new vl0$b().f(bitmapDecodeByteArray).k(m45Var.b).l(0).h(m45Var.c, 0).i(m45Var.e).n(m45Var.f).g(m45Var.g).r(m45Var.j).a());
            }
        }
        for (Map$Entry map$Entry : treeMap.entrySet()) {
            m45 m45Var2 = (m45) fw3.n((m45) map2.get(map$Entry.getKey()));
            vl0$b vl0_b = (vl0$b) map$Entry.getValue();
            e((SpannableStringBuilder) fw3.n(vl0_b.e()));
            vl0_b.h(m45Var2.c, m45Var2.d);
            vl0_b.i(m45Var2.e);
            vl0_b.k(m45Var2.b);
            vl0_b.n(m45Var2.f);
            vl0_b.q(m45Var2.i, m45Var2.h);
            vl0_b.r(m45Var2.j);
            arrayList2.add(vl0_b.a());
        }
        return arrayList2;
    }

    public final void i(TreeSet treeSet, boolean z) {
        boolean zEquals = "p".equals(this.a);
        boolean zEquals2 = "div".equals(this.a);
        if (z || zEquals || (zEquals2 && this.i != null)) {
            long j = this.d;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.e;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.m == null) {
            return;
        }
        for (int i = 0; i < this.m.size(); i++) {
            ((k45) this.m.get(i)).i(treeSet, z || zEquals);
        }
    }

    public long[] j() {
        TreeSet treeSet = new TreeSet();
        int i = 0;
        i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        return jArr;
    }

    public String[] l() {
        return this.g;
    }

    public boolean m(long j) {
        long j2 = this.d;
        if (j2 == -9223372036854775807L && this.e == -9223372036854775807L) {
            return true;
        }
        if (j2 <= j && this.e == -9223372036854775807L) {
            return true;
        }
        if (j2 != -9223372036854775807L || j >= this.e) {
            return j2 <= j && j < this.e;
        }
        return true;
    }

    public final void n(long j, String str, List list) {
        if (!"".equals(this.h)) {
            str = this.h;
        }
        if (m(j) && "div".equals(this.a) && this.i != null) {
            list.add(new Pair(str, this.i));
            return;
        }
        for (int i = 0; i < g(); i++) {
            f(i).n(j, str, list);
        }
    }

    public final void o(long j, Map map, Map map2, String str, Map map3) {
        if (m(j)) {
            String str2 = "".equals(this.h) ? str : this.h;
            Iterator it = this.l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map$Entry map$Entry = (Map$Entry) it.next();
                String str3 = (String) map$Entry.getKey();
                int iIntValue = this.k.containsKey(str3) ? ((Integer) this.k.get(str3)).intValue() : 0;
                int iIntValue2 = ((Integer) map$Entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    b(map, (vl0$b) fw3.n((vl0$b) map3.get(str3)), iIntValue, iIntValue2, ((m45) fw3.n((m45) map2.get(str2))).j);
                }
            }
            for (int i = 0; i < g(); i++) {
                f(i).o(j, map, map2, str2, map3);
            }
        }
    }

    public final void p(long j, boolean z, String str, Map map) {
        this.k.clear();
        this.l.clear();
        if ("metadata".equals(this.a)) {
            return;
        }
        if (!"".equals(this.h)) {
            str = this.h;
        }
        String str2 = str;
        if (this.c && z) {
            k(str2, map).append((CharSequence) fw3.n(this.b));
            return;
        }
        if ("br".equals(this.a) && z) {
            k(str2, map).append('\n');
            return;
        }
        if (m(j)) {
            for (Map$Entry map$Entry : map.entrySet()) {
                this.k.put((String) map$Entry.getKey(), Integer.valueOf(((CharSequence) fw3.n(((vl0$b) map$Entry.getValue()).e())).length()));
            }
            boolean zEquals = "p".equals(this.a);
            int i = 0;
            while (i < g()) {
                f(i).p(j, z || zEquals, str2, map);
                i++;
                j = j;
                map = map;
            }
            Map map2 = map;
            if (zEquals) {
                n45.c(k(str2, map2));
            }
            for (Map$Entry map$Entry2 : map2.entrySet()) {
                this.l.put((String) map$Entry2.getKey(), Integer.valueOf(((CharSequence) fw3.n(((vl0$b) map$Entry2.getValue()).e())).length()));
            }
        }
    }
}
