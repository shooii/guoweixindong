package com.huawei.hms.common.sqlite;

import android.database.AbstractWindowedCursor;
import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.CursorWrapper;
import defpackage.tk5;
import defpackage.xm5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HMSCursorWrapper extends CursorWrapper implements CrossProcessCursor {
    private AbstractWindowedCursor a;

    public HMSCursorWrapper(Cursor cursor) {
        super(cursor);
        if (cursor == null) {
            xm5.a("cursor cannot be null");
            throw null;
        }
        if (!(cursor instanceof CursorWrapper)) {
            tk5.a("cursor:", cursor, " is not a subclass for CursorWrapper");
            throw null;
        }
        Cursor wrappedCursor = ((CursorWrapper) cursor).getWrappedCursor();
        if (wrappedCursor == null) {
            xm5.a("getWrappedCursor cannot be null");
            throw null;
        }
        if (wrappedCursor instanceof AbstractWindowedCursor) {
            this.a = (AbstractWindowedCursor) wrappedCursor;
        } else {
            tk5.a("getWrappedCursor:", wrappedCursor, " is not a subclass for CursorWrapper");
            throw null;
        }
    }

    @Override // android.database.CrossProcessCursor
    public void fillWindow(int i, CursorWindow cursorWindow) {
        this.a.fillWindow(i, cursorWindow);
    }

    @Override // android.database.CrossProcessCursor
    public CursorWindow getWindow() {
        return this.a.getWindow();
    }

    @Override // android.database.CursorWrapper
    public Cursor getWrappedCursor() {
        return this.a;
    }

    @Override // android.database.CrossProcessCursor
    public boolean onMove(int i, int i2) {
        return this.a.onMove(i, i2);
    }

    public void setWindow(CursorWindow cursorWindow) {
        this.a.setWindow(cursorWindow);
    }
}
