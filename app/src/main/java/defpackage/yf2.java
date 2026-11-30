package defpackage;

import com.alibaba.fastjson.parser.JSONLexer;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yf2 extends dg2 {
    public final String H;

    public yf2(xf2$c xf2_c, String str, byte[] bArr, int i, int i2) {
        super(xf2_c, str, bArr, i, i2);
        this.H = str;
        this.D = true;
    }

    public static long b3(byte[] bArr, int i) {
        return md2.a.getLong(bArr, md2.b + ((long) i));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x016f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0172 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x0182  */
    /* JADX WARN: Code duplicated, block: B:108:0x0186  */
    /* JADX WARN: Code duplicated, block: B:109:0x018d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0193  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:115:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:118:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:150:0x022a  */
    /* JADX WARN: Code duplicated, block: B:163:0x0174 A[EDGE_INSN: B:163:0x0174->B:104:0x0174 BREAK  A[LOOP:1: B:79:0x010a->B:105:0x017b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0231 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x0105 A[EDGE_INSN: B:176:0x0105->B:77:0x0105 BREAK  A[LOOP:4: B:65:0x00e3->B:151:0x022d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:76:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0107  */
    /* JADX WARN: Code duplicated, block: B:81:0x0113  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:120:0x01d7
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // defpackage.dg2, defpackage.xf2
    public java.lang.String E2() {
        /*
            Method dump skipped, instruction units count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf2.E2():java.lang.String");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:57:0x010c  */
    /* JADX WARN: Code duplicated, block: B:59:0x012f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0144  */
    /* JADX WARN: Code duplicated, block: B:65:0x0146  */
    /* JADX WARN: Code duplicated, block: B:73:0x0165  */
    /* JADX WARN: Code duplicated, block: B:74:0x0167  */
    /* JADX WARN: Code duplicated, block: B:77:0x016c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0173  */
    /* JADX WARN: Code duplicated, block: B:88:0x018f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0193  */
    /* JADX WARN: Code duplicated, block: B:91:0x0197  */
    @Override // defpackage.dg2, defpackage.xf2
    public final long I2() {
        long j;
        byte b;
        boolean z;
        byte b2;
        int i;
        byte[] bArr;
        byte b3;
        long j2;
        int i2;
        int i3;
        long j3;
        char cS;
        long j4;
        long j5;
        char c = this.d;
        if (c != '\"' && c != '\'') {
            return -1L;
        }
        this.f = false;
        int i4 = this.c;
        this.A = i4;
        int i5 = 0;
        long j6 = 0;
        while (true) {
            if (i4 < this.z) {
                byte[] bArr2 = this.w;
                char cS2 = bArr2[i4];
                if (cS2 != c) {
                    if (cS2 == '\\') {
                        this.f = true;
                        int i6 = i4 + 1;
                        j = 0;
                        int i7 = bArr2[i6];
                        if (i7 == 117) {
                            byte b4 = bArr2[i4 + 2];
                            byte b5 = bArr2[i4 + 3];
                            byte b6 = bArr2[i4 + 4];
                            i4 += 5;
                            cS2 = xf2.S(b4, b5, b6, bArr2[i4]);
                        } else if (i7 != 120) {
                            i4 = i6;
                            cS2 = l(i7);
                        } else {
                            byte b7 = bArr2[i4 + 2];
                            i4 += 3;
                            cS2 = xf2.R(b7, bArr2[i4]);
                        }
                    } else {
                        j = 0;
                    }
                    if (cS2 > 255 || i5 >= 8 || (i5 == 0 && cS2 == 0)) {
                        i4 = this.A;
                        j6 = j;
                    } else {
                        switch (i5) {
                            case 0:
                                j6 = (byte) cS2;
                                continue;
                                i4++;
                                i5++;
                                break;
                            case 1:
                                j4 = ((byte) cS2) << 8;
                                j5 = 255;
                                break;
                            case 2:
                                j4 = ((byte) cS2) << Command.INFO_FW_CHECKSUM;
                                j5 = 65535;
                                break;
                            case 3:
                                j4 = ((byte) cS2) << 24;
                                j5 = 16777215;
                                break;
                            case 4:
                                j4 = ((long) ((byte) cS2)) << 32;
                                j5 = 4294967295L;
                                break;
                            case 5:
                                j4 = ((long) ((byte) cS2)) << 40;
                                j5 = 1099511627775L;
                                break;
                            case 6:
                                j4 = ((long) ((byte) cS2)) << 48;
                                j5 = 281474976710655L;
                                break;
                            case 7:
                                j4 = ((long) ((byte) cS2)) << 56;
                                j5 = 72057594037927935L;
                                break;
                            default:
                                continue;
                                i4++;
                                i5++;
                                break;
                        }
                        j6 = (j6 & j5) + j4;
                        i4++;
                        i5++;
                    }
                } else if (i5 == 0) {
                    i4 = this.A;
                    j6 = 0;
                } else {
                    this.C = i5;
                    this.B = i4;
                    i4++;
                }
                if (j6 == j) {
                    j6 = -3750763034362895579L;
                    i = 0;
                    while (true) {
                        bArr = this.w;
                        b3 = bArr[i4];
                        if (b3 == 92) {
                            this.f = true;
                            i2 = i4 + 1;
                            i3 = bArr[i2];
                            if (i3 != 117) {
                                if (i3 != 120) {
                                    cS = l(i3);
                                } else {
                                    byte b8 = bArr[i4 + 2];
                                    int i8 = i4 + 3;
                                    cS = xf2.R(b8, bArr[i8]);
                                    i2 = i8;
                                }
                                j3 = 1099511628211L;
                            } else {
                                byte b9 = bArr[i4 + 2];
                                byte b10 = bArr[i4 + 3];
                                j3 = 1099511628211L;
                                byte b11 = bArr[i4 + 4];
                                int i9 = i4 + 5;
                                cS = xf2.S(b9, b10, b11, bArr[i9]);
                                i2 = i9;
                            }
                            j6 = (((long) cS) ^ j6) * j3;
                            i4 = i2 + 1;
                        } else if (b3 == 34) {
                            this.C = i;
                            this.B = i4;
                            this.s = null;
                            i4++;
                        } else {
                            i4++;
                            if (b3 < 0) {
                                j2 = b3 & Command.INFO_MAX_PACKET_SIZE;
                            } else {
                                j2 = b3;
                            }
                            j6 = (j2 ^ j6) * 1099511628211L;
                        }
                        i++;
                    }
                }
                if (i4 == this.z) {
                    b = 26;
                } else {
                    b = this.w[i4];
                }
                while (b <= 32 && ((1 << b) & 4294981376L) != j) {
                    i4++;
                    b = this.w[i4];
                }
                if (b == 44) {
                    z = true;
                } else {
                    z = false;
                }
                this.e = z;
                if (z) {
                    i4++;
                    b2 = i4 != this.z ? this.w[i4] : (byte) 26;
                    while (b2 <= 32 && ((1 << b2) & 4294981376L) != j) {
                        i4++;
                        b2 = this.w[i4];
                    }
                    b = b2;
                }
                this.c = i4 + 1;
                this.d = (char) b;
                return j6;
            }
            j = 0;
            if (j6 == j) {
                j6 = -3750763034362895579L;
                i = 0;
                while (true) {
                    bArr = this.w;
                    b3 = bArr[i4];
                    if (b3 == 92) {
                        this.f = true;
                        i2 = i4 + 1;
                        i3 = bArr[i2];
                        if (i3 != 117) {
                            if (i3 != 120) {
                                cS = l(i3);
                            } else {
                                byte b12 = bArr[i4 + 2];
                                int i10 = i4 + 3;
                                cS = xf2.R(b12, bArr[i10]);
                                i2 = i10;
                            }
                            j3 = 1099511628211L;
                        } else {
                            byte b13 = bArr[i4 + 2];
                            byte b14 = bArr[i4 + 3];
                            j3 = 1099511628211L;
                            byte b15 = bArr[i4 + 4];
                            int i11 = i4 + 5;
                            cS = xf2.S(b13, b14, b15, bArr[i11]);
                            i2 = i11;
                        }
                        j6 = (((long) cS) ^ j6) * j3;
                        i4 = i2 + 1;
                    } else if (b3 == 34) {
                        this.C = i;
                        this.B = i4;
                        this.s = null;
                        i4++;
                    } else {
                        i4++;
                        if (b3 < 0) {
                            j2 = b3 & Command.INFO_MAX_PACKET_SIZE;
                        } else {
                            j2 = b3;
                        }
                        j6 = (j2 ^ j6) * 1099511628211L;
                    }
                    i++;
                }
            }
            if (i4 == this.z) {
                b = 26;
            } else {
                b = this.w[i4];
            }
            while (b <= 32) {
                i4++;
                b = this.w[i4];
            }
            if (b == 44) {
                z = true;
            } else {
                z = false;
            }
            this.e = z;
            if (z) {
                i4++;
                if (i4 != this.z) {
                }
                while (b2 <= 32) {
                    i4++;
                    b2 = this.w[i4];
                }
                b = b2;
            }
            this.c = i4 + 1;
            this.d = (char) b;
            return j6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x05da A[LOOP:4: B:99:0x05d8->B:100:0x05da, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:103:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:104:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:107:0x0605  */
    /* JADX WARN: Code duplicated, block: B:109:0x060b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0573  */
    /* JADX WARN: Code duplicated, block: B:78:0x0577  */
    /* JADX WARN: Code duplicated, block: B:80:0x0581  */
    /* JADX WARN: Code duplicated, block: B:82:0x0586 A[LOOP:3: B:81:0x0584->B:82:0x0586, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x0599  */
    /* JADX WARN: Code duplicated, block: B:87:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:90:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:92:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:96:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:98:0x05d5  */
    @Override // defpackage.dg2, defpackage.xf2
    public final String J1() {
        long j;
        int i;
        byte b;
        long j2;
        long j3;
        byte b2;
        long j4;
        long j5;
        long j6;
        long j7;
        byte b3;
        long j8;
        int length;
        ce2$d ce2_d;
        char[] cArr;
        int i2;
        BiFunction biFunction;
        String str;
        int length2;
        ce2$c ce2_c;
        char[] cArr2;
        int i3;
        BiFunction biFunction2;
        String str2;
        char c = this.d;
        if (c != '\"' && c != '\'') {
            if ((this.a.p & xf2$d.AllowUnQuotedFieldNames.mask) == 0 || !xf2.x0(c)) {
                return null;
            }
            return M1();
        }
        this.f = false;
        int i4 = this.c;
        this.A = i4;
        int i5 = 0;
        while (i4 < this.z) {
            byte[] bArr = this.w;
            byte b4 = bArr[i4];
            if (b4 == 92) {
                this.f = true;
                int i6 = i4 + 1;
                byte b5 = bArr[i6];
                if (b5 == 117) {
                    i6 = i4 + 5;
                } else if (b5 == 120) {
                    i6 = i4 + 3;
                }
                i4 = i6 + 1;
            } else {
                if (b4 == c) {
                    this.C = i5;
                    this.B = i4;
                    int i7 = i4 + 1;
                    byte b6 = bArr[i7];
                    while (b6 <= 32 && ((1 << b6) & 4294981376L) != 0) {
                        i7++;
                        b6 = this.w[i7];
                    }
                    if (b6 != 58) {
                        cg2.a("syntax error : ", i7);
                        return null;
                    }
                    i4 = i7 + 1;
                    if (i4 >= this.z) {
                        this.d = JSONLexer.EOI;
                        cg2.a("syntax error : ", i4);
                        return null;
                    }
                    byte b7 = this.w[i4];
                    while (b7 <= 32 && ((1 << b7) & 4294981376L) != 0) {
                        i4++;
                        b7 = this.w[i4];
                    }
                    this.c = i4 + 1;
                    this.d = (char) b7;
                    break;
                }
                i4++;
            }
            i5++;
        }
        int i8 = this.B;
        int i9 = this.A;
        if (i8 < i9) {
            cg2.a("syntax error : ", i4);
            return null;
        }
        if (!this.f) {
            int i10 = i8 - i9;
            switch (i10) {
                case 1:
                    return c55.e0(this.w[i9]);
                case 2:
                    byte[] bArr2 = this.w;
                    return c55.f0(bArr2[i9], bArr2[i9 + 1]);
                case 3:
                    j = -1;
                    byte[] bArr3 = this.w;
                    i = (bArr3[i9 + 2] << Command.INFO_FW_CHECKSUM) + ((bArr3[i9 + 1] & Command.INFO_MAX_PACKET_SIZE) << 8);
                    b = bArr3[i9];
                    j2 = i + (b & Command.INFO_MAX_PACKET_SIZE);
                    j4 = j2;
                    j5 = j;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr.length - 1);
                            ce2_c = ce2_cArr[length2];
                            if (ce2_c == null) {
                                cArr2 = new char[i10];
                                for (i3 = 0; i3 < i10; i3++) {
                                    cArr2[i3] = (char) (this.w[this.A + i3] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction2 = md2.w;
                                if (biFunction2 != null) {
                                    str2 = (String) biFunction2.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str2 = new String(cArr2);
                                }
                                String str3 = str2;
                                ce2.m[length2] = new ce2$c(str3, j4, j5);
                                return str3;
                            }
                            long j9 = j5;
                            if (ce2_c.b == j4 && ce2_c.c == j9) {
                                return ce2_c.a;
                            }
                        } else {
                            j8 = j4;
                            ce2$d[] ce2_dArr = ce2.l;
                            length = ((int) j8) & (ce2_dArr.length - 1);
                            ce2_d = ce2_dArr[length];
                            if (ce2_d == null) {
                                cArr = new char[i10];
                                for (i2 = 0; i2 < i10; i2++) {
                                    cArr[i2] = (char) (this.w[this.A + i2] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction = md2.w;
                                if (biFunction != null) {
                                    str = (String) biFunction.apply(cArr, Boolean.TRUE);
                                } else {
                                    str = new String(cArr);
                                }
                                ce2.l[length] = new ce2$d(str, j8);
                                return str;
                            }
                            if (ce2_d.b == j8) {
                                return ce2_d.a;
                            }
                        }
                    }
                    break;
                case 4:
                    j = -1;
                    byte[] bArr4 = this.w;
                    i = (bArr4[i9 + 3] << 24) + ((bArr4[i9 + 2] & Command.INFO_MAX_PACKET_SIZE) << 16) + ((bArr4[i9 + 1] & Command.INFO_MAX_PACKET_SIZE) << 8);
                    b = bArr4[i9];
                    j2 = i + (b & Command.INFO_MAX_PACKET_SIZE);
                    j4 = j2;
                    j5 = j;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr2 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr2.length - 1);
                            ce2_c = ce2_cArr2[length2];
                            if (ce2_c == null) {
                                cArr2 = new char[i10];
                                while (i3 < i10) {
                                    cArr2[i3] = (char) (this.w[this.A + i3] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction2 = md2.w;
                                if (biFunction2 != null) {
                                    str2 = (String) biFunction2.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str2 = new String(cArr2);
                                }
                                String str4 = str2;
                                ce2.m[length2] = new ce2$c(str4, j4, j5);
                                return str4;
                            }
                            long j10 = j5;
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            j8 = j4;
                            ce2$d[] ce2_dArr2 = ce2.l;
                            length = ((int) j8) & (ce2_dArr2.length - 1);
                            ce2_d = ce2_dArr2[length];
                            if (ce2_d == null) {
                                cArr = new char[i10];
                                while (i2 < i10) {
                                    cArr[i2] = (char) (this.w[this.A + i2] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction = md2.w;
                                if (biFunction != null) {
                                    str = (String) biFunction.apply(cArr, Boolean.TRUE);
                                } else {
                                    str = new String(cArr);
                                }
                                ce2.l[length] = new ce2$d(str, j8);
                                return str;
                            }
                            if (ce2_d.b == j8) {
                                return ce2_d.a;
                            }
                        }
                    }
                    break;
                case 5:
                    j = -1;
                    byte[] bArr5 = this.w;
                    j3 = (((long) bArr5[i9 + 4]) << 32) + ((((long) bArr5[i9 + 3]) & 255) << 24) + ((((long) bArr5[i9 + 2]) & 255) << 16) + ((((long) bArr5[i9 + 1]) & 255) << 8);
                    b2 = bArr5[i9];
                    j2 = j3 + (((long) b2) & 255);
                    j4 = j2;
                    j5 = j;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr3 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr3.length - 1);
                            ce2_c = ce2_cArr3[length2];
                            if (ce2_c == null) {
                                cArr2 = new char[i10];
                                while (i3 < i10) {
                                    cArr2[i3] = (char) (this.w[this.A + i3] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction2 = md2.w;
                                if (biFunction2 != null) {
                                    str2 = (String) biFunction2.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str2 = new String(cArr2);
                                }
                                String str5 = str2;
                                ce2.m[length2] = new ce2$c(str5, j4, j5);
                                return str5;
                            }
                            long j11 = j5;
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            j8 = j4;
                            ce2$d[] ce2_dArr3 = ce2.l;
                            length = ((int) j8) & (ce2_dArr3.length - 1);
                            ce2_d = ce2_dArr3[length];
                            if (ce2_d == null) {
                                cArr = new char[i10];
                                while (i2 < i10) {
                                    cArr[i2] = (char) (this.w[this.A + i2] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction = md2.w;
                                if (biFunction != null) {
                                    str = (String) biFunction.apply(cArr, Boolean.TRUE);
                                } else {
                                    str = new String(cArr);
                                }
                                ce2.l[length] = new ce2$d(str, j8);
                                return str;
                            }
                            if (ce2_d.b == j8) {
                                return ce2_d.a;
                            }
                        }
                    }
                    break;
                case 6:
                    j = -1;
                    byte[] bArr6 = this.w;
                    j3 = (((long) bArr6[i9 + 5]) << 40) + ((((long) bArr6[i9 + 4]) & 255) << 32) + ((((long) bArr6[i9 + 3]) & 255) << 24) + ((((long) bArr6[i9 + 2]) & 255) << 16) + ((((long) bArr6[i9 + 1]) & 255) << 8);
                    b2 = bArr6[i9];
                    j2 = j3 + (((long) b2) & 255);
                    j4 = j2;
                    j5 = j;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr4 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr4.length - 1);
                            ce2_c = ce2_cArr4[length2];
                            if (ce2_c == null) {
                                cArr2 = new char[i10];
                                while (i3 < i10) {
                                    cArr2[i3] = (char) (this.w[this.A + i3] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction2 = md2.w;
                                if (biFunction2 != null) {
                                    str2 = (String) biFunction2.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str2 = new String(cArr2);
                                }
                                String str6 = str2;
                                ce2.m[length2] = new ce2$c(str6, j4, j5);
                                return str6;
                            }
                            long j12 = j5;
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            j8 = j4;
                            ce2$d[] ce2_dArr4 = ce2.l;
                            length = ((int) j8) & (ce2_dArr4.length - 1);
                            ce2_d = ce2_dArr4[length];
                            if (ce2_d == null) {
                                cArr = new char[i10];
                                while (i2 < i10) {
                                    cArr[i2] = (char) (this.w[this.A + i2] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction = md2.w;
                                if (biFunction != null) {
                                    str = (String) biFunction.apply(cArr, Boolean.TRUE);
                                } else {
                                    str = new String(cArr);
                                }
                                ce2.l[length] = new ce2$d(str, j8);
                                return str;
                            }
                            if (ce2_d.b == j8) {
                                return ce2_d.a;
                            }
                        }
                    }
                    break;
                case 7:
                    j = -1;
                    byte[] bArr7 = this.w;
                    j3 = (((long) bArr7[i9 + 6]) << 48) + ((((long) bArr7[i9 + 5]) & 255) << 40) + ((((long) bArr7[i9 + 4]) & 255) << 32) + ((((long) bArr7[i9 + 3]) & 255) << 24) + ((((long) bArr7[i9 + 2]) & 255) << 16) + ((((long) bArr7[i9 + 1]) & 255) << 8);
                    b2 = bArr7[i9];
                    j2 = j3 + (((long) b2) & 255);
                    j4 = j2;
                    j5 = j;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr5 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr5.length - 1);
                            ce2_c = ce2_cArr5[length2];
                            if (ce2_c == null) {
                                cArr2 = new char[i10];
                                while (i3 < i10) {
                                    cArr2[i3] = (char) (this.w[this.A + i3] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction2 = md2.w;
                                if (biFunction2 != null) {
                                    str2 = (String) biFunction2.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str2 = new String(cArr2);
                                }
                                String str7 = str2;
                                ce2.m[length2] = new ce2$c(str7, j4, j5);
                                return str7;
                            }
                            long j13 = j5;
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            j8 = j4;
                            ce2$d[] ce2_dArr5 = ce2.l;
                            length = ((int) j8) & (ce2_dArr5.length - 1);
                            ce2_d = ce2_dArr5[length];
                            if (ce2_d == null) {
                                cArr = new char[i10];
                                while (i2 < i10) {
                                    cArr[i2] = (char) (this.w[this.A + i2] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction = md2.w;
                                if (biFunction != null) {
                                    str = (String) biFunction.apply(cArr, Boolean.TRUE);
                                } else {
                                    str = new String(cArr);
                                }
                                ce2.l[length] = new ce2$d(str, j8);
                                return str;
                            }
                            if (ce2_d.b == j8) {
                                return ce2_d.a;
                            }
                        }
                    }
                    break;
                case 8:
                    j = -1;
                    byte[] bArr8 = this.w;
                    j3 = (((long) bArr8[i9 + 7]) << 56) + ((((long) bArr8[i9 + 6]) & 255) << 48) + ((((long) bArr8[i9 + 5]) & 255) << 40) + ((((long) bArr8[i9 + 4]) & 255) << 32) + ((((long) bArr8[i9 + 3]) & 255) << 24) + ((((long) bArr8[i9 + 2]) & 255) << 16) + ((((long) bArr8[i9 + 1]) & 255) << 8);
                    b2 = bArr8[i9];
                    j2 = j3 + (((long) b2) & 255);
                    j4 = j2;
                    j5 = j;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr6 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr6.length - 1);
                            ce2_c = ce2_cArr6[length2];
                            if (ce2_c == null) {
                                cArr2 = new char[i10];
                                while (i3 < i10) {
                                    cArr2[i3] = (char) (this.w[this.A + i3] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction2 = md2.w;
                                if (biFunction2 != null) {
                                    str2 = (String) biFunction2.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str2 = new String(cArr2);
                                }
                                String str8 = str2;
                                ce2.m[length2] = new ce2$c(str8, j4, j5);
                                return str8;
                            }
                            long j14 = j5;
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            j8 = j4;
                            ce2$d[] ce2_dArr6 = ce2.l;
                            length = ((int) j8) & (ce2_dArr6.length - 1);
                            ce2_d = ce2_dArr6[length];
                            if (ce2_d == null) {
                                cArr = new char[i10];
                                while (i2 < i10) {
                                    cArr[i2] = (char) (this.w[this.A + i2] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction = md2.w;
                                if (biFunction != null) {
                                    str = (String) biFunction.apply(cArr, Boolean.TRUE);
                                } else {
                                    str = new String(cArr);
                                }
                                ce2.l[length] = new ce2$d(str, j8);
                                return str;
                            }
                            if (ce2_d.b == j8) {
                                return ce2_d.a;
                            }
                        }
                    }
                    break;
                case 9:
                    j = -1;
                    byte[] bArr9 = this.w;
                    j6 = bArr9[i9];
                    j7 = (((long) bArr9[i9 + 8]) << 56) + ((((long) bArr9[i9 + 7]) & 255) << 48) + ((((long) bArr9[i9 + 6]) & 255) << 40) + ((((long) bArr9[i9 + 5]) & 255) << 32) + ((((long) bArr9[i9 + 4]) & 255) << 24) + ((((long) bArr9[i9 + 3]) & 255) << 16) + ((((long) bArr9[i9 + 2]) & 255) << 8);
                    b3 = bArr9[i9 + 1];
                    j5 = j7 + (((long) b3) & 255);
                    j4 = j6;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr7 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr7.length - 1);
                            ce2_c = ce2_cArr7[length2];
                            if (ce2_c == null) {
                                cArr2 = new char[i10];
                                while (i3 < i10) {
                                    cArr2[i3] = (char) (this.w[this.A + i3] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction2 = md2.w;
                                if (biFunction2 != null) {
                                    str2 = (String) biFunction2.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str2 = new String(cArr2);
                                }
                                String str9 = str2;
                                ce2.m[length2] = new ce2$c(str9, j4, j5);
                                return str9;
                            }
                            long j15 = j5;
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            j8 = j4;
                            ce2$d[] ce2_dArr7 = ce2.l;
                            length = ((int) j8) & (ce2_dArr7.length - 1);
                            ce2_d = ce2_dArr7[length];
                            if (ce2_d == null) {
                                cArr = new char[i10];
                                while (i2 < i10) {
                                    cArr[i2] = (char) (this.w[this.A + i2] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction = md2.w;
                                if (biFunction != null) {
                                    str = (String) biFunction.apply(cArr, Boolean.TRUE);
                                } else {
                                    str = new String(cArr);
                                }
                                ce2.l[length] = new ce2$d(str, j8);
                                return str;
                            }
                            if (ce2_d.b == j8) {
                                return ce2_d.a;
                            }
                        }
                    }
                    break;
                case 10:
                    j = -1;
                    byte[] bArr10 = this.w;
                    j6 = (bArr10[i9 + 1] << 8) + bArr10[i9];
                    j7 = (((long) bArr10[i9 + 9]) << 56) + ((((long) bArr10[i9 + 8]) & 255) << 48) + ((((long) bArr10[i9 + 7]) & 255) << 40) + ((((long) bArr10[i9 + 6]) & 255) << 32) + ((((long) bArr10[i9 + 5]) & 255) << 24) + ((((long) bArr10[i9 + 4]) & 255) << 16) + ((((long) bArr10[i9 + 3]) & 255) << 8);
                    b3 = bArr10[i9 + 2];
                    j5 = j7 + (((long) b3) & 255);
                    j4 = j6;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr8 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr8.length - 1);
                            ce2_c = ce2_cArr8[length2];
                            if (ce2_c == null) {
                                cArr2 = new char[i10];
                                while (i3 < i10) {
                                    cArr2[i3] = (char) (this.w[this.A + i3] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction2 = md2.w;
                                if (biFunction2 != null) {
                                    str2 = (String) biFunction2.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str2 = new String(cArr2);
                                }
                                String str10 = str2;
                                ce2.m[length2] = new ce2$c(str10, j4, j5);
                                return str10;
                            }
                            long j16 = j5;
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            j8 = j4;
                            ce2$d[] ce2_dArr8 = ce2.l;
                            length = ((int) j8) & (ce2_dArr8.length - 1);
                            ce2_d = ce2_dArr8[length];
                            if (ce2_d == null) {
                                cArr = new char[i10];
                                while (i2 < i10) {
                                    cArr[i2] = (char) (this.w[this.A + i2] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction = md2.w;
                                if (biFunction != null) {
                                    str = (String) biFunction.apply(cArr, Boolean.TRUE);
                                } else {
                                    str = new String(cArr);
                                }
                                ce2.l[length] = new ce2$d(str, j8);
                                return str;
                            }
                            if (ce2_d.b == j8) {
                                return ce2_d.a;
                            }
                        }
                    }
                    break;
                case 11:
                    j = -1;
                    byte[] bArr11 = this.w;
                    j6 = (bArr11[i9 + 2] << Command.INFO_FW_CHECKSUM) + (bArr11[i9 + 1] << 8) + bArr11[i9];
                    j7 = (((long) bArr11[i9 + 10]) << 56) + ((((long) bArr11[i9 + 9]) & 255) << 48) + ((((long) bArr11[i9 + 8]) & 255) << 40) + ((((long) bArr11[i9 + 7]) & 255) << 32) + ((((long) bArr11[i9 + 6]) & 255) << 24) + ((((long) bArr11[i9 + 5]) & 255) << 16) + ((((long) bArr11[i9 + 4]) & 255) << 8);
                    b3 = bArr11[i9 + 3];
                    j5 = j7 + (((long) b3) & 255);
                    j4 = j6;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr9 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr9.length - 1);
                            ce2_c = ce2_cArr9[length2];
                            if (ce2_c == null) {
                                cArr2 = new char[i10];
                                while (i3 < i10) {
                                    cArr2[i3] = (char) (this.w[this.A + i3] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction2 = md2.w;
                                if (biFunction2 != null) {
                                    str2 = (String) biFunction2.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str2 = new String(cArr2);
                                }
                                String str11 = str2;
                                ce2.m[length2] = new ce2$c(str11, j4, j5);
                                return str11;
                            }
                            long j17 = j5;
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            j8 = j4;
                            ce2$d[] ce2_dArr9 = ce2.l;
                            length = ((int) j8) & (ce2_dArr9.length - 1);
                            ce2_d = ce2_dArr9[length];
                            if (ce2_d == null) {
                                cArr = new char[i10];
                                while (i2 < i10) {
                                    cArr[i2] = (char) (this.w[this.A + i2] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction = md2.w;
                                if (biFunction != null) {
                                    str = (String) biFunction.apply(cArr, Boolean.TRUE);
                                } else {
                                    str = new String(cArr);
                                }
                                ce2.l[length] = new ce2$d(str, j8);
                                return str;
                            }
                            if (ce2_d.b == j8) {
                                return ce2_d.a;
                            }
                        }
                    }
                    break;
                case 12:
                    j = -1;
                    byte[] bArr12 = this.w;
                    j6 = (bArr12[i9 + 3] << 24) + (bArr12[i9 + 2] << Command.INFO_FW_CHECKSUM) + (bArr12[i9 + 1] << 8) + bArr12[i9];
                    j7 = (((long) bArr12[i9 + 11]) << 56) + ((((long) bArr12[i9 + 10]) & 255) << 48) + ((((long) bArr12[i9 + 9]) & 255) << 40) + ((((long) bArr12[i9 + 8]) & 255) << 32) + ((((long) bArr12[i9 + 7]) & 255) << 24) + ((((long) bArr12[i9 + 6]) & 255) << 16) + ((((long) bArr12[i9 + 5]) & 255) << 8);
                    b3 = bArr12[i9 + 4];
                    j5 = j7 + (((long) b3) & 255);
                    j4 = j6;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr10 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr10.length - 1);
                            ce2_c = ce2_cArr10[length2];
                            if (ce2_c == null) {
                                cArr2 = new char[i10];
                                while (i3 < i10) {
                                    cArr2[i3] = (char) (this.w[this.A + i3] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction2 = md2.w;
                                if (biFunction2 != null) {
                                    str2 = (String) biFunction2.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str2 = new String(cArr2);
                                }
                                String str12 = str2;
                                ce2.m[length2] = new ce2$c(str12, j4, j5);
                                return str12;
                            }
                            long j18 = j5;
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            j8 = j4;
                            ce2$d[] ce2_dArr10 = ce2.l;
                            length = ((int) j8) & (ce2_dArr10.length - 1);
                            ce2_d = ce2_dArr10[length];
                            if (ce2_d == null) {
                                cArr = new char[i10];
                                while (i2 < i10) {
                                    cArr[i2] = (char) (this.w[this.A + i2] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction = md2.w;
                                if (biFunction != null) {
                                    str = (String) biFunction.apply(cArr, Boolean.TRUE);
                                } else {
                                    str = new String(cArr);
                                }
                                ce2.l[length] = new ce2$d(str, j8);
                                return str;
                            }
                            if (ce2_d.b == j8) {
                                return ce2_d.a;
                            }
                        }
                    }
                    break;
                case 13:
                    j = -1;
                    byte[] bArr13 = this.w;
                    j6 = (((long) bArr13[i9 + 4]) << 32) + (((long) bArr13[i9 + 3]) << 24) + (((long) bArr13[i9 + 2]) << 16) + (((long) bArr13[i9 + 1]) << 8) + ((long) bArr13[i9]);
                    j7 = (((long) bArr13[i9 + 12]) << 56) + ((((long) bArr13[i9 + 11]) & 255) << 48) + ((((long) bArr13[i9 + 10]) & 255) << 40) + ((((long) bArr13[i9 + 9]) & 255) << 32) + ((((long) bArr13[i9 + 8]) & 255) << 24) + ((((long) bArr13[i9 + 7]) & 255) << 16) + ((((long) bArr13[i9 + 6]) & 255) << 8);
                    b3 = bArr13[i9 + 5];
                    j5 = j7 + (((long) b3) & 255);
                    j4 = j6;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr11 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr11.length - 1);
                            ce2_c = ce2_cArr11[length2];
                            if (ce2_c == null) {
                                cArr2 = new char[i10];
                                while (i3 < i10) {
                                    cArr2[i3] = (char) (this.w[this.A + i3] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction2 = md2.w;
                                if (biFunction2 != null) {
                                    str2 = (String) biFunction2.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str2 = new String(cArr2);
                                }
                                String str13 = str2;
                                ce2.m[length2] = new ce2$c(str13, j4, j5);
                                return str13;
                            }
                            long j19 = j5;
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            j8 = j4;
                            ce2$d[] ce2_dArr11 = ce2.l;
                            length = ((int) j8) & (ce2_dArr11.length - 1);
                            ce2_d = ce2_dArr11[length];
                            if (ce2_d == null) {
                                cArr = new char[i10];
                                while (i2 < i10) {
                                    cArr[i2] = (char) (this.w[this.A + i2] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction = md2.w;
                                if (biFunction != null) {
                                    str = (String) biFunction.apply(cArr, Boolean.TRUE);
                                } else {
                                    str = new String(cArr);
                                }
                                ce2.l[length] = new ce2$d(str, j8);
                                return str;
                            }
                            if (ce2_d.b == j8) {
                                return ce2_d.a;
                            }
                        }
                    }
                    break;
                case 14:
                    j = -1;
                    byte[] bArr14 = this.w;
                    j6 = (((long) bArr14[i9 + 5]) << 40) + ((((long) bArr14[i9 + 4]) & 255) << 32) + ((((long) bArr14[i9 + 3]) & 255) << 24) + ((((long) bArr14[i9 + 2]) & 255) << 16) + ((((long) bArr14[i9 + 1]) & 255) << 8) + (((long) bArr14[i9]) & 255);
                    j7 = (((long) bArr14[i9 + 13]) << 56) + ((((long) bArr14[i9 + 12]) & 255) << 48) + ((((long) bArr14[i9 + 11]) & 255) << 40) + ((((long) bArr14[i9 + 10]) & 255) << 32) + ((((long) bArr14[i9 + 9]) & 255) << 24) + ((((long) bArr14[i9 + 8]) & 255) << 16) + ((((long) bArr14[i9 + 7]) & 255) << 8);
                    b3 = bArr14[i9 + 6];
                    j5 = j7 + (((long) b3) & 255);
                    j4 = j6;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr12 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr12.length - 1);
                            ce2_c = ce2_cArr12[length2];
                            if (ce2_c == null) {
                                cArr2 = new char[i10];
                                while (i3 < i10) {
                                    cArr2[i3] = (char) (this.w[this.A + i3] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction2 = md2.w;
                                if (biFunction2 != null) {
                                    str2 = (String) biFunction2.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str2 = new String(cArr2);
                                }
                                String str14 = str2;
                                ce2.m[length2] = new ce2$c(str14, j4, j5);
                                return str14;
                            }
                            long j110 = j5;
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            j8 = j4;
                            ce2$d[] ce2_dArr12 = ce2.l;
                            length = ((int) j8) & (ce2_dArr12.length - 1);
                            ce2_d = ce2_dArr12[length];
                            if (ce2_d == null) {
                                cArr = new char[i10];
                                while (i2 < i10) {
                                    cArr[i2] = (char) (this.w[this.A + i2] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction = md2.w;
                                if (biFunction != null) {
                                    str = (String) biFunction.apply(cArr, Boolean.TRUE);
                                } else {
                                    str = new String(cArr);
                                }
                                ce2.l[length] = new ce2$d(str, j8);
                                return str;
                            }
                            if (ce2_d.b == j8) {
                                return ce2_d.a;
                            }
                        }
                    }
                    break;
                case 15:
                    j = -1;
                    byte[] bArr15 = this.w;
                    j6 = (((long) bArr15[i9 + 6]) << 48) + ((((long) bArr15[i9 + 5]) & 255) << 40) + ((((long) bArr15[i9 + 4]) & 255) << 32) + ((((long) bArr15[i9 + 3]) & 255) << 24) + ((((long) bArr15[i9 + 2]) & 255) << 16) + ((((long) bArr15[i9 + 1]) & 255) << 8) + (((long) bArr15[i9]) & 255);
                    j7 = (((long) bArr15[i9 + 14]) << 56) + ((((long) bArr15[i9 + 13]) & 255) << 48) + ((((long) bArr15[i9 + 12]) & 255) << 40) + ((((long) bArr15[i9 + 11]) & 255) << 32) + ((((long) bArr15[i9 + 10]) & 255) << 24) + ((((long) bArr15[i9 + 9]) & 255) << 16) + ((((long) bArr15[i9 + 8]) & 255) << 8);
                    b3 = bArr15[i9 + 7];
                    j5 = j7 + (((long) b3) & 255);
                    j4 = j6;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr13 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr13.length - 1);
                            ce2_c = ce2_cArr13[length2];
                            if (ce2_c == null) {
                                cArr2 = new char[i10];
                                while (i3 < i10) {
                                    cArr2[i3] = (char) (this.w[this.A + i3] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction2 = md2.w;
                                if (biFunction2 != null) {
                                    str2 = (String) biFunction2.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str2 = new String(cArr2);
                                }
                                String str15 = str2;
                                ce2.m[length2] = new ce2$c(str15, j4, j5);
                                return str15;
                            }
                            long j111 = j5;
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            j8 = j4;
                            ce2$d[] ce2_dArr13 = ce2.l;
                            length = ((int) j8) & (ce2_dArr13.length - 1);
                            ce2_d = ce2_dArr13[length];
                            if (ce2_d == null) {
                                cArr = new char[i10];
                                while (i2 < i10) {
                                    cArr[i2] = (char) (this.w[this.A + i2] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction = md2.w;
                                if (biFunction != null) {
                                    str = (String) biFunction.apply(cArr, Boolean.TRUE);
                                } else {
                                    str = new String(cArr);
                                }
                                ce2.l[length] = new ce2$d(str, j8);
                                return str;
                            }
                            if (ce2_d.b == j8) {
                                return ce2_d.a;
                            }
                        }
                    }
                    break;
                case 16:
                    byte[] bArr16 = this.w;
                    j = -1;
                    j6 = (((long) bArr16[i9 + 7]) << 56) + ((((long) bArr16[i9 + 6]) & 255) << 48) + ((((long) bArr16[i9 + 5]) & 255) << 40) + ((((long) bArr16[i9 + 4]) & 255) << 32) + ((((long) bArr16[i9 + 3]) & 255) << 24) + ((((long) bArr16[i9 + 2]) & 255) << 16) + ((((long) bArr16[i9 + 1]) & 255) << 8) + (((long) bArr16[i9]) & 255);
                    j7 = (((long) bArr16[i9 + 15]) << 56) + ((((long) bArr16[i9 + 14]) & 255) << 48) + ((((long) bArr16[i9 + 13]) & 255) << 40) + ((((long) bArr16[i9 + 12]) & 255) << 32) + ((((long) bArr16[i9 + 11]) & 255) << 24) + ((((long) bArr16[i9 + 10]) & 255) << 16) + ((((long) bArr16[i9 + 9]) & 255) << 8);
                    b3 = bArr16[i9 + 8];
                    j5 = j7 + (((long) b3) & 255);
                    j4 = j6;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr14 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr14.length - 1);
                            ce2_c = ce2_cArr14[length2];
                            if (ce2_c == null) {
                                cArr2 = new char[i10];
                                while (i3 < i10) {
                                    cArr2[i3] = (char) (this.w[this.A + i3] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction2 = md2.w;
                                if (biFunction2 != null) {
                                    str2 = (String) biFunction2.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str2 = new String(cArr2);
                                }
                                String str16 = str2;
                                ce2.m[length2] = new ce2$c(str16, j4, j5);
                                return str16;
                            }
                            long j112 = j5;
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            j8 = j4;
                            ce2$d[] ce2_dArr14 = ce2.l;
                            length = ((int) j8) & (ce2_dArr14.length - 1);
                            ce2_d = ce2_dArr14[length];
                            if (ce2_d == null) {
                                cArr = new char[i10];
                                while (i2 < i10) {
                                    cArr[i2] = (char) (this.w[this.A + i2] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction = md2.w;
                                if (biFunction != null) {
                                    str = (String) biFunction.apply(cArr, Boolean.TRUE);
                                } else {
                                    str = new String(cArr);
                                }
                                ce2.l[length] = new ce2$d(str, j8);
                                return str;
                            }
                            if (ce2_d.b == j8) {
                                return ce2_d.a;
                            }
                        }
                    }
                    break;
                default:
                    j5 = -1;
                    j = -1;
                    j4 = -1;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr15 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr15.length - 1);
                            ce2_c = ce2_cArr15[length2];
                            if (ce2_c == null) {
                                cArr2 = new char[i10];
                                while (i3 < i10) {
                                    cArr2[i3] = (char) (this.w[this.A + i3] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction2 = md2.w;
                                if (biFunction2 != null) {
                                    str2 = (String) biFunction2.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str2 = new String(cArr2);
                                }
                                String str17 = str2;
                                ce2.m[length2] = new ce2$c(str17, j4, j5);
                                return str17;
                            }
                            long j113 = j5;
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            j8 = j4;
                            ce2$d[] ce2_dArr15 = ce2.l;
                            length = ((int) j8) & (ce2_dArr15.length - 1);
                            ce2_d = ce2_dArr15[length];
                            if (ce2_d == null) {
                                cArr = new char[i10];
                                while (i2 < i10) {
                                    cArr[i2] = (char) (this.w[this.A + i2] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                biFunction = md2.w;
                                if (biFunction != null) {
                                    str = (String) biFunction.apply(cArr, Boolean.TRUE);
                                } else {
                                    str = new String(cArr);
                                }
                                ce2.l[length] = new ce2$d(str, j8);
                                return str;
                            }
                            if (ce2_d.b == j8) {
                                return ce2_d.a;
                            }
                        }
                    }
                    break;
            }
        }
        return c0();
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0219  */
    /* JADX WARN: Code duplicated, block: B:112:0x021e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0224  */
    /* JADX WARN: Code duplicated, block: B:116:0x0228  */
    /* JADX WARN: Code duplicated, block: B:117:0x0230  */
    /* JADX WARN: Code duplicated, block: B:119:0x0234  */
    /* JADX WARN: Code duplicated, block: B:121:0x023d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x023f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0249  */
    /* JADX WARN: Code duplicated, block: B:125:0x0256  */
    /* JADX WARN: Code duplicated, block: B:127:0x026d  */
    /* JADX WARN: Code duplicated, block: B:149:0x02db  */
    /* JADX WARN: Code duplicated, block: B:152:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:154:0x02f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:157:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:159:0x0311  */
    /* JADX WARN: Code duplicated, block: B:161:0x0330  */
    /* JADX WARN: Code duplicated, block: B:166:0x0347  */
    /* JADX WARN: Code duplicated, block: B:168:0x034d  */
    /* JADX WARN: Code duplicated, block: B:171:0x035b  */
    /* JADX WARN: Code duplicated, block: B:174:0x0360  */
    /* JADX WARN: Code duplicated, block: B:177:0x036b  */
    /* JADX WARN: Code duplicated, block: B:179:0x0370  */
    /* JADX WARN: Code duplicated, block: B:184:0x0386  */
    /* JADX WARN: Code duplicated, block: B:186:0x039c  */
    /* JADX WARN: Code duplicated, block: B:191:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x02d2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x0334 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:184:0x0386, please report this as an issue */
    @Override // defpackage.dg2, defpackage.xf2
    public final long K1() {
        char c;
        char c2;
        byte b;
        long jB3;
        byte b2;
        int i;
        byte b3;
        byte b4;
        int i2;
        char c3;
        int i3;
        int i4;
        char cS;
        char cL;
        int i5;
        char cS2;
        long j;
        long j2;
        int i6;
        int i7;
        String strC0;
        byte[] bArr = this.w;
        char c4 = this.d;
        if (c4 != '\"' && c4 != '\'') {
            if ((this.a.p & xf2$d.AllowUnQuotedFieldNames.mask) != 0 && xf2.x0(c4)) {
                return L1();
            }
            if (this.d == '}' || B0()) {
                return -1L;
            }
            he2.a(s0((this.d != '[' || this.A <= 0 || (strC0 = c0()) == null) ? "illegal fieldName input" + this.d : "illegal fieldName input " + this.d + ", previous fieldName " + strC0));
            return 0L;
        }
        this.s = null;
        this.f = false;
        int i8 = this.c;
        this.A = i8;
        int i9 = i8 + 9;
        if (i9 < this.z) {
            char c5 = bArr[i8];
            if (c5 == c4) {
                jB3 = 0;
                c = '0';
                c2 = '(';
            } else {
                int i10 = i8 + 1;
                c = '0';
                char c6 = bArr[i10];
                if (c6 != c4 || c5 == 0 || c5 == '\\') {
                    c2 = '(';
                    int i11 = i8 + 2;
                    char c7 = bArr[i11];
                    if (c7 != c4 || c6 == 0 || c5 == '\\' || c6 == '\\') {
                        int i12 = i8 + 3;
                        char c8 = bArr[i12];
                        if (c8 != c4 || c7 == 0 || c5 == '\\' || c6 == '\\' || c7 == '\\') {
                            int i13 = i8 + 4;
                            char c9 = bArr[i13];
                            if (c9 != c4 || c8 == 0 || c5 == '\\' || c6 == '\\' || c7 == '\\' || c8 == '\\') {
                                int i14 = i8 + 5;
                                b = 32;
                                char c10 = bArr[i14];
                                if (c10 != c4 || c9 == 0 || c5 == '\\' || c6 == '\\' || c7 == '\\' || c8 == '\\' || c9 == '\\') {
                                    int i15 = i8 + 6;
                                    char c11 = bArr[i15];
                                    if (c11 != c4 || c10 == 0 || c5 == '\\' || c6 == '\\' || c7 == '\\' || c8 == '\\' || c9 == '\\' || c10 == '\\') {
                                        int i16 = i8 + 7;
                                        char c12 = bArr[i16];
                                        if (c12 != c4 || c11 == 0 || c5 == '\\' || c6 == '\\' || c7 == '\\' || c8 == '\\' || c9 == '\\' || c10 == '\\' || c11 == '\\') {
                                            int i17 = i8 + 8;
                                            if (bArr[i17] == c4 && c12 != 0 && c5 != '\\' && c6 != '\\' && c7 != '\\' && c8 != '\\' && c9 != '\\' && c10 != '\\' && c11 != '\\' && c12 != '\\') {
                                                jB3 = b3(bArr, i8);
                                                this.C = 8;
                                                this.B = i17;
                                                i8 = i9;
                                            }
                                        } else {
                                            jB3 = (((long) c11) << 48) + ((((long) c10) & 255) << 40) + ((((long) c9) & 255) << 32) + ((((long) c8) & 255) << 24) + ((((long) c7) & 255) << 16) + ((((long) c6) & 255) << 8) + (((long) c5) & 255);
                                            this.C = 7;
                                            this.B = i16;
                                            i8 += 8;
                                        }
                                    } else {
                                        jB3 = (((long) c10) << 40) + ((((long) c9) & 255) << 32) + ((((long) c8) & 255) << 24) + ((((long) c7) & 255) << 16) + ((((long) c6) & 255) << 8) + (((long) c5) & 255);
                                        this.C = 6;
                                        this.B = i15;
                                        i8 += 7;
                                    }
                                } else {
                                    jB3 = (((long) c9) << 32) + ((((long) c8) & 255) << 24) + ((((long) c7) & 255) << 16) + ((((long) c6) & 255) << 8) + (((long) c5) & 255);
                                    this.C = 5;
                                    this.B = i14;
                                    i8 += 6;
                                }
                            } else {
                                jB3 = (c8 << 24) + ((c7 & 255) << 16) + ((c6 & 255) << 8) + (c5 & 255);
                                this.C = 4;
                                this.B = i13;
                                i8 += 5;
                            }
                        } else {
                            jB3 = (c7 << 16) + ((c6 & 255) << 8) + (c5 & 255);
                            this.C = 3;
                            this.B = i12;
                            i8 += 4;
                        }
                        if (jB3 == 0) {
                            i5 = 0;
                            while (i8 < this.z) {
                                cS2 = bArr[i8];
                                if (cS2 != c4) {
                                    if (cS2 == '\\') {
                                        this.f = true;
                                        i6 = i8 + 1;
                                        i7 = bArr[i6];
                                        if (i7 == 117) {
                                            byte b5 = bArr[i8 + 2];
                                            byte b6 = bArr[i8 + 3];
                                            byte b7 = bArr[i8 + 4];
                                            i8 += 5;
                                            cS2 = xf2.S(b5, b6, b7, bArr[i8]);
                                        } else if (i7 != 120) {
                                            cS2 = l(i7);
                                            i8 = i6;
                                        } else {
                                            byte b8 = bArr[i8 + 2];
                                            i8 += 3;
                                            cS2 = xf2.R(b8, bArr[i8]);
                                        }
                                    }
                                    if (cS2 <= 255 || i5 >= 8 || (i5 == 0 && cS2 == 0)) {
                                        i8 = this.A;
                                        jB3 = 0;
                                    } else {
                                        switch (i5) {
                                            case 0:
                                                jB3 = (byte) cS2;
                                                break;
                                            case 1:
                                                jB3 = ((long) (((byte) cS2) << 8)) + (jB3 & 255);
                                                break;
                                            case 2:
                                                j = ((byte) cS2) << Command.INFO_FW_CHECKSUM;
                                                j2 = 65535;
                                                jB3 = j + (jB3 & j2);
                                                break;
                                            case 3:
                                                j = ((byte) cS2) << 24;
                                                j2 = 16777215;
                                                jB3 = j + (jB3 & j2);
                                                break;
                                            case 4:
                                                j = ((long) ((byte) cS2)) << b;
                                                j2 = 4294967295L;
                                                jB3 = j + (jB3 & j2);
                                                break;
                                            case 5:
                                                j = ((long) ((byte) cS2)) << c2;
                                                j2 = 1099511627775L;
                                                jB3 = j + (jB3 & j2);
                                                break;
                                            case 6:
                                                j = ((long) ((byte) cS2)) << c;
                                                j2 = 281474976710655L;
                                                jB3 = j + (jB3 & j2);
                                                break;
                                            case 7:
                                                j = ((long) ((byte) cS2)) << 56;
                                                j2 = 72057594037927935L;
                                                jB3 = j + (jB3 & j2);
                                                break;
                                            default:
                                                break;
                                        }
                                        i8++;
                                        i5++;
                                    }
                                } else if (i5 == 0) {
                                    i8 = this.A;
                                } else {
                                    this.C = i5;
                                    this.B = i8;
                                    i8++;
                                }
                            }
                        }
                        if (jB3 == 0) {
                            jB3 = -3750763034362895579L;
                            i2 = 0;
                            while (true) {
                                c3 = bArr[i8];
                                if (c3 == '\\') {
                                    this.f = true;
                                    int i18 = i8 + 1;
                                    i3 = bArr[i18];
                                    if (i3 != 117) {
                                        if (i3 != 120) {
                                            cL = l(i3);
                                        } else {
                                            byte b9 = bArr[i8 + 2];
                                            i4 = i8 + 3;
                                            cS = xf2.R(b9, bArr[i4]);
                                        }
                                        jB3 = (jB3 ^ ((long) cL)) * 1099511628211L;
                                        i8 = i18 + 1;
                                    } else {
                                        byte b10 = bArr[i8 + 2];
                                        byte b11 = bArr[i8 + 3];
                                        byte b12 = bArr[i8 + 4];
                                        i4 = i8 + 5;
                                        cS = xf2.S(b10, b11, b12, bArr[i4]);
                                    }
                                    char c13 = cS;
                                    i18 = i4;
                                    cL = c13;
                                    jB3 = (jB3 ^ ((long) cL)) * 1099511628211L;
                                    i8 = i18 + 1;
                                } else if (c3 == c4) {
                                    this.C = i2;
                                    this.B = i8;
                                    i8++;
                                } else {
                                    i8++;
                                    jB3 = (jB3 ^ ((long) (c3 & 255))) * 1099511628211L;
                                }
                                i2++;
                                b = b;
                            }
                        }
                        if (i8 < this.z) {
                            b2 = bArr[i8];
                            for (b4 = b; b2 <= b4 && ((1 << b2) & 4294981376L) != 0; b4 = 32) {
                                i8++;
                                b2 = bArr[i8];
                            }
                        } else {
                            b2 = 26;
                        }
                        if (b2 != 58) {
                            he2.a(s0("expect ':', but " + ((int) b2)));
                            return 0L;
                        }
                        i = i8 + 1;
                        b3 = i != this.z ? bArr[i] : (byte) 26;
                        while (b3 <= 32 && ((1 << b3) & 4294981376L) != 0) {
                            i++;
                            b3 = bArr[i];
                        }
                        this.c = i + 1;
                        this.d = (char) b3;
                        return jB3;
                    }
                    jB3 = (c6 << '\b') + (c5 & 255);
                    this.C = 2;
                    this.B = i11;
                    i8 += 3;
                } else {
                    c2 = '(';
                    jB3 = c5;
                    this.C = 1;
                    this.B = i10;
                    i8 += 2;
                }
            }
            b = 32;
            if (jB3 == 0) {
                i5 = 0;
                while (i8 < this.z) {
                    cS2 = bArr[i8];
                    if (cS2 != c4) {
                        if (cS2 == '\\') {
                            this.f = true;
                            i6 = i8 + 1;
                            i7 = bArr[i6];
                            if (i7 == 117) {
                                byte b13 = bArr[i8 + 2];
                                byte b14 = bArr[i8 + 3];
                                byte b15 = bArr[i8 + 4];
                                i8 += 5;
                                cS2 = xf2.S(b13, b14, b15, bArr[i8]);
                            } else if (i7 != 120) {
                                cS2 = l(i7);
                                i8 = i6;
                            } else {
                                byte b16 = bArr[i8 + 2];
                                i8 += 3;
                                cS2 = xf2.R(b16, bArr[i8]);
                            }
                        }
                        if (cS2 <= 255) {
                        }
                        i8 = this.A;
                        jB3 = 0;
                    } else if (i5 == 0) {
                        i8 = this.A;
                    } else {
                        this.C = i5;
                        this.B = i8;
                        i8++;
                    }
                }
            }
            if (jB3 == 0) {
                jB3 = -3750763034362895579L;
                i2 = 0;
                while (true) {
                    c3 = bArr[i8];
                    if (c3 == '\\') {
                        this.f = true;
                        int i19 = i8 + 1;
                        i3 = bArr[i19];
                        if (i3 != 117) {
                            if (i3 != 120) {
                                cL = l(i3);
                            } else {
                                byte b17 = bArr[i8 + 2];
                                i4 = i8 + 3;
                                cS = xf2.R(b17, bArr[i4]);
                            }
                            jB3 = (jB3 ^ ((long) cL)) * 1099511628211L;
                            i8 = i19 + 1;
                        } else {
                            byte b18 = bArr[i8 + 2];
                            byte b19 = bArr[i8 + 3];
                            byte b110 = bArr[i8 + 4];
                            i4 = i8 + 5;
                            cS = xf2.S(b18, b19, b110, bArr[i4]);
                        }
                        char c14 = cS;
                        i19 = i4;
                        cL = c14;
                        jB3 = (jB3 ^ ((long) cL)) * 1099511628211L;
                        i8 = i19 + 1;
                    } else if (c3 == c4) {
                        this.C = i2;
                        this.B = i8;
                        i8++;
                    } else {
                        i8++;
                        jB3 = (jB3 ^ ((long) (c3 & 255))) * 1099511628211L;
                    }
                    i2++;
                    b = b;
                }
            }
            if (i8 < this.z) {
                b2 = bArr[i8];
                while (b2 <= b4) {
                    i8++;
                    b2 = bArr[i8];
                }
            } else {
                b2 = 26;
            }
            if (b2 != 58) {
                he2.a(s0("expect ':', but " + ((int) b2)));
                return 0L;
            }
            i = i8 + 1;
            if (i != this.z) {
            }
            while (b3 <= 32) {
                i++;
                b3 = bArr[i];
            }
            this.c = i + 1;
            this.d = (char) b3;
            return jB3;
        }
        c = '0';
        c2 = '(';
        b = 32;
        jB3 = 0;
        if (jB3 == 0) {
            i5 = 0;
            while (i8 < this.z) {
                cS2 = bArr[i8];
                if (cS2 != c4) {
                    if (cS2 == '\\') {
                        this.f = true;
                        i6 = i8 + 1;
                        i7 = bArr[i6];
                        if (i7 == 117) {
                            byte b111 = bArr[i8 + 2];
                            byte b112 = bArr[i8 + 3];
                            byte b113 = bArr[i8 + 4];
                            i8 += 5;
                            cS2 = xf2.S(b111, b112, b113, bArr[i8]);
                        } else if (i7 != 120) {
                            cS2 = l(i7);
                            i8 = i6;
                        } else {
                            byte b114 = bArr[i8 + 2];
                            i8 += 3;
                            cS2 = xf2.R(b114, bArr[i8]);
                        }
                    }
                    if (cS2 <= 255) {
                    }
                    i8 = this.A;
                    jB3 = 0;
                } else if (i5 == 0) {
                    i8 = this.A;
                } else {
                    this.C = i5;
                    this.B = i8;
                    i8++;
                }
            }
        }
        if (jB3 == 0) {
            jB3 = -3750763034362895579L;
            i2 = 0;
            while (true) {
                c3 = bArr[i8];
                if (c3 == '\\') {
                    this.f = true;
                    int i110 = i8 + 1;
                    i3 = bArr[i110];
                    if (i3 != 117) {
                        if (i3 != 120) {
                            cL = l(i3);
                        } else {
                            byte b115 = bArr[i8 + 2];
                            i4 = i8 + 3;
                            cS = xf2.R(b115, bArr[i4]);
                        }
                        jB3 = (jB3 ^ ((long) cL)) * 1099511628211L;
                        i8 = i110 + 1;
                    } else {
                        byte b116 = bArr[i8 + 2];
                        byte b117 = bArr[i8 + 3];
                        byte b118 = bArr[i8 + 4];
                        i4 = i8 + 5;
                        cS = xf2.S(b116, b117, b118, bArr[i4]);
                    }
                    char c15 = cS;
                    i110 = i4;
                    cL = c15;
                    jB3 = (jB3 ^ ((long) cL)) * 1099511628211L;
                    i8 = i110 + 1;
                } else if (c3 == c4) {
                    this.C = i2;
                    this.B = i8;
                    i8++;
                } else {
                    i8++;
                    jB3 = (jB3 ^ ((long) (c3 & 255))) * 1099511628211L;
                }
                i2++;
                b = b;
            }
        }
        if (i8 < this.z) {
            b2 = bArr[i8];
            while (b2 <= b4) {
                i8++;
                b2 = bArr[i8];
            }
        } else {
            b2 = 26;
        }
        if (b2 != 58) {
            he2.a(s0("expect ':', but " + ((int) b2)));
            return 0L;
        }
        i = i8 + 1;
        if (i != this.z) {
        }
        while (b3 <= 32) {
            i++;
            b3 = bArr[i];
        }
        this.c = i + 1;
        this.d = (char) b3;
        return jB3;
    }

    @Override // defpackage.dg2, defpackage.xf2
    public final void N0() {
        int i;
        int i2 = this.c;
        if (i2 >= this.z) {
            this.d = JSONLexer.EOI;
            return;
        }
        byte[] bArr = this.w;
        byte b = bArr[i2];
        while (true) {
            if (b != 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                this.c = i2 + 1;
                this.d = (char) (b & Command.INFO_MAX_PACKET_SIZE);
                while (this.d == '/' && (i = this.c) < bArr.length && bArr[i] == 47) {
                    N2();
                }
                return;
            }
            i2++;
            if (i2 >= this.z) {
                this.c = i2;
                this.d = JSONLexer.EOI;
                return;
            }
            b = bArr[i2];
        }
    }

    @Override // defpackage.dg2, defpackage.xf2
    public final boolean O0() {
        int i;
        byte[] bArr = this.w;
        int i2 = this.c;
        char c = this.d;
        if (c == '}' || c == 26) {
            he2.a(r0());
            return false;
        }
        if (c != ']') {
            return false;
        }
        if (i2 >= this.z) {
            this.c = i2;
            this.d = JSONLexer.EOI;
            return true;
        }
        byte b = bArr[i2];
        while (true) {
            if (b != 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                break;
            }
            i2++;
            if (i2 >= this.z) {
                this.c = i2;
                this.d = JSONLexer.EOI;
                return true;
            }
            b = bArr[i2];
        }
        if (b == 44) {
            this.e = true;
            i2++;
            b = bArr[i2];
            while (true) {
                if (b != 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                    break;
                }
                i2++;
                if (i2 >= this.z) {
                    this.c = i2;
                    this.d = JSONLexer.EOI;
                    return true;
                }
                b = bArr[i2];
            }
        }
        this.c = i2 + 1;
        this.d = (char) (b & Command.INFO_MAX_PACKET_SIZE);
        while (this.d == '/' && (i = this.c) < bArr.length && bArr[i] == 47) {
            N2();
        }
        return true;
    }

    @Override // defpackage.dg2, defpackage.xf2
    public final boolean P0() {
        int i;
        byte[] bArr = this.w;
        int i2 = this.c;
        if (this.d != '[') {
            return false;
        }
        if (i2 >= this.z) {
            this.c = i2;
            this.d = JSONLexer.EOI;
            return true;
        }
        byte b = bArr[i2];
        while (true) {
            if (b != 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                this.c = i2 + 1;
                this.d = (char) (b & Command.INFO_MAX_PACKET_SIZE);
                while (this.d == '/' && (i = this.c) < bArr.length && bArr[i] == 47) {
                    N2();
                }
                return true;
            }
            i2++;
            if (i2 >= this.z) {
                this.c = i2;
                this.d = JSONLexer.EOI;
                return true;
            }
            b = bArr[i2];
        }
    }

    @Override // defpackage.dg2, defpackage.xf2
    public final boolean Q0() {
        int i;
        byte[] bArr = this.w;
        int i2 = this.c;
        if (this.d != ',') {
            return false;
        }
        this.e = true;
        if (i2 >= this.z) {
            this.c = i2;
            this.d = JSONLexer.EOI;
            return true;
        }
        byte b = bArr[i2];
        while (true) {
            if (b != 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                this.c = i2 + 1;
                this.d = (char) (b & Command.INFO_MAX_PACKET_SIZE);
                while (this.d == '/' && (i = this.c) < bArr.length && bArr[i] == 47) {
                    N2();
                }
                return true;
            }
            i2++;
            if (i2 >= this.z) {
                this.c = i2;
                this.d = JSONLexer.EOI;
                return true;
            }
            b = bArr[i2];
        }
    }

    @Override // defpackage.dg2, defpackage.xf2
    public final boolean T0(char c) {
        int i;
        byte[] bArr = this.w;
        int i2 = this.c;
        byte b = this.d;
        while (b <= 32 && ((1 << b) & 4294981376L) != 0) {
            if (i2 >= this.z) {
                b = 26;
            } else {
                b = bArr[i2];
                i2++;
            }
        }
        if (b != c) {
            return false;
        }
        this.e = c == ',';
        if (i2 >= this.z) {
            this.c = i2;
            this.d = JSONLexer.EOI;
            return true;
        }
        byte b2 = bArr[i2];
        while (true) {
            if (b2 != 0 && (b2 > 32 || ((1 << b2) & 4294981376L) == 0)) {
                this.c = i2 + 1;
                this.d = (char) (b2 & Command.INFO_MAX_PACKET_SIZE);
                while (this.d == '/' && (i = this.c) < bArr.length && bArr[i] == 47) {
                    N2();
                }
                return true;
            }
            i2++;
            if (i2 >= this.z) {
                this.c = i2;
                this.d = JSONLexer.EOI;
                return true;
            }
            b2 = bArr[i2];
        }
    }

    @Override // defpackage.dg2
    public final void Z2() {
        byte[] bArr;
        int i;
        String str;
        byte b = this.d;
        int i2 = this.c;
        this.g = false;
        int i3 = 0;
        while (true) {
            bArr = this.w;
            i = this.c;
            byte b2 = bArr[i];
            if (b2 == 92) {
                this.g = true;
                int i4 = i + 1;
                this.c = i4;
                byte b3 = bArr[i4];
                if (b3 == 117) {
                    i4 = i + 5;
                    this.c = i4;
                } else if (b3 == 120) {
                    i4 = i + 3;
                    this.c = i4;
                }
                this.c = i4 + 1;
            } else if (b2 == b) {
                break;
            } else {
                this.c = i + 1;
            }
            i3++;
        }
        if (this.g) {
            char[] cArr = new char[i3];
            this.c = i2;
            int i5 = 0;
            while (true) {
                byte[] bArr2 = this.w;
                int i6 = this.c;
                char cS = (char) (bArr2[i6] & Command.INFO_MAX_PACKET_SIZE);
                if (cS == '\\') {
                    int i7 = i6 + 1;
                    this.c = i7;
                    cS = (char) bArr2[i7];
                    if (cS != '\"' && cS != '\\') {
                        if (cS == 'u') {
                            int i8 = i6 + 2;
                            this.c = i8;
                            byte b4 = bArr2[i8];
                            int i9 = i6 + 3;
                            this.c = i9;
                            byte b5 = bArr2[i9];
                            int i10 = i6 + 4;
                            this.c = i10;
                            byte b6 = bArr2[i10];
                            int i11 = i6 + 5;
                            this.c = i11;
                            cS = xf2.S(b4, b5, b6, bArr2[i11]);
                        } else if (cS != 'x') {
                            cS = l(cS);
                        } else {
                            int i12 = i6 + 2;
                            this.c = i12;
                            byte b7 = bArr2[i12];
                            int i13 = i6 + 3;
                            this.c = i13;
                            cS = xf2.R(b7, bArr2[i13]);
                        }
                    }
                } else if (cS == '\"') {
                    break;
                }
                cArr[i5] = cS;
                this.c++;
                i5++;
            }
            str = new String(cArr);
        } else {
            BiFunction biFunction = md2.x;
            str = biFunction != null ? (String) biFunction.apply(Arrays.copyOfRange(bArr, i2, i), md2.d) : new String(bArr, i2, i - i2, StandardCharsets.ISO_8859_1);
        }
        byte[] bArr3 = this.w;
        int i14 = this.c + 1;
        this.c = i14;
        byte b8 = bArr3[i14];
        while (b8 <= 32 && ((1 << b8) & 4294981376L) != 0) {
            byte[] bArr4 = this.w;
            int i15 = this.c + 1;
            this.c = i15;
            b8 = bArr4[i15];
        }
        boolean z = b8 == 44;
        this.e = z;
        int i16 = this.c;
        if (z) {
            this.c = i16 + 1;
            N0();
        } else {
            this.c = i16 + 1;
            this.d = (char) b8;
        }
        this.s = str;
    }

    @Override // defpackage.dg2, defpackage.xf2
    public final boolean a1() {
        int i;
        int i2;
        byte b = this.d;
        int i3 = this.z;
        int i4 = this.c;
        byte[] bArr = this.w;
        if (b == 110 && (i2 = i4 + 2) < i3 && bArr[i4] == 117 && bArr[i4 + 1] == 108 && bArr[i2] == 108) {
            i = i4 + 3;
        } else {
            if ((b != 34 && b != 39) || i4 >= i3 || bArr[i4] != b) {
                return false;
            }
            i = i4 + 1;
        }
        char c = i == i3 ? (char) 26 : (char) bArr[i];
        while (c <= ' ' && ((1 << c) & 4294981376L) != 0) {
            i++;
            if (i >= i3) {
                this.d = JSONLexer.EOI;
                this.c = i;
                return true;
            }
            c = (char) bArr[i];
        }
        boolean z = c == ',';
        this.e = z;
        if (z) {
            i++;
            c = i >= i3 ? (char) 26 : (char) bArr[i];
        }
        if (i >= i3) {
            this.d = JSONLexer.EOI;
            this.c = i;
            return true;
        }
        while (c <= ' ' && ((1 << c) & 4294981376L) != 0) {
            i++;
            if (i >= i3) {
                this.d = JSONLexer.EOI;
                return true;
            }
            c = (char) bArr[i];
        }
        this.c = i + 1;
        this.d = c;
        return true;
    }

    @Override // defpackage.dg2, defpackage.xf2
    public final boolean b1() {
        int i;
        byte[] bArr = this.w;
        int i2 = this.c;
        if (this.d != '}') {
            return false;
        }
        this.e = false;
        if (i2 >= this.z) {
            this.c = i2;
            this.d = JSONLexer.EOI;
            return true;
        }
        byte b = bArr[i2];
        while (true) {
            if (b != 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                this.c = i2 + 1;
                this.d = (char) (b & Command.INFO_MAX_PACKET_SIZE);
                while (this.d == '/' && (i = this.c) < bArr.length && bArr[i] == 47) {
                    N2();
                }
                return true;
            }
            i2++;
            if (i2 >= this.z) {
                this.c = i2;
                this.d = JSONLexer.EOI;
                return true;
            }
            b = bArr[i2];
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x0102 A[FALL_THROUGH] */
    /* JADX WARN: Switch 'out' block B:38:0x0094 for B:27:0x0058 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:61:0x0102 for B:56:0x00d0 already processed. Defaulting to fallback option. */
    @Override // defpackage.dg2, defpackage.xf2
    public final String c0() {
        int i = this.B;
        int i2 = this.A;
        int i3 = i - i2;
        if (!this.f) {
            String str = this.H;
            return str != null ? str.substring(i2, i) : new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
        }
        if (md2.x != null) {
            byte[] bArr = new byte[this.C];
            int i4 = 0;
            while (i2 < this.B) {
                byte[] bArr2 = this.w;
                byte bL = bArr2[i2];
                if (bL == 92) {
                    int i5 = i2 + 1;
                    byte b = bArr2[i5];
                    if (b == 34 || b == 58 || b == 64 || b == 92) {
                        i2 = i5;
                        bL = b;
                    } else {
                        if (b == 117) {
                            byte b2 = bArr2[i2 + 2];
                            byte b3 = bArr2[i2 + 3];
                            byte b4 = bArr2[i2 + 4];
                            i2 += 5;
                            char cS = xf2.S(b2, b3, b4, bArr2[i2]);
                            if (cS > 255) {
                                bArr = null;
                            } else {
                                bL = (byte) cS;
                            }
                        } else if (b == 120) {
                            byte b5 = bArr2[i2 + 2];
                            i2 += 3;
                            char cR = xf2.R(b5, bArr2[i2]);
                            if (cR > 255) {
                                bArr = null;
                            } else {
                                bL = (byte) cR;
                            }
                        } else if (b != 42 && b != 43) {
                            switch (b) {
                                default:
                                    switch (b) {
                                        case 60:
                                        case 61:
                                        case 62:
                                            break;
                                        default:
                                            bL = (byte) l(b);
                                            i2 = i5;
                                            continue;
                                    }
                                case 45:
                                case 46:
                                case 47:
                                    i2 = i5;
                                    bL = b;
                                    break;
                            }
                        } else {
                            i2 = i5;
                            bL = b;
                        }
                        if (bArr != null) {
                            return (String) md2.x.apply(bArr, md2.d);
                        }
                    }
                    bArr[i4] = bL;
                    i2++;
                    i4++;
                } else if (bL != 34) {
                    bArr[i4] = bL;
                    i2++;
                    i4++;
                } else if (bArr != null) {
                    return (String) md2.x.apply(bArr, md2.d);
                }
            }
            if (bArr != null) {
                return (String) md2.x.apply(bArr, md2.d);
            }
        }
        char[] cArr = new char[this.C];
        int i6 = this.A;
        int i7 = 0;
        while (i6 < this.B) {
            byte[] bArr3 = this.w;
            char cS2 = (char) (bArr3[i6] & Command.INFO_MAX_PACKET_SIZE);
            if (cS2 == '\\') {
                int i8 = i6 + 1;
                char c = (char) bArr3[i8];
                if (c == '*' || c == '+' || c == '@') {
                    i6 = i8;
                    cS2 = c;
                } else if (c == 'u') {
                    byte b6 = bArr3[i6 + 2];
                    byte b7 = bArr3[i6 + 3];
                    byte b8 = bArr3[i6 + 4];
                    i6 += 5;
                    cS2 = xf2.S(b6, b7, b8, bArr3[i6]);
                } else if (c != 'x') {
                    switch (c) {
                        default:
                            switch (c) {
                                case '<':
                                case '=':
                                case '>':
                                    break;
                                default:
                                    cS2 = l(c);
                                    i6 = i8;
                                    continue;
                            }
                        case '-':
                        case '.':
                        case '/':
                            i6 = i8;
                            cS2 = c;
                            break;
                    }
                } else {
                    byte b9 = bArr3[i6 + 2];
                    i6 += 3;
                    cS2 = xf2.R(b9, bArr3[i6]);
                }
            } else if (cS2 == '\"') {
                return new String(cArr);
            }
            cArr[i7] = cS2;
            i6++;
            i7++;
        }
        return new String(cArr);
    }

    @Override // defpackage.dg2, defpackage.xf2
    public final boolean c1() {
        int i;
        byte[] bArr = this.w;
        int i2 = this.c;
        if (this.d != '{') {
            return false;
        }
        this.e = false;
        if (i2 >= this.z) {
            this.c = i2;
            this.d = JSONLexer.EOI;
            return true;
        }
        byte b = bArr[i2];
        while (true) {
            if (b != 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                this.c = i2 + 1;
                this.d = (char) (b & Command.INFO_MAX_PACKET_SIZE);
                while (this.d == '/' && (i = this.c) < bArr.length && bArr[i] == 47) {
                    N2();
                }
                return true;
            }
            i2++;
            if (i2 >= this.z) {
                this.c = i2;
                this.d = JSONLexer.EOI;
                return true;
            }
            b = bArr[i2];
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:62:0x0106  */
    /* JADX WARN: Code duplicated, block: B:63:0x0113  */
    /* JADX WARN: Code duplicated, block: B:64:0x012a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0133 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x0137  */
    /* JADX WARN: Code duplicated, block: B:92:0x0158 A[SYNTHETIC] */
    @Override // defpackage.dg2, defpackage.xf2
    public final long h0() {
        byte[] bArr;
        int iS;
        byte b;
        int i;
        int i2;
        byte b2;
        long j;
        long j2;
        int i3 = this.A;
        int i4 = 0;
        long j3 = 0;
        while (i3 < this.z) {
            byte[] bArr2 = this.w;
            byte bS = bArr2[i3];
            if (bS != 92) {
                if (bS == 34) {
                }
                if (j3 != 0) {
                    return j3;
                }
                long j4 = -3750763034362895579L;
                while (i3 < this.z) {
                    bArr = this.w;
                    iS = bArr[i3];
                    if (iS == 92) {
                        i = i3 + 1;
                        i2 = bArr[i];
                        if (i2 == 117) {
                            int i5 = bArr[i3 + 2];
                            int i6 = bArr[i3 + 3];
                            int i7 = bArr[i3 + 4];
                            i3 += 5;
                            iS = xf2.S(i5, i6, i7, bArr[i3]);
                        } else if (i2 != 120) {
                            iS = l(i2);
                            i3 = i;
                        } else {
                            int i8 = bArr[i3 + 2];
                            i3 += 3;
                            iS = xf2.R(i8, bArr[i3]);
                        }
                    } else if (iS == 34) {
                        return j4;
                    }
                    i3++;
                    if ((iS == 95 && iS != 45 && iS != 32) || (b = this.w[i3]) == 34 || b == 39 || b == iS) {
                        if (iS >= 65 && iS <= 90) {
                            iS = (char) (iS + 32);
                        }
                        if (iS < 0) {
                            iS = (iS == true ? 1 : 0) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
                        }
                        j4 = (j4 ^ ((long) iS)) * 1099511628211L;
                    }
                }
                return j4;
            }
            int i9 = i3 + 1;
            byte b3 = bArr2[i9];
            if (b3 == 117) {
                byte b4 = bArr2[i3 + 2];
                byte b5 = bArr2[i3 + 3];
                byte b6 = bArr2[i3 + 4];
                i3 += 5;
                bS = xf2.S(b4, b5, b6, bArr2[i3]);
            } else if (b3 != 120) {
                bS = l(b3);
                i3 = i9;
            } else {
                byte b7 = bArr2[i3 + 2];
                i3 += 3;
                bS = xf2.R(b7, bArr2[i3]);
            }
            if (bS > 255 || bS < 0 || i4 >= 8 || (i4 == 0 && bS == 0)) {
                i3 = this.A;
                j3 = 0;
                if (j3 != 0) {
                    return j3;
                }
                long j5 = -3750763034362895579L;
                while (i3 < this.z) {
                    bArr = this.w;
                    iS = bArr[i3];
                    if (iS == 92) {
                        i = i3 + 1;
                        i2 = bArr[i];
                        if (i2 == 117) {
                            int i10 = bArr[i3 + 2];
                            int i11 = bArr[i3 + 3];
                            int i12 = bArr[i3 + 4];
                            i3 += 5;
                            iS = xf2.S(i10, i11, i12, bArr[i3]);
                        } else if (i2 != 120) {
                            iS = l(i2);
                            i3 = i;
                        } else {
                            int i13 = bArr[i3 + 2];
                            i3 += 3;
                            iS = xf2.R(i13, bArr[i3]);
                        }
                    } else if (iS == 34) {
                        return j5;
                    }
                    i3++;
                    if (iS == 95) {
                    }
                }
                return j5;
            }
            if ((bS != 95 && bS != 45 && bS != 32) || (b2 = this.w[i3 + 1]) == 34 || b2 == 39 || b2 == bS) {
                if (bS >= 65 && bS <= 90) {
                    bS = (char) (bS + 32);
                }
                switch (i4) {
                    case 0:
                        j3 = bS;
                        break;
                    case 1:
                        j = bS << 8;
                        j2 = 255;
                        j3 = (j3 & j2) + j;
                        break;
                    case 2:
                        j = bS << Command.INFO_FW_CHECKSUM;
                        j2 = 65535;
                        j3 = (j3 & j2) + j;
                        break;
                    case 3:
                        j = bS << 24;
                        j2 = 16777215;
                        j3 = (j3 & j2) + j;
                        break;
                    case 4:
                        j = ((long) bS) << 32;
                        j2 = 4294967295L;
                        j3 = (j3 & j2) + j;
                        break;
                    case 5:
                        j = ((long) bS) << 40;
                        j2 = 1099511627775L;
                        j3 = (j3 & j2) + j;
                        break;
                    case 6:
                        j = ((long) bS) << 48;
                        j2 = 281474976710655L;
                        j3 = (j3 & j2) + j;
                        break;
                    case 7:
                        j = ((long) bS) << 56;
                        j2 = 72057594037927935L;
                        j3 = (j3 & j2) + j;
                        break;
                }
                i4++;
            }
            i3++;
        }
        if (j3 != 0) {
            return j3;
        }
        long j6 = -3750763034362895579L;
        while (i3 < this.z) {
            bArr = this.w;
            iS = bArr[i3];
            if (iS == 92) {
                i = i3 + 1;
                i2 = bArr[i];
                if (i2 == 117) {
                    int i14 = bArr[i3 + 2];
                    int i15 = bArr[i3 + 3];
                    int i16 = bArr[i3 + 4];
                    i3 += 5;
                    iS = xf2.S(i14, i15, i16, bArr[i3]);
                } else if (i2 != 120) {
                    iS = l(i2);
                    i3 = i;
                } else {
                    int i17 = bArr[i3 + 2];
                    i3 += 3;
                    iS = xf2.R(i17, bArr[i3]);
                }
            } else if (iS == 34) {
                return j6;
            }
            i3++;
            if (iS == 95) {
            }
        }
        return j6;
    }
}
