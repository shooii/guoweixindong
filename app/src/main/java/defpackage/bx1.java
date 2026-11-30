package defpackage;

import com.iflytek.sparkchain.media.speech.SpeechError;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class bx1 {
    public final kq a;
    public final gm0 b = new gm0();
    public final StringBuilder c = new StringBuilder();

    public bx1(kq kqVar) {
        this.a = kqVar;
    }

    public static int g(kq kqVar, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (kqVar.c(i + i4)) {
                i3 |= 1 << ((i2 - i4) - 1);
            }
        }
        return i3;
    }

    public String a(StringBuilder sb, int i) throws f53, as1 {
        String str = null;
        while (true) {
            wo0 wo0VarC = c(i, str);
            String strA = qi1.a(wo0VarC.b());
            if (strA != null) {
                sb.append(strA);
            }
            String strValueOf = wo0VarC.d() ? String.valueOf(wo0VarC.c()) : null;
            if (i == wo0VarC.a()) {
                return sb.toString();
            }
            i = wo0VarC.a();
            str = strValueOf;
        }
    }

    public final vo0 b(int i) {
        char c;
        int iF = f(i, 5);
        if (iF == 15) {
            return new vo0(i + 5, '$');
        }
        if (iF >= 5 && iF < 15) {
            return new vo0(i + 5, (char) (iF + 43));
        }
        int iF2 = f(i, 6);
        if (iF2 >= 32 && iF2 < 58) {
            return new vo0(i + 6, (char) (iF2 + 33));
        }
        switch (iF2) {
            case 58:
                c = '*';
                break;
            case SpeechError.TIP_ERROR_IVP_TOO_LOW /* 59 */:
                c = ',';
                break;
            case 60:
                c = '-';
                break;
            case SpeechError.TIP_ERROR_IVP_UTTER_TOO_SHORT /* 61 */:
                c = '.';
                break;
            case 62:
                c = '/';
                break;
            default:
                uk5.a("Decoding invalid alphanumeric value: ".concat(String.valueOf(iF2)));
                return null;
        }
        return new vo0(i + 6, c);
    }

    public wo0 c(int i, String str) throws as1 {
        this.c.setLength(0);
        if (str != null) {
            this.c.append(str);
        }
        this.b.h(i);
        wo0 wo0VarO = o();
        return (wo0VarO == null || !wo0VarO.d()) ? new wo0(this.b.a(), this.c.toString()) : new wo0(this.b.a(), this.c.toString(), wo0VarO.c());
    }

    public final vo0 d(int i) throws as1 {
        int iF = f(i, 5);
        if (iF == 15) {
            return new vo0(i + 5, '$');
        }
        char c = '+';
        if (iF >= 5 && iF < 15) {
            return new vo0(i + 5, (char) (iF + 43));
        }
        int iF2 = f(i, 7);
        if (iF2 >= 64 && iF2 < 90) {
            return new vo0(i + 7, (char) (iF2 + 1));
        }
        if (iF2 >= 90 && iF2 < 116) {
            return new vo0(i + 7, (char) (iF2 + 7));
        }
        switch (f(i, 8)) {
            case 232:
                c = '!';
                break;
            case 233:
                c = '\"';
                break;
            case 234:
                c = '%';
                break;
            case 235:
                c = '&';
                break;
            case 236:
                c = '\'';
                break;
            case 237:
                c = '(';
                break;
            case 238:
                c = ')';
                break;
            case 239:
                c = '*';
                break;
            case 240:
                break;
            case 241:
                c = ',';
                break;
            case 242:
                c = '-';
                break;
            case 243:
                c = '.';
                break;
            case 244:
                c = '/';
                break;
            case 245:
                c = ':';
                break;
            case 246:
                c = ';';
                break;
            case 247:
                c = '<';
                break;
            case 248:
                c = '=';
                break;
            case 249:
                c = '>';
                break;
            case 250:
                c = '?';
                break;
            case 251:
                c = '_';
                break;
            case 252:
                c = ' ';
                break;
            default:
                throw as1.getFormatInstance();
        }
        return new vo0(i + 8, c);
    }

    public final xo0 e(int i) {
        int i2 = i + 7;
        if (i2 <= this.a.g()) {
            int iF = f(i, 7) - 8;
            return new xo0(i2, iF / 11, iF % 11);
        }
        int iF2 = f(i, 4);
        kq kqVar = this.a;
        return iF2 == 0 ? new xo0(kqVar.g(), 10, 10) : new xo0(kqVar.g(), iF2 - 1, 10);
    }

    public int f(int i, int i2) {
        return g(this.a, i, i2);
    }

    public final boolean h(int i) {
        int i2 = i + 3;
        if (i2 > this.a.g()) {
            return false;
        }
        while (i < i2) {
            if (this.a.c(i)) {
                return false;
            }
            i++;
        }
        return true;
    }

    public final boolean i(int i) {
        int i2;
        if (i + 1 > this.a.g()) {
            return false;
        }
        for (int i3 = 0; i3 < 5 && (i2 = i3 + i) < this.a.g(); i3++) {
            kq kqVar = this.a;
            if (i3 == 2) {
                if (!kqVar.c(i + 2)) {
                    return false;
                }
            } else if (kqVar.c(i2)) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(int i) {
        int i2;
        if (i + 1 > this.a.g()) {
            return false;
        }
        for (int i3 = 0; i3 < 4 && (i2 = i3 + i) < this.a.g(); i3++) {
            if (this.a.c(i2)) {
                return false;
            }
        }
        return true;
    }

    public final boolean k(int i) {
        int iF;
        if (i + 5 > this.a.g()) {
            return false;
        }
        int iF2 = f(i, 5);
        if (iF2 < 5 || iF2 >= 16) {
            return i + 6 <= this.a.g() && (iF = f(i, 6)) >= 16 && iF < 63;
        }
        return true;
    }

    public final boolean l(int i) {
        int iF;
        if (i + 5 > this.a.g()) {
            return false;
        }
        int iF2 = f(i, 5);
        if (iF2 >= 5 && iF2 < 16) {
            return true;
        }
        if (i + 7 > this.a.g()) {
            return false;
        }
        int iF3 = f(i, 7);
        if (iF3 < 64 || iF3 >= 116) {
            return i + 8 <= this.a.g() && (iF = f(i, 8)) >= 232 && iF < 253;
        }
        return true;
    }

    public final boolean m(int i) {
        if (i + 7 > this.a.g()) {
            return i + 4 <= this.a.g();
        }
        int i2 = i;
        while (true) {
            int i3 = i + 3;
            kq kqVar = this.a;
            if (i2 >= i3) {
                return kqVar.c(i3);
            }
            if (kqVar.c(i2)) {
                return true;
            }
            i2++;
        }
    }

    public final hs n() {
        while (true) {
            boolean zK = k(this.b.a());
            gm0 gm0Var = this.b;
            if (!zK) {
                boolean zH = h(gm0Var.a());
                gm0 gm0Var2 = this.b;
                if (zH) {
                    gm0Var2.b(3);
                    this.b.g();
                } else if (i(gm0Var2.a())) {
                    int iA = this.b.a() + 5;
                    int iG = this.a.g();
                    gm0 gm0Var3 = this.b;
                    if (iA < iG) {
                        gm0Var3.b(5);
                    } else {
                        gm0Var3.h(this.a.g());
                    }
                    this.b.f();
                }
                return new hs(false);
            }
            vo0 vo0VarB = b(gm0Var.a());
            this.b.h(vo0VarB.a());
            if (vo0VarB.c()) {
                return new hs(new wo0(this.b.a(), this.c.toString()), true);
            }
            this.c.append(vo0VarB.b());
        }
    }

    public final wo0 o() throws as1 {
        hs hsVarQ;
        boolean zB;
        do {
            int iA = this.b.a();
            if (this.b.c()) {
                hsVarQ = n();
                zB = hsVarQ.b();
            } else if (this.b.d()) {
                hsVarQ = p();
                zB = hsVarQ.b();
            } else {
                hsVarQ = q();
                zB = hsVarQ.b();
            }
            if (iA == this.b.a() && !zB) {
                break;
            }
        } while (!zB);
        return hsVarQ.a();
    }

    public final hs p() throws as1 {
        while (true) {
            boolean zL = l(this.b.a());
            gm0 gm0Var = this.b;
            if (!zL) {
                boolean zH = h(gm0Var.a());
                gm0 gm0Var2 = this.b;
                if (zH) {
                    gm0Var2.b(3);
                    this.b.g();
                } else if (i(gm0Var2.a())) {
                    int iA = this.b.a() + 5;
                    int iG = this.a.g();
                    gm0 gm0Var3 = this.b;
                    if (iA < iG) {
                        gm0Var3.b(5);
                    } else {
                        gm0Var3.h(this.a.g());
                    }
                    this.b.e();
                }
                return new hs(false);
            }
            vo0 vo0VarD = d(gm0Var.a());
            this.b.h(vo0VarD.a());
            if (vo0VarD.c()) {
                return new hs(new wo0(this.b.a(), this.c.toString()), true);
            }
            this.c.append(vo0VarD.b());
        }
    }

    public final hs q() {
        while (true) {
            boolean zM = m(this.b.a());
            gm0 gm0Var = this.b;
            if (!zM) {
                if (j(gm0Var.a())) {
                    this.b.e();
                    this.b.b(4);
                }
                return new hs(false);
            }
            xo0 xo0VarE = e(gm0Var.a());
            this.b.h(xo0VarE.a());
            if (xo0VarE.d()) {
                boolean zE = xo0VarE.e();
                gm0 gm0Var2 = this.b;
                return new hs(zE ? new wo0(gm0Var2.a(), this.c.toString()) : new wo0(gm0Var2.a(), this.c.toString(), xo0VarE.c()), true);
            }
            this.c.append(xo0VarE.b());
            if (xo0VarE.e()) {
                return new hs(new wo0(this.b.a(), this.c.toString()), true);
            }
            this.c.append(xo0VarE.c());
        }
    }
}
