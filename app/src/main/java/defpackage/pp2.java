package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class pp2 implements od {
    public final xy1 a = new xy1();
    public final pp2$b b = new pp2$b();
    public final Map c = new HashMap();
    public final Map d = new HashMap();
    public final int e;
    public int f;

    public pp2(int i) {
        this.e = i;
    }

    @Override // defpackage.od
    public synchronized void a(int i) {
        try {
            if (i >= 40) {
                b();
            } else if (i >= 20 || i == 15) {
                g(this.e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.od
    public synchronized void b() {
        g(0);
    }

    @Override // defpackage.od
    public synchronized Object c(int i, Class cls) {
        Integer num;
        boolean zO;
        pp2$b pp2_b;
        try {
            num = (Integer) l(cls).ceilingKey(Integer.valueOf(i));
            zO = o(i, num);
            pp2_b = this.b;
        } catch (Throwable th) {
            throw th;
        }
        return k(zO ? pp2_b.e(num.intValue(), cls) : pp2_b.e(i, cls), cls);
    }

    @Override // defpackage.od
    public synchronized Object d(int i, Class cls) {
        return k(this.b.e(i, cls), cls);
    }

    public final void e(int i, Class cls) {
        NavigableMap navigableMapL = l(cls);
        Integer num = (Integer) navigableMapL.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapL.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapL.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    public final void f() {
        g(this.e);
    }

    public final void g(int i) {
        while (this.f > i) {
            Object objF = this.a.f();
            cw3.d(objF);
            hd hdVarH = h(objF);
            this.f -= hdVarH.b(objF) * hdVarH.a();
            e(hdVarH.b(objF), objF.getClass());
            if (Log.isLoggable(hdVarH.getTag(), 2)) {
                Log.v(hdVarH.getTag(), "evicted: " + hdVarH.b(objF));
            }
        }
    }

    public final hd h(Object obj) {
        return i(obj.getClass());
    }

    public final hd i(Class cls) {
        hd muVar;
        hd hdVar = (hd) this.d.get(cls);
        if (hdVar != null) {
            return hdVar;
        }
        if (cls.equals(int[].class)) {
            muVar = new ca2();
        } else {
            if (!cls.equals(byte[].class)) {
                xm5.a("No array pool found for: ".concat(cls.getSimpleName()));
                return null;
            }
            muVar = new mu();
        }
        this.d.put(cls, muVar);
        return muVar;
    }

    public final Object j(pp2$a pp2_a) {
        return this.a.a(pp2_a);
    }

    public final Object k(pp2$a pp2_a, Class cls) {
        hd hdVarI = i(cls);
        Object objJ = j(pp2_a);
        if (objJ != null) {
            this.f -= hdVarI.b(objJ) * hdVarI.a();
            e(hdVarI.b(objJ), cls);
        }
        if (objJ != null) {
            return objJ;
        }
        if (Log.isLoggable(hdVarI.getTag(), 2)) {
            Log.v(hdVarI.getTag(), "Allocated " + pp2_a.b + " bytes");
        }
        return hdVarI.newArray(pp2_a.b);
    }

    public final NavigableMap l(Class cls) {
        NavigableMap navigableMap = (NavigableMap) this.c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.c.put(cls, treeMap);
        return treeMap;
    }

    public final boolean m() {
        int i = this.f;
        return i == 0 || this.e / i >= 2;
    }

    public final boolean n(int i) {
        return i <= this.e / 2;
    }

    public final boolean o(int i, Integer num) {
        if (num != null) {
            return m() || num.intValue() <= i * 8;
        }
        return false;
    }

    @Override // defpackage.od
    public synchronized void put(Object obj) {
        Class<?> cls = obj.getClass();
        hd hdVarI = i(cls);
        int iB = hdVarI.b(obj);
        int iA = hdVarI.a() * iB;
        if (n(iA)) {
            pp2$a pp2_aE = this.b.e(iB, cls);
            this.a.d(pp2_aE, obj);
            NavigableMap navigableMapL = l(cls);
            Integer num = (Integer) navigableMapL.get(Integer.valueOf(pp2_aE.b));
            Integer numValueOf = Integer.valueOf(pp2_aE.b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapL.put(numValueOf, Integer.valueOf(iIntValue));
            this.f += iA;
            f();
        }
    }
}
