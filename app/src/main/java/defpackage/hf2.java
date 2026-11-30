package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hf2 {
    public final String a;
    public final xf2 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f;
    public if2 g;
    public if2 h;
    public List i;
    public int j;
    public boolean k;

    public hf2(String str) {
        this.a = str;
        xf2 xf2VarH1 = xf2.h1(str, oe2.e);
        this.b = xf2VarH1;
        if (xf2VarH1.d == 'l' && xf2VarH1.U0('l', 'a', 'x')) {
            this.d = true;
        } else if (xf2VarH1.d == 's' && xf2VarH1.X0('s', 't', 'r', 'i', 'c', 't')) {
            this.e = true;
        }
        if (xf2VarH1.d == '-') {
            xf2VarH1.N0();
            this.k = true;
        }
        if (xf2VarH1.d == '$') {
            xf2VarH1.N0();
            this.c = true;
        }
    }

    public oe2 a(oe2$b... oe2_bArr) {
        char c;
        char c2;
        char c3;
        char c4;
        oe2 oe2Var;
        if2 if2VarC;
        int i;
        if (this.c && this.b.d == 26) {
            return this.k ? new pf2(ef2.g, this.a, new oe2$b[0]) : oe2$d.f;
        }
        xf2 xf2Var = this.b;
        if (xf2Var.d == 'e') {
            c4 = '@';
            c = 'z';
            c2 = 'a';
            c3 = '.';
            oe2Var = null;
            if (xf2Var.X0('e', 'x', 'i', 's', 't', 's')) {
                if (!this.b.T0('(')) {
                    le2.a("syntax error ", this.a);
                    return null;
                }
                xf2 xf2Var2 = this.b;
                if (xf2Var2.d == '@') {
                    xf2Var2.N0();
                    if (!this.b.T0('.')) {
                        le2.a("syntax error ", this.a);
                        return null;
                    }
                }
                char c5 = this.b.d;
                if ((c5 < 'a' || c5 > 'z') && !((c5 >= 'A' && c5 <= 'Z') || c5 == '_' || c5 == '@')) {
                    le2.a("syntax error ", this.a);
                    return null;
                }
                if2 if2VarE = e();
                if (this.b.T0(')')) {
                    return new sf2(this.a, if2VarE, ef2.h, new oe2$b[0]);
                }
                le2.a("syntax error ", this.a);
                return null;
            }
        } else {
            c = 'z';
            c2 = 'a';
            c3 = '.';
            c4 = '@';
            oe2Var = null;
        }
        while (true) {
            xf2 xf2Var3 = this.b;
            char c6 = xf2Var3.d;
            if (c6 == 26) {
                if (this.k) {
                    int i2 = this.f;
                    if (i2 == 1) {
                        this.h = ef2.g;
                    } else if (i2 == 2) {
                        ArrayList arrayList = new ArrayList();
                        this.i = arrayList;
                        arrayList.add(this.g);
                        this.i.add(this.h);
                        this.i.add(ef2.g);
                    } else {
                        this.i.add(ef2.g);
                    }
                    this.f++;
                }
                int i3 = this.f;
                if (i3 != 1) {
                    return i3 == 2 ? new sf2(this.a, this.g, this.h, oe2_bArr) : new ff2(this.a, this.i, oe2_bArr);
                }
                if2 if2Var = this.g;
                if (if2Var instanceof of2) {
                    return new rf2(this.a, (of2) this.g, oe2_bArr);
                }
                if (if2Var instanceof nf2) {
                    nf2 nf2Var = (nf2) if2Var;
                    if (nf2Var.a >= 0) {
                        return new qf2(this.a, nf2Var, oe2_bArr);
                    }
                }
                return new pf2(this.g, this.a, oe2_bArr);
            }
            if (c6 == c3) {
                xf2Var3.N0();
                if2VarC = e();
            } else if (c6 == '[') {
                if2VarC = b();
            } else if ((c6 >= c2 && c6 <= c) || ((c6 >= 'A' && c6 <= 'Z') || c6 == '_')) {
                if2VarC = e();
            } else if (c6 == '?') {
                if (this.c && (i = this.f) == 0) {
                    this.g = if2$m.a;
                    this.f = i + 1;
                }
                xf2Var3.N0();
                if2VarC = c();
            } else {
                if (c6 != c4) {
                    gf2.a("not support ", c6);
                    return oe2Var;
                }
                xf2Var3.N0();
                if2VarC = if2$n.a;
            }
            int i4 = this.f;
            if (i4 == 0) {
                this.g = if2VarC;
            } else if (i4 == 1) {
                this.h = if2VarC;
            } else if (i4 == 2) {
                ArrayList arrayList2 = new ArrayList();
                this.i = arrayList2;
                arrayList2.add(this.g);
                this.i.add(this.h);
                this.i.add(if2VarC);
            } else {
                this.i.add(if2VarC);
            }
            this.f++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01da  */
    /* JADX WARN: Code duplicated, block: B:120:0x0240  */
    /* JADX WARN: Code duplicated, block: B:124:0x0186 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x017a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0113  */
    /* JADX WARN: Code duplicated, block: B:66:0x011f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0128  */
    /* JADX WARN: Code duplicated, block: B:70:0x012c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0134  */
    /* JADX WARN: Code duplicated, block: B:73:0x0140  */
    /* JADX WARN: Code duplicated, block: B:75:0x014a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0153  */
    /* JADX WARN: Code duplicated, block: B:79:0x0159  */
    /* JADX WARN: Code duplicated, block: B:82:0x0168  */
    /* JADX WARN: Code duplicated, block: B:88:0x018c  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a1 A[LOOP:2: B:90:0x019b->B:92:0x01a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d2  */
    public final if2 b() {
        String strE2;
        ArrayList arrayList;
        if2 if2_j;
        int iT1;
        xf2 xf2Var;
        boolean zV0;
        ArrayList arrayList2;
        boolean zC0;
        xf2 xf2Var2;
        int[] iArr;
        xf2 xf2Var3;
        this.b.N0();
        xf2 xf2Var4 = this.b;
        char c = xf2Var4.d;
        if (c == '\"') {
            strE2 = xf2Var4.E2();
            if (this.b.U() == ']') {
                if2_j = new of2(strE2, wq1.a(strE2));
            } else {
                if (this.b.F0()) {
                    ne2.a("TODO : ", this.b.U());
                    return null;
                }
                arrayList = new ArrayList();
                arrayList.add(strE2);
                do {
                    arrayList.add(this.b.E2());
                } while (this.b.F0());
                String[] strArr = new String[arrayList.size()];
                arrayList.toArray(strArr);
                if2_j = new if2$j(strArr);
            }
        } else if (c != '*') {
            if (c == '-') {
                iT1 = xf2Var4.T1();
                xf2Var = this.b;
                if (xf2Var.d == ':') {
                    xf2Var.N0();
                    xf2Var3 = this.b;
                    if (xf2Var3.d == ']') {
                        if2_j = new if2$l(iT1, iT1 >= 0 ? Integer.MAX_VALUE : 0);
                    } else {
                        if2_j = new if2$l(iT1, xf2Var3.T1());
                    }
                } else {
                    if (xf2Var.C0()) {
                        zV0 = false;
                    } else {
                        zV0 = this.b.V0('l', 'a', 's', 't');
                        if (zV0) {
                            if2_j = nf2.g(iT1);
                        }
                    }
                    arrayList2 = new ArrayList();
                    arrayList2.add(Integer.valueOf(iT1));
                    if (zV0) {
                        arrayList2.add(-1);
                        this.b.Q0();
                    }
                    while (true) {
                        zC0 = this.b.C0();
                        xf2Var2 = this.b;
                        if (zC0) {
                            arrayList2.add(Integer.valueOf(xf2Var2.T1()));
                        } else if (!xf2Var2.V0('l', 'a', 's', 't')) {
                            arrayList2.add(-1);
                            this.b.Q0();
                        } else {
                            iArr = new int[arrayList2.size()];
                            for (int i = 0; i < arrayList2.size(); i++) {
                                iArr[i] = ((Integer) arrayList2.get(i)).intValue();
                            }
                            if2_j = new if2$i(iArr);
                        }
                    }
                }
            } else if (c == '?') {
                xf2Var4.N0();
                if2_j = c();
            } else if (c == 'l') {
                String strM1 = xf2Var4.M1();
                if (!"last".equals(strM1)) {
                    me2.a("not support : ", strM1);
                    return null;
                }
                if2_j = nf2.g(-1);
            } else if (c == 'r') {
                String strM2 = xf2Var4.M1();
                if (!"randomIndex".equals(strM2) || !this.b.T0('(') || !this.b.T0(')') || this.b.d != ']') {
                    me2.a("not support : ", strM2);
                    return null;
                }
                if2_j = if2$k.b;
            } else if (c == '\'') {
                strE2 = xf2Var4.E2();
                if (this.b.U() == ']') {
                    if2_j = new of2(strE2, wq1.a(strE2));
                } else {
                    if (this.b.F0()) {
                        ne2.a("TODO : ", this.b.U());
                        return null;
                    }
                    arrayList = new ArrayList();
                    arrayList.add(strE2);
                    do {
                        arrayList.add(this.b.E2());
                    } while (this.b.F0());
                    String[] strArr2 = new String[arrayList.size()];
                    arrayList.toArray(strArr2);
                    if2_j = new if2$j(strArr2);
                }
            } else if (c != '(') {
                switch (c) {
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case '9':
                        iT1 = xf2Var4.T1();
                        xf2Var = this.b;
                        if (xf2Var.d == ':') {
                            xf2Var.N0();
                            xf2Var3 = this.b;
                            if (xf2Var3.d == ']') {
                                if2_j = new if2$l(iT1, iT1 >= 0 ? Integer.MAX_VALUE : 0);
                            } else {
                                if2_j = new if2$l(iT1, xf2Var3.T1());
                            }
                        } else {
                            if (xf2Var.C0()) {
                                zV0 = this.b.V0('l', 'a', 's', 't');
                                if (zV0) {
                                    if2_j = nf2.g(iT1);
                                    break;
                                }
                            } else {
                                zV0 = false;
                            }
                            arrayList2 = new ArrayList();
                            arrayList2.add(Integer.valueOf(iT1));
                            if (zV0) {
                                arrayList2.add(-1);
                                this.b.Q0();
                            }
                            while (true) {
                                zC0 = this.b.C0();
                                xf2Var2 = this.b;
                                if (zC0) {
                                    arrayList2.add(Integer.valueOf(xf2Var2.T1()));
                                } else if (!xf2Var2.V0('l', 'a', 's', 't')) {
                                    iArr = new int[arrayList2.size()];
                                    while (i < arrayList2.size()) {
                                        iArr[i] = ((Integer) arrayList2.get(i)).intValue();
                                    }
                                    if2_j = new if2$i(iArr);
                                } else {
                                    arrayList2.add(-1);
                                    this.b.Q0();
                                }
                            }
                        }
                        break;
                    case ':':
                        xf2Var4.N0();
                        xf2 xf2Var5 = this.b;
                        int iT2 = xf2Var5.d == ']' ? 0 : xf2Var5.T1();
                        if2_j = iT2 > 0 ? new if2$l(0, iT2) : new if2$l(Integer.MIN_VALUE, iT2);
                        break;
                    default:
                        ne2.a("TODO : ", this.b.U());
                        return null;
                }
            } else {
                xf2Var4.N0();
                if (!this.b.T0('@') || !this.b.T0('.')) {
                    le2.a("not support : ", this.a);
                    return null;
                }
                String strM3 = this.b.M1();
                strM3.getClass();
                if (!strM3.equals("length") && !strM3.equals("size")) {
                    le2.a("not support : ", this.a);
                    return null;
                }
                int iT3 = this.b.T1();
                if (!this.b.T0(')')) {
                    he2.a("not support : ".concat(strM3));
                    return null;
                }
                if (iT3 > 0) {
                    he2.a("not support : ".concat(strM3));
                    return null;
                }
                if2_j = nf2.g(iT3);
            }
        } else {
            xf2Var4.N0();
            if2_j = if2$a.c;
        }
        char c2 = this.b.d;
        if (c2 == '&' || c2 == '|' || c2 == 'a' || c2 == 'o') {
            this.j--;
            if2_j = d(if2_j);
        }
        while (true) {
            int i2 = this.j;
            xf2 xf2Var6 = this.b;
            if (i2 <= 0) {
                if (xf2Var6.O0()) {
                    return if2_j;
                }
                he2.a(this.b.s0("jsonpath syntax error"));
                return null;
            }
            xf2Var6.N0();
            this.j--;
        }
    }

    /* JADX WARN: Code duplicated, block: B:152:0x0290  */
    /* JADX WARN: Code duplicated, block: B:155:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:185:0x0307  */
    /* JADX WARN: Code duplicated, block: B:199:0x037a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r2v106 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r34v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r34v2 */
    /* JADX WARN: Type inference failed for: r34v3 */
    /* JADX WARN: Type inference failed for: r34v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r34v5 */
    /* JADX WARN: Type inference failed for: r36v0 */
    /* JADX WARN: Type inference failed for: r36v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r36v2 */
    /* JADX WARN: Type inference failed for: r37v0 */
    /* JADX WARN: Type inference failed for: r37v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r37v2 */
    /* JADX WARN: Type inference failed for: r4v41, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v43, types: [java.lang.String] */
    public if2 c() {
        if2 if2Var;
        String str;
        int i;
        char c;
        xf2 xf2Var;
        String strC0;
        long j;
        re2$s re2_sK;
        Function function;
        String strC2;
        ?? T0;
        if2 if2VarD;
        if2 re2_i;
        if2 re2_l;
        int i2;
        String str2;
        String[] strArr;
        String str3;
        String str4;
        if2 re2_m;
        if2 re2_r;
        re2$s re2_s;
        if2 if2VarD2;
        long j2;
        Number numberW2;
        int i3;
        Function function2;
        re2$s re2_sK2;
        if2 re2_t;
        xf2 xf2Var2;
        int i4;
        boolean zT0 = this.b.T0('(');
        if (zT0 && (i4 = this.j) > 0) {
            this.j = i4 + 1;
        }
        xf2 xf2Var3 = this.b;
        boolean z = xf2Var3.d == '@';
        char c2 = '.';
        if (z) {
            xf2Var3.N0();
            if2Var = null;
            str = "jsonpath syntax error";
            i = 0;
        } else {
            if2Var = null;
            str = "jsonpath syntax error";
            i = 0;
            if (xf2Var3.X0('e', 'x', 'i', 's', 't', 's')) {
                boolean zT1 = this.b.T0('(');
                xf2 xf2Var4 = this.b;
                if (!zT1) {
                    he2.a(xf2Var4.s0("exists"));
                    return null;
                }
                if (xf2Var4.T0('@') && this.b.T0('.')) {
                    long jL1 = this.b.L1();
                    String strC1 = this.b.c0();
                    if (this.b.T0(')')) {
                        if (!zT0 || this.b.T0(')')) {
                            return new re2$f(strC1, jL1);
                        }
                        he2.a(this.b.s0(str));
                        return null;
                    }
                }
                he2.a(this.b.s0(str));
                return null;
            }
        }
        boolean zX0 = this.b.X0('s', 't', 'a', 'r', 't', 's');
        int i5 = (zX0 || !this.b.V0('e', 'n', 'd', 's')) ? i : 1;
        if ((z && (zX0 || i5 != 0)) || ((c = this.b.d) != '.' && !xf2.x0(c))) {
            if (this.b.T0('(')) {
                this.j += 2;
                return c();
            }
            if (!z) {
                he2.a(this.b.s0(str));
                return if2Var;
            }
            if (zX0 || i5 != 0) {
                this.b.L1();
                String strC3 = this.b.c0();
                if (!"with".equalsIgnoreCase(strC3)) {
                    me2.a("not support operator : ", strC3);
                    return if2Var;
                }
                re2_sK2 = zX0 ? re2$s.STARTS_WITH : re2$s.ENDS_WITH;
            } else {
                re2_sK2 = oe2.k(this.b);
            }
            re2$s re2_s2 = re2_sK2;
            boolean zC0 = this.b.C0();
            xf2 xf2Var5 = this.b;
            if (zC0) {
                Number numberW3 = xf2Var5.w2();
                re2_t = ((numberW3 instanceof Integer) || (numberW3 instanceof Long)) ? new re2$j(null, 0L, null, null, null, re2_s2, numberW3.longValue()) : if2Var;
            } else if (xf2Var5.F0()) {
                String strE2 = this.b.E2();
                int i6 = hf2$a.a[re2_s2.ordinal()];
                if (i6 == 1) {
                    re2_t = new re2$t(if2Var, 0L, strE2);
                } else {
                    if (i6 != 2) {
                        if2 if2Var2 = if2Var;
                        me2.a("syntax error, ", strE2);
                        return if2Var2;
                    }
                    re2_t = new re2$b(if2Var, 0L, strE2);
                }
            } else {
                re2_t = null;
            }
            while (true) {
                xf2Var2 = this.b;
                char c3 = xf2Var2.d;
                if (c3 != '&' && c3 != '|') {
                    break;
                }
                this.j--;
                re2_t = d(re2_t);
            }
            if (re2_t == null) {
                he2.a(xf2Var2.s0(str));
                return null;
            }
            if (!zT0 || xf2Var2.T0(')')) {
                return re2_t;
            }
            he2.a(this.b.s0(str));
            return null;
        }
        if (z) {
            this.b.N0();
        }
        long jL2 = this.b.L1();
        String strC4 = this.b.c0();
        if (zT0 && this.b.T0(')')) {
            int i7 = this.j;
            if (i7 > 0) {
                this.j = i7 - 1;
            }
            return new re2$f(strC4, jL2);
        }
        long[] jArrCopyOf = null;
        String[] strArr2 = null;
        while (true) {
            xf2Var = this.b;
            if (xf2Var.d != c2) {
                strC0 = null;
                break;
            }
            xf2Var.N0();
            long jL3 = this.b.L1();
            strC0 = this.b.c0();
            xf2Var = this.b;
            if (xf2Var.d == '(') {
                break;
            }
            if (jArrCopyOf == null) {
                jArrCopyOf = new long[1];
                jArrCopyOf[i] = jL3;
                strArr2 = new String[1];
                strArr2[i] = strC0;
            } else {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, jArrCopyOf.length + 1);
                jArrCopyOf[jArrCopyOf.length - 1] = jL3;
                strArr2 = (String[]) Arrays.copyOf(strArr2, strArr2.length + 1);
                strArr2[strArr2.length - 1] = strC0;
            }
            c2 = '.';
        }
        if (xf2Var.d == '(') {
            if (strC0 == null) {
                strC0 = strC4;
                strC4 = null;
            }
            strC0.getClass();
            switch (strC0.hashCode()) {
                case -567445985:
                    i3 = strC0.equals("contains") ? i : -1;
                    break;
                case 3530753:
                    i3 = strC0.equals("size") ? 1 : -1;
                    break;
                case 3575610:
                    i3 = strC0.equals("type") ? 2 : -1;
                    break;
                default:
                    i3 = -1;
                    break;
            }
            switch (i3) {
                case 0:
                    re2_sK = re2$s.CONTAINS;
                    function2 = null;
                    if (function2 != null) {
                        this.b.N0();
                        if (!this.b.T0(')')) {
                            he2.a("syntax error, function ".concat(strC0));
                            return null;
                        }
                    }
                    function = function2;
                    j = 0;
                    break;
                case 1:
                    function2 = ef2$e.a;
                    re2_sK = null;
                    if (function2 != null) {
                        this.b.N0();
                        if (!this.b.T0(')')) {
                            he2.a("syntax error, function ".concat(strC0));
                            return null;
                        }
                    }
                    function = function2;
                    j = 0;
                    break;
                case 2:
                    function2 = ef2$f.a;
                    re2_sK = null;
                    if (function2 != null) {
                        this.b.N0();
                        if (!this.b.T0(')')) {
                            he2.a("syntax error, function ".concat(strC0));
                            return null;
                        }
                    }
                    function = function2;
                    j = 0;
                    break;
                default:
                    me2.a("syntax error, function not support ", strC4);
                    return null;
            }
        } else {
            j = jL2;
            re2_sK = null;
            function = null;
        }
        String str5 = strC4;
        if (re2_sK == null) {
            re2_sK = oe2.k(this.b);
        }
        re2$s re2_s3 = re2_sK;
        switch (hf2$a.a[re2_s3.ordinal()]) {
            case 3:
            case 4:
            case 5:
                int i8 = i;
                long j3 = j;
                boolean zF0 = this.b.F0();
                xf2 xf2Var6 = this.b;
                if (zF0) {
                    strC2 = xf2Var6.E2();
                    T0 = i8;
                } else {
                    strC2 = xf2Var6.C2();
                    T0 = this.b.T0('i');
                }
                re2$o re2_o = new re2$o(str5, j3, T0 != 0 ? Pattern.compile(strC2, 2) : Pattern.compile(strC2), re2_s3 == re2$s.NOT_RLIKE ? 1 : i8);
                char c4 = this.b.d;
                if (c4 == '&' || c4 == '|' || c4 == 'a' || c4 == 'o') {
                    this.j--;
                    if2VarD = d(re2_o);
                } else {
                    if2VarD = re2_o;
                }
                if (this.b.T0(')')) {
                    return if2VarD;
                }
                he2.a(this.b.s0(str));
                return null;
            case 6:
            case 7:
                long[] jArr = jArrCopyOf;
                String[] strArr3 = strArr2;
                int i9 = i;
                xf2 xf2Var7 = this.b;
                if (xf2Var7.d != '(') {
                    he2.a(xf2Var7.s0(str));
                    return null;
                }
                xf2Var7.N0();
                if (this.b.F0()) {
                    ArrayList arrayList = new ArrayList();
                    while (this.b.F0()) {
                        arrayList.add(this.b.E2());
                    }
                    String[] strArr4 = new String[arrayList.size()];
                    arrayList.toArray(strArr4);
                    re2_i = new re2$q(str5, j, strArr4, re2_s3 == re2$s.NOT_IN ? 1 : i9);
                } else {
                    long j4 = j;
                    if (!this.b.C0()) {
                        he2.a(this.b.s0(str));
                        return null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    while (this.b.C0()) {
                        arrayList2.add(this.b.w2());
                    }
                    long[] jArr2 = new long[arrayList2.size()];
                    for (int i10 = i9; i10 < arrayList2.size(); i10++) {
                        jArr2[i10] = ((Number) arrayList2.get(i10)).longValue();
                    }
                    re2_i = new re2$i(str5, j4, strArr3, jArr, function, jArr2, re2_s3 == re2$s.NOT_IN ? 1 : i9);
                }
                boolean zT2 = this.b.T0(')');
                xf2 xf2Var8 = this.b;
                if (!zT2) {
                    he2.a(xf2Var8.s0(str));
                    return null;
                }
                char c5 = xf2Var8.d;
                if (c5 == '&' || c5 == '|' || c5 == 'a' || c5 == 'o') {
                    this.j--;
                    re2_i = d(re2_i);
                }
                if (this.b.T0(')')) {
                    return re2_i;
                }
                he2.a(this.b.s0(str));
                return null;
            case 8:
                long[] jArr3 = jArrCopyOf;
                String[] strArr5 = strArr2;
                xf2 xf2Var9 = this.b;
                if (xf2Var9.d != '(') {
                    he2.a(xf2Var9.s0(str));
                    return null;
                }
                xf2Var9.N0();
                if (this.b.F0()) {
                    ArrayList arrayList3 = new ArrayList();
                    while (this.b.F0()) {
                        arrayList3.add(this.b.E2());
                    }
                    String[] strArr6 = new String[arrayList3.size()];
                    arrayList3.toArray(strArr6);
                    re2_l = new re2$p(str5, j, strArr5, jArr3, strArr6, false);
                } else {
                    long j5 = j;
                    if (!this.b.C0()) {
                        he2.a(this.b.s0(str));
                        return null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    while (this.b.C0()) {
                        arrayList4.add(this.b.w2());
                    }
                    long[] jArr4 = new long[arrayList4.size()];
                    for (int i11 = i; i11 < arrayList4.size(); i11++) {
                        jArr4[i11] = ((Number) arrayList4.get(i11)).longValue();
                    }
                    re2_l = new re2$l(str5, j5, strArr5, jArr3, jArr4, false);
                }
                boolean zT3 = this.b.T0(')');
                xf2 xf2Var10 = this.b;
                if (!zT3) {
                    he2.a(xf2Var10.s0(str));
                    return null;
                }
                if (xf2Var10.T0(')')) {
                    return re2_l;
                }
                he2.a(this.b.s0(str));
                return null;
            case 9:
            case 10:
                int i12 = i;
                long j6 = j;
                boolean zC1 = this.b.C0();
                xf2 xf2Var11 = this.b;
                if (!zC1) {
                    he2.a(xf2Var11.s0(str));
                    return null;
                }
                Number numberW4 = xf2Var11.w2();
                String strM1 = this.b.M1();
                if (!"and".equalsIgnoreCase(strM1)) {
                    me2.a("syntax error, ", strM1);
                    return null;
                }
                re2$h re2_h = new re2$h(str5, j6, numberW4.longValue(), this.b.w2().longValue(), re2_s3 == re2$s.NOT_BETWEEN ? 1 : i12);
                if (!zT0 || this.b.T0(')')) {
                    return re2_h;
                }
                he2.a(this.b.s0(str));
                return null;
            default:
                xf2 xf2Var12 = this.b;
                char c6 = xf2Var12.d;
                if (c6 == '\"' || c6 == '\'') {
                    long[] jArr5 = jArrCopyOf;
                    String[] strArr7 = strArr2;
                    re2$s re2_s4 = re2_s3;
                    long j7 = j;
                    String strE3 = xf2Var12.E2();
                    int iIndexOf = strE3.indexOf(37);
                    if (iIndexOf == -1) {
                        if (re2_s4 == re2$s.LIKE) {
                            re2_s = re2$s.EQ;
                        } else if (re2_s4 == re2$s.NOT_LIKE) {
                            re2_s = re2$s.NE;
                        }
                        re2_s4 = re2_s;
                    }
                    if (re2_s4 == re2$s.LIKE || re2_s4 == re2$s.NOT_LIKE) {
                        String[] strArrSplit = strE3.split("%");
                        if (iIndexOf != 0) {
                            i2 = i;
                            if (strE3.charAt(strE3.length() - 1) == '%') {
                                if (strArrSplit.length == 1) {
                                    str4 = strArrSplit[i2];
                                } else {
                                    strArr = strArrSplit;
                                    str2 = null;
                                    str3 = null;
                                }
                            } else if (strArrSplit.length == 1) {
                                str4 = strArrSplit[i2];
                            } else if (strArrSplit.length == 2) {
                                String str6 = strArrSplit[i2];
                                str3 = strArrSplit[1];
                                str2 = str6;
                                strArr = null;
                            } else {
                                String str7 = strArrSplit[i2];
                                String str8 = strArrSplit[strArrSplit.length - 1];
                                int length = strArrSplit.length - 2;
                                String[] strArr8 = new String[length];
                                System.arraycopy(strArrSplit, 1, strArr8, i2, length);
                                str2 = str7;
                                strArr = strArr8;
                                str3 = str8;
                            }
                            str2 = str4;
                            str3 = null;
                            strArr = null;
                        } else if (strE3.charAt(strE3.length() - 1) == '%') {
                            int length2 = strArrSplit.length - 1;
                            String[] strArr9 = new String[length2];
                            i2 = i;
                            System.arraycopy(strArrSplit, 1, strArr9, i2, length2);
                            strArr = strArr9;
                            str2 = null;
                            str3 = null;
                        } else {
                            i2 = i;
                            String str9 = strArrSplit[strArrSplit.length - 1];
                            if (strArrSplit.length > 2) {
                                int length3 = strArrSplit.length - 2;
                                String[] strArr10 = new String[length3];
                                System.arraycopy(strArrSplit, 1, strArr10, i2, length3);
                                str3 = str9;
                                strArr = strArr10;
                                str2 = null;
                            } else {
                                str3 = str9;
                                str2 = null;
                                strArr = null;
                            }
                        }
                        re2_m = new re2$m(str5, j7, str2, str3, strArr, re2_s4 == re2$s.NOT_LIKE ? 1 : i2);
                        if2VarD2 = re2_m;
                    } else {
                        re2_r = new re2$r(str5, j7, strArr7, jArr5, function, re2_s4, strE3);
                        if2VarD2 = re2_r;
                    }
                } else if (c6 == '+' || c6 == '-') {
                    long[] jArr6 = jArrCopyOf;
                    String[] strArr11 = strArr2;
                    j2 = j;
                    numberW2 = xf2Var12.w2();
                    if (!(numberW2 instanceof Integer) || (numberW2 instanceof Long)) {
                        re2_r = new re2$j(str5, j2, strArr11, jArr6, function, re2_s3, numberW2.longValue());
                        if2VarD2 = re2_r;
                    } else {
                        if (!(numberW2 instanceof BigDecimal)) {
                            he2.a(this.b.s0(str));
                            return null;
                        }
                        re2_m = new re2$e(str5, j2, re2_s3, (BigDecimal) numberW2);
                        if2VarD2 = re2_m;
                    }
                } else {
                    if (c6 == '[') {
                        re2_r = new re2$d(str5, j, strArr2, jArrCopyOf, function, re2_s3, (vd2) xf2Var12.q1(vd2.class));
                    } else if (c6 == 'f') {
                        long[] jArr7 = jArrCopyOf;
                        String[] strArr12 = strArr2;
                        long j8 = j;
                        if ("false".equalsIgnoreCase(xf2Var12.M1())) {
                            re2_r = new re2$j(str5, j8, strArr12, jArr7, function, re2_s3, 0L);
                        } else {
                            if2VarD2 = null;
                        }
                    } else if (c6 == 'n') {
                        long[] jArr8 = jArrCopyOf;
                        String[] strArr13 = strArr2;
                        long j9 = j;
                        if (!xf2Var12.Z0()) {
                            he2.a(this.b.s0(str));
                            return null;
                        }
                        re2_r = new re2$k(str5, j9, strArr13, jArr8, function);
                    } else if (c6 == 't') {
                        long[] jArr9 = jArrCopyOf;
                        String[] strArr14 = strArr2;
                        long j10 = j;
                        if ("true".equalsIgnoreCase(xf2Var12.M1())) {
                            re2_r = new re2$j(str5, j10, strArr14, jArr9, function, re2_s3, 1L);
                        } else {
                            if2VarD2 = null;
                        }
                    } else if (c6 != '{') {
                        switch (c6) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                long[] jArr10 = jArrCopyOf;
                                String[] strArr15 = strArr2;
                                j2 = j;
                                numberW2 = xf2Var12.w2();
                                if (numberW2 instanceof Integer) {
                                }
                                re2_r = new re2$j(str5, j2, strArr15, jArr10, function, re2_s3, numberW2.longValue());
                                break;
                            default:
                                he2.a(xf2Var12.s0(str));
                                return null;
                        }
                    } else {
                        re2_r = new re2$n(str5, j, strArr2, jArrCopyOf, function, re2_s3, (ie2) xf2Var12.q1(ie2.class));
                    }
                    if2VarD2 = re2_r;
                }
                char c7 = this.b.d;
                if (c7 == '&' || c7 == '|' || c7 == 'a' || c7 == 'o') {
                    this.j--;
                    if2VarD2 = d(if2VarD2);
                }
                if (!zT0 || this.b.T0(')')) {
                    return if2VarD2;
                }
                he2.a(this.b.s0(str));
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x0062  */
    public if2 d(if2 if2Var) {
        String strM1;
        String strM2;
        xf2 xf2Var = this.b;
        char c = xf2Var.d;
        boolean z = true;
        if (c == '&') {
            xf2Var.N0();
            if (!this.b.T0('&')) {
                he2.a(this.b.s0("jsonpath syntax error"));
                return null;
            }
        } else if (c == 'A') {
            strM1 = xf2Var.M1();
            if (!"and".equalsIgnoreCase(strM1)) {
                me2.a("syntax error : ", strM1);
                return null;
            }
        } else {
            if (c == 'O') {
                strM2 = xf2Var.M1();
                if (!"or".equalsIgnoreCase(strM2)) {
                    me2.a("syntax error : ", strM2);
                    return null;
                }
            } else if (c == 'a') {
                strM1 = xf2Var.M1();
                if (!"and".equalsIgnoreCase(strM1)) {
                    me2.a("syntax error : ", strM1);
                    return null;
                }
            } else if (c == 'o') {
                strM2 = xf2Var.M1();
                if (!"or".equalsIgnoreCase(strM2)) {
                    me2.a("syntax error : ", strM2);
                    return null;
                }
            } else {
                if (c != '|') {
                    ne2.a("TODO : ", this.b.d);
                    return null;
                }
                xf2Var.N0();
                if (!this.b.T0('|')) {
                    he2.a(this.b.s0("jsonpath syntax error"));
                    return null;
                }
            }
            z = false;
        }
        if2 if2VarC = c();
        if (if2Var instanceof re2$c) {
            re2$c re2_c = (re2$c) if2Var;
            re2_c.a.add(((re2) if2VarC).h(z));
            return re2_c;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add((re2) if2Var);
        if (if2VarC instanceof re2$c) {
            List list = ((re2$c) if2VarC).a;
            if (list != null && list.size() > 0) {
                for (int i = 0; i < list.size(); i++) {
                    re2 re2Var = (re2) list.get(i);
                    if (i == 0) {
                        re2Var.h(z);
                    }
                    arrayList.add(re2Var);
                }
            }
        } else {
            arrayList.add(((re2) if2VarC).h(z));
        }
        return new re2$c(arrayList);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final if2 e() {
        if2 ef2Var;
        ef2 ef2Var2;
        char cCharAt;
        xf2 xf2Var = this.b;
        char c = xf2Var.d;
        if (c == '*') {
            xf2Var.N0();
            return if2$a.b;
        }
        if (c == '.') {
            xf2Var.N0();
            xf2 xf2Var2 = this.b;
            if (xf2Var2.d != '*') {
                return new if2$b(this.b.c0(), xf2Var2.L1());
            }
            xf2Var2.N0();
            return new if2$b("*", wq1.a("*"));
        }
        boolean zC0 = xf2Var.C0();
        long jL1 = this.b.L1();
        String strC0 = this.b.c0();
        byte b = 0;
        if (zC0 && strC0.length() <= 9) {
            for (int i = 0; i < strC0.length() && (cCharAt = strC0.charAt(i)) >= '0' && cCharAt <= '9'; i++) {
            }
        }
        xf2 xf2Var3 = this.b;
        if (xf2Var3.d != '(') {
            return new of2(strC0, jL1);
        }
        xf2Var3.N0();
        strC0.getClass();
        switch (strC0.hashCode()) {
            case -2093674864:
                if (!strC0.equals("entrySet")) {
                    b = -1;
                }
                break;
            case -1325958191:
                b = strC0.equals("double") ? (byte) 1 : (byte) -1;
                break;
            case -1106363674:
                b = strC0.equals("length") ? (byte) 2 : (byte) -1;
                break;
            case -823812830:
                b = strC0.equals("values") ? (byte) 3 : (byte) -1;
                break;
            case 96370:
                b = strC0.equals("abs") ? (byte) 4 : (byte) -1;
                break;
            case 107876:
                b = strC0.equals("max") ? (byte) 5 : (byte) -1;
                break;
            case 108114:
                b = strC0.equals("min") ? (byte) 6 : (byte) -1;
                break;
            case 114251:
                b = strC0.equals("sum") ? (byte) 7 : (byte) -1;
                break;
            case 3049733:
                b = strC0.equals("ceil") ? (byte) 8 : (byte) -1;
                break;
            case 3288564:
                b = strC0.equals("keys") ? (byte) 9 : (byte) -1;
                break;
            case 3314326:
                b = strC0.equals("last") ? (byte) 10 : (byte) -1;
                break;
            case 3530753:
                b = strC0.equals("size") ? Command.INFO_AUTO_ANSWER : (byte) -1;
                break;
            case 3568674:
                b = strC0.equals("trim") ? (byte) 12 : (byte) -1;
                break;
            case 3575610:
                b = strC0.equals("type") ? Command.INFO_IS_TWS : (byte) -1;
                break;
            case 97440432:
                b = strC0.equals("first") ? (byte) 14 : (byte) -1;
                break;
            case 97526796:
                b = strC0.equals("floor") ? (byte) 15 : (byte) -1;
                break;
            case 100346066:
                b = strC0.equals("index") ? Command.INFO_FW_CHECKSUM : (byte) -1;
                break;
            case 103164673:
                b = strC0.equals("lower") ? (byte) 17 : (byte) -1;
                break;
            case 111499426:
                b = strC0.equals("upper") ? (byte) 18 : (byte) -1;
                break;
            case 660387005:
                b = strC0.equals("ceiling") ? Command.INFO_ANC_GAIN_NUM : (byte) -1;
                break;
            case 921111605:
                b = strC0.equals("negative") ? Command.INFO_TRANSPARENCY_GAIN_NUM : (byte) -1;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                ef2Var = if2$c.a;
                break;
            case 1:
                ef2Var = ef2.c;
                break;
            case 2:
            case 11:
                ef2Var = if2$f.a;
                break;
            case 3:
                ef2Var = if2$p.a;
                break;
            case 4:
                ef2Var = ef2.f;
                break;
            case 5:
                ef2Var = if2$g.a;
                break;
            case 6:
                ef2Var = if2$h.a;
                break;
            case 7:
                ef2Var = if2$o.a;
                break;
            case 8:
            case 19:
                ef2Var = ef2.e;
                break;
            case 9:
                ef2Var = if2$e.a;
                break;
            case 10:
                ef2Var = ef2.m;
                break;
            case 12:
                ef2Var = ef2.k;
                break;
            case 13:
                ef2Var = ef2.b;
                break;
            case 14:
                ef2Var = ef2.l;
                break;
            case 15:
                ef2Var = ef2.d;
                break;
            case 16:
                boolean zC1 = this.b.C0();
                xf2 xf2Var4 = this.b;
                if (!zC1) {
                    if (xf2Var4.F0()) {
                        ef2Var2 = new ef2(new ef2$d(this.b.E2()));
                        ef2Var = ef2Var2;
                        break;
                    }
                    le2.a("not support syntax, path : ", this.a);
                    return null;
                }
                Number numberW2 = xf2Var4.w2();
                boolean z = numberW2 instanceof BigDecimal;
                Number numberValueOf = numberW2;
                if (z) {
                    BigDecimal bigDecimalStripTrailingZeros = ((BigDecimal) numberW2).stripTrailingZeros();
                    if (bigDecimalStripTrailingZeros.scale() != 0) {
                        ef2Var2 = new ef2(new ef2$b(bigDecimalStripTrailingZeros));
                        ef2Var = ef2Var2;
                    } else {
                        BigInteger bigIntegerUnscaledValue = bigDecimalStripTrailingZeros.unscaledValue();
                        int iCompareTo = bigIntegerUnscaledValue.compareTo(c55.J);
                        numberValueOf = bigIntegerUnscaledValue;
                        if (iCompareTo >= 0) {
                            int iCompareTo2 = bigIntegerUnscaledValue.compareTo(c55.K);
                            numberValueOf = bigIntegerUnscaledValue;
                            if (iCompareTo2 <= 0) {
                                numberValueOf = Long.valueOf(bigIntegerUnscaledValue.longValue());
                            }
                        }
                    }
                    break;
                }
                if ((numberValueOf instanceof Integer) || (numberValueOf instanceof Long)) {
                    ef2Var = new ef2(new ef2$c(numberValueOf.longValue()));
                    break;
                }
                le2.a("not support syntax, path : ", this.a);
                return null;
            case 17:
                ef2Var = ef2.i;
                break;
            case 18:
                ef2Var = ef2.j;
                break;
            case 20:
                ef2Var = ef2.g;
                break;
            default:
                le2.a("not support syntax, path : ", this.a);
                return null;
        }
        if (this.b.T0(')')) {
            return ef2Var;
        }
        le2.a("not support syntax, path : ", this.a);
        return null;
    }
}
