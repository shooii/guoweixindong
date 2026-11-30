package com.amap.api.mapcore2d;

import android.content.Context;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dy {
    private dt a;
    private Context b;

    public dy(Context context, boolean z) {
        this.b = context;
        this.a = a(context, z);
    }

    public void a(da daVar) {
        if (daVar == null) {
            return;
        }
        try {
            if (this.a == null) {
                this.a = a(this.b, false);
            }
            String strA = da.a(daVar.a());
            List<da> listB = this.a.b(strA, da.class);
            if (listB != null && listB.size() != 0) {
                if (a(listB, daVar)) {
                    this.a.a(strA, daVar);
                    return;
                }
                return;
            }
            this.a.a(daVar);
        } catch (Throwable th) {
            Cdo.c(th, "sd", "it");
        }
    }

    private dt a(Context context, boolean z) {
        try {
            return new dt(context, dt.a((Class<? extends ds>) dx.class));
        } catch (Throwable th) {
            if (z) {
                return null;
            }
            Cdo.c(th, "sd", "gdb");
            return null;
        }
    }

    private boolean a(List<da> list, da daVar) {
        Iterator<da> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().equals(daVar)) {
                return false;
            }
        }
        return true;
    }

    public List<da> a() {
        try {
            return this.a.a(da.h(), da.class, true);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
