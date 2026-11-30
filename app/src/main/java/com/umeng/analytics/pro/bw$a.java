package com.umeng.analytics.pro;

import defpackage.ol5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class bw$a extends en<bw> {
    private bw$a() {
    }

    public void a(ed edVar, bw bwVar) throws dk {
        edVar.j();
        while (true) {
            dy dyVarL = edVar.l();
            byte b = dyVarL.b;
            if (b == 0) {
                edVar.k();
                if (!bwVar.m()) {
                    ol5.a("Required field 'serial_num' was not found in serialized data! Struct: ", this);
                    return;
                }
                if (!bwVar.p()) {
                    ol5.a("Required field 'ts_secs' was not found in serialized data! Struct: ", this);
                    return;
                } else if (bwVar.s()) {
                    bwVar.G();
                    return;
                } else {
                    ol5.a("Required field 'length' was not found in serialized data! Struct: ", this);
                    return;
                }
            }
            switch (dyVarL.c) {
                case 1:
                    if (b != 11) {
                        eg.a(edVar, b);
                    } else {
                        bwVar.a = edVar.z();
                        bwVar.a(true);
                    }
                    break;
                case 2:
                    if (b != 11) {
                        eg.a(edVar, b);
                    } else {
                        bwVar.b = edVar.z();
                        bwVar.b(true);
                    }
                    break;
                case 3:
                    if (b != 11) {
                        eg.a(edVar, b);
                    } else {
                        bwVar.c = edVar.z();
                        bwVar.c(true);
                    }
                    break;
                case 4:
                    if (b != 8) {
                        eg.a(edVar, b);
                    } else {
                        bwVar.d = edVar.w();
                        bwVar.d(true);
                    }
                    break;
                case 5:
                    if (b != 8) {
                        eg.a(edVar, b);
                    } else {
                        bwVar.e = edVar.w();
                        bwVar.e(true);
                    }
                    break;
                case 6:
                    if (b != 8) {
                        eg.a(edVar, b);
                    } else {
                        bwVar.f = edVar.w();
                        bwVar.f(true);
                    }
                    break;
                case 7:
                    if (b != 11) {
                        eg.a(edVar, b);
                    } else {
                        bwVar.g = edVar.A();
                        bwVar.g(true);
                    }
                    break;
                case 8:
                    if (b != 11) {
                        eg.a(edVar, b);
                    } else {
                        bwVar.h = edVar.z();
                        bwVar.h(true);
                    }
                    break;
                case 9:
                    if (b != 11) {
                        eg.a(edVar, b);
                    } else {
                        bwVar.i = edVar.z();
                        bwVar.i(true);
                    }
                    break;
                case 10:
                    if (b != 8) {
                        eg.a(edVar, b);
                    } else {
                        bwVar.j = edVar.w();
                        bwVar.j(true);
                    }
                    break;
                default:
                    eg.a(edVar, b);
                    break;
            }
            edVar.m();
        }
    }

    public void b(ed edVar, bw bwVar) throws dk {
        bwVar.G();
        edVar.a(bw.H());
        if (bwVar.a != null) {
            edVar.a(bw.I());
            edVar.a(bwVar.a);
            edVar.c();
        }
        if (bwVar.b != null) {
            edVar.a(bw.J());
            edVar.a(bwVar.b);
            edVar.c();
        }
        if (bwVar.c != null) {
            edVar.a(bw.K());
            edVar.a(bwVar.c);
            edVar.c();
        }
        edVar.a(bw.L());
        edVar.a(bwVar.d);
        edVar.c();
        edVar.a(bw.M());
        edVar.a(bwVar.e);
        edVar.c();
        edVar.a(bw.N());
        edVar.a(bwVar.f);
        edVar.c();
        if (bwVar.g != null) {
            edVar.a(bw.O());
            edVar.a(bwVar.g);
            edVar.c();
        }
        if (bwVar.h != null) {
            edVar.a(bw.P());
            edVar.a(bwVar.h);
            edVar.c();
        }
        if (bwVar.i != null) {
            edVar.a(bw.Q());
            edVar.a(bwVar.i);
            edVar.c();
        }
        if (bwVar.F()) {
            edVar.a(bw.R());
            edVar.a(bwVar.j);
            edVar.c();
        }
        edVar.d();
        edVar.b();
    }

    public /* synthetic */ bw$a(bw$1 bw_1) {
        this();
    }

    @Override // com.umeng.analytics.pro.el
    public /* synthetic */ void b(ed edVar, de deVar) throws dk {
        a(edVar, (bw) deVar);
    }

    @Override // com.umeng.analytics.pro.el
    public /* synthetic */ void a(ed edVar, de deVar) throws dk {
        b(edVar, (bw) deVar);
    }
}
