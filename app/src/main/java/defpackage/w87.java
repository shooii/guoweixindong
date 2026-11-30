package defpackage;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class w87 {
    public static final zx5 i = zx5.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");
    public final String a;
    public final String b;
    public final z77 c;
    public final ug4 d;
    public final kw4 e;
    public final kw4 f;
    public final String g;
    public final int h;

    public w87(Context context, ug4 ug4Var, z77 z77Var, String str) {
        new HashMap();
        new HashMap();
        this.a = context.getPackageName();
        this.b = ag0.a(context);
        this.d = ug4Var;
        this.c = z77Var;
        u97.a();
        this.g = str;
        this.e = yp2.a().b(new r87(this));
        yp2 yp2VarA = yp2.a();
        Objects.requireNonNull(ug4Var);
        this.f = yp2VarA.b(new t87(ug4Var));
        zx5 zx5Var = i;
        this.h = zx5Var.containsKey(str) ? DynamiteModule.b(context, (String) zx5Var.get(str)) : -1;
    }

    public final /* synthetic */ String a() {
        return fk2.a().b(this.g);
    }
}
