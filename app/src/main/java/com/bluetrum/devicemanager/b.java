package com.bluetrum.devicemanager;

import defpackage.cs4;
import defpackage.ov4;
import defpackage.ov4$a;
import defpackage.ov4$d;
import defpackage.wm0;
import defpackage.x84$a;
import defpackage.x84$b;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b extends x84$a {
    public final /* synthetic */ ABDeviceDb_Impl a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ABDeviceDb_Impl aBDeviceDb_Impl) {
        super(1);
        this.a = aBDeviceDb_Impl;
    }

    @Override // defpackage.x84$a
    public final void createAllTables(cs4 cs4Var) {
        cs4Var.t("CREATE TABLE IF NOT EXISTS `base_device` (`address` TEXT NOT NULL, `name` TEXT NOT NULL, `random` BLOB NOT NULL, PRIMARY KEY(`address`))");
        cs4Var.t("CREATE INDEX IF NOT EXISTS `index_base_device_address` ON `base_device` (`address`)");
        cs4Var.t("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        cs4Var.t("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'aceb51004628f9518e316da307c8bc22')");
    }

    @Override // defpackage.x84$a
    public final void dropAllTables(cs4 cs4Var) {
        cs4Var.t("DROP TABLE IF EXISTS `base_device`");
        if (ABDeviceDb_Impl.a(this.a) == null || ABDeviceDb_Impl.b(this.a).size() <= 0) {
            return;
        }
        ch5.a(ABDeviceDb_Impl.d(this.a).get(0));
        throw null;
    }

    @Override // defpackage.x84$a
    public final void onCreate(cs4 cs4Var) {
        if (ABDeviceDb_Impl.e(this.a) == null || ABDeviceDb_Impl.f(this.a).size() <= 0) {
            return;
        }
        ch5.a(ABDeviceDb_Impl.g(this.a).get(0));
        throw null;
    }

    @Override // defpackage.x84$a
    public final void onOpen(cs4 cs4Var) {
        ABDeviceDb_Impl.a(this.a, cs4Var);
        ABDeviceDb_Impl.b(this.a, cs4Var);
        if (ABDeviceDb_Impl.h(this.a) == null || ABDeviceDb_Impl.i(this.a).size() <= 0) {
            return;
        }
        ch5.a(ABDeviceDb_Impl.c(this.a).get(0));
        throw null;
    }

    @Override // defpackage.x84$a
    public final void onPreMigrate(cs4 cs4Var) {
        wm0.a(cs4Var);
    }

    @Override // defpackage.x84$a
    public final x84$b onValidateSchema(cs4 cs4Var) {
        HashMap map = new HashMap(3);
        map.put("address", new ov4$a("address", "TEXT", true, 1, null, 1));
        map.put("name", new ov4$a("name", "TEXT", true, 0, null, 1));
        map.put("random", new ov4$a("random", "BLOB", true, 0, null, 1));
        HashSet hashSet = new HashSet(0);
        HashSet hashSet2 = new HashSet(1);
        hashSet2.add(new ov4$d("index_base_device_address", false, Arrays.asList("address"), Arrays.asList("ASC")));
        ov4 ov4Var = new ov4("base_device", map, hashSet, hashSet2);
        ov4 ov4VarA = ov4.a(cs4Var, "base_device");
        if (ov4Var.equals(ov4VarA)) {
            return new x84$b(true, null);
        }
        return new x84$b(false, "base_device(com.bluetrum.devicemanager.db.BaseDevice).\n Expected:\n" + ov4Var + "\n Found:\n" + ov4VarA);
    }

    @Override // defpackage.x84$a
    public final void onPostMigrate(cs4 cs4Var) {
    }
}
