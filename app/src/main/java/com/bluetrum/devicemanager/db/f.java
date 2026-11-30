package com.bluetrum.devicemanager.db;

import android.database.Cursor;
import defpackage.km0;
import defpackage.wm0;
import defpackage.y84;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class f implements Callable {
    public final /* synthetic */ y84 a;
    public final /* synthetic */ BaseDeviceDao_Impl b;

    public f(BaseDeviceDao_Impl baseDeviceDao_Impl, y84 y84Var) {
        this.b = baseDeviceDao_Impl;
        this.a = y84Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Cursor cursorB = wm0.b(this.b.a, this.a, false, null);
        try {
            int iD = km0.d(cursorB, "address");
            int iD2 = km0.d(cursorB, "name");
            int iD3 = km0.d(cursorB, "random");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(new BaseDevice(cursorB.isNull(iD) ? null : cursorB.getString(iD), cursorB.isNull(iD2) ? null : cursorB.getString(iD2), cursorB.isNull(iD3) ? null : cursorB.getBlob(iD3)));
            }
            return arrayList;
        } finally {
            cursorB.close();
        }
    }

    public final void finalize() {
        this.a.k();
    }
}
