package defpackage;

import android.content.Context;
import android.util.Log;
import cn.jpush.android.service.WakedResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rz implements r40 {
    public final Context a;
    public final c40 b;
    public final k60 c;
    public final h60 d;
    public final d50 e;
    public final o21 f;
    public final long g;
    public final pn4 i;
    public final a70 j;
    public final o20 k;
    public final b60 l;
    public final Map h = new HashMap();
    public final Object m = new Object();
    public List n = new ArrayList();

    public rz(Context context, k60 k60Var, b60 b60Var, long j, a70 a70Var, pn4 pn4Var) throws c92 {
        this.a = context;
        this.c = k60Var;
        d50 d50VarB = d50.b(context, k60Var.c());
        this.e = d50VarB;
        this.f = o21.c(context);
        oz ozVar = new oz(d50VarB);
        this.b = ozVar;
        h60 h60Var = new h60(ozVar, 1);
        this.d = h60Var;
        ozVar.b(h60Var);
        this.g = j;
        this.i = pn4Var;
        this.j = a70Var;
        this.l = b60Var;
        try {
            List listAsList = Arrays.asList(d50VarB.d());
            this.k = new o20(listAsList, d50VarB, k60Var.b());
            e(listAsList);
        } catch (s20 e) {
            throw new c92(m60.a(e));
        }
    }

    @Override // defpackage.r40
    public /* bridge */ /* synthetic */ Object a() {
        return i();
    }

    @Override // defpackage.r40
    public b50 b(String str) {
        synchronized (this.m) {
            if (!this.n.contains(str)) {
                throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
            }
        }
        return new l00(this.a, this.e, str, h(str), this.b, this.d, this.c.b(), this.c.c(), this.f, this.g, this.j);
    }

    @Override // defpackage.r40
    public gi3 c() {
        return this.k;
    }

    @Override // defpackage.r40
    public Set d() {
        LinkedHashSet linkedHashSet;
        synchronized (this.m) {
            linkedHashSet = new LinkedHashSet(this.n);
        }
        return linkedHashSet;
    }

    @Override // defpackage.m50
    public void e(List list) throws c92 {
        try {
            List listG = g(a60.b(this, this.l, new ArrayList(list)));
            synchronized (this.m) {
                try {
                    if (this.n.equals(listG)) {
                        return;
                    }
                    wn2.a("Camera2CameraFactory", "Updated available camera list: " + this.n + " -> " + listG);
                    this.n = listG;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (c92 e) {
            Log.e("Camera2CameraFactory", "Unable to get backward compatible camera ids", e);
            throw e;
        }
    }

    @Override // defpackage.r40
    public c40 f() {
        return this.b;
    }

    public final List g(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.equals("0") || str.equals(WakedResultReceiver.CONTEXT_KEY)) {
                arrayList.add(str);
            } else if (t40.a(this.e, str)) {
                arrayList.add(str);
            } else {
                wn2.a("Camera2CameraFactory", "Camera " + str + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
            }
        }
        return arrayList;
    }

    public s00 h(String str) throws l60 {
        try {
            s00 s00Var = (s00) this.h.get(str);
            if (s00Var != null) {
                return s00Var;
            }
            s00 s00Var2 = new s00(str, this.e, this.i);
            this.h.put(str, s00Var2);
            return s00Var2;
        } catch (s20 e) {
            throw m60.a(e);
        }
    }

    public d50 i() {
        return this.e;
    }

    @Override // defpackage.r40
    public void shutdown() {
        this.b.shutdown();
        this.k.g();
    }
}
