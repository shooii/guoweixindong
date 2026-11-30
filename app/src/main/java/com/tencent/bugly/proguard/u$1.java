package com.tencent.bugly.proguard;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class u$1 implements Runnable {
    final /* synthetic */ int a = 1004;
    final /* synthetic */ int b;
    final /* synthetic */ u c;

    public u$1(u uVar, int i) {
        this.c = uVar;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t tVar;
        try {
            if (TextUtils.isEmpty(u.a(this.c))) {
                return;
            }
            List<t> listA = u.a(this.c, this.a);
            if (listA == null) {
                listA = new ArrayList();
            }
            if (u.b(this.c).get(Integer.valueOf(this.a)) == null) {
                u.b(this.c).put(Integer.valueOf(this.a), new HashMap());
            }
            if (((Map) u.b(this.c).get(Integer.valueOf(this.a))).get(u.a(this.c)) == null) {
                tVar = new t();
                tVar.a = this.a;
                tVar.g = u.a;
                tVar.b = u.a(this.c);
                tVar.f = aa.b().p;
                tVar.e = aa.b().i;
                tVar.c = System.currentTimeMillis();
                tVar.d = this.b;
                ((Map) u.b(this.c).get(Integer.valueOf(this.a))).put(u.a(this.c), tVar);
            } else {
                tVar = (t) ((Map) u.b(this.c).get(Integer.valueOf(this.a))).get(u.a(this.c));
                tVar.d = this.b;
            }
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (t tVar2 : listA) {
                if (u.a(tVar2, tVar)) {
                    tVar2.d = tVar.d;
                    z = true;
                }
                if (u.b(tVar2, tVar)) {
                    arrayList.add(tVar2);
                }
            }
            listA.removeAll(arrayList);
            if (!z) {
                listA.add(tVar);
            }
            u.a(this.c, this.a, listA);
        } catch (Exception unused) {
            al.e("saveCrashRecord failed", new Object[0]);
        }
    }
}
