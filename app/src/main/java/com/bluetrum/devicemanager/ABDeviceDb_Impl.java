package com.bluetrum.devicemanager;

import com.bluetrum.devicemanager.db.BaseDeviceDao;
import com.bluetrum.devicemanager.db.BaseDeviceDao_Impl;
import defpackage.cs4;
import defpackage.ds4;
import defpackage.ds4$b;
import defpackage.tz2;
import defpackage.wn0;
import defpackage.x84;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ABDeviceDb_Impl extends ABDeviceDb {
    public volatile BaseDeviceDao_Impl b;

    public static /* synthetic */ void b(ABDeviceDb_Impl aBDeviceDb_Impl, cs4 cs4Var) {
        aBDeviceDb_Impl.internalInitInvalidationTracker(cs4Var);
    }

    public static /* synthetic */ List c(ABDeviceDb_Impl aBDeviceDb_Impl) {
        return aBDeviceDb_Impl.mCallbacks;
    }

    public static /* synthetic */ List d(ABDeviceDb_Impl aBDeviceDb_Impl) {
        return aBDeviceDb_Impl.mCallbacks;
    }

    public static /* synthetic */ List e(ABDeviceDb_Impl aBDeviceDb_Impl) {
        return aBDeviceDb_Impl.mCallbacks;
    }

    public static /* synthetic */ List f(ABDeviceDb_Impl aBDeviceDb_Impl) {
        return aBDeviceDb_Impl.mCallbacks;
    }

    public static /* synthetic */ List g(ABDeviceDb_Impl aBDeviceDb_Impl) {
        return aBDeviceDb_Impl.mCallbacks;
    }

    public static /* synthetic */ List h(ABDeviceDb_Impl aBDeviceDb_Impl) {
        return aBDeviceDb_Impl.mCallbacks;
    }

    public static /* synthetic */ List i(ABDeviceDb_Impl aBDeviceDb_Impl) {
        return aBDeviceDb_Impl.mCallbacks;
    }

    @Override // com.bluetrum.devicemanager.ABDeviceDb
    public final BaseDeviceDao a() {
        BaseDeviceDao_Impl baseDeviceDao_Impl;
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            try {
                if (this.b == null) {
                    this.b = new BaseDeviceDao_Impl(this);
                }
                baseDeviceDao_Impl = this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return baseDeviceDao_Impl;
    }

    @Override // defpackage.v84
    public void clearAllTables() {
        assertNotMainThread();
        cs4 writableDatabase = getOpenHelper().getWritableDatabase();
        try {
            beginTransaction();
            writableDatabase.t("DELETE FROM `base_device`");
            setTransactionSuccessful();
        } finally {
            endTransaction();
            writableDatabase.K("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.O()) {
                writableDatabase.t("VACUUM");
            }
        }
    }

    @Override // defpackage.v84
    public androidx.room.c createInvalidationTracker() {
        return new androidx.room.c(this, new HashMap(0), new HashMap(0), "base_device");
    }

    @Override // defpackage.v84
    public ds4 createOpenHelper(wn0 wn0Var) {
        return wn0Var.a.a(ds4$b.a(wn0Var.b).c(wn0Var.c).b(new x84(wn0Var, new b(this), "aceb51004628f9518e316da307c8bc22", "74b7307df40bbc080504be55ac21eeb5")).a());
    }

    @Override // defpackage.v84
    public List<tz2> getAutoMigrations(Map<Class<Object>, Object> map) {
        return Arrays.asList(new tz2[0]);
    }

    @Override // defpackage.v84
    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // defpackage.v84
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(BaseDeviceDao.class, BaseDeviceDao_Impl.getRequiredConverters());
        return map;
    }

    public static /* synthetic */ List b(ABDeviceDb_Impl aBDeviceDb_Impl) {
        return aBDeviceDb_Impl.mCallbacks;
    }

    public static /* synthetic */ void a(ABDeviceDb_Impl aBDeviceDb_Impl, cs4 cs4Var) {
        aBDeviceDb_Impl.mDatabase = cs4Var;
    }

    public static /* synthetic */ List a(ABDeviceDb_Impl aBDeviceDb_Impl) {
        return aBDeviceDb_Impl.mCallbacks;
    }
}
