package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i21$e {
    public final String a;
    public final long b;
    public final long[] c;
    public final File[] d;
    public final /* synthetic */ i21 e;

    public i21$e(i21 i21Var, String str, long j, File[] fileArr, long[] jArr) {
        this.e = i21Var;
        this.a = str;
        this.b = j;
        this.d = fileArr;
        this.c = jArr;
    }

    public File a(int i) {
        return this.d[i];
    }

    public /* synthetic */ i21$e(i21 i21Var, String str, long j, File[] fileArr, long[] jArr, i21$a i21_a) {
        this(i21Var, str, j, fileArr, jArr);
    }
}
