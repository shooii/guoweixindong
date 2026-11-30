package com.amap.api.mapcore2d;

import cn.jiguang.internal.JConstants;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gl {
    private HashMap<Long, gm> a = new HashMap<>();
    private long b = 0;

    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0085, code lost:
    
        if (r12 != 4) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ArrayList<? extends gm> arrayList) {
        int iA;
        int iB;
        int i;
        int i2;
        if (arrayList != null) {
            long jB = gy.b();
            long j = this.b;
            long jA = 0;
            if (j <= 0 || jB - j >= JConstants.MIN) {
                HashMap<Long, gm> map = this.a;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    gm gmVar = arrayList.get(i3);
                    if (gmVar.p) {
                        int i4 = gmVar.k;
                        if (i4 == 1) {
                            i = gmVar.c;
                            i2 = gmVar.d;
                            jA = a(i, i2);
                        } else if (i4 == 2) {
                            i = gmVar.h;
                            i2 = gmVar.i;
                            jA = a(i, i2);
                        } else if (i4 == 3 || i4 == 4) {
                            i = gmVar.c;
                            i2 = gmVar.d;
                            jA = a(i, i2);
                        }
                        gm gmVar2 = map.get(Long.valueOf(jA));
                        if (gmVar2 != null) {
                            if (gmVar2.e() == gmVar.e()) {
                                gmVar.m = gmVar2.m;
                            } else {
                                gmVar.m = jB;
                            }
                        }
                    }
                }
                map.clear();
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    gm gmVar3 = arrayList.get(i5);
                    if (gmVar3.p) {
                        int i6 = gmVar3.k;
                        if (i6 == 1) {
                            iA = gmVar3.a();
                            iB = gmVar3.b();
                            jA = a(iA, iB);
                        } else if (i6 != 2) {
                            if (i6 != 3) {
                            }
                            iA = gmVar3.a();
                            iB = gmVar3.b();
                            jA = a(iA, iB);
                        } else {
                            iA = gmVar3.c();
                            iB = gmVar3.d();
                            jA = a(iA, iB);
                        }
                        map.put(Long.valueOf(jA), gmVar3);
                    }
                }
                this.b = jB;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0028  */
    public final long a(gm gmVar) {
        int iA;
        int iB;
        long jA;
        if (gmVar == null || !gmVar.p) {
            return 0L;
        }
        HashMap<Long, gm> map = this.a;
        int i = gmVar.k;
        if (i == 1) {
            iA = gmVar.a();
            iB = gmVar.b();
            jA = a(iA, iB);
        } else if (i == 2) {
            iA = gmVar.c();
            iB = gmVar.d();
            jA = a(iA, iB);
        } else if (i == 3 || i == 4) {
            iA = gmVar.a();
            iB = gmVar.b();
            jA = a(iA, iB);
        } else {
            jA = 0;
        }
        gm gmVar2 = map.get(Long.valueOf(jA));
        if (gmVar2 != null && gmVar2.e() == gmVar.e()) {
            gmVar.m = gmVar2.m;
            map.put(Long.valueOf(jA), gmVar);
            return (gy.b() - gmVar2.m) / 1000;
        }
        gmVar.m = gy.b();
        map.put(Long.valueOf(jA), gmVar);
        return 0L;
    }

    public final void a() {
        this.a.clear();
        this.b = 0L;
    }

    private static long a(int i, int i2) {
        return (((long) i2) & 65535) | ((((long) i) & 65535) << 32);
    }
}
