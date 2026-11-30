package defpackage;

import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ja6 extends ga6 {
    @Override // defpackage.ga6
    public final void a(Object obj) {
        ((mb6) obj).zzb.g();
    }

    @Override // defpackage.ga6
    public final void b(al6 al6Var, Map$Entry map$Entry) {
        ob6 ob6Var = (ob6) map$Entry.getKey();
        uk6 uk6Var = uk6.zza;
        switch (ob6Var.b.ordinal()) {
            case 0:
                al6Var.j(ob6Var.a, ((Double) map$Entry.getValue()).doubleValue());
                break;
            case 1:
                al6Var.B(ob6Var.a, ((Float) map$Entry.getValue()).floatValue());
                break;
            case 2:
                al6Var.e(ob6Var.a, ((Long) map$Entry.getValue()).longValue());
                break;
            case 3:
                al6Var.K(ob6Var.a, ((Long) map$Entry.getValue()).longValue());
                break;
            case 4:
                al6Var.i(ob6Var.a, ((Integer) map$Entry.getValue()).intValue());
                break;
            case 5:
                al6Var.I(ob6Var.a, ((Long) map$Entry.getValue()).longValue());
                break;
            case 6:
                al6Var.u(ob6Var.a, ((Integer) map$Entry.getValue()).intValue());
                break;
            case 7:
                al6Var.c(ob6Var.a, ((Boolean) map$Entry.getValue()).booleanValue());
                break;
            case 8:
                al6Var.b(ob6Var.a, (String) map$Entry.getValue());
                break;
            case 9:
                al6Var.d(ob6Var.a, map$Entry.getValue(), uf6.a().b(map$Entry.getValue().getClass()));
                break;
            case 10:
                al6Var.F(ob6Var.a, map$Entry.getValue(), uf6.a().b(map$Entry.getValue().getClass()));
                break;
            case 11:
                al6Var.D(ob6Var.a, (r86) map$Entry.getValue());
                break;
            case 12:
                al6Var.s(ob6Var.a, ((Integer) map$Entry.getValue()).intValue());
                break;
            case 13:
                al6Var.i(ob6Var.a, ((Integer) map$Entry.getValue()).intValue());
                break;
            case 14:
                al6Var.n(ob6Var.a, ((Integer) map$Entry.getValue()).intValue());
                break;
            case 15:
                al6Var.x(ob6Var.a, ((Long) map$Entry.getValue()).longValue());
                break;
            case 16:
                al6Var.p(ob6Var.a, ((Integer) map$Entry.getValue()).intValue());
                break;
            case 17:
                al6Var.k(ob6Var.a, ((Long) map$Entry.getValue()).longValue());
                break;
        }
    }
}
