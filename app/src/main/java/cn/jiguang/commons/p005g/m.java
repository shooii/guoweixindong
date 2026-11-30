package cn.jiguang.commons.p005g;

import cn.jiguang.commons.L.ad;
import cn.jiguang.commons.p002d.c;
import cn.jiguang.commons.p004f.g;
import cn.jiguang.commons.w.a;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class m {
    private Object a(int i, boolean z, Object... objArr) {
        return o.e().c(i, z, objArr);
    }

    private Object c(int i, boolean z, Object... objArr) {
        Object objD = c.a().d(i);
        if (ad.a(objD)) {
            return objD;
        }
        Object objC = c.a().c(i);
        return ad.a(objC) ? objC : a(i, z, objArr);
    }

    private Object f(int i, boolean z, Object... objArr) {
        String str;
        Object objA = a(i, z, objArr);
        if (ad.a(objA)) {
            return objA;
        }
        cn.jiguang.commons.p001c.c cVarA = c.a().a(i);
        if (cVarA != null) {
            Object objA2 = cVarA.a();
            if (ad.a(objA2)) {
                a.a("DataCollectionStrategy", "get:" + i + ":mem");
                return objA2;
            }
            str = "get:" + i + ":cache_invalid,val=" + objA2;
        } else {
            str = "get:" + i + ":no_cache";
        }
        a.a("DataCollectionStrategy", str);
        return null;
    }

    private Object g(int i, boolean z, Object... objArr) {
        Object objD = c.a().d(i);
        if (ad.a(objD)) {
            return objD;
        }
        Object objE = c.a().e(i);
        return ad.a(objE) ? objE : a(i, z, objArr);
    }

    public Object d(int i, boolean z, Object... objArr) {
        try {
            if (k.a(i)) {
                return null;
            }
            a.a("DataCollectionStrategy", "getData called: configId=" + i + ", isCmd=" + z);
            if (!z) {
                return e(i, z, objArr);
            }
            a.a("DataCollectionStrategy", "cmd mode direct collection for configId:" + i);
            return o.e().c(i, z, objArr);
        } catch (Exception e) {
            a.c("DataCollectionStrategy", "getData error for configId:" + i, e);
            return null;
        }
    }

    public Object e(int i, boolean z, Object... objArr) {
        int iC = g.c(i);
        a.a("DataCollectionStrategy", "get:" + i + ":s" + iC);
        if (iC == 1) {
            return g(i, z, objArr);
        }
        if (iC == 2) {
            return c(i, z, objArr);
        }
        if (iC == 3) {
            return f(i, z, objArr);
        }
        if (iC == 4) {
            return f(i, z, objArr);
        }
        a.f("DataCollectionStrategy", "gdi: unknown s " + iC + " for " + i);
        return g(i, z, objArr);
    }
}
