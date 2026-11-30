package defpackage;

import android.os.IBinder;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lk5 implements z42 {
    public static z42 b;
    public IBinder a;

    public lk5(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
