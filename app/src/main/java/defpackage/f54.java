package defpackage;

import android.app.RemoteInput;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class f54 {
    public static RemoteInput a(f54 f54Var) {
        return f54$a.b(f54Var);
    }

    public static RemoteInput[] b(f54[] f54VarArr) {
        if (f54VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[f54VarArr.length];
        for (int i = 0; i < f54VarArr.length; i++) {
            f54 f54Var = f54VarArr[i];
            remoteInputArr[i] = a(null);
        }
        return remoteInputArr;
    }
}
