package com.bluetrum.devicemanager;

import com.bluetrum.devicemanager.db.BlockRecordDao;
import com.bluetrum.devicemanager.db.BlockRecordDao_Impl;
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
public final class ABBlockDb_Impl extends ABBlockDb {
    public volatile BlockRecordDao_Impl c;

    public static /* synthetic */ void b(ABBlockDb_Impl aBBlockDb_Impl, cs4 cs4Var) {
        aBBlockDb_Impl.internalInitInvalidationTracker(cs4Var);
    }

    public static /* synthetic */ List c(ABBlockDb_Impl aBBlockDb_Impl) {
        return aBBlockDb_Impl.mCallbacks;
    }

    public static /* synthetic */ List d(ABBlockDb_Impl aBBlockDb_Impl) {
        return aBBlockDb_Impl.mCallbacks;
    }

    public static /* synthetic */ List e(ABBlockDb_Impl aBBlockDb_Impl) {
        return aBBlockDb_Impl.mCallbacks;
    }

    public static /* synthetic */ List f(ABBlockDb_Impl aBBlockDb_Impl) {
        return aBBlockDb_Impl.mCallbacks;
    }

    public static /* synthetic */ List g(ABBlockDb_Impl aBBlockDb_Impl) {
        return aBBlockDb_Impl.mCallbacks;
    }

    public static /* synthetic */ List h(ABBlockDb_Impl aBBlockDb_Impl) {
        return aBBlockDb_Impl.mCallbacks;
    }

    public static /* synthetic */ List i(ABBlockDb_Impl aBBlockDb_Impl) {
        return aBBlockDb_Impl.mCallbacks;
    }

    @Override // com.bluetrum.devicemanager.ABBlockDb
    public final BlockRecordDao a() {
        BlockRecordDao_Impl blockRecordDao_Impl;
        if (this.c != null) {
            return this.c;
        }
        synchronized (this) {
            try {
                if (this.c == null) {
                    this.c = new BlockRecordDao_Impl(this);
                }
                blockRecordDao_Impl = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return blockRecordDao_Impl;
    }

    @Override // defpackage.v84
    public void clearAllTables() {
        assertNotMainThread();
        cs4 writableDatabase = getOpenHelper().getWritableDatabase();
        try {
            beginTransaction();
            writableDatabase.t("DELETE FROM `block_record`");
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
        return new androidx.room.c(this, new HashMap(0), new HashMap(0), "block_record");
    }

    @Override // defpackage.v84
    public ds4 createOpenHelper(wn0 wn0Var) {
        return wn0Var.a.a(ds4$b.a(wn0Var.b).c(wn0Var.c).b(new x84(wn0Var, new a(this), "957358835a3d7330cca6470b33503d14", "2340104d4e419b1576c385c64dfa3721")).a());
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
        map.put(BlockRecordDao.class, BlockRecordDao_Impl.getRequiredConverters());
        return map;
    }

    public static /* synthetic */ List b(ABBlockDb_Impl aBBlockDb_Impl) {
        return aBBlockDb_Impl.mCallbacks;
    }

    public static /* synthetic */ void a(ABBlockDb_Impl aBBlockDb_Impl, cs4 cs4Var) {
        aBBlockDb_Impl.mDatabase = cs4Var;
    }

    public static /* synthetic */ List a(ABBlockDb_Impl aBBlockDb_Impl) {
        return aBBlockDb_Impl.mCallbacks;
    }
}
