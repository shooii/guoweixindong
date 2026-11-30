package defpackage;

import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class jf6 implements ih6 {
    public final xe6 a;
    public final xi6 b;
    public final boolean c;
    public final ga6 d;

    public jf6(xi6 xi6Var, ga6 ga6Var, xe6 xe6Var) {
        this.b = xi6Var;
        this.c = xe6Var instanceof mb6;
        this.d = ga6Var;
        this.a = xe6Var;
    }

    public static jf6 i(xi6 xi6Var, ga6 ga6Var, xe6 xe6Var) {
        return new jf6(xi6Var, ga6Var, xe6Var);
    }

    @Override // defpackage.ih6
    public final void a(Object obj) {
        this.b.a(obj);
        this.d.a(obj);
    }

    @Override // defpackage.ih6
    public final void b(Object obj, al6 al6Var) {
        Iterator itF = ((mb6) obj).zzb.f();
        while (itF.hasNext()) {
            Map$Entry map$Entry = (Map$Entry) itF.next();
            pa6 pa6Var = (pa6) map$Entry.getKey();
            if (pa6Var.q() != xk6.MESSAGE) {
                uk5.a("Found invalid MessageSet item.");
                return;
            }
            pa6Var.r();
            pa6Var.p();
            if (map$Entry instanceof sc6) {
                pa6Var.zza();
                ((sc6) map$Entry).a();
                throw null;
            }
            al6Var.E(pa6Var.zza(), map$Entry.getValue());
        }
        ((tb6) obj).zzc.k(al6Var);
    }

    @Override // defpackage.ih6
    public final int c(Object obj) {
        int iHashCode = ((tb6) obj).zzc.hashCode();
        return this.c ? (iHashCode * 53) + ((mb6) obj).zzb.a.hashCode() : iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8 A[EDGE_INSN: B:61:0x00b8->B:33:0x00b8 BREAK  A[LOOP:1: B:17:0x0064->B:64:0x0064], SYNTHETIC] */
    @Override // defpackage.ih6
    public final void d(Object obj, byte[] bArr, int i, int i2, z66 z66Var) throws nc6 {
        int iJ;
        tb6 tb6Var = (tb6) obj;
        aj6 aj6VarF = tb6Var.zzc;
        if (aj6VarF == aj6.c()) {
            aj6VarF = aj6.f();
            tb6Var.zzc = aj6VarF;
        }
        aj6 aj6Var = aj6VarF;
        sa6 sa6VarF = ((mb6) obj).F();
        qb6 qb6VarB = null;
        while (i < i2) {
            int iJ2 = d76.j(bArr, i, z66Var);
            int i3 = z66Var.a;
            if (i3 == 11) {
                int i4 = i2;
                z66 z66Var2 = z66Var;
                int i5 = 0;
                r86 r86Var = null;
                while (true) {
                    if (iJ2 >= i4) {
                        iJ = iJ2;
                        break;
                    }
                    iJ = d76.j(bArr, iJ2, z66Var2);
                    int i6 = z66Var2.a;
                    int i7 = i6 >>> 3;
                    int i8 = i6 & 7;
                    if (i7 == 2) {
                        if (i8 != 0) {
                            if (i6 != 12) {
                                break;
                                break;
                            }
                            iJ2 = d76.p(i6, bArr, iJ, i4, z66Var2);
                        } else {
                            iJ2 = d76.j(bArr, iJ, z66Var2);
                            i5 = z66Var2.a;
                            qb6VarB = z66Var2.d.b(this.a, i5);
                        }
                    } else {
                        if (i7 == 3) {
                            if (qb6VarB != null) {
                                iJ2 = d76.e(uf6.a().b(qb6VarB.a.getClass()), bArr, iJ, i4, z66Var2);
                                sa6VarF.i(qb6VarB.b, z66Var2.c);
                            } else if (i8 == 2) {
                                iJ2 = d76.a(bArr, iJ, z66Var2);
                                r86Var = (r86) z66Var2.c;
                            }
                        }
                        if (i6 != 12) {
                            break;
                        } else {
                            iJ2 = d76.p(i6, bArr, iJ, i4, z66Var2);
                        }
                    }
                }
                if (r86Var != null) {
                    aj6Var.j((i5 << 3) | 2, r86Var);
                }
                i = iJ;
                i2 = i4;
                z66Var = z66Var2;
            } else if ((i3 & 7) == 2) {
                qb6VarB = z66Var.d.b(this.a, i3 >>> 3);
                if (qb6VarB != null) {
                    i = d76.e(uf6.a().b(qb6VarB.a.getClass()), bArr, iJ2, i2, z66Var);
                    sa6VarF.i(qb6VarB.b, z66Var.c);
                } else {
                    i = d76.i(i3, bArr, iJ2, i2, aj6Var, z66Var);
                }
            } else {
                i = d76.p(i3, bArr, iJ2, i2, z66Var);
            }
        }
        if (i == i2) {
            return;
        }
        c76.a("Failed to parse the message.");
    }

    @Override // defpackage.ih6
    public final int e(Object obj) {
        int iB = ((tb6) obj).zzc.b();
        return this.c ? iB + ((mb6) obj).zzb.b() : iB;
    }

    @Override // defpackage.ih6
    public final void f(Object obj, Object obj2) {
        oh6.u(this.b, obj, obj2);
        if (this.c) {
            oh6.t(this.d, obj, obj2);
        }
    }

    @Override // defpackage.ih6
    public final boolean g(Object obj, Object obj2) {
        if (!((tb6) obj).zzc.equals(((tb6) obj2).zzc)) {
            return false;
        }
        if (this.c) {
            return ((mb6) obj).zzb.equals(((mb6) obj2).zzb);
        }
        return true;
    }

    @Override // defpackage.ih6
    public final boolean h(Object obj) {
        return ((mb6) obj).zzb.k();
    }

    @Override // defpackage.ih6
    public final Object q() {
        xe6 xe6Var = this.a;
        return xe6Var instanceof tb6 ? ((tb6) xe6Var).n() : xe6Var.c().T();
    }
}
