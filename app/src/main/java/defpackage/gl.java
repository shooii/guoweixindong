package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gl implements nd1 {
    public final op3 a;
    public final gl$c b;
    public final boolean c;
    public final eq4$a d;
    public int e;
    public pd1 f;
    public hl g;
    public long h;
    public qa0[] i;
    public long j;
    public qa0 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public gl(int i, eq4$a eq4_a) {
        this.d = eq4_a;
        this.c = (i & 1) == 0;
        this.a = new op3(12);
        this.b = new gl$c(null);
        this.f = new x43();
        this.i = new qa0[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    public static /* synthetic */ qa0[] g(gl glVar) {
        return glVar.i;
    }

    public static void h(od1 od1Var) {
        if ((od1Var.getPosition() & 1) == 1) {
            od1Var.m(1);
        }
    }

    @Override // defpackage.nd1
    public void a(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (qa0 qa0Var : this.i) {
            qa0Var.o(j);
        }
        if (j != 0) {
            this.e = 6;
        } else if (this.i.length == 0) {
            this.e = 0;
        } else {
            this.e = 3;
        }
    }

    @Override // defpackage.nd1
    public int b(od1 od1Var, xv3 xv3Var) throws rp3 {
        if (o(od1Var, xv3Var)) {
            return 1;
        }
        switch (this.e) {
            case 0:
                if (!c(od1Var)) {
                    throw rp3.createForMalformedContainer("AVI Header List not found", null);
                }
                od1Var.m(12);
                this.e = 1;
                return 0;
            case 1:
                od1Var.readFully(this.a.f(), 0, 12);
                this.a.f0(0);
                this.b.b(this.a);
                gl$c gl_c = this.b;
                if (gl_c.c == 1819436136) {
                    this.l = gl_c.b;
                    this.e = 2;
                    return 0;
                }
                throw rp3.createForMalformedContainer("hdrl expected, found: " + this.b.c, null);
            case 2:
                int i = this.l - 4;
                op3 op3Var = new op3(i);
                od1Var.readFully(op3Var.f(), 0, i);
                j(op3Var);
                this.e = 3;
                return 0;
            case 3:
                if (this.m != -1) {
                    long position = od1Var.getPosition();
                    long j = this.m;
                    if (position != j) {
                        this.j = j;
                        return 0;
                    }
                }
                od1Var.o(this.a.f(), 0, 12);
                od1Var.g();
                this.a.f0(0);
                this.b.a(this.a);
                int iD = this.a.D();
                int i2 = this.b.a;
                if (i2 == 1179011410) {
                    od1Var.m(12);
                    return 0;
                }
                if (i2 != 1414744396 || iD != 1769369453) {
                    this.j = od1Var.getPosition() + ((long) this.b.b) + 8;
                    return 0;
                }
                long position2 = od1Var.getPosition();
                this.m = position2;
                this.n = position2 + ((long) this.b.b) + 8;
                if (!this.p) {
                    if (((hl) fw3.n(this.g)).a()) {
                        this.e = 4;
                        this.j = this.n;
                        return 0;
                    }
                    this.f.j(new xd4$b(this.h));
                    this.p = true;
                }
                this.j = od1Var.getPosition() + 12;
                this.e = 6;
                return 0;
            case 4:
                od1Var.readFully(this.a.f(), 0, 8);
                this.a.f0(0);
                int iD2 = this.a.D();
                int iD3 = this.a.D();
                if (iD2 == 829973609) {
                    this.e = 5;
                    this.o = iD3;
                } else {
                    this.j = od1Var.getPosition() + ((long) iD3);
                }
                return 0;
            case 5:
                op3 op3Var2 = new op3(this.o);
                od1Var.readFully(op3Var2.f(), 0, this.o);
                k(op3Var2);
                this.e = 6;
                this.j = this.m;
                return 0;
            case 6:
                return n(od1Var);
            default:
                mj5.a();
                return 0;
        }
    }

    @Override // defpackage.nd1
    public boolean c(od1 od1Var) {
        od1Var.o(this.a.f(), 0, 12);
        this.a.f0(0);
        if (this.a.D() != 1179011410) {
            return false;
        }
        this.a.g0(4);
        return this.a.D() == 541677121;
    }

    @Override // defpackage.nd1
    public void f(pd1 pd1Var) {
        this.e = 0;
        if (this.c) {
            pd1Var = new fq4(pd1Var, this.d);
        }
        this.f = pd1Var;
        this.j = -1L;
    }

    public final qa0 i(int i) {
        for (qa0 qa0Var : this.i) {
            if (qa0Var.j(i)) {
                return qa0Var;
            }
        }
        return null;
    }

    public final void j(op3 op3Var) throws rp3 {
        ql2 ql2VarC = ql2.c(1819436136, op3Var);
        if (ql2VarC.getType() != 1819436136) {
            throw rp3.createForMalformedContainer("Unexpected header list type " + ql2VarC.getType(), null);
        }
        hl hlVar = (hl) ql2VarC.b(hl.class);
        if (hlVar == null) {
            throw rp3.createForMalformedContainer("AviHeader not found", null);
        }
        this.g = hlVar;
        this.h = ((long) hlVar.c) * ((long) hlVar.a);
        ArrayList arrayList = new ArrayList();
        e65 it = ql2VarC.a.iterator();
        int i = 0;
        while (it.hasNext()) {
            fl flVar = (fl) it.next();
            if (flVar.getType() == 1819440243) {
                int i2 = i + 1;
                qa0 qa0VarM = m((ql2) flVar, i);
                if (qa0VarM != null) {
                    arrayList.add(qa0VarM);
                }
                i = i2;
            }
        }
        this.i = (qa0[]) arrayList.toArray(new qa0[0]);
        this.f.m();
    }

    public final void k(op3 op3Var) {
        int i;
        long jL = l(op3Var);
        while (true) {
            if (op3Var.a() < 16) {
                break;
            }
            int iD = op3Var.D();
            int iD2 = op3Var.D();
            long jD = ((long) op3Var.D()) + jL;
            op3Var.g0(4);
            qa0 qa0VarI = i(iD);
            if (qa0VarI != null) {
                qa0VarI.b(jD, (iD2 & 16) == 16);
            }
        }
        for (qa0 qa0Var : this.i) {
            qa0Var.c();
        }
        this.p = true;
        int length = this.i.length;
        pd1 pd1Var = this.f;
        if (length == 0) {
            pd1Var.j(new xd4$b(this.h));
        } else {
            pd1Var.j(new gl$b(this, this.h));
        }
    }

    public final long l(op3 op3Var) {
        if (op3Var.a() < 16) {
            return 0L;
        }
        int iG = op3Var.g();
        op3Var.g0(8);
        long jD = op3Var.D();
        long j = this.m;
        long j2 = jD <= j ? j + 8 : 0L;
        op3Var.f0(iG);
        return j2;
    }

    public final qa0 m(ql2 ql2Var, int i) {
        il ilVar = (il) ql2Var.b(il.class);
        bn4 bn4Var = (bn4) ql2Var.b(bn4.class);
        if (ilVar == null) {
            nn2.h("AviExtractor", "Missing Stream Header");
            return null;
        }
        if (bn4Var == null) {
            nn2.h("AviExtractor", "Missing Stream Format");
            return null;
        }
        long jA = ilVar.a();
        zr1 zr1Var = bn4Var.a;
        zr1$b zr1_bB = zr1Var.b();
        zr1_bB.i0(i);
        int i2 = ilVar.f;
        if (i2 != 0) {
            zr1_bB.o0(i2);
        }
        en4 en4Var = (en4) ql2Var.b(en4.class);
        if (en4Var != null) {
            zr1_bB.l0(en4Var.a);
        }
        int i3 = vz2.i(zr1Var.o);
        if (i3 != 1 && i3 != 2) {
            return null;
        }
        g25 g25VarQ = this.f.q(i, i3);
        g25VarQ.g(zr1_bB.P());
        g25VarQ.e(jA);
        this.h = Math.max(this.h, jA);
        return new qa0(i, ilVar, g25VarQ);
    }

    public final int n(od1 od1Var) {
        if (od1Var.getPosition() >= this.n) {
            return -1;
        }
        qa0 qa0Var = this.k;
        if (qa0Var == null) {
            h(od1Var);
            od1Var.o(this.a.f(), 0, 12);
            this.a.f0(0);
            int iD = this.a.D();
            op3 op3Var = this.a;
            if (iD == 1414744396) {
                op3Var.f0(8);
                od1Var.m(this.a.D() != 1769369453 ? 8 : 12);
                od1Var.g();
                return 0;
            }
            int iD2 = op3Var.D();
            if (iD == 1263424842) {
                this.j = od1Var.getPosition() + ((long) iD2) + 8;
                return 0;
            }
            od1Var.m(8);
            od1Var.g();
            qa0 qa0VarI = i(iD);
            if (qa0VarI == null) {
                this.j = od1Var.getPosition() + ((long) iD2);
                return 0;
            }
            qa0VarI.n(iD2);
            this.k = qa0VarI;
        } else if (qa0Var.m(od1Var)) {
            this.k = null;
        }
        return 0;
    }

    public final boolean o(od1 od1Var, xv3 xv3Var) {
        boolean z;
        if (this.j != -1) {
            long position = od1Var.getPosition();
            long j = this.j;
            if (j < position || j > PlaybackStateCompat.ACTION_SET_REPEAT_MODE + position) {
                xv3Var.a = j;
                z = true;
            } else {
                od1Var.m((int) (j - position));
                z = false;
            }
        } else {
            z = false;
        }
        this.j = -1L;
        return z;
    }

    @Override // defpackage.nd1
    public void release() {
    }
}
