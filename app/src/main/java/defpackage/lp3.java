package defpackage;

import android.os.Build;
import android.os.ParcelFileDescriptor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lp3 implements a74 {
    public final l31 a;

    public lp3(l31 l31Var) {
        this.a = l31Var;
    }

    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ boolean a(Object obj, jn3 jn3Var) {
        return d((ParcelFileDescriptor) obj, jn3Var);
    }

    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ u64 b(Object obj, int i, int i2, jn3 jn3Var) {
        return c((ParcelFileDescriptor) obj, i, i2, jn3Var);
    }

    public u64 c(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, jn3 jn3Var) {
        return this.a.e(parcelFileDescriptor, i, i2, jn3Var);
    }

    public boolean d(ParcelFileDescriptor parcelFileDescriptor, jn3 jn3Var) {
        return e(parcelFileDescriptor) && this.a.o(parcelFileDescriptor);
    }

    public final boolean e(ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }
}
