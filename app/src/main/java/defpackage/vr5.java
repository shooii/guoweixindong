package defpackage;

import android.os.Parcelable$Creator;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class vr5 implements Comparator {
    public static final /* synthetic */ vr5 a = new vr5();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        uh1 uh1Var = (uh1) obj;
        uh1 uh1Var2 = (uh1) obj2;
        Parcelable$Creator<ya> parcelable$Creator = ya.CREATOR;
        return !uh1Var.a().equals(uh1Var2.a()) ? uh1Var.a().compareTo(uh1Var2.a()) : (uh1Var.b() > uh1Var2.b() ? 1 : (uh1Var.b() == uh1Var2.b() ? 0 : -1));
    }
}
