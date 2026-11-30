package cn.jiguang.ab;

import java.util.Comparator;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$1 implements Comparator<d> {
    public int a(d dVar, d dVar2) {
        if (dVar.equals(dVar2)) {
            return 0;
        }
        int i = dVar.b;
        int i2 = dVar2.b;
        if (i > i2) {
            return -1;
        }
        if (i < i2) {
            return 1;
        }
        int i3 = dVar.e;
        int i4 = dVar2.e;
        if (i3 > i4) {
            return -1;
        }
        if (i3 < i4) {
            return 1;
        }
        long j = dVar.d;
        if (j != 0) {
            long j2 = dVar2.d;
            if (j2 != 0) {
                if (j < j2) {
                    return -1;
                }
                if (j > j2) {
                    return 1;
                }
            }
        }
        long j3 = dVar.c;
        if (j3 != 0) {
            long j4 = dVar2.c;
            if (j4 != 0) {
                if (j3 > j4 + 180000) {
                    return -1;
                }
                if (j3 < j4 - 180000) {
                    return 1;
                }
            }
        }
        return 0;
    }

    @Override // java.util.Comparator
    public /* synthetic */ int compare(d dVar, d dVar2) {
        return a(dVar, dVar2);
    }
}
