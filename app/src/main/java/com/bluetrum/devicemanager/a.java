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
public final class a extends x84$a {
    public final /* synthetic */ ABBlockDb_Impl a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ABBlockDb_Impl aBBlockDb_Impl) {
        super(1);
        this.a = aBBlockDb_Impl;
    }

    @Override // defpackage.x84$a
    public final void createAllTables(cs4 cs4Var) {
        cs4Var.t("CREATE TABLE IF NOT EXISTS `block_record` (`address` TEXT NOT NULL, `block_time` INTEGER NOT NULL, PRIMARY KEY(`address`))");
        cs4Var.t("CREATE INDEX IF NOT EXISTS `index_block_record_address` ON `block_record` (`address`)");
        cs4Var.t("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        cs4Var.t("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '957358835a3d7330cca6470b33503d14')");
    }

    @Override // defpackage.x84$a
    public final void dropAllTables(cs4 cs4Var) {
        cs4Var.t("DROP TABLE IF EXISTS `block_record`");
        if (ABBlockDb_Impl.a(this.a) == null || ABBlockDb_Impl.b(this.a).size() <= 0) {
            return;
        }
        ch5.a(ABBlockDb_Impl.d(this.a).get(0));
        throw null;
    }

    @Override // defpackage.x84$a
    public final void onCreate(cs4 cs4Var) {
        if (ABBlockDb_Impl.e(this.a) == null || ABBlockDb_Impl.f(this.a).size() <= 0) {
            return;
        }
        ch5.a(ABBlockDb_Impl.g(this.a).get(0));
        throw null;
    }

    @Override // defpackage.x84$a
    public final void onOpen(cs4 cs4Var) {
        ABBlockDb_Impl.a(this.a, cs4Var);
        ABBlockDb_Impl.b(this.a, cs4Var);
        if (ABBlockDb_Impl.h(this.a) == null || ABBlockDb_Impl.i(this.a).size() <= 0) {
            return;
        }
        ch5.a(ABBlockDb_Impl.c(this.a).get(0));
        throw null;
    }

    @Override // defpackage.x84$a
    public final void onPreMigrate(cs4 cs4Var) {
        wm0.a(cs4Var);
    }

    @Override // defpackage.x84$a
    public final x84$b onValidateSchema(cs4 cs4Var) {
        HashMap map = new HashMap(2);
        map.put("address", new ov4$a("address", "TEXT", true, 1, null, 1));
        map.put("block_time", new ov4$a("block_time", "INTEGER", true, 0, null, 1));
        HashSet hashSet = new HashSet(0);
        HashSet hashSet2 = new HashSet(1);
        hashSet2.add(new ov4$d("index_block_record_address", false, Arrays.asList("address"), Arrays.asList("ASC")));
        ov4 ov4Var = new ov4("block_record", map, hashSet, hashSet2);
        ov4 ov4VarA = ov4.a(cs4Var, "block_record");
        if (ov4Var.equals(ov4VarA)) {
            return new x84$b(true, null);
        }
        return new x84$b(false, "block_record(com.bluetrum.devicemanager.db.BlockRecord).\n Expected:\n" + ov4Var + "\n Found:\n" + ov4VarA);
    }

    @Override // defpackage.x84$a
    public final void onPostMigrate(cs4 cs4Var) {
    }
}
