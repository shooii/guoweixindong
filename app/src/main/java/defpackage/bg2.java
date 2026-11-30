package defpackage;

import com.alibaba.fastjson.parser.JSONLexer;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.bluetrum.devicemanager.cmd.Command;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.Date;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bg2 extends xf2 {
    public final int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public Closeable F;
    public int G;
    public final String w;
    public final char[] x;
    public final int y;
    public final int z;

    public bg2(xf2$c xf2_c, InputStream inputStream) {
        super(xf2_c);
        this.G = -1;
        this.F = inputStream;
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread());
        ce2$a[] ce2_aArr = ce2.y;
        ce2$a ce2_a = ce2_aArr[iIdentityHashCode & (ce2_aArr.length - 1)];
        byte[] bArrCopyOf = (byte[]) ce2.A.getAndSet(ce2_a, null);
        int i = xf2_c.m;
        bArrCopyOf = bArrCopyOf == null ? new byte[i] : bArrCopyOf;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            try {
                try {
                    int i4 = inputStream.read(bArrCopyOf, i3, bArrCopyOf.length - i3);
                    if (i4 == -1) {
                        break;
                    }
                    i3 += i4;
                    if (i3 == bArrCopyOf.length) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + i);
                    }
                } catch (IOException e) {
                    throw new ae2("read error", e);
                }
            } catch (Throwable th) {
                ce2.A.lazySet(ce2_a, bArrCopyOf);
                throw th;
            }
        }
        if (i3 % 2 == 1) {
            throw new ae2("illegal input utf16 bytes, length " + i3);
        }
        int i5 = i3 / 2;
        char[] cArr = new char[i5];
        int i6 = 0;
        int i7 = 0;
        while (i6 < i3) {
            cArr[i7] = (char) (((bArrCopyOf[i6] & Command.INFO_MAX_PACKET_SIZE) << 8) | (bArrCopyOf[i6 + 1] & Command.INFO_MAX_PACKET_SIZE));
            i6 += 2;
            i7++;
        }
        ce2.A.lazySet(ce2_a, bArrCopyOf);
        this.w = null;
        this.x = cArr;
        this.c = 0;
        this.y = i5;
        this.z = 0;
        this.A = i5;
        if (i5 == 0) {
            this.d = JSONLexer.EOI;
            return;
        }
        char c = cArr[0];
        while (c <= ' ' && ((1 << c) & 4294981376L) != 0) {
            i2++;
            if (i2 >= i5) {
                this.d = JSONLexer.EOI;
                return;
            }
            c = cArr[i2];
        }
        this.d = c;
        this.c++;
        if (c == 65534 || c == 65279) {
            N0();
        }
        while (this.d == '/') {
            N0();
            if (this.d != '/') {
                throw new ae2("input not support " + c + ", offset " + i2);
            }
            N2();
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082  */
    /* JADX WARN: Code duplicated, block: B:43:0x0087  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x006c -> B:32:0x0070). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:44:0x0089
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    private void a3() {
        /*
            r17 = this;
            r0 = r17
            char[] r1 = r0.x
            int r2 = r0.c
            char r3 = r0.d
            int r4 = r2 + 1
            char r2 = r1[r2]
        Lc:
            r5 = 92
            if (r2 != r5) goto L43
            int r2 = r0.A
            if (r4 >= r2) goto L39
            int r2 = r4 + 1
            char r6 = r1[r4]
            if (r6 == r5) goto L34
            r5 = 34
            if (r6 != r5) goto L1f
            goto L34
        L1f:
            r5 = 117(0x75, float:1.64E-43)
            if (r6 != r5) goto L2a
            int r2 = r4 + 5
            char r2 = r1[r2]
            int r4 = r4 + 6
            goto Lc
        L2a:
            char r4 = r0.l(r6)
        L2e:
            r16 = r4
            r4 = r2
            r2 = r16
            goto Lc
        L34:
            int r4 = r4 + 2
            char r2 = r1[r2]
            goto Lc
        L39:
            java.lang.String r1 = "illegal string, end"
            java.lang.String r0 = r0.s0(r1)
            defpackage.he2.a(r0)
            return
        L43:
            int r5 = r0.A
            r6 = 26
            if (r2 != r3) goto L50
            if (r4 >= r5) goto L57
            int r2 = r4 + 1
            char r3 = r1[r4]
            goto L70
        L50:
            if (r4 >= r5) goto L57
            int r2 = r4 + 1
            char r4 = r1[r4]
            goto L2e
        L57:
            r3 = r6
        L58:
            r7 = 0
            r9 = 4294981376(0x100003700, double:2.1220027474E-314)
            r11 = 1
            r2 = 32
            if (r3 > r2) goto L72
            long r13 = r11 << r3
            long r13 = r13 & r9
            int r5 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r5 == 0) goto L72
            int r2 = r4 + 1
            char r3 = r1[r4]
        L70:
            r4 = r2
            goto L58
        L72:
            r5 = 44
            r13 = 1
            if (r3 != r5) goto L79
            r5 = r13
            goto L7a
        L79:
            r5 = 0
        L7a:
            r0.e = r5
            if (r5 == 0) goto La1
            int r3 = r0.A
            if (r4 < r3) goto L87
            r0.c = r4
            r0.d = r6
            return
        L87:
            char r3 = r1[r4]
        L89:
            if (r3 > r2) goto La0
            long r14 = r11 << r3
            long r14 = r14 & r9
            int r5 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            if (r5 == 0) goto La0
            int r4 = r4 + 1
            int r3 = r0.A
            if (r4 < r3) goto L9d
            r0.c = r4
            r0.d = r6
            return
        L9d:
            char r3 = r1[r4]
            goto L89
        La0:
            int r4 = r4 + r13
        La1:
            r0.c = r4
            r0.d = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg2.a3():void");
    }

    @Override // defpackage.xf2
    public final boolean B0() {
        int i;
        return this.d == 'n' && (i = this.c) < this.A && this.x[i] == 'u';
    }

    @Override // defpackage.xf2
    public final BigDecimal B1() {
        char c;
        char c2;
        boolean z;
        boolean z2;
        int i;
        char c3;
        BigDecimal bigDecimalB;
        boolean z3;
        boolean z4;
        char c4;
        char[] cArr = this.x;
        char c5 = this.d;
        if (c5 == '\"' || c5 == '\'') {
            int i2 = this.c;
            int i3 = i2 + 1;
            this.c = i3;
            c = cArr[i2];
            this.d = c;
            if (c == c5) {
                if (i3 == this.A) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i2 + 2;
                    this.d = cArr[i3];
                }
                Q0();
                return null;
            }
        } else {
            c = c5;
            c5 = 0;
        }
        int i4 = this.c;
        boolean z5 = true;
        if (c == '-') {
            this.j = true;
            this.c = i4 + 1;
            this.d = cArr[i4];
        } else {
            this.j = false;
            if (c == '+') {
                this.c = i4 + 1;
                this.d = cArr[i4];
            }
        }
        this.k = (byte) 1;
        boolean z6 = false;
        long j = 0;
        while (true) {
            c2 = this.d;
            if (c2 < '0' || c2 > '9') {
                z = z5;
                break;
            }
            if (!z6) {
                long j2 = j * 10;
                if (((j | 10) >>> 31) == 0 || j2 / 10 == j) {
                    j = j2 + ((long) (c2 - '0'));
                } else {
                    z6 = z5;
                }
            }
            int i5 = this.c;
            z = z5;
            if (i5 == this.A) {
                this.d = JSONLexer.EOI;
                this.c = i5 + 1;
                c2 = 26;
                break;
            }
            this.c = i5 + 1;
            this.d = cArr[i5];
            z5 = z;
        }
        this.m = (byte) 0;
        if (c2 == '.') {
            this.k = (byte) 2;
            int i6 = this.c;
            this.c = i6 + 1;
            this.d = cArr[i6];
            while (true) {
                c2 = this.d;
                if (c2 < '0' || c2 > '9') {
                    break;
                }
                this.m = (byte) (this.m + 1);
                if (!z6) {
                    long j3 = j * 10;
                    if (((j | 10) >>> 31) == 0 || j3 / 10 == j) {
                        j = j3 + ((long) (c2 - '0'));
                    } else {
                        z6 = z;
                    }
                }
                int i7 = this.c;
                if (i7 == this.A) {
                    this.d = JSONLexer.EOI;
                    this.c = i7 + 1;
                    c2 = 26;
                    break;
                }
                this.c = i7 + 1;
                this.d = cArr[i7];
            }
        }
        if (c2 == 'e' || c2 == 'E') {
            int i8 = this.c;
            int i9 = i8 + 1;
            this.c = i9;
            char c6 = cArr[i8];
            this.d = c6;
            if (c6 == '-') {
                this.c = i8 + 2;
                this.d = cArr[i9];
                z2 = z;
            } else {
                if (c6 == '+') {
                    this.c = i8 + 2;
                    this.d = cArr[i9];
                }
                z2 = false;
            }
            i = 0;
            while (true) {
                c3 = this.d;
                if (c3 < '0' || c3 > '9') {
                    break;
                }
                i = (i * 10) + (c3 - '0');
                if (i > 1023) {
                    cg2.a("too large exp value : ", i);
                    return null;
                }
                int i10 = this.c;
                if (i10 == this.A) {
                    this.d = JSONLexer.EOI;
                    this.c = i10 + 1;
                    c3 = 26;
                    break;
                }
                this.c = i10 + 1;
                this.d = cArr[i10];
            }
            if (z2) {
                i = -i;
            }
            this.l = (short) i;
            this.k = (byte) 2;
        } else {
            c3 = c2;
            i = 0;
        }
        int i11 = this.c;
        if (i11 != i4) {
            bigDecimalB = null;
            z3 = false;
        } else if (c3 == 'n') {
            int i12 = i11 + 1;
            this.c = i12;
            if (cArr[i11] == 'u') {
                int i13 = i11 + 2;
                this.c = i13;
                if (cArr[i12] == 'l') {
                    int i14 = i11 + 3;
                    this.c = i14;
                    if (cArr[i13] == 'l') {
                        if ((this.a.p & xf2$d.ErrorOnNullForPrimitives.mask) != 0) {
                            he2.a(s0("long value not support input null"));
                            return null;
                        }
                        this.h = z;
                        if (i14 == this.A) {
                            this.d = JSONLexer.EOI;
                            this.c = i11 + 4;
                        } else {
                            this.c = i11 + 4;
                            this.d = cArr[i14];
                        }
                        bigDecimalB = null;
                        z3 = true;
                    }
                }
            }
            bigDecimalB = null;
            z3 = false;
        } else if (c3 == 't') {
            int i15 = i11 + 1;
            this.c = i15;
            if (cArr[i11] == 'r') {
                int i16 = i11 + 2;
                this.c = i16;
                if (cArr[i15] == 'u') {
                    int i17 = i11 + 3;
                    this.c = i17;
                    if (cArr[i16] == 'e') {
                        BigDecimal bigDecimal = BigDecimal.ONE;
                        if (i17 == this.A) {
                            this.d = JSONLexer.EOI;
                            this.c = i11 + 4;
                        } else {
                            this.c = i11 + 4;
                            this.d = cArr[i17];
                        }
                        bigDecimalB = bigDecimal;
                        z3 = true;
                    }
                }
            }
            bigDecimalB = null;
            z3 = false;
        } else {
            if (c3 == 'f') {
                int i18 = i11 + 1;
                this.c = i18;
                if (cArr[i11] == 'a') {
                    int i19 = i11 + 2;
                    this.c = i19;
                    if (cArr[i18] == 'l') {
                        int i20 = i11 + 3;
                        this.c = i20;
                        if (cArr[i19] == 's') {
                            int i21 = i11 + 4;
                            this.c = i21;
                            if (cArr[i20] == 'e') {
                                bigDecimalB = BigDecimal.ZERO;
                                if (i21 == this.A) {
                                    this.d = JSONLexer.EOI;
                                    this.c = i11 + 5;
                                } else {
                                    this.c = i11 + 5;
                                    this.d = cArr[i21];
                                }
                                z3 = true;
                            }
                        }
                    }
                }
            } else if (c3 == '{' && c5 == 0) {
                ie2 ie2Var = new ie2();
                z2(ie2Var, 0L);
                BigDecimal bigDecimalV = V(ie2Var);
                this.h = true;
                bigDecimalB = bigDecimalV;
                z3 = true;
            } else if (c3 == '[' && c5 == 0) {
                if (!x1().isEmpty()) {
                    he2.a(r0());
                    return null;
                }
                this.h = true;
                bigDecimalB = null;
                z3 = true;
            }
            bigDecimalB = null;
            z3 = false;
        }
        int i22 = this.c;
        int i23 = i22 - i4;
        if (c5 != 0) {
            if (this.d != c5) {
                this.c = i22 - 1;
                this.d = c5;
                try {
                    return c55.M(E2());
                } catch (NumberFormatException e) {
                    od2.a(s0(e.getMessage()), e);
                    return null;
                }
            }
            if (i22 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                this.c = i22 + 1;
                this.d = cArr[i22];
            }
        }
        if (z3) {
            z4 = true;
        } else {
            if (i == 0 && !z6 && j != 0) {
                if (this.j) {
                    j = -j;
                }
                bigDecimalB = BigDecimal.valueOf(j, this.m);
                z3 = true;
            }
            z4 = true;
            if (!z3) {
                bigDecimalB = c55.B(cArr, i4 - 1, i23);
            }
            char c7 = this.d;
            if (c7 == 'L' || c7 == 'F' || c7 == 'D' || c7 == 'B' || c7 == 'S') {
                if (c7 == 'B') {
                    this.k = (byte) 9;
                } else if (c7 == 'D') {
                    this.k = Command.INFO_IS_TWS;
                } else if (c7 == 'F') {
                    this.k = (byte) 12;
                } else if (c7 == 'L') {
                    this.k = Command.INFO_AUTO_ANSWER;
                } else if (c7 == 'S') {
                    this.k = (byte) 10;
                }
                int i24 = this.c;
                if (i24 >= this.A) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i24 + 1;
                    this.d = cArr[i24];
                }
            }
        }
        while (true) {
            c4 = this.d;
            if (c4 > ' ' || ((1 << c4) & 4294981376L) == 0) {
                break;
            }
            int i25 = this.c;
            if (i25 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                this.c = i25 + 1;
                this.d = cArr[i25];
            }
        }
        boolean z7 = c4 == ',' ? z4 : false;
        this.e = z7;
        if (z7) {
            int i26 = this.c;
            if (i26 >= this.A) {
                this.d = JSONLexer.EOI;
                return bigDecimalB;
            }
            this.c = i26 + 1;
            this.d = cArr[i26];
            while (true) {
                char c8 = this.d;
                if (c8 > ' ' || ((1 << c8) & 4294981376L) == 0) {
                    break;
                }
                int i27 = this.c;
                if (i27 >= this.A) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i27 + 1;
                    this.d = cArr[i27];
                }
            }
        }
        return bigDecimalB;
    }

    @Override // defpackage.xf2
    public final OffsetDateTime B2() {
        int i;
        char c;
        bg2 bg2Var;
        char[] cArr;
        int i2;
        int i3;
        char[] cArr2 = this.x;
        int i4 = this.c;
        xf2$c xf2_c = this.a;
        char c2 = this.d;
        if ((c2 == '\"' || c2 == '\'') && ((xf2_c.a == null || xf2_c.b || xf2_c.c || xf2_c.e || xf2_c.h) && (i = i4 + 19) < cArr2.length && i < this.A && cArr2[i4 + 4] == '-' && cArr2[i4 + 7] == '-' && (((c = cArr2[i4 + 10]) == ' ' || c == 'T') && cArr2[i4 + 13] == ':' && cArr2[i4 + 16] == ':'))) {
            char c3 = cArr2[i4];
            char c4 = cArr2[i4 + 1];
            char c5 = cArr2[i4 + 2];
            char c6 = cArr2[i4 + 3];
            char c7 = cArr2[i4 + 5];
            char c8 = cArr2[i4 + 6];
            char c9 = cArr2[i4 + 8];
            char c10 = cArr2[i4 + 9];
            char c11 = cArr2[i4 + 11];
            char c12 = cArr2[i4 + 12];
            char c13 = cArr2[i4 + 14];
            char c14 = cArr2[i4 + 15];
            char c15 = cArr2[i4 + 17];
            char c16 = c2;
            char c17 = cArr2[i4 + 18];
            char[] cArr3 = cArr2;
            if (c3 < '0' || c3 > '9' || c4 < '0' || c4 > '9' || c5 < '0' || c5 > '9' || c6 < '0' || c6 > '9') {
                bg2 bg2Var2 = this;
                return bg2Var2.J2().toOffsetDateTime();
            }
            int i5 = ((c3 - '0') * 1000) + ((c4 - '0') * 100) + ((c5 - '0') * 10) + (c6 - '0');
            if (c7 < '0' || c7 > '9' || c8 < '0' || c8 > '9') {
                return J2().toOffsetDateTime();
            }
            int i6 = ((c7 - '0') * 10) + (c8 - '0');
            if (c9 < '0' || c9 > '9' || c10 < '0' || c10 > '9') {
                return J2().toOffsetDateTime();
            }
            int i7 = ((c9 - '0') * 10) + (c10 - '0');
            if (c11 < '0' || c11 > '9' || c12 < '0' || c12 > '9') {
                return J2().toOffsetDateTime();
            }
            int i8 = ((c11 - '0') * 10) + (c12 - '0');
            if (c13 < '0' || c13 > '9' || c14 < '0' || c14 > '9') {
                return J2().toOffsetDateTime();
            }
            int i9 = ((c13 - '0') * 10) + (c14 - '0');
            if (c15 < '0' || c15 > '9' || c17 < '0' || c17 > '9') {
                return J2().toOffsetDateTime();
            }
            int i10 = ((c15 - '0') * 10) + (c17 - '0');
            LocalDate localDateOf = null;
            if (i5 != 0 || i6 != 0 || i7 != 0) {
                try {
                    localDateOf = LocalDate.of(i5, i6, i7);
                } catch (DateTimeException e) {
                    od2.a(s0("read date error"), e);
                    return null;
                }
            }
            int i11 = i4 + 31;
            int i12 = i;
            while (true) {
                bg2Var = this;
                if (i12 < i11 && i12 < bg2Var.A) {
                    cArr = cArr3;
                    if (i12 >= cArr.length) {
                        i2 = -1;
                        i3 = 0;
                        break;
                    }
                    char c18 = c16;
                    if (cArr[i12] == c18 && cArr[i12 - 1] == 'Z') {
                        i2 = (i12 - i) - 2;
                        i3 = (i12 - i4) + 1;
                        break;
                    }
                    i12++;
                    cArr3 = cArr;
                    c16 = c18;
                } else {
                    cArr = cArr3;
                    i2 = -1;
                    i3 = 0;
                    break;
                }
            }
            if (i2 != -1 || i3 == 21) {
                OffsetDateTime offsetDateTimeOf = OffsetDateTime.of(LocalDateTime.of(localDateOf, LocalTime.of(i8, i9, i10, i2 <= 0 ? 0 : bo0.N0(cArr, i2, i4 + 20))), ZoneOffset.UTC);
                bg2Var.c += i3;
                bg2Var.N0();
                boolean z = bg2Var.d == ',';
                bg2Var.e = z;
                if (z) {
                    bg2Var.N0();
                }
                return offsetDateTimeOf;
            }
        } else {
            bg2Var = this;
        }
        return bg2Var.J2().toOffsetDateTime();
    }

    @Override // defpackage.xf2
    public final String C2() {
        char[] cArr;
        if (this.d != '/') {
            he2.a("illegal pattern");
            return null;
        }
        int i = this.c;
        do {
            cArr = this.x;
            if (cArr[i] == '/') {
                break;
            }
            i++;
        } while (i < this.A);
        int i2 = this.c;
        String str = new String(cArr, i2, i - i2);
        int i3 = i + 1;
        int i4 = this.A;
        if (i3 == i4) {
            this.c = i4;
            this.d = JSONLexer.EOI;
            return str;
        }
        char c = this.x[i3];
        while (c <= ' ' && ((1 << c) & 4294981376L) != 0) {
            i3++;
            c = this.x[i3];
        }
        boolean z = c == ',';
        this.e = z;
        if (!z) {
            this.c = i3 + 1;
            this.d = c;
            return str;
        }
        char[] cArr2 = this.x;
        this.c = i3 + 2;
        this.d = cArr2[i3 + 1];
        while (true) {
            char c2 = this.d;
            if (c2 > ' ' || ((1 << c2) & 4294981376L) == 0) {
                break;
            }
            int i5 = this.c;
            if (i5 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                char[] cArr3 = this.x;
                this.c = i5 + 1;
                this.d = cArr3[i5];
            }
        }
        return str;
    }

    @Override // defpackage.xf2
    public final String D2() {
        char c;
        char c2;
        int i = this.E;
        if (i == this.A) {
            return null;
        }
        char[] cArr = this.x;
        this.c = i + 1;
        this.d = cArr[i];
        String strE2 = E2();
        while (true) {
            c = this.d;
            if (c > ' ' || ((1 << c) & 4294981376L) == 0) {
                break;
            }
            int i2 = this.c + 1;
            this.c = i2;
            if (i2 >= this.y) {
                this.d = JSONLexer.EOI;
                return strE2;
            }
            this.d = this.x[i2];
        }
        if (c != '}') {
            me2.a("illegal reference : ", strE2);
            return null;
        }
        int i3 = this.c;
        if (i3 == this.A) {
            this.d = JSONLexer.EOI;
        } else {
            char[] cArr2 = this.x;
            this.c = i3 + 1;
            this.d = cArr2[i3];
        }
        while (true) {
            c2 = this.d;
            if (c2 > ' ' || ((1 << c2) & 4294981376L) == 0) {
                break;
            }
            int i4 = this.c;
            if (i4 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                char[] cArr3 = this.x;
                this.c = i4 + 1;
                this.d = cArr3[i4];
            }
        }
        boolean z = c2 == ',';
        this.e = z;
        if (z) {
            char[] cArr4 = this.x;
            int i5 = this.c;
            int i6 = i5 + 1;
            this.c = i6;
            this.d = cArr4[i5];
            if (i6 >= this.A) {
                this.d = JSONLexer.EOI;
                return strE2;
            }
            while (true) {
                char c3 = this.d;
                if (c3 > ' ' || ((1 << c3) & 4294981376L) == 0) {
                    break;
                }
                int i7 = this.c;
                if (i7 >= this.A) {
                    this.d = JSONLexer.EOI;
                } else {
                    char[] cArr5 = this.x;
                    this.c = i7 + 1;
                    this.d = cArr5[i7];
                }
            }
        }
        return strE2;
    }

    @Override // defpackage.xf2
    public final boolean E0() {
        int i;
        int i2;
        char[] cArr = this.x;
        char c = this.d;
        int i3 = this.c;
        if (c != '{' || i3 == this.A) {
            return false;
        }
        char c2 = cArr[i3];
        while (c2 <= ' ' && ((1 << c2) & 4294981376L) != 0) {
            i3++;
            if (i3 >= this.A) {
                return false;
            }
            c2 = cArr[i3];
        }
        if (c2 == '\"' || c2 == '\'') {
            int i4 = this.c + 5;
            int i5 = this.A;
            if (i4 < i5 && cArr[i3 + 1] == '$' && cArr[i3 + 2] == 'r' && cArr[i3 + 3] == 'e' && cArr[i3 + 4] == 'f' && cArr[i3 + 5] == c2 && (i = i3 + 6) < i5) {
                char c3 = cArr[i];
                while (c3 <= ' ' && ((1 << c3) & 4294981376L) != 0) {
                    i++;
                    if (i >= this.A) {
                        return false;
                    }
                    c3 = cArr[i];
                }
                if (c3 == ':' && (i2 = i + 1) < this.A) {
                    char c4 = cArr[i2];
                    while (c4 <= ' ' && ((1 << c4) & 4294981376L) != 0) {
                        i2++;
                        if (i2 >= this.A) {
                            return false;
                        }
                        c4 = cArr[i2];
                    }
                    if (c4 != c2) {
                        return false;
                    }
                    this.E = i2;
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // defpackage.xf2
    public String E2() {
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String str2;
        char[] cArr;
        char c;
        char c2;
        char c3;
        char cL;
        char c4 = this.d;
        String str3 = null;
        char c5 = '\"';
        if (c4 != '\"' && c4 != '\'') {
            if (c4 != '+' && c4 != '-') {
                if (c4 == '[') {
                    return X2(x1());
                }
                if (c4 != 'f') {
                    if (c4 == 'n') {
                        u2();
                        return null;
                    }
                    if (c4 != 't') {
                        if (c4 == '{') {
                            return Y2(y2());
                        }
                        switch (c4) {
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
                                break;
                            default:
                                he2.a(s0("illegal input : " + this.d));
                                return null;
                        }
                    }
                }
                boolean zF1 = F1();
                this.i = zF1;
                return zF1 ? "true" : "false";
            }
            x2();
            return i0().toString();
        }
        int i = this.c;
        int i2 = ((this.A - i) & (-4)) + i;
        int i3 = i;
        int i4 = 0;
        char c6 = 0;
        char c7 = 0;
        char c8 = 0;
        while (true) {
            str = str3;
            if (i3 >= i2) {
                z = false;
                break;
            }
            char[] cArr2 = this.x;
            c6 = cArr2[i3];
            c7 = cArr2[i3 + 1];
            char c9 = cArr2[i3 + 2];
            char c10 = cArr2[i3 + 3];
            if (c6 == '\\' || c7 == '\\' || c9 == '\\' || c10 == '\\') {
                z = false;
            } else if (c6 == c4 || c7 == c4 || c9 == c4 || c10 == c4) {
                z = true;
            } else {
                i3 += 4;
                i4 += 4;
                c6 = c6;
                c7 = c7;
                str3 = str;
                c8 = c9;
            }
            c8 = c9;
            break;
        }
        boolean z5 = true;
        if (z) {
            if (c6 != c4) {
                if (c7 == c4) {
                    i3++;
                    i4++;
                } else if (c8 == c4) {
                    i3 += 2;
                    i4 += 2;
                } else {
                    i3 += 3;
                    i4 += 3;
                }
            }
            z2 = false;
        } else {
            z2 = false;
            while (true) {
                if (i3 >= this.A) {
                    he2.a(s0("invalid escape character EOI"));
                    return str;
                }
                char[] cArr3 = this.x;
                char c11 = cArr3[i3];
                if (c11 == '\\') {
                    int i5 = i3 + 1;
                    char c12 = cArr3[i5];
                    if (c12 == 'u') {
                        i5 = i3 + 5;
                    } else if (c12 == 'x') {
                        i5 = i3 + 3;
                    }
                    i3 = i5 + 1;
                    z3 = z5;
                    z2 = z3;
                } else {
                    if (c11 == c4) {
                        break;
                    }
                    z3 = z5;
                    i3++;
                }
                i4++;
                z5 = z3;
                c5 = '\"';
            }
        }
        if (z2) {
            char[] cArr4 = new char[i4];
            int i6 = 0;
            while (true) {
                char[] cArr5 = this.x;
                char cR = cArr5[i];
                if (cR == '\\') {
                    int i7 = i + 1;
                    char c13 = cArr5[i7];
                    if (c13 == c5 || c13 == '\\') {
                        i = i7;
                        cR = c13;
                    } else if (c13 != 'b') {
                        if (c13 == 'f') {
                            cL = '\f';
                        } else if (c13 == 'n') {
                            cL = '\n';
                        } else if (c13 == 'r') {
                            cL = '\r';
                        } else if (c13 == 'x') {
                            char c14 = cArr5[i + 2];
                            i += 3;
                            cR = xf2.R(c14, cArr5[i]);
                        } else if (c13 == 't') {
                            cL = '\t';
                        } else if (c13 != 'u') {
                            cL = l(c13);
                        } else {
                            char c15 = cArr5[i + 2];
                            char c16 = cArr5[i + 3];
                            char c17 = cArr5[i + 4];
                            i += 5;
                            cR = xf2.S(c15, c16, c17, cArr5[i]);
                        }
                        i = i7;
                        cR = cL;
                    } else {
                        i = i7;
                        cR = '\b';
                    }
                } else if (cR == c4) {
                    break;
                }
                cArr4[i6] = cR;
                i++;
                i6++;
                c5 = '\"';
            }
            BiFunction biFunction = md2.w;
            str2 = biFunction != null ? (String) biFunction.apply(cArr4, Boolean.TRUE) : new String(cArr4);
            i3 = i;
            z4 = z5;
        } else {
            int i8 = this.c;
            int i9 = i3 - i8;
            z4 = z5;
            if (i9 == z4 && (c3 = this.x[i8]) < 128) {
                str2 = c55.g0(c3);
            } else if (i9 != 2 || (c = (cArr = this.x)[i8]) >= 128 || (c2 = cArr[i8 + 1]) >= 128) {
                String str4 = this.w;
                str2 = (str4 == null || (md2.c <= 8 && !md2.p)) ? new String(this.x, i8, i3 - i8) : str4.substring(i8, i3);
            } else {
                str2 = c55.h0(c, c2);
            }
        }
        if ((this.a.p & xf2$d.TrimString.mask) != 0) {
            str2 = str2.trim();
        }
        int i10 = i3 + 1;
        int i11 = this.A;
        char c18 = JSONLexer.EOI;
        if (i10 != i11) {
            int i12 = i3 + 2;
            char c19 = this.x[i10];
            while (c19 <= ' ' && ((1 << c19) & 4294981376L) != 0) {
                if (i12 == this.A) {
                    i10 = i12;
                } else {
                    c19 = this.x[i12];
                    i12++;
                }
            }
            if (c19 != ',') {
                z4 = false;
            }
            this.e = z4;
            if (!z4) {
                c18 = c19;
            } else if (i12 != this.A) {
                int i13 = i12 + 1;
                c19 = this.x[i12];
                while (true) {
                    i12 = i13;
                    if (c19 > ' ' || ((1 << c19) & 4294981376L) == 0) {
                        break;
                    }
                    if (i12 != this.A) {
                        i13 = i12 + 1;
                        c19 = this.x[i12];
                    }
                }
                c18 = c19;
            }
            this.d = c18;
            this.c = i12;
            return str2;
        }
        this.d = JSONLexer.EOI;
        this.e = false;
        this.c = i10;
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:94:0x010f A[LOOP:1: B:89:0x0102->B:94:0x010f, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x00e1 -> B:78:0x00e3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x0111 -> B:96:0x0115). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:89:0x0102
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
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // defpackage.xf2
    public final boolean F1() {
        /*
            Method dump skipped, instruction units count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg2.F1():boolean");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00ef -> B:45:0x00dd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x016e -> B:77:0x015d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:79:0x0162
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // defpackage.xf2
    public final java.util.UUID H2() {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg2.H2():java.util.UUID");
    }

    /* JADX WARN: Code duplicated, block: B:162:0x0289  */
    /* JADX WARN: Code duplicated, block: B:177:0x02ad A[PHI: r6
  0x02ad: PHI (r6v6 double) = (r6v4 double), (r6v7 double) binds: [B:183:0x02c0, B:176:0x02ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:178:0x02b0 A[PHI: r6
  0x02b0: PHI (r6v5 double) = (r6v4 double), (r6v7 double) binds: [B:183:0x02c0, B:176:0x02ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:179:0x02b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:182:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:187:0x02c6  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xf2
    public final double I1() {
        char c;
        char c2;
        byte b;
        Object[] objArr;
        int i;
        double D;
        boolean z;
        boolean z2;
        char c3;
        int i2;
        boolean z3;
        double[] dArr;
        double d;
        this.h = false;
        char[] cArr = this.x;
        char c4 = this.d;
        byte b2 = 1;
        if (c4 == '\"' || c4 == '\'') {
            int i3 = this.c;
            int i4 = i3 + 1;
            this.c = i4;
            c = cArr[i3];
            this.d = c;
            if (c == c4) {
                if (i4 == this.A) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i3 + 2;
                    this.d = cArr[i4];
                }
                Q0();
                this.h = true;
                return 0.0d;
            }
        } else {
            c = c4;
            c4 = 0;
        }
        int i5 = this.c;
        if (c == '-') {
            this.j = true;
            this.c = i5 + 1;
            this.d = cArr[i5];
        } else {
            this.j = false;
            if (c == '+') {
                this.c = i5 + 1;
                this.d = cArr[i5];
            }
        }
        this.k = (byte) 1;
        byte b3 = 0;
        long j = 0;
        while (true) {
            c2 = this.d;
            if (c2 < '0' || c2 > '9') {
                b = b2;
                break;
            }
            if (b3 == 0) {
                b = b2;
                long j2 = (j * 10) + ((long) (c2 - '0'));
                if (j2 < j) {
                    b3 = b;
                } else {
                    j = j2;
                }
            } else {
                b = b2;
            }
            int i6 = this.c;
            if (i6 == this.A) {
                this.d = JSONLexer.EOI;
                this.c = i6 + b;
                c2 = 26;
                break;
            }
            this.c = i6 + 1;
            this.d = cArr[i6];
            b2 = b;
        }
        this.m = (byte) 0;
        if (c2 == '.') {
            this.k = (byte) 2;
            int i7 = this.c;
            this.c = i7 + 1;
            this.d = cArr[i7];
            while (true) {
                c2 = this.d;
                if (c2 < '0' || c2 > '9') {
                    break;
                }
                this.m = (byte) (this.m + b);
                if (b3 == 0) {
                    long j3 = (j * 10) + ((long) (c2 - '0'));
                    if (j3 < j) {
                        b3 = b;
                    } else {
                        j = j3;
                    }
                }
                int i8 = this.c;
                if (i8 == this.A) {
                    this.d = JSONLexer.EOI;
                    this.c = i8 + b;
                    c2 = 26;
                    break;
                }
                this.c = i8 + 1;
                this.d = cArr[i8];
            }
        }
        boolean z4 = b;
        long j4 = j;
        if (c2 == 'e' || c2 == 'E') {
            int i9 = this.c;
            int i10 = i9 + 1;
            this.c = i10;
            char c5 = cArr[i9];
            this.d = c5;
            if (c5 == '-') {
                this.c = i9 + 2;
                this.d = cArr[i10];
                objArr = z4 ? 1 : 0;
            } else {
                if (c5 == '+') {
                    this.c = i9 + 2;
                    this.d = cArr[i10];
                }
                objArr = null;
            }
            i = 0;
            while (true) {
                c2 = this.d;
                if (c2 < '0' || c2 > '9') {
                    break;
                }
                i = (i * 10) + (c2 - '0');
                if (i > 1023) {
                    cg2.a("too large exp value : ", i);
                    return 0.0d;
                }
                int i11 = this.c;
                if (i11 == this.A) {
                    this.d = JSONLexer.EOI;
                    this.c = i11 + 1;
                    c2 = 26;
                    break;
                }
                this.c = i11 + 1;
                this.d = cArr[i11];
            }
            if (objArr != null) {
                i = -i;
            }
            this.l = (short) i;
            this.k = (byte) 2;
        } else {
            i = 0;
        }
        int i12 = this.c;
        if (i12 != i5) {
            D = 0.0d;
            z = false;
        } else if (c2 == 'n') {
            int i13 = i12 + 1;
            this.c = i13;
            if (cArr[i12] == 'u') {
                int i14 = i12 + 2;
                this.c = i14;
                if (cArr[i13] == 'l') {
                    int i15 = i12 + 3;
                    this.c = i15;
                    if (cArr[i14] == 'l') {
                        if ((this.a.p & xf2$d.ErrorOnNullForPrimitives.mask) != 0) {
                            he2.a(s0("long value not support input null"));
                            return 0.0d;
                        }
                        this.h = z4;
                        if (i15 == this.A) {
                            this.d = JSONLexer.EOI;
                            this.c = i12 + 4;
                        } else {
                            this.c = i12 + 4;
                            this.d = cArr[i15];
                        }
                        D = 0.0d;
                        z = true;
                    }
                }
            }
            D = 0.0d;
            z = false;
        } else {
            if (c2 == 't') {
                int i16 = i12 + 1;
                this.c = i16;
                if (cArr[i12] == 'r') {
                    int i17 = i12 + 2;
                    this.c = i17;
                    if (cArr[i16] == 'u') {
                        int i18 = i12 + 3;
                        this.c = i18;
                        if (cArr[i17] == 'e') {
                            if (i18 == this.A) {
                                this.d = JSONLexer.EOI;
                                this.c = i12 + 4;
                            } else {
                                this.c = i12 + 4;
                                this.d = cArr[i18];
                            }
                            D = 1.0d;
                            z = true;
                        }
                    }
                }
            } else if (c2 == 'f') {
                int i19 = i12 + 1;
                this.c = i19;
                if (cArr[i12] == 'a') {
                    int i20 = i12 + 2;
                    this.c = i20;
                    if (cArr[i19] == 'l') {
                        int i21 = i12 + 3;
                        this.c = i21;
                        if (cArr[i20] == 's') {
                            int i22 = i12 + 4;
                            this.c = i22;
                            if (cArr[i21] == 'e') {
                                if (i22 == this.A) {
                                    this.d = JSONLexer.EOI;
                                    this.c = i12 + 5;
                                } else {
                                    this.c = i12 + 5;
                                    this.d = cArr[i22];
                                }
                                D = 0.0d;
                                z = true;
                            }
                        }
                    }
                }
            } else {
                if (c2 == '{' && c4 == 0) {
                    if (!y2().isEmpty()) {
                        he2.a(r0());
                        return 0.0d;
                    }
                    this.h = true;
                } else if (c2 == '[' && c4 == 0) {
                    if (!x1().isEmpty()) {
                        he2.a(r0());
                        return 0.0d;
                    }
                    this.h = true;
                }
                D = 0.0d;
                z = true;
            }
            D = 0.0d;
            z = false;
        }
        int i23 = this.c;
        int i24 = i23 - i5;
        String strE2 = null;
        if (c4 != 0) {
            if (this.d != c4) {
                this.c = i23 - 1;
                this.d = c4;
                strE2 = E2();
            }
            int i25 = this.c;
            if (i25 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                this.c = i25 + 1;
                this.d = cArr[i25];
            }
        }
        if (z) {
            z2 = true;
        } else {
            if (b3 == 0) {
                byte b4 = this.m;
                if (j4 != 0) {
                    int i26 = b4 - i;
                    if (i26 == 0) {
                        double d2 = j4;
                        if (this.j) {
                            d2 = -d2;
                        }
                        D = d2;
                        i2 = i5;
                    } else {
                        double d3 = j4;
                        i2 = i5;
                        if (((long) d3) == j4) {
                            if (i26 > 0) {
                                double[] dArr2 = ce2.w;
                                if (i26 < dArr2.length) {
                                    d = d3 / dArr2[i26];
                                    if (this.j) {
                                        D = -d;
                                    } else {
                                        D = d;
                                    }
                                } else if (i26 < 0) {
                                    dArr = ce2.w;
                                    if (i26 > (-dArr.length)) {
                                        d = d3 * dArr[-i26];
                                        if (this.j) {
                                            D = -d;
                                        } else {
                                            D = d;
                                        }
                                    }
                                    if (z3 && i26 > -128 && i26 < 128) {
                                        D = c55.e(this.j ? -1 : 1, j4, i26);
                                    }
                                }
                            } else if (i26 < 0) {
                                dArr = ce2.w;
                                if (i26 > (-dArr.length)) {
                                    d = d3 * dArr[-i26];
                                    if (this.j) {
                                        D = -d;
                                    } else {
                                        D = d;
                                    }
                                }
                                if (z3) {
                                }
                            }
                        }
                        z3 = z;
                        if (z3) {
                        }
                    }
                    z3 = true;
                    if (z3) {
                    }
                } else if (b4 == 1) {
                    i2 = i5;
                    D = 0.0d;
                } else {
                    i2 = i5;
                    z3 = z;
                }
                z3 = true;
            } else {
                i2 = i5;
                z3 = z;
            }
            if (z3) {
                z2 = true;
            } else if (strE2 != null) {
                try {
                    D = Double.parseDouble(strE2);
                    z2 = true;
                } catch (NumberFormatException e) {
                    od2.a(r0(), e);
                    return 0.0d;
                }
            } else {
                z2 = true;
                D = c55.D(cArr, i2 - 1, i24);
            }
            char c6 = this.d;
            if (c6 == 'L' || c6 == 'F' || c6 == 'D' || c6 == 'B' || c6 == 'S') {
                if (c6 == 'B') {
                    this.k = (byte) 9;
                } else if (c6 == 'D') {
                    this.k = Command.INFO_IS_TWS;
                } else if (c6 == 'F') {
                    this.k = (byte) 12;
                } else if (c6 == 'L') {
                    this.k = Command.INFO_AUTO_ANSWER;
                } else if (c6 == 'S') {
                    this.k = (byte) 10;
                }
                int i27 = this.c;
                if (i27 >= this.A) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i27 + 1;
                    this.d = cArr[i27];
                }
            }
        }
        while (true) {
            c3 = this.d;
            if (c3 > ' ' || ((1 << c3) & 4294981376L) == 0) {
                break;
            }
            int i28 = this.c;
            if (i28 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                this.c = i28 + 1;
                this.d = cArr[i28];
            }
        }
        boolean z5 = c3 == ',' ? z2 : false;
        this.e = z5;
        if (z5) {
            int i29 = this.c;
            if (i29 >= this.A) {
                this.d = JSONLexer.EOI;
                return D;
            }
            this.c = i29 + 1;
            this.d = cArr[i29];
            while (true) {
                char c7 = this.d;
                if (c7 > ' ' || ((1 << c7) & 4294981376L) == 0) {
                    break;
                }
                int i30 = this.c;
                if (i30 >= this.A) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i30 + 1;
                    this.d = cArr[i30];
                }
            }
        }
        return D;
    }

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
    /* JADX WARN: Code duplicated, block: B:88:0x018e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0136 A[SYNTHETIC] */
    @Override // defpackage.xf2
    public final long I2() {
        long j;
        int i;
        char c;
        char c2;
        boolean z;
        int i2;
        char[] cArr;
        char c3;
        int i3;
        char c4;
        long j2;
        char cS;
        long j3;
        long j4;
        char c5 = this.d;
        if (c5 != '\"' && c5 != '\'') {
            return -1L;
        }
        this.f = false;
        int i4 = this.c;
        this.B = i4;
        int i5 = 0;
        long j5 = 0;
        while (true) {
            if (i4 < this.A) {
                char[] cArr2 = this.x;
                char cS2 = cArr2[i4];
                if (cS2 != c5) {
                    if (cS2 == '\\') {
                        this.f = true;
                        int i6 = i4 + 1;
                        j = 0;
                        char c6 = cArr2[i6];
                        if (c6 == 'u') {
                            char c7 = cArr2[i4 + 2];
                            char c8 = cArr2[i4 + 3];
                            char c9 = cArr2[i4 + 4];
                            i4 += 5;
                            cS2 = xf2.S(c7, c8, c9, cArr2[i4]);
                        } else if (c6 != 'x') {
                            i4 = i6;
                            cS2 = l(c6);
                        } else {
                            char c10 = cArr2[i4 + 2];
                            i4 += 3;
                            cS2 = xf2.R(c10, cArr2[i4]);
                        }
                    } else {
                        j = 0;
                    }
                    if (cS2 > 255 || i5 >= 8 || (i5 == 0 && cS2 == 0)) {
                        i4 = this.B;
                        j5 = j;
                    } else {
                        switch (i5) {
                            case 0:
                                j5 = (byte) cS2;
                                continue;
                                i4++;
                                i5++;
                                break;
                            case 1:
                                j3 = ((byte) cS2) << 8;
                                j4 = 255;
                                break;
                            case 2:
                                j3 = ((byte) cS2) << Command.INFO_FW_CHECKSUM;
                                j4 = 65535;
                                break;
                            case 3:
                                j3 = ((byte) cS2) << 24;
                                j4 = 16777215;
                                break;
                            case 4:
                                j3 = ((long) ((byte) cS2)) << 32;
                                j4 = 4294967295L;
                                break;
                            case 5:
                                j3 = ((long) ((byte) cS2)) << 40;
                                j4 = 1099511627775L;
                                break;
                            case 6:
                                j3 = ((long) ((byte) cS2)) << 48;
                                j4 = 281474976710655L;
                                break;
                            case 7:
                                j3 = ((long) ((byte) cS2)) << 56;
                                j4 = 72057594037927935L;
                                break;
                            default:
                                continue;
                                i4++;
                                i5++;
                                break;
                        }
                        j5 = (j5 & j4) + j3;
                        i4++;
                        i5++;
                    }
                } else if (i5 == 0) {
                    i4 = this.B;
                    j5 = 0;
                } else {
                    this.D = i5;
                    this.C = i4;
                    i4++;
                }
                if (j5 == j) {
                    j5 = -3750763034362895579L;
                    i2 = 0;
                    while (true) {
                        cArr = this.x;
                        c3 = cArr[i4];
                        if (c3 == '\\') {
                            this.f = true;
                            i3 = i4 + 1;
                            c4 = cArr[i3];
                            if (c4 != 'u') {
                                if (c4 != 'x') {
                                    cS = l(c4);
                                } else {
                                    char c11 = cArr[i4 + 2];
                                    int i7 = i4 + 3;
                                    cS = xf2.R(c11, cArr[i7]);
                                    i3 = i7;
                                }
                                j2 = 1099511628211L;
                            } else {
                                char c12 = cArr[i4 + 2];
                                char c13 = cArr[i4 + 3];
                                j2 = 1099511628211L;
                                char c14 = cArr[i4 + 4];
                                int i8 = i4 + 5;
                                cS = xf2.S(c12, c13, c14, cArr[i8]);
                                i3 = i8;
                            }
                            j5 = (((long) cS) ^ j5) * j2;
                            i4 = i3 + 1;
                        } else if (c3 == '\"') {
                            this.D = i2;
                            this.C = i4;
                            this.s = null;
                            i4++;
                        } else {
                            i4++;
                            j5 = (((long) c3) ^ j5) * 1099511628211L;
                        }
                        i2++;
                    }
                }
                i = this.A;
                c = JSONLexer.EOI;
                if (i4 == i) {
                    c2 = 26;
                } else {
                    c2 = this.x[i4];
                }
                while (c2 <= ' ' && ((1 << c2) & 4294981376L) != j) {
                    i4++;
                    c2 = this.x[i4];
                }
                if (c2 == ',') {
                    z = true;
                } else {
                    z = false;
                }
                this.e = z;
                if (z) {
                    i4++;
                    if (i4 != this.A) {
                        c = this.x[i4];
                    }
                    while (c <= ' ' && ((1 << c) & 4294981376L) != j) {
                        i4++;
                        c = this.x[i4];
                    }
                    c2 = c;
                }
                this.c = i4 + 1;
                this.d = c2;
                return j5;
            }
            j = 0;
            if (j5 == j) {
                j5 = -3750763034362895579L;
                i2 = 0;
                while (true) {
                    cArr = this.x;
                    c3 = cArr[i4];
                    if (c3 == '\\') {
                        this.f = true;
                        i3 = i4 + 1;
                        c4 = cArr[i3];
                        if (c4 != 'u') {
                            if (c4 != 'x') {
                                cS = l(c4);
                            } else {
                                char c15 = cArr[i4 + 2];
                                int i9 = i4 + 3;
                                cS = xf2.R(c15, cArr[i9]);
                                i3 = i9;
                            }
                            j2 = 1099511628211L;
                        } else {
                            char c16 = cArr[i4 + 2];
                            char c17 = cArr[i4 + 3];
                            j2 = 1099511628211L;
                            char c18 = cArr[i4 + 4];
                            int i10 = i4 + 5;
                            cS = xf2.S(c16, c17, c18, cArr[i10]);
                            i3 = i10;
                        }
                        j5 = (((long) cS) ^ j5) * j2;
                        i4 = i3 + 1;
                    } else if (c3 == '\"') {
                        this.D = i2;
                        this.C = i4;
                        this.s = null;
                        i4++;
                    } else {
                        i4++;
                        j5 = (((long) c3) ^ j5) * 1099511628211L;
                    }
                    i2++;
                }
            }
            i = this.A;
            c = JSONLexer.EOI;
            if (i4 == i) {
                c2 = 26;
            } else {
                c2 = this.x[i4];
            }
            while (c2 <= ' ') {
                i4++;
                c2 = this.x[i4];
            }
            if (c2 == ',') {
                z = true;
            } else {
                z = false;
            }
            this.e = z;
            if (z) {
                i4++;
                if (i4 != this.A) {
                    c = this.x[i4];
                }
                while (c <= ' ') {
                    i4++;
                    c = this.x[i4];
                }
                c2 = c;
            }
            this.c = i4 + 1;
            this.d = c2;
            return j5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:342:0x0807 A[PHI: r0 r17 r28 r29
  0x0807: PHI (r0v69 bg2) = 
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v0 bg2)
  (r0v26 bg2)
  (r0v0 bg2)
 binds: [B:336:0x07fa, B:338:0x07fe, B:340:0x0802, B:326:0x07c6, B:328:0x07ca, B:330:0x07ce, B:332:0x07d2, B:315:0x0780, B:317:0x0784, B:319:0x0788, B:321:0x078c, B:323:0x0790, B:302:0x072c, B:304:0x0730, B:306:0x0734, B:308:0x0738, B:310:0x073c, B:312:0x0740, B:287:0x06cb, B:289:0x06cf, B:291:0x06d3, B:293:0x06d7, B:295:0x06db, B:297:0x06df, B:299:0x06e3, B:269:0x0659, B:271:0x065d, B:273:0x0661, B:275:0x0665, B:277:0x0669, B:279:0x066d, B:281:0x0671, B:283:0x0675, B:250:0x05dd, B:252:0x05e1, B:254:0x05e5, B:256:0x05e9, B:258:0x05ed, B:260:0x05f1, B:262:0x05f5, B:264:0x05f9, B:266:0x05fd, B:229:0x0557, B:231:0x055b, B:233:0x055f, B:235:0x0563, B:237:0x0567, B:239:0x056b, B:241:0x056f, B:243:0x0573, B:245:0x0577, B:247:0x057b, B:206:0x04c6, B:208:0x04ca, B:210:0x04ce, B:212:0x04d2, B:214:0x04d6, B:216:0x04da, B:218:0x04de, B:220:0x04e2, B:222:0x04e6, B:224:0x04ea, B:226:0x04ee, B:181:0x042b, B:183:0x042f, B:185:0x0433, B:187:0x0437, B:189:0x043b, B:191:0x043f, B:193:0x0443, B:195:0x0447, B:197:0x044b, B:199:0x044f, B:201:0x0453, B:203:0x0457, B:154:0x0382, B:156:0x0386, B:158:0x038a, B:160:0x038e, B:162:0x0392, B:164:0x0396, B:166:0x039a, B:168:0x039e, B:170:0x03a2, B:172:0x03a6, B:174:0x03aa, B:176:0x03ae, B:178:0x03b2, B:124:0x02c8, B:126:0x02cc, B:128:0x02d0, B:130:0x02d4, B:132:0x02d8, B:134:0x02dc, B:136:0x02e0, B:138:0x02e4, B:140:0x02e8, B:142:0x02ec, B:144:0x02f0, B:146:0x02f4, B:148:0x02f8, B:150:0x02fc, B:91:0x01a8, B:57:0x00bc] A[DONT_GENERATE, DONT_INLINE]
  0x0807: PHI (r17v19 long) = 
  (r17v0 long)
  (r17v0 long)
  (r17v0 long)
  (r17v2 long)
  (r17v2 long)
  (r17v2 long)
  (r17v2 long)
  (r17v3 long)
  (r17v3 long)
  (r17v3 long)
  (r17v3 long)
  (r17v3 long)
  (r17v4 long)
  (r17v4 long)
  (r17v4 long)
  (r17v4 long)
  (r17v4 long)
  (r17v4 long)
  (r17v5 long)
  (r17v5 long)
  (r17v5 long)
  (r17v5 long)
  (r17v5 long)
  (r17v5 long)
  (r17v5 long)
  (r17v7 long)
  (r17v7 long)
  (r17v7 long)
  (r17v7 long)
  (r17v7 long)
  (r17v7 long)
  (r17v7 long)
  (r17v7 long)
  (r17v8 long)
  (r17v8 long)
  (r17v8 long)
  (r17v8 long)
  (r17v8 long)
  (r17v8 long)
  (r17v8 long)
  (r17v8 long)
  (r17v8 long)
  (r17v9 long)
  (r17v9 long)
  (r17v9 long)
  (r17v9 long)
  (r17v9 long)
  (r17v9 long)
  (r17v9 long)
  (r17v9 long)
  (r17v9 long)
  (r17v9 long)
  (r17v10 long)
  (r17v10 long)
  (r17v10 long)
  (r17v10 long)
  (r17v10 long)
  (r17v10 long)
  (r17v10 long)
  (r17v10 long)
  (r17v10 long)
  (r17v10 long)
  (r17v10 long)
  (r17v11 long)
  (r17v11 long)
  (r17v11 long)
  (r17v11 long)
  (r17v11 long)
  (r17v11 long)
  (r17v11 long)
  (r17v11 long)
  (r17v11 long)
  (r17v11 long)
  (r17v11 long)
  (r17v11 long)
  (r17v12 long)
  (r17v12 long)
  (r17v12 long)
  (r17v12 long)
  (r17v12 long)
  (r17v12 long)
  (r17v12 long)
  (r17v12 long)
  (r17v12 long)
  (r17v12 long)
  (r17v12 long)
  (r17v12 long)
  (r17v12 long)
  (r17v14 long)
  (r17v14 long)
  (r17v14 long)
  (r17v14 long)
  (r17v14 long)
  (r17v14 long)
  (r17v14 long)
  (r17v14 long)
  (r17v14 long)
  (r17v14 long)
  (r17v14 long)
  (r17v14 long)
  (r17v14 long)
  (r17v14 long)
  (r17v16 long)
  (r17v20 long)
 binds: [B:336:0x07fa, B:338:0x07fe, B:340:0x0802, B:326:0x07c6, B:328:0x07ca, B:330:0x07ce, B:332:0x07d2, B:315:0x0780, B:317:0x0784, B:319:0x0788, B:321:0x078c, B:323:0x0790, B:302:0x072c, B:304:0x0730, B:306:0x0734, B:308:0x0738, B:310:0x073c, B:312:0x0740, B:287:0x06cb, B:289:0x06cf, B:291:0x06d3, B:293:0x06d7, B:295:0x06db, B:297:0x06df, B:299:0x06e3, B:269:0x0659, B:271:0x065d, B:273:0x0661, B:275:0x0665, B:277:0x0669, B:279:0x066d, B:281:0x0671, B:283:0x0675, B:250:0x05dd, B:252:0x05e1, B:254:0x05e5, B:256:0x05e9, B:258:0x05ed, B:260:0x05f1, B:262:0x05f5, B:264:0x05f9, B:266:0x05fd, B:229:0x0557, B:231:0x055b, B:233:0x055f, B:235:0x0563, B:237:0x0567, B:239:0x056b, B:241:0x056f, B:243:0x0573, B:245:0x0577, B:247:0x057b, B:206:0x04c6, B:208:0x04ca, B:210:0x04ce, B:212:0x04d2, B:214:0x04d6, B:216:0x04da, B:218:0x04de, B:220:0x04e2, B:222:0x04e6, B:224:0x04ea, B:226:0x04ee, B:181:0x042b, B:183:0x042f, B:185:0x0433, B:187:0x0437, B:189:0x043b, B:191:0x043f, B:193:0x0443, B:195:0x0447, B:197:0x044b, B:199:0x044f, B:201:0x0453, B:203:0x0457, B:154:0x0382, B:156:0x0386, B:158:0x038a, B:160:0x038e, B:162:0x0392, B:164:0x0396, B:166:0x039a, B:168:0x039e, B:170:0x03a2, B:172:0x03a6, B:174:0x03aa, B:176:0x03ae, B:178:0x03b2, B:124:0x02c8, B:126:0x02cc, B:128:0x02d0, B:130:0x02d4, B:132:0x02d8, B:134:0x02dc, B:136:0x02e0, B:138:0x02e4, B:140:0x02e8, B:142:0x02ec, B:144:0x02f0, B:146:0x02f4, B:148:0x02f8, B:150:0x02fc, B:91:0x01a8, B:57:0x00bc] A[DONT_GENERATE, DONT_INLINE]
  0x0807: PHI (r28v19 int) = 
  (r28v0 int)
  (r28v0 int)
  (r28v0 int)
  (r28v2 int)
  (r28v2 int)
  (r28v2 int)
  (r28v2 int)
  (r28v3 int)
  (r28v3 int)
  (r28v3 int)
  (r28v3 int)
  (r28v3 int)
  (r28v4 int)
  (r28v4 int)
  (r28v4 int)
  (r28v4 int)
  (r28v4 int)
  (r28v4 int)
  (r28v5 int)
  (r28v5 int)
  (r28v5 int)
  (r28v5 int)
  (r28v5 int)
  (r28v5 int)
  (r28v5 int)
  (r28v7 int)
  (r28v7 int)
  (r28v7 int)
  (r28v7 int)
  (r28v7 int)
  (r28v7 int)
  (r28v7 int)
  (r28v7 int)
  (r28v8 int)
  (r28v8 int)
  (r28v8 int)
  (r28v8 int)
  (r28v8 int)
  (r28v8 int)
  (r28v8 int)
  (r28v8 int)
  (r28v8 int)
  (r28v9 int)
  (r28v9 int)
  (r28v9 int)
  (r28v9 int)
  (r28v9 int)
  (r28v9 int)
  (r28v9 int)
  (r28v9 int)
  (r28v9 int)
  (r28v9 int)
  (r28v10 int)
  (r28v10 int)
  (r28v10 int)
  (r28v10 int)
  (r28v10 int)
  (r28v10 int)
  (r28v10 int)
  (r28v10 int)
  (r28v10 int)
  (r28v10 int)
  (r28v10 int)
  (r28v11 int)
  (r28v11 int)
  (r28v11 int)
  (r28v11 int)
  (r28v11 int)
  (r28v11 int)
  (r28v11 int)
  (r28v11 int)
  (r28v11 int)
  (r28v11 int)
  (r28v11 int)
  (r28v11 int)
  (r28v12 int)
  (r28v12 int)
  (r28v12 int)
  (r28v12 int)
  (r28v12 int)
  (r28v12 int)
  (r28v12 int)
  (r28v12 int)
  (r28v12 int)
  (r28v12 int)
  (r28v12 int)
  (r28v12 int)
  (r28v12 int)
  (r28v14 int)
  (r28v14 int)
  (r28v14 int)
  (r28v14 int)
  (r28v14 int)
  (r28v14 int)
  (r28v14 int)
  (r28v14 int)
  (r28v14 int)
  (r28v14 int)
  (r28v14 int)
  (r28v14 int)
  (r28v14 int)
  (r28v14 int)
  (r28v16 int)
  (r28v20 int)
 binds: [B:336:0x07fa, B:338:0x07fe, B:340:0x0802, B:326:0x07c6, B:328:0x07ca, B:330:0x07ce, B:332:0x07d2, B:315:0x0780, B:317:0x0784, B:319:0x0788, B:321:0x078c, B:323:0x0790, B:302:0x072c, B:304:0x0730, B:306:0x0734, B:308:0x0738, B:310:0x073c, B:312:0x0740, B:287:0x06cb, B:289:0x06cf, B:291:0x06d3, B:293:0x06d7, B:295:0x06db, B:297:0x06df, B:299:0x06e3, B:269:0x0659, B:271:0x065d, B:273:0x0661, B:275:0x0665, B:277:0x0669, B:279:0x066d, B:281:0x0671, B:283:0x0675, B:250:0x05dd, B:252:0x05e1, B:254:0x05e5, B:256:0x05e9, B:258:0x05ed, B:260:0x05f1, B:262:0x05f5, B:264:0x05f9, B:266:0x05fd, B:229:0x0557, B:231:0x055b, B:233:0x055f, B:235:0x0563, B:237:0x0567, B:239:0x056b, B:241:0x056f, B:243:0x0573, B:245:0x0577, B:247:0x057b, B:206:0x04c6, B:208:0x04ca, B:210:0x04ce, B:212:0x04d2, B:214:0x04d6, B:216:0x04da, B:218:0x04de, B:220:0x04e2, B:222:0x04e6, B:224:0x04ea, B:226:0x04ee, B:181:0x042b, B:183:0x042f, B:185:0x0433, B:187:0x0437, B:189:0x043b, B:191:0x043f, B:193:0x0443, B:195:0x0447, B:197:0x044b, B:199:0x044f, B:201:0x0453, B:203:0x0457, B:154:0x0382, B:156:0x0386, B:158:0x038a, B:160:0x038e, B:162:0x0392, B:164:0x0396, B:166:0x039a, B:168:0x039e, B:170:0x03a2, B:172:0x03a6, B:174:0x03aa, B:176:0x03ae, B:178:0x03b2, B:124:0x02c8, B:126:0x02cc, B:128:0x02d0, B:130:0x02d4, B:132:0x02d8, B:134:0x02dc, B:136:0x02e0, B:138:0x02e4, B:140:0x02e8, B:142:0x02ec, B:144:0x02f0, B:146:0x02f4, B:148:0x02f8, B:150:0x02fc, B:91:0x01a8, B:57:0x00bc] A[DONT_GENERATE, DONT_INLINE]
  0x0807: PHI (r29v19 int) = 
  (r29v0 int)
  (r29v0 int)
  (r29v0 int)
  (r29v2 int)
  (r29v2 int)
  (r29v2 int)
  (r29v2 int)
  (r29v3 int)
  (r29v3 int)
  (r29v3 int)
  (r29v3 int)
  (r29v3 int)
  (r29v4 int)
  (r29v4 int)
  (r29v4 int)
  (r29v4 int)
  (r29v4 int)
  (r29v4 int)
  (r29v5 int)
  (r29v5 int)
  (r29v5 int)
  (r29v5 int)
  (r29v5 int)
  (r29v5 int)
  (r29v5 int)
  (r29v7 int)
  (r29v7 int)
  (r29v7 int)
  (r29v7 int)
  (r29v7 int)
  (r29v7 int)
  (r29v7 int)
  (r29v7 int)
  (r29v8 int)
  (r29v8 int)
  (r29v8 int)
  (r29v8 int)
  (r29v8 int)
  (r29v8 int)
  (r29v8 int)
  (r29v8 int)
  (r29v8 int)
  (r29v9 int)
  (r29v9 int)
  (r29v9 int)
  (r29v9 int)
  (r29v9 int)
  (r29v9 int)
  (r29v9 int)
  (r29v9 int)
  (r29v9 int)
  (r29v9 int)
  (r29v10 int)
  (r29v10 int)
  (r29v10 int)
  (r29v10 int)
  (r29v10 int)
  (r29v10 int)
  (r29v10 int)
  (r29v10 int)
  (r29v10 int)
  (r29v10 int)
  (r29v10 int)
  (r29v11 int)
  (r29v11 int)
  (r29v11 int)
  (r29v11 int)
  (r29v11 int)
  (r29v11 int)
  (r29v11 int)
  (r29v11 int)
  (r29v11 int)
  (r29v11 int)
  (r29v11 int)
  (r29v11 int)
  (r29v12 int)
  (r29v12 int)
  (r29v12 int)
  (r29v12 int)
  (r29v12 int)
  (r29v12 int)
  (r29v12 int)
  (r29v12 int)
  (r29v12 int)
  (r29v12 int)
  (r29v12 int)
  (r29v12 int)
  (r29v12 int)
  (r29v14 int)
  (r29v14 int)
  (r29v14 int)
  (r29v14 int)
  (r29v14 int)
  (r29v14 int)
  (r29v14 int)
  (r29v14 int)
  (r29v14 int)
  (r29v14 int)
  (r29v14 int)
  (r29v14 int)
  (r29v14 int)
  (r29v14 int)
  (r29v16 int)
  (r29v20 int)
 binds: [B:336:0x07fa, B:338:0x07fe, B:340:0x0802, B:326:0x07c6, B:328:0x07ca, B:330:0x07ce, B:332:0x07d2, B:315:0x0780, B:317:0x0784, B:319:0x0788, B:321:0x078c, B:323:0x0790, B:302:0x072c, B:304:0x0730, B:306:0x0734, B:308:0x0738, B:310:0x073c, B:312:0x0740, B:287:0x06cb, B:289:0x06cf, B:291:0x06d3, B:293:0x06d7, B:295:0x06db, B:297:0x06df, B:299:0x06e3, B:269:0x0659, B:271:0x065d, B:273:0x0661, B:275:0x0665, B:277:0x0669, B:279:0x066d, B:281:0x0671, B:283:0x0675, B:250:0x05dd, B:252:0x05e1, B:254:0x05e5, B:256:0x05e9, B:258:0x05ed, B:260:0x05f1, B:262:0x05f5, B:264:0x05f9, B:266:0x05fd, B:229:0x0557, B:231:0x055b, B:233:0x055f, B:235:0x0563, B:237:0x0567, B:239:0x056b, B:241:0x056f, B:243:0x0573, B:245:0x0577, B:247:0x057b, B:206:0x04c6, B:208:0x04ca, B:210:0x04ce, B:212:0x04d2, B:214:0x04d6, B:216:0x04da, B:218:0x04de, B:220:0x04e2, B:222:0x04e6, B:224:0x04ea, B:226:0x04ee, B:181:0x042b, B:183:0x042f, B:185:0x0433, B:187:0x0437, B:189:0x043b, B:191:0x043f, B:193:0x0443, B:195:0x0447, B:197:0x044b, B:199:0x044f, B:201:0x0453, B:203:0x0457, B:154:0x0382, B:156:0x0386, B:158:0x038a, B:160:0x038e, B:162:0x0392, B:164:0x0396, B:166:0x039a, B:168:0x039e, B:170:0x03a2, B:172:0x03a6, B:174:0x03aa, B:176:0x03ae, B:178:0x03b2, B:124:0x02c8, B:126:0x02cc, B:128:0x02d0, B:130:0x02d4, B:132:0x02d8, B:134:0x02dc, B:136:0x02e0, B:138:0x02e4, B:140:0x02e8, B:142:0x02ec, B:144:0x02f0, B:146:0x02f4, B:148:0x02f8, B:150:0x02fc, B:91:0x01a8, B:57:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:345:0x080e  */
    /* JADX WARN: Code duplicated, block: B:347:0x0812  */
    /* JADX WARN: Code duplicated, block: B:349:0x081d  */
    /* JADX WARN: Code duplicated, block: B:351:0x0821  */
    /* JADX WARN: Code duplicated, block: B:352:0x082b  */
    /* JADX WARN: Code duplicated, block: B:355:0x083f  */
    /* JADX WARN: Code duplicated, block: B:357:0x0849  */
    /* JADX WARN: Code duplicated, block: B:361:0x0852  */
    /* JADX WARN: Code duplicated, block: B:363:0x0861  */
    /* JADX WARN: Code duplicated, block: B:365:0x0865  */
    /* JADX WARN: Code duplicated, block: B:366:0x086a  */
    /* JADX WARN: Code duplicated, block: B:369:0x087c  */
    /* JADX WARN: Code duplicated, block: B:371:0x0882  */
    /* JADX WARN: Code duplicated, block: B:373:0x0885  */
    /* JADX WARN: Code duplicated, block: B:376:0x088d  */
    /* JADX WARN: Code duplicated, block: B:378:0x0892  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a8 A[PHI: r17 r28 r29
  0x01a8: PHI (r17v16 long) = 
  (r17v15 long)
  (r17v15 long)
  (r17v15 long)
  (r17v15 long)
  (r17v15 long)
  (r17v15 long)
  (r17v15 long)
  (r17v15 long)
  (r17v15 long)
  (r17v15 long)
  (r17v15 long)
  (r17v15 long)
  (r17v15 long)
  (r17v15 long)
  (r17v15 long)
  (r17v17 long)
  (r17v17 long)
  (r17v17 long)
  (r17v17 long)
  (r17v17 long)
  (r17v17 long)
  (r17v17 long)
  (r17v17 long)
  (r17v17 long)
  (r17v17 long)
  (r17v17 long)
  (r17v17 long)
  (r17v17 long)
  (r17v17 long)
  (r17v17 long)
  (r17v17 long)
 binds: [B:93:0x0200, B:95:0x0204, B:97:0x0208, B:99:0x020c, B:101:0x0210, B:103:0x0214, B:105:0x0218, B:107:0x021c, B:109:0x0220, B:111:0x0224, B:113:0x0228, B:115:0x022c, B:117:0x0230, B:119:0x0234, B:121:0x0238, B:59:0x0122, B:61:0x0126, B:63:0x012a, B:65:0x012e, B:67:0x0132, B:69:0x0136, B:71:0x013a, B:73:0x013e, B:75:0x0142, B:77:0x0146, B:79:0x014a, B:81:0x014e, B:83:0x0152, B:85:0x0156, B:87:0x015a, B:89:0x0162] A[DONT_GENERATE, DONT_INLINE]
  0x01a8: PHI (r28v16 int) = 
  (r28v15 int)
  (r28v15 int)
  (r28v15 int)
  (r28v15 int)
  (r28v15 int)
  (r28v15 int)
  (r28v15 int)
  (r28v15 int)
  (r28v15 int)
  (r28v15 int)
  (r28v15 int)
  (r28v15 int)
  (r28v15 int)
  (r28v15 int)
  (r28v15 int)
  (r28v17 int)
  (r28v17 int)
  (r28v17 int)
  (r28v17 int)
  (r28v17 int)
  (r28v17 int)
  (r28v17 int)
  (r28v17 int)
  (r28v17 int)
  (r28v17 int)
  (r28v17 int)
  (r28v17 int)
  (r28v17 int)
  (r28v17 int)
  (r28v17 int)
  (r28v17 int)
 binds: [B:93:0x0200, B:95:0x0204, B:97:0x0208, B:99:0x020c, B:101:0x0210, B:103:0x0214, B:105:0x0218, B:107:0x021c, B:109:0x0220, B:111:0x0224, B:113:0x0228, B:115:0x022c, B:117:0x0230, B:119:0x0234, B:121:0x0238, B:59:0x0122, B:61:0x0126, B:63:0x012a, B:65:0x012e, B:67:0x0132, B:69:0x0136, B:71:0x013a, B:73:0x013e, B:75:0x0142, B:77:0x0146, B:79:0x014a, B:81:0x014e, B:83:0x0152, B:85:0x0156, B:87:0x015a, B:89:0x0162] A[DONT_GENERATE, DONT_INLINE]
  0x01a8: PHI (r29v16 int) = 
  (r29v15 int)
  (r29v15 int)
  (r29v15 int)
  (r29v15 int)
  (r29v15 int)
  (r29v15 int)
  (r29v15 int)
  (r29v15 int)
  (r29v15 int)
  (r29v15 int)
  (r29v15 int)
  (r29v15 int)
  (r29v15 int)
  (r29v15 int)
  (r29v15 int)
  (r29v17 int)
  (r29v17 int)
  (r29v17 int)
  (r29v17 int)
  (r29v17 int)
  (r29v17 int)
  (r29v17 int)
  (r29v17 int)
  (r29v17 int)
  (r29v17 int)
  (r29v17 int)
  (r29v17 int)
  (r29v17 int)
  (r29v17 int)
  (r29v17 int)
  (r29v17 int)
 binds: [B:93:0x0200, B:95:0x0204, B:97:0x0208, B:99:0x020c, B:101:0x0210, B:103:0x0214, B:105:0x0218, B:107:0x021c, B:109:0x0220, B:111:0x0224, B:113:0x0228, B:115:0x022c, B:117:0x0230, B:119:0x0234, B:121:0x0238, B:59:0x0122, B:61:0x0126, B:63:0x012a, B:65:0x012e, B:67:0x0132, B:69:0x0136, B:71:0x013a, B:73:0x013e, B:75:0x0142, B:77:0x0146, B:79:0x014a, B:81:0x014e, B:83:0x0152, B:85:0x0156, B:87:0x015a, B:89:0x0162] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.xf2
    public final String J1() {
        int i;
        int i2;
        long j;
        char c;
        char c2;
        int i3;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i4;
        int i5;
        ce2$d[] ce2_dArr;
        int length;
        ce2$d ce2_d;
        String str;
        String str2;
        ce2$c[] ce2_cArr;
        int length2;
        ce2$c ce2_c;
        String str3;
        String str4;
        bg2 bg2Var = this;
        char c3 = bg2Var.d;
        if (c3 != '\"' && c3 != '\'') {
            if ((bg2Var.a.p & xf2$d.AllowUnQuotedFieldNames.mask) == 0 || !xf2.x0(c3)) {
                return null;
            }
            return bg2Var.M1();
        }
        int i6 = 0;
        bg2Var.f = false;
        int i7 = bg2Var.c;
        bg2Var.B = i7;
        while (true) {
            int i8 = bg2Var.A;
            if (i7 >= i8) {
                break;
            }
            char[] cArr = bg2Var.x;
            char c4 = cArr[i7];
            if (c4 == '\\') {
                bg2Var.f = true;
                int i9 = i7 + 1;
                char c5 = cArr[i9];
                if (c5 == 'u') {
                    i9 = i7 + 5;
                } else if (c5 == 'x') {
                    i9 = i7 + 3;
                }
                i7 = i9 + 1;
            } else {
                if (c4 == c3) {
                    bg2Var.D = i6;
                    bg2Var.C = i7;
                    int i10 = i7 + 1;
                    char c6 = JSONLexer.EOI;
                    char c7 = i10 < i8 ? cArr[i10] : (char) 26;
                    while (c7 <= ' ' && ((1 << c7) & 4294981376L) != 0) {
                        i10++;
                        c7 = bg2Var.x[i10];
                    }
                    if (c7 != ':') {
                        cg2.a("syntax error : ", i10);
                        return null;
                    }
                    i7 = i10 + 1;
                    if (i7 != bg2Var.A) {
                        c6 = bg2Var.x[i7];
                    }
                    while (c6 <= ' ' && ((1 << c6) & 4294981376L) != 0) {
                        i7++;
                        c6 = bg2Var.x[i7];
                    }
                    bg2Var.c = i7 + 1;
                    bg2Var.d = c6;
                    break;
                }
                i7++;
            }
            i6++;
        }
        int i11 = bg2Var.C;
        int i12 = bg2Var.B;
        if (i11 < i12) {
            cg2.a("syntax error : ", i7);
            return null;
        }
        if (bg2Var.f) {
            return bg2Var.c0();
        }
        switch (bg2Var.D) {
            case 1:
                return c55.g0(bg2Var.x[i12]);
            case 2:
                char[] cArr2 = bg2Var.x;
                return c55.h0(cArr2[i12], cArr2[i12 + 1]);
            case 3:
                i = i11;
                i2 = i12;
                j = -1;
                char[] cArr3 = bg2Var.x;
                c = cArr3[i2];
                c2 = cArr3[i2 + 1];
                char c8 = cArr3[i2 + 2];
                if ((c & 255) == c && (c2 & 255) == c2 && (c8 & 255) == c8) {
                    i3 = c8 << 16;
                    j2 = i3 + (c2 << '\b') + c;
                    j3 = j2;
                    j4 = j;
                } else {
                    j3 = j;
                    j4 = j3;
                }
                if (j3 == j) {
                    i4 = i;
                    i5 = i2;
                } else if (j4 != j) {
                    ce2_cArr = ce2.m;
                    length2 = (ce2_cArr.length - 1) & ((int) j4);
                    ce2_c = ce2_cArr[length2];
                    if (ce2_c == null) {
                        str3 = bg2Var.w;
                        if (str3 != null) {
                            str4 = str3.substring(i2, i);
                        } else {
                            int i13 = i2;
                            str4 = new String(bg2Var.x, i13, i - i13);
                        }
                        ce2_cArr[length2] = new ce2$c(str4, j3, j4);
                        return str4;
                    }
                    i4 = i;
                    i5 = i2;
                    if (ce2_c.b == j3 && ce2_c.c == j4) {
                        return ce2_c.a;
                    }
                } else {
                    i4 = i;
                    i5 = i2;
                    ce2_dArr = ce2.l;
                    length = ((int) j3) & (ce2_dArr.length - 1);
                    ce2_d = ce2_dArr[length];
                    if (ce2_d == null) {
                        str = bg2Var.w;
                        if (str != null) {
                            str2 = str.substring(i5, i4);
                        } else {
                            str2 = new String(bg2Var.x, i5, i4 - i5);
                        }
                        ce2_dArr[length] = new ce2$d(str2, j3);
                        return str2;
                    }
                    if (ce2_d.b == j3) {
                        return ce2_d.a;
                    }
                }
                String str5 = bg2Var.w;
                return str5 != null ? str5.substring(i5, i4) : new String(bg2Var.x, i5, i4 - i5);
            case 4:
                i = i11;
                i2 = i12;
                j = -1;
                char[] cArr4 = bg2Var.x;
                c = cArr4[i2];
                c2 = cArr4[i2 + 1];
                char c9 = cArr4[i2 + 2];
                char c10 = cArr4[i2 + 3];
                if ((c & 255) == c && (c2 & 255) == c2 && (c9 & 255) == c9 && (c10 & 255) == c10) {
                    i3 = (c10 << 24) + (c9 << 16);
                    j2 = i3 + (c2 << '\b') + c;
                    j3 = j2;
                    j4 = j;
                } else {
                    j3 = j;
                    j4 = j3;
                }
                if (j3 == j) {
                    i4 = i;
                    i5 = i2;
                } else if (j4 != j) {
                    ce2_cArr = ce2.m;
                    length2 = (ce2_cArr.length - 1) & ((int) j4);
                    ce2_c = ce2_cArr[length2];
                    if (ce2_c == null) {
                        str3 = bg2Var.w;
                        if (str3 != null) {
                            str4 = str3.substring(i2, i);
                        } else {
                            int i14 = i2;
                            str4 = new String(bg2Var.x, i14, i - i14);
                        }
                        ce2_cArr[length2] = new ce2$c(str4, j3, j4);
                        return str4;
                    }
                    i4 = i;
                    i5 = i2;
                    if (ce2_c.b == j3) {
                        return ce2_c.a;
                    }
                } else {
                    i4 = i;
                    i5 = i2;
                    ce2_dArr = ce2.l;
                    length = ((int) j3) & (ce2_dArr.length - 1);
                    ce2_d = ce2_dArr[length];
                    if (ce2_d == null) {
                        str = bg2Var.w;
                        if (str != null) {
                            str2 = str.substring(i5, i4);
                        } else {
                            str2 = new String(bg2Var.x, i5, i4 - i5);
                        }
                        ce2_dArr[length] = new ce2$d(str2, j3);
                        return str2;
                    }
                    if (ce2_d.b == j3) {
                        return ce2_d.a;
                    }
                }
                String str6 = bg2Var.w;
                if (str6 != null) {
                }
            case 5:
                i = i11;
                i2 = i12;
                j = -1;
                char[] cArr5 = bg2Var.x;
                char c11 = cArr5[i2];
                char c12 = cArr5[i2 + 1];
                char c13 = cArr5[i2 + 2];
                char c14 = cArr5[i2 + 3];
                char c15 = cArr5[i2 + 4];
                if ((c11 & 255) == c11 && (c12 & 255) == c12 && (c13 & 255) == c13 && (c14 & 255) == c14 && (c15 & 255) == c15) {
                    j2 = (((long) c15) << 32) + (((long) c14) << 24) + (((long) c13) << 16) + (((long) c12) << 8) + ((long) c11);
                    j3 = j2;
                    j4 = j;
                } else {
                    j3 = j;
                    j4 = j3;
                }
                if (j3 == j) {
                    i4 = i;
                    i5 = i2;
                } else if (j4 != j) {
                    ce2_cArr = ce2.m;
                    length2 = (ce2_cArr.length - 1) & ((int) j4);
                    ce2_c = ce2_cArr[length2];
                    if (ce2_c == null) {
                        str3 = bg2Var.w;
                        if (str3 != null) {
                            str4 = str3.substring(i2, i);
                        } else {
                            int i15 = i2;
                            str4 = new String(bg2Var.x, i15, i - i15);
                        }
                        ce2_cArr[length2] = new ce2$c(str4, j3, j4);
                        return str4;
                    }
                    i4 = i;
                    i5 = i2;
                    if (ce2_c.b == j3) {
                        return ce2_c.a;
                    }
                } else {
                    i4 = i;
                    i5 = i2;
                    ce2_dArr = ce2.l;
                    length = ((int) j3) & (ce2_dArr.length - 1);
                    ce2_d = ce2_dArr[length];
                    if (ce2_d == null) {
                        str = bg2Var.w;
                        if (str != null) {
                            str2 = str.substring(i5, i4);
                        } else {
                            str2 = new String(bg2Var.x, i5, i4 - i5);
                        }
                        ce2_dArr[length] = new ce2$d(str2, j3);
                        return str2;
                    }
                    if (ce2_d.b == j3) {
                        return ce2_d.a;
                    }
                }
                String str7 = bg2Var.w;
                if (str7 != null) {
                }
            case 6:
                i = i11;
                i2 = i12;
                j = -1;
                char[] cArr6 = bg2Var.x;
                char c16 = cArr6[i2];
                char c17 = cArr6[i2 + 1];
                char c18 = cArr6[i2 + 2];
                char c19 = cArr6[i2 + 3];
                char c20 = cArr6[i2 + 4];
                char c21 = cArr6[i2 + 5];
                if ((c16 & 255) == c16 && (c17 & 255) == c17 && (c18 & 255) == c18 && (c19 & 255) == c19 && (c20 & 255) == c20 && (c21 & 255) == c21) {
                    j2 = (((long) c21) << 40) + (((long) c20) << 32) + (((long) c19) << 24) + (((long) c18) << 16) + (((long) c17) << 8) + ((long) c16);
                    j3 = j2;
                    j4 = j;
                } else {
                    j3 = j;
                    j4 = j3;
                }
                if (j3 == j) {
                    i4 = i;
                    i5 = i2;
                } else if (j4 != j) {
                    ce2_cArr = ce2.m;
                    length2 = (ce2_cArr.length - 1) & ((int) j4);
                    ce2_c = ce2_cArr[length2];
                    if (ce2_c == null) {
                        str3 = bg2Var.w;
                        if (str3 != null) {
                            str4 = str3.substring(i2, i);
                        } else {
                            int i16 = i2;
                            str4 = new String(bg2Var.x, i16, i - i16);
                        }
                        ce2_cArr[length2] = new ce2$c(str4, j3, j4);
                        return str4;
                    }
                    i4 = i;
                    i5 = i2;
                    if (ce2_c.b == j3) {
                        return ce2_c.a;
                    }
                } else {
                    i4 = i;
                    i5 = i2;
                    ce2_dArr = ce2.l;
                    length = ((int) j3) & (ce2_dArr.length - 1);
                    ce2_d = ce2_dArr[length];
                    if (ce2_d == null) {
                        str = bg2Var.w;
                        if (str != null) {
                            str2 = str.substring(i5, i4);
                        } else {
                            str2 = new String(bg2Var.x, i5, i4 - i5);
                        }
                        ce2_dArr[length] = new ce2$d(str2, j3);
                        return str2;
                    }
                    if (ce2_d.b == j3) {
                        return ce2_d.a;
                    }
                }
                String str8 = bg2Var.w;
                if (str8 != null) {
                }
            case 7:
                i = i11;
                i2 = i12;
                j = -1;
                char[] cArr7 = bg2Var.x;
                char c22 = cArr7[i2];
                char c23 = cArr7[i2 + 1];
                char c24 = cArr7[i2 + 2];
                char c25 = cArr7[i2 + 3];
                char c26 = cArr7[i2 + 4];
                char c27 = cArr7[i2 + 5];
                char c28 = cArr7[i2 + 6];
                if ((c22 & 255) == c22 && (c23 & 255) == c23 && (c24 & 255) == c24 && (c25 & 255) == c25 && (c26 & 255) == c26 && (c27 & 255) == c27 && (c28 & 255) == c28) {
                    j2 = (((long) c28) << 48) + (((long) c27) << 40) + (((long) c26) << 32) + (((long) c25) << 24) + (((long) c24) << 16) + (((long) c23) << 8) + ((long) c22);
                    j3 = j2;
                    j4 = j;
                } else {
                    j3 = j;
                    j4 = j3;
                }
                if (j3 == j) {
                    i4 = i;
                    i5 = i2;
                } else if (j4 != j) {
                    ce2_cArr = ce2.m;
                    length2 = (ce2_cArr.length - 1) & ((int) j4);
                    ce2_c = ce2_cArr[length2];
                    if (ce2_c == null) {
                        str3 = bg2Var.w;
                        if (str3 != null) {
                            str4 = str3.substring(i2, i);
                        } else {
                            int i17 = i2;
                            str4 = new String(bg2Var.x, i17, i - i17);
                        }
                        ce2_cArr[length2] = new ce2$c(str4, j3, j4);
                        return str4;
                    }
                    i4 = i;
                    i5 = i2;
                    if (ce2_c.b == j3) {
                        return ce2_c.a;
                    }
                } else {
                    i4 = i;
                    i5 = i2;
                    ce2_dArr = ce2.l;
                    length = ((int) j3) & (ce2_dArr.length - 1);
                    ce2_d = ce2_dArr[length];
                    if (ce2_d == null) {
                        str = bg2Var.w;
                        if (str != null) {
                            str2 = str.substring(i5, i4);
                        } else {
                            str2 = new String(bg2Var.x, i5, i4 - i5);
                        }
                        ce2_dArr[length] = new ce2$d(str2, j3);
                        return str2;
                    }
                    if (ce2_d.b == j3) {
                        return ce2_d.a;
                    }
                }
                String str9 = bg2Var.w;
                if (str9 != null) {
                }
            case 8:
                i = i11;
                i2 = i12;
                j = -1;
                char[] cArr8 = bg2Var.x;
                char c29 = cArr8[i2];
                char c30 = cArr8[i2 + 1];
                char c31 = cArr8[i2 + 2];
                char c32 = cArr8[i2 + 3];
                char c33 = cArr8[i2 + 4];
                char c34 = cArr8[i2 + 5];
                char c35 = cArr8[i2 + 6];
                char c36 = cArr8[i2 + 7];
                if ((c29 & 255) == c29 && (c30 & 255) == c30 && (c31 & 255) == c31 && (c32 & 255) == c32 && (c33 & 255) == c33 && (c34 & 255) == c34 && (c35 & 255) == c35 && (c36 & 255) == c36) {
                    j2 = (((long) c36) << 56) + (((long) c35) << 48) + (((long) c34) << 40) + (((long) c33) << 32) + (((long) c32) << 24) + (((long) c31) << 16) + (((long) c30) << 8) + ((long) c29);
                    j3 = j2;
                    j4 = j;
                } else {
                    j3 = j;
                    j4 = j3;
                }
                if (j3 == j) {
                    i4 = i;
                    i5 = i2;
                } else if (j4 != j) {
                    ce2_cArr = ce2.m;
                    length2 = (ce2_cArr.length - 1) & ((int) j4);
                    ce2_c = ce2_cArr[length2];
                    if (ce2_c == null) {
                        str3 = bg2Var.w;
                        if (str3 != null) {
                            str4 = str3.substring(i2, i);
                        } else {
                            int i18 = i2;
                            str4 = new String(bg2Var.x, i18, i - i18);
                        }
                        ce2_cArr[length2] = new ce2$c(str4, j3, j4);
                        return str4;
                    }
                    i4 = i;
                    i5 = i2;
                    if (ce2_c.b == j3) {
                        return ce2_c.a;
                    }
                } else {
                    i4 = i;
                    i5 = i2;
                    ce2_dArr = ce2.l;
                    length = ((int) j3) & (ce2_dArr.length - 1);
                    ce2_d = ce2_dArr[length];
                    if (ce2_d == null) {
                        str = bg2Var.w;
                        if (str != null) {
                            str2 = str.substring(i5, i4);
                        } else {
                            str2 = new String(bg2Var.x, i5, i4 - i5);
                        }
                        ce2_dArr[length] = new ce2$d(str2, j3);
                        return str2;
                    }
                    if (ce2_d.b == j3) {
                        return ce2_d.a;
                    }
                }
                String str10 = bg2Var.w;
                if (str10 != null) {
                }
            case 9:
                i = i11;
                i2 = i12;
                j = -1;
                char[] cArr9 = bg2Var.x;
                char c37 = cArr9[i2];
                char c38 = cArr9[i2 + 1];
                char c39 = cArr9[i2 + 2];
                char c40 = cArr9[i2 + 3];
                char c41 = cArr9[i2 + 4];
                char c42 = cArr9[i2 + 5];
                char c43 = cArr9[i2 + 6];
                char c44 = cArr9[i2 + 7];
                char c45 = cArr9[i2 + 8];
                if ((c37 & 255) == c37 && (c38 & 255) == c38 && (c39 & 255) == c39 && (c40 & 255) == c40 && (c41 & 255) == c41 && (c42 & 255) == c42 && (c43 & 255) == c43 && (c44 & 255) == c44 && (c45 & 255) == c45) {
                    j4 = (((long) c45) << 56) + (((long) c44) << 48) + (((long) c43) << 40) + (((long) c42) << 32) + (((long) c41) << 24) + (((long) c40) << 16) + (((long) c39) << 8) + ((long) c38);
                    j3 = c37;
                } else {
                    j3 = j;
                    j4 = j3;
                }
                if (j3 == j) {
                    i4 = i;
                    i5 = i2;
                } else if (j4 != j) {
                    ce2_cArr = ce2.m;
                    length2 = (ce2_cArr.length - 1) & ((int) j4);
                    ce2_c = ce2_cArr[length2];
                    if (ce2_c == null) {
                        str3 = bg2Var.w;
                        if (str3 != null) {
                            str4 = str3.substring(i2, i);
                        } else {
                            int i19 = i2;
                            str4 = new String(bg2Var.x, i19, i - i19);
                        }
                        ce2_cArr[length2] = new ce2$c(str4, j3, j4);
                        return str4;
                    }
                    i4 = i;
                    i5 = i2;
                    if (ce2_c.b == j3) {
                        return ce2_c.a;
                    }
                } else {
                    i4 = i;
                    i5 = i2;
                    ce2_dArr = ce2.l;
                    length = ((int) j3) & (ce2_dArr.length - 1);
                    ce2_d = ce2_dArr[length];
                    if (ce2_d == null) {
                        str = bg2Var.w;
                        if (str != null) {
                            str2 = str.substring(i5, i4);
                        } else {
                            str2 = new String(bg2Var.x, i5, i4 - i5);
                        }
                        ce2_dArr[length] = new ce2$d(str2, j3);
                        return str2;
                    }
                    if (ce2_d.b == j3) {
                        return ce2_d.a;
                    }
                }
                String str11 = bg2Var.w;
                if (str11 != null) {
                }
            case 10:
                i = i11;
                i2 = i12;
                j = -1;
                char[] cArr10 = bg2Var.x;
                char c46 = cArr10[i2];
                char c47 = cArr10[i2 + 1];
                char c48 = cArr10[i2 + 2];
                char c49 = cArr10[i2 + 3];
                char c50 = cArr10[i2 + 4];
                char c51 = cArr10[i2 + 5];
                char c52 = cArr10[i2 + 6];
                char c53 = cArr10[i2 + 7];
                char c54 = cArr10[i2 + 8];
                char c55 = cArr10[i2 + 9];
                if ((c46 & 255) == c46 && (c47 & 255) == c47 && (c48 & 255) == c48 && (c49 & 255) == c49 && (c50 & 255) == c50 && (c51 & 255) == c51 && (c52 & 255) == c52 && (c53 & 255) == c53 && (c54 & 255) == c54 && (c55 & 255) == c55) {
                    j3 = c47 << (c46 + '\b');
                    j4 = ((long) c48) + (((long) c55) << 56) + (((long) c54) << 48) + (((long) c53) << 40) + (((long) c52) << 32) + (((long) c51) << 24) + (((long) c50) << 16) + (((long) c49) << 8);
                } else {
                    j3 = j;
                    j4 = j3;
                }
                if (j3 == j) {
                    i4 = i;
                    i5 = i2;
                } else if (j4 != j) {
                    ce2_cArr = ce2.m;
                    length2 = (ce2_cArr.length - 1) & ((int) j4);
                    ce2_c = ce2_cArr[length2];
                    if (ce2_c == null) {
                        str3 = bg2Var.w;
                        if (str3 != null) {
                            str4 = str3.substring(i2, i);
                        } else {
                            int i110 = i2;
                            str4 = new String(bg2Var.x, i110, i - i110);
                        }
                        ce2_cArr[length2] = new ce2$c(str4, j3, j4);
                        return str4;
                    }
                    i4 = i;
                    i5 = i2;
                    if (ce2_c.b == j3) {
                        return ce2_c.a;
                    }
                } else {
                    i4 = i;
                    i5 = i2;
                    ce2_dArr = ce2.l;
                    length = ((int) j3) & (ce2_dArr.length - 1);
                    ce2_d = ce2_dArr[length];
                    if (ce2_d == null) {
                        str = bg2Var.w;
                        if (str != null) {
                            str2 = str.substring(i5, i4);
                        } else {
                            str2 = new String(bg2Var.x, i5, i4 - i5);
                        }
                        ce2_dArr[length] = new ce2$d(str2, j3);
                        return str2;
                    }
                    if (ce2_d.b == j3) {
                        return ce2_d.a;
                    }
                }
                String str12 = bg2Var.w;
                if (str12 != null) {
                }
            case 11:
                i = i11;
                i2 = i12;
                j = -1;
                char[] cArr11 = bg2Var.x;
                char c56 = cArr11[i2];
                char c57 = cArr11[i2 + 1];
                char c58 = cArr11[i2 + 2];
                char c59 = cArr11[i2 + 3];
                char c60 = cArr11[i2 + 4];
                char c61 = cArr11[i2 + 5];
                char c62 = cArr11[i2 + 6];
                char c63 = cArr11[i2 + 7];
                char c64 = cArr11[i2 + 8];
                char c65 = cArr11[i2 + 9];
                char c66 = cArr11[i2 + 10];
                if ((c56 & 255) == c56 && (c57 & 255) == c57 && (c58 & 255) == c58 && (c59 & 255) == c59 && (c60 & 255) == c60 && (c61 & 255) == c61 && (c62 & 255) == c62 && (c63 & 255) == c63 && (c64 & 255) == c64 && (c65 & 255) == c65 && (c66 & 255) == c66) {
                    j3 = c58 << (((c57 << '\b') + 16) + c56);
                    j4 = ((long) c59) + (((long) c66) << 56) + (((long) c65) << 48) + (((long) c64) << 40) + (((long) c63) << 32) + (((long) c62) << 24) + (((long) c61) << 16) + (((long) c60) << 8);
                } else {
                    j3 = j;
                    j4 = j3;
                }
                if (j3 == j) {
                    i4 = i;
                    i5 = i2;
                } else if (j4 != j) {
                    ce2_cArr = ce2.m;
                    length2 = (ce2_cArr.length - 1) & ((int) j4);
                    ce2_c = ce2_cArr[length2];
                    if (ce2_c == null) {
                        str3 = bg2Var.w;
                        if (str3 != null) {
                            str4 = str3.substring(i2, i);
                        } else {
                            int i111 = i2;
                            str4 = new String(bg2Var.x, i111, i - i111);
                        }
                        ce2_cArr[length2] = new ce2$c(str4, j3, j4);
                        return str4;
                    }
                    i4 = i;
                    i5 = i2;
                    if (ce2_c.b == j3) {
                        return ce2_c.a;
                    }
                } else {
                    i4 = i;
                    i5 = i2;
                    ce2_dArr = ce2.l;
                    length = ((int) j3) & (ce2_dArr.length - 1);
                    ce2_d = ce2_dArr[length];
                    if (ce2_d == null) {
                        str = bg2Var.w;
                        if (str != null) {
                            str2 = str.substring(i5, i4);
                        } else {
                            str2 = new String(bg2Var.x, i5, i4 - i5);
                        }
                        ce2_dArr[length] = new ce2$d(str2, j3);
                        return str2;
                    }
                    if (ce2_d.b == j3) {
                        return ce2_d.a;
                    }
                }
                String str13 = bg2Var.w;
                if (str13 != null) {
                }
            case 12:
                i = i11;
                i2 = i12;
                j = -1;
                char[] cArr12 = bg2Var.x;
                char c67 = cArr12[i2];
                char c68 = cArr12[i2 + 1];
                char c69 = cArr12[i2 + 2];
                char c70 = cArr12[i2 + 3];
                char c71 = cArr12[i2 + 4];
                char c72 = cArr12[i2 + 5];
                char c73 = cArr12[i2 + 6];
                char c74 = cArr12[i2 + 7];
                char c75 = cArr12[i2 + 8];
                char c76 = cArr12[i2 + 9];
                char c77 = cArr12[i2 + 10];
                char c78 = cArr12[i2 + 11];
                if ((c67 & 255) == c67 && (c68 & 255) == c68 && (c69 & 255) == c69 && (c70 & 255) == c70 && (c71 & 255) == c71 && (c72 & 255) == c72 && (c73 & 255) == c73 && (c74 & 255) == c74 && (c75 & 255) == c75 && (c76 & 255) == c76 && (c77 & 255) == c77 && (c78 & 255) == c78) {
                    j3 = c70 << ((((c69 << 16) + 24) + (c68 << '\b')) + c67);
                    j5 = (((long) c78) << 56) + (((long) c77) << 48) + (((long) c76) << 40) + (((long) c75) << 32) + (((long) c74) << 24) + (((long) c73) << 16) + (((long) c72) << 8);
                    j6 = c71;
                    j4 = j5 + j6;
                } else {
                    j3 = j;
                    j4 = j3;
                }
                if (j3 == j) {
                    i4 = i;
                    i5 = i2;
                } else if (j4 != j) {
                    ce2_cArr = ce2.m;
                    length2 = (ce2_cArr.length - 1) & ((int) j4);
                    ce2_c = ce2_cArr[length2];
                    if (ce2_c == null) {
                        str3 = bg2Var.w;
                        if (str3 != null) {
                            str4 = str3.substring(i2, i);
                        } else {
                            int i112 = i2;
                            str4 = new String(bg2Var.x, i112, i - i112);
                        }
                        ce2_cArr[length2] = new ce2$c(str4, j3, j4);
                        return str4;
                    }
                    i4 = i;
                    i5 = i2;
                    if (ce2_c.b == j3) {
                        return ce2_c.a;
                    }
                } else {
                    i4 = i;
                    i5 = i2;
                    ce2_dArr = ce2.l;
                    length = ((int) j3) & (ce2_dArr.length - 1);
                    ce2_d = ce2_dArr[length];
                    if (ce2_d == null) {
                        str = bg2Var.w;
                        if (str != null) {
                            str2 = str.substring(i5, i4);
                        } else {
                            str2 = new String(bg2Var.x, i5, i4 - i5);
                        }
                        ce2_dArr[length] = new ce2$d(str2, j3);
                        return str2;
                    }
                    if (ce2_d.b == j3) {
                        return ce2_d.a;
                    }
                }
                String str14 = bg2Var.w;
                if (str14 != null) {
                }
            case 13:
                i = i11;
                i2 = i12;
                j = -1;
                char[] cArr13 = bg2Var.x;
                char c79 = cArr13[i2];
                char c80 = cArr13[i2 + 1];
                char c81 = cArr13[i2 + 2];
                char c82 = cArr13[i2 + 3];
                char c83 = cArr13[i2 + 4];
                char c84 = cArr13[i2 + 5];
                char c85 = cArr13[i2 + 6];
                char c86 = cArr13[i2 + 7];
                char c87 = cArr13[i2 + 8];
                char c88 = cArr13[i2 + 9];
                char c89 = cArr13[i2 + 10];
                char c90 = cArr13[i2 + 11];
                char c91 = cArr13[i2 + 12];
                if ((c79 & 255) == c79 && (c80 & 255) == c80 && (c81 & 255) == c81 && (c82 & 255) == c82 && (c83 & 255) == c83 && (c84 & 255) == c84 && (c85 & 255) == c85 && (c86 & 255) == c86 && (c87 & 255) == c87 && (c88 & 255) == c88 && (c89 & 255) == c89 && (c90 & 255) == c90 && (c91 & 255) == c91) {
                    j3 = ((long) c79) + (((long) c83) << 32) + (((long) c82) << 24) + (((long) c81) << 16) + (((long) c80) << 8);
                    j5 = (((long) c91) << 56) + (((long) c90) << 48) + (((long) c89) << 40) + (((long) c88) << 32) + (((long) c87) << 24) + (((long) c86) << 16) + (((long) c85) << 8);
                    j6 = c84;
                    j4 = j5 + j6;
                } else {
                    j3 = j;
                    j4 = j3;
                }
                if (j3 == j) {
                    i4 = i;
                    i5 = i2;
                } else if (j4 != j) {
                    ce2_cArr = ce2.m;
                    length2 = (ce2_cArr.length - 1) & ((int) j4);
                    ce2_c = ce2_cArr[length2];
                    if (ce2_c == null) {
                        str3 = bg2Var.w;
                        if (str3 != null) {
                            str4 = str3.substring(i2, i);
                        } else {
                            int i113 = i2;
                            str4 = new String(bg2Var.x, i113, i - i113);
                        }
                        ce2_cArr[length2] = new ce2$c(str4, j3, j4);
                        return str4;
                    }
                    i4 = i;
                    i5 = i2;
                    if (ce2_c.b == j3) {
                        return ce2_c.a;
                    }
                } else {
                    i4 = i;
                    i5 = i2;
                    ce2_dArr = ce2.l;
                    length = ((int) j3) & (ce2_dArr.length - 1);
                    ce2_d = ce2_dArr[length];
                    if (ce2_d == null) {
                        str = bg2Var.w;
                        if (str != null) {
                            str2 = str.substring(i5, i4);
                        } else {
                            str2 = new String(bg2Var.x, i5, i4 - i5);
                        }
                        ce2_dArr[length] = new ce2$d(str2, j3);
                        return str2;
                    }
                    if (ce2_d.b == j3) {
                        return ce2_d.a;
                    }
                }
                String str15 = bg2Var.w;
                if (str15 != null) {
                }
            case 14:
                i = i11;
                i2 = i12;
                j = -1;
                char[] cArr14 = bg2Var.x;
                char c92 = cArr14[i2];
                char c93 = cArr14[i2 + 1];
                char c94 = cArr14[i2 + 2];
                char c95 = cArr14[i2 + 3];
                char c96 = cArr14[i2 + 4];
                char c97 = cArr14[i2 + 5];
                char c98 = cArr14[i2 + 6];
                char c99 = cArr14[i2 + 7];
                char c100 = cArr14[i2 + 8];
                char c101 = cArr14[i2 + 9];
                char c102 = cArr14[i2 + 10];
                char c103 = cArr14[i2 + 11];
                char c104 = cArr14[i2 + 12];
                char c105 = cArr14[i2 + 13];
                if ((c92 & 255) == c92 && (c93 & 255) == c93 && (c94 & 255) == c94 && (c95 & 255) == c95 && (c96 & 255) == c96 && (c97 & 255) == c97 && (c98 & 255) == c98 && (c99 & 255) == c99 && (c100 & 255) == c100 && (c101 & 255) == c101 && (c102 & 255) == c102 && (c103 & 255) == c103 && (c104 & 255) == c104 && (c105 & 255) == c105) {
                    j3 = ((long) c92) + (((long) c97) << 40) + (((long) c96) << 32) + (((long) c95) << 24) + (((long) c94) << 16) + (((long) c93) << 8);
                    j5 = (((long) c105) << 56) + (((long) c104) << 48) + (((long) c103) << 40) + (((long) c102) << 32) + (((long) c101) << 24) + (((long) c100) << 16) + (((long) c99) << 8);
                    j6 = c98;
                    j4 = j5 + j6;
                } else {
                    j3 = j;
                    j4 = j3;
                }
                if (j3 == j) {
                    i4 = i;
                    i5 = i2;
                } else if (j4 != j) {
                    ce2_cArr = ce2.m;
                    length2 = (ce2_cArr.length - 1) & ((int) j4);
                    ce2_c = ce2_cArr[length2];
                    if (ce2_c == null) {
                        str3 = bg2Var.w;
                        if (str3 != null) {
                            str4 = str3.substring(i2, i);
                        } else {
                            int i114 = i2;
                            str4 = new String(bg2Var.x, i114, i - i114);
                        }
                        ce2_cArr[length2] = new ce2$c(str4, j3, j4);
                        return str4;
                    }
                    i4 = i;
                    i5 = i2;
                    if (ce2_c.b == j3) {
                        return ce2_c.a;
                    }
                } else {
                    i4 = i;
                    i5 = i2;
                    ce2_dArr = ce2.l;
                    length = ((int) j3) & (ce2_dArr.length - 1);
                    ce2_d = ce2_dArr[length];
                    if (ce2_d == null) {
                        str = bg2Var.w;
                        if (str != null) {
                            str2 = str.substring(i5, i4);
                        } else {
                            str2 = new String(bg2Var.x, i5, i4 - i5);
                        }
                        ce2_dArr[length] = new ce2$d(str2, j3);
                        return str2;
                    }
                    if (ce2_d.b == j3) {
                        return ce2_d.a;
                    }
                }
                String str16 = bg2Var.w;
                if (str16 != null) {
                }
            case 15:
                i = i11;
                i2 = i12;
                j = -1;
                char[] cArr15 = bg2Var.x;
                char c106 = cArr15[i2];
                char c107 = cArr15[i2 + 1];
                char c108 = cArr15[i2 + 2];
                char c109 = cArr15[i2 + 3];
                char c110 = cArr15[i2 + 4];
                char c111 = cArr15[i2 + 5];
                char c112 = cArr15[i2 + 6];
                char c113 = cArr15[i2 + 7];
                char c114 = cArr15[i2 + 8];
                char c115 = cArr15[i2 + 9];
                char c116 = cArr15[i2 + 10];
                char c117 = cArr15[i2 + 11];
                char c118 = cArr15[i2 + 12];
                char c119 = cArr15[i2 + 13];
                char c120 = cArr15[i2 + 14];
                if ((c106 & 255) == c106 && (c107 & 255) == c107 && (c108 & 255) == c108 && (c109 & 255) == c109 && (c110 & 255) == c110 && (c111 & 255) == c111 && (c112 & 255) == c112 && (c113 & 255) == c113 && (c114 & 255) == c114 && (c115 & 255) == c115 && (c116 & 255) == c116 && (c117 & 255) == c117 && (c118 & 255) == c118 && (c119 & 255) == c119 && (c120 & 255) == c120) {
                    j3 = ((long) c106) + (((long) c112) << 48) + (((long) c111) << 40) + (((long) c110) << 32) + (((long) c109) << 24) + (((long) c108) << 16) + (((long) c107) << 8);
                    j4 = (((long) c120) << 56) + (((long) c119) << 48) + (((long) c118) << 40) + (((long) c117) << 32) + (((long) c116) << 24) + (((long) c115) << 16) + (((long) c114) << 8) + ((long) c113);
                    bg2Var = this;
                } else {
                    bg2Var = this;
                    j3 = j;
                    j4 = j3;
                }
                if (j3 == j) {
                    i4 = i;
                    i5 = i2;
                } else if (j4 != j) {
                    ce2_cArr = ce2.m;
                    length2 = (ce2_cArr.length - 1) & ((int) j4);
                    ce2_c = ce2_cArr[length2];
                    if (ce2_c == null) {
                        str3 = bg2Var.w;
                        if (str3 != null) {
                            str4 = str3.substring(i2, i);
                        } else {
                            int i115 = i2;
                            str4 = new String(bg2Var.x, i115, i - i115);
                        }
                        ce2_cArr[length2] = new ce2$c(str4, j3, j4);
                        return str4;
                    }
                    i4 = i;
                    i5 = i2;
                    if (ce2_c.b == j3) {
                        return ce2_c.a;
                    }
                } else {
                    i4 = i;
                    i5 = i2;
                    ce2_dArr = ce2.l;
                    length = ((int) j3) & (ce2_dArr.length - 1);
                    ce2_d = ce2_dArr[length];
                    if (ce2_d == null) {
                        str = bg2Var.w;
                        if (str != null) {
                            str2 = str.substring(i5, i4);
                        } else {
                            str2 = new String(bg2Var.x, i5, i4 - i5);
                        }
                        ce2_dArr[length] = new ce2$d(str2, j3);
                        return str2;
                    }
                    if (ce2_d.b == j3) {
                        return ce2_d.a;
                    }
                }
                String str17 = bg2Var.w;
                if (str17 != null) {
                }
            case 16:
                char[] cArr16 = bg2Var.x;
                char c121 = cArr16[i12];
                char c122 = cArr16[i12 + 1];
                j = -1;
                char c123 = cArr16[i12 + 2];
                char c124 = cArr16[i12 + 3];
                char c125 = cArr16[i12 + 4];
                char c126 = cArr16[i12 + 5];
                char c127 = cArr16[i12 + 6];
                char c128 = cArr16[i12 + 7];
                char c129 = cArr16[i12 + 8];
                char c130 = cArr16[i12 + 9];
                char c131 = cArr16[i12 + 10];
                char c132 = cArr16[i12 + 11];
                char c133 = cArr16[i12 + 12];
                i = i11;
                char c134 = cArr16[i12 + 13];
                i2 = i12;
                char c135 = cArr16[i12 + 14];
                char c136 = cArr16[i2 + 15];
                if ((c121 & 255) == c121 && (c122 & 255) == c122 && (c123 & 255) == c123 && (c124 & 255) == c124 && (c125 & 255) == c125 && (c126 & 255) == c126 && (c127 & 255) == c127 && (c128 & 255) == c128 && (c129 & 255) == c129 && (c130 & 255) == c130 && (c131 & 255) == c131 && (c132 & 255) == c132 && (c133 & 255) == c133 && (c134 & 255) == c134 && (c135 & 255) == c135 && (c136 & 255) == c136) {
                    long j7 = (((long) c128) << 56) + (((long) c127) << 48) + (((long) c126) << 40) + (((long) c125) << 32) + (((long) c124) << 24) + (((long) c123) << 16) + (((long) c122) << 8) + ((long) c121);
                    j4 = (((long) c136) << 56) + (((long) c135) << 48) + (((long) c134) << 40) + (((long) c133) << 32) + (((long) c132) << 24) + (((long) c131) << 16) + (((long) c130) << 8) + ((long) c129);
                    bg2Var = this;
                    j3 = j7;
                } else {
                    bg2Var = this;
                    j3 = j;
                    j4 = j3;
                }
                if (j3 == j) {
                    i4 = i;
                    i5 = i2;
                } else if (j4 != j) {
                    ce2_cArr = ce2.m;
                    length2 = (ce2_cArr.length - 1) & ((int) j4);
                    ce2_c = ce2_cArr[length2];
                    if (ce2_c == null) {
                        str3 = bg2Var.w;
                        if (str3 != null) {
                            str4 = str3.substring(i2, i);
                        } else {
                            int i116 = i2;
                            str4 = new String(bg2Var.x, i116, i - i116);
                        }
                        ce2_cArr[length2] = new ce2$c(str4, j3, j4);
                        return str4;
                    }
                    i4 = i;
                    i5 = i2;
                    if (ce2_c.b == j3) {
                        return ce2_c.a;
                    }
                } else {
                    i4 = i;
                    i5 = i2;
                    ce2_dArr = ce2.l;
                    length = ((int) j3) & (ce2_dArr.length - 1);
                    ce2_d = ce2_dArr[length];
                    if (ce2_d == null) {
                        str = bg2Var.w;
                        if (str != null) {
                            str2 = str.substring(i5, i4);
                        } else {
                            str2 = new String(bg2Var.x, i5, i4 - i5);
                        }
                        ce2_dArr[length] = new ce2$d(str2, j3);
                        return str2;
                    }
                    if (ce2_d.b == j3) {
                        return ce2_d.a;
                    }
                }
                String str18 = bg2Var.w;
                if (str18 != null) {
                }
            default:
                i = i11;
                i2 = i12;
                j = -1;
                j3 = j;
                j4 = j3;
                if (j3 == j) {
                    i4 = i;
                    i5 = i2;
                } else if (j4 != j) {
                    ce2_cArr = ce2.m;
                    length2 = (ce2_cArr.length - 1) & ((int) j4);
                    ce2_c = ce2_cArr[length2];
                    if (ce2_c == null) {
                        str3 = bg2Var.w;
                        if (str3 != null) {
                            str4 = str3.substring(i2, i);
                        } else {
                            int i117 = i2;
                            str4 = new String(bg2Var.x, i117, i - i117);
                        }
                        ce2_cArr[length2] = new ce2$c(str4, j3, j4);
                        return str4;
                    }
                    i4 = i;
                    i5 = i2;
                    if (ce2_c.b == j3) {
                        return ce2_c.a;
                    }
                } else {
                    i4 = i;
                    i5 = i2;
                    ce2_dArr = ce2.l;
                    length = ((int) j3) & (ce2_dArr.length - 1);
                    ce2_d = ce2_dArr[length];
                    if (ce2_d == null) {
                        str = bg2Var.w;
                        if (str != null) {
                            str2 = str.substring(i5, i4);
                        } else {
                            str2 = new String(bg2Var.x, i5, i4 - i5);
                        }
                        ce2_dArr[length] = new ce2$d(str2, j3);
                        return str2;
                    }
                    if (ce2_d.b == j3) {
                        return ce2_d.a;
                    }
                }
                String str19 = bg2Var.w;
                if (str19 != null) {
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0286  */
    /* JADX WARN: Code duplicated, block: B:153:0x028b  */
    /* JADX WARN: Code duplicated, block: B:156:0x0291  */
    /* JADX WARN: Code duplicated, block: B:157:0x0295  */
    /* JADX WARN: Code duplicated, block: B:158:0x029d  */
    /* JADX WARN: Code duplicated, block: B:160:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:162:0x02aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:165:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:166:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:190:0x0346  */
    /* JADX WARN: Code duplicated, block: B:193:0x0357  */
    /* JADX WARN: Code duplicated, block: B:195:0x0360 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:196:0x0362  */
    /* JADX WARN: Code duplicated, block: B:198:0x0369  */
    /* JADX WARN: Code duplicated, block: B:200:0x037b  */
    /* JADX WARN: Code duplicated, block: B:202:0x039a  */
    /* JADX WARN: Code duplicated, block: B:207:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:212:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:215:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:218:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:225:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:227:0x0405  */
    /* JADX WARN: Code duplicated, block: B:230:0x028f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x039e A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:225:0x03ef, please report this as an issue */
    @Override // defpackage.xf2
    public final long K1() {
        char[] cArr;
        int i;
        char c;
        char c2;
        char c3;
        char c4;
        int i2;
        long j;
        int i3;
        char c5;
        char c6;
        int i4;
        char c7;
        int i5;
        char c8;
        char c9;
        int i6;
        char cS;
        char cL;
        int i7;
        char cS2;
        long j2;
        long j3;
        int i8;
        char c10;
        char c11;
        char[] cArr2 = this.x;
        char c12 = this.d;
        if (c12 != '\"' && c12 != '\'') {
            if ((this.a.p & xf2$d.AllowUnQuotedFieldNames.mask) != 0 && xf2.x0(c12)) {
                return L1();
            }
            if (this.d == '}' || B0()) {
                return -1L;
            }
            he2.a(s0((this.d != '[' || this.B <= 0) ? "illegal fieldName input" + this.d : "illegal fieldName input " + this.d + ", previous fieldName " + c0()));
            return 0L;
        }
        this.s = null;
        this.f = false;
        int i9 = this.c;
        this.B = i9;
        int i10 = i9 + 9;
        if (i10 < this.A) {
            char c13 = cArr2[i9];
            c = '8';
            int i11 = i9 + 1;
            c2 = '0';
            char c14 = cArr2[i11];
            c3 = '(';
            int i12 = i9 + 2;
            char c15 = cArr2[i12];
            int i13 = i9 + 3;
            c4 = ' ';
            char c16 = cArr2[i13];
            int i14 = i9 + 4;
            char c17 = cArr2[i14];
            int i15 = i9 + 5;
            char c18 = cArr2[i15];
            cArr = cArr2;
            int i16 = i9 + 6;
            i = i9;
            char c19 = cArr[i16];
            int i17 = i + 7;
            char c20 = cArr[i17];
            int i18 = i + 8;
            char c21 = cArr[i18];
            if (c13 != c12) {
                if (c14 != c12 || c13 == 0) {
                    c11 = c21;
                } else {
                    c11 = c21;
                    if (c13 != '\\' && c13 <= 255) {
                        j = (byte) c13;
                        this.D = 1;
                        this.C = i11;
                        i2 = i12;
                    }
                }
                if (c15 == c12 && c13 != 0 && c13 != '\\' && c14 != '\\' && c13 <= 255 && c14 <= 255) {
                    j = (((byte) c14) << 8) + c13;
                    this.D = 2;
                    this.C = i12;
                    i2 = i13;
                } else if (c16 == c12 && c13 != 0 && c13 != '\\' && c14 != '\\' && c15 != '\\' && c13 <= 255 && c14 <= 255 && c15 <= 255) {
                    j = (((byte) c15) << Command.INFO_FW_CHECKSUM) + (c14 << '\b') + c13;
                    this.D = 3;
                    this.C = i13;
                    i2 = i14;
                } else if (c17 == c12 && c13 != 0 && c13 != '\\' && c14 != '\\' && c15 != '\\' && c16 != '\\' && c13 <= 255 && c14 <= 255 && c15 <= 255 && c16 <= 255) {
                    this.D = 4;
                    this.C = i14;
                    i2 = i15;
                    j = (((byte) c16) << 24) + (c15 << 16) + (c14 << '\b') + c13;
                } else if (c18 == c12 && c13 != 0 && c13 != '\\' && c14 != '\\' && c15 != '\\' && c16 != '\\' && c17 != '\\' && c13 <= 255 && c14 <= 255 && c15 <= 255 && c16 <= 255 && c17 <= 255) {
                    this.D = 5;
                    this.C = i15;
                    j = (((long) ((byte) c17)) << 32) + (((long) c16) << 24) + (((long) c15) << 16) + (((long) c14) << 8) + ((long) c13);
                    i2 = i16;
                } else if (c19 == c12 && c13 != 0 && c13 != '\\' && c14 != '\\' && c15 != '\\' && c16 != '\\' && c17 != '\\' && c18 != '\\' && c13 <= 255 && c14 <= 255 && c15 <= 255 && c16 <= 255 && c17 <= 255 && c18 <= 255) {
                    j = (((long) ((byte) c18)) << 40) + (((long) c17) << 32) + (((long) c16) << 24) + (((long) c15) << 16) + (((long) c14) << 8) + ((long) c13);
                    this.D = 6;
                    this.C = i16;
                    i2 = i17;
                } else if (c20 == c12 && c13 != 0 && c13 != '\\' && c14 != '\\' && c15 != '\\' && c16 != '\\' && c17 != '\\' && c18 != '\\' && c19 != '\\' && c13 <= 255 && c14 <= 255 && c15 <= 255 && c16 <= 255 && c17 <= 255 && c18 <= 255 && c19 <= 255) {
                    j = ((long) c13) + (((long) ((byte) c19)) << 48) + (((long) c18) << 40) + (((long) c17) << 32) + (((long) c16) << 24) + (((long) c15) << 16) + (((long) c14) << 8);
                    this.D = 7;
                    this.C = i17;
                    i2 = i18;
                } else if (c11 == c12 && c13 != 0 && c13 != '\\' && c14 != '\\' && c15 != '\\' && c16 != '\\' && c17 != '\\' && c18 != '\\' && c19 != '\\' && c20 != '\\' && c13 <= 255 && c14 <= 255 && c15 <= 255 && c16 <= 255 && c17 <= 255 && c18 <= 255 && c19 <= 255 && c20 <= 255) {
                    j = ((long) c13) + (((long) ((byte) c20)) << 56) + (((long) c19) << 48) + (((long) c18) << 40) + (((long) c17) << 32) + (((long) c16) << 24) + (((long) c15) << 16) + (((long) c14) << 8);
                    this.D = 8;
                    this.C = i18;
                    i2 = i10;
                }
            }
            if (j == 0) {
                i7 = 0;
                while (i2 < this.A) {
                    cS2 = cArr[i2];
                    if (cS2 == c12) {
                        if (cS2 == '\\') {
                            this.f = true;
                            i8 = i2 + 1;
                            c10 = cArr[i8];
                            if (c10 != 'u') {
                                char c22 = cArr[i2 + 2];
                                char c23 = cArr[i2 + 3];
                                char c24 = cArr[i2 + 4];
                                i2 += 5;
                                cS2 = xf2.S(c22, c23, c24, cArr[i2]);
                            } else if (c10 != 'x') {
                                cS2 = l(c10);
                                i2 = i8;
                            } else {
                                char c25 = cArr[i2 + 2];
                                i2 += 3;
                                cS2 = xf2.R(c25, cArr[i2]);
                            }
                        }
                        if (cS2 <= 255 || i7 >= 8 || (i7 == 0 && cS2 == 0)) {
                            i2 = this.B;
                            j = 0;
                        } else {
                            switch (i7) {
                                case 0:
                                    j = (byte) cS2;
                                    break;
                                case 1:
                                    j = ((long) (((byte) cS2) << 8)) + (j & 255);
                                    break;
                                case 2:
                                    j2 = ((byte) cS2) << Command.INFO_FW_CHECKSUM;
                                    j3 = 65535;
                                    j = j2 + (j & j3);
                                    break;
                                case 3:
                                    j2 = ((byte) cS2) << 24;
                                    j3 = 16777215;
                                    j = j2 + (j & j3);
                                    break;
                                case 4:
                                    j2 = ((long) ((byte) cS2)) << c4;
                                    j3 = 4294967295L;
                                    j = j2 + (j & j3);
                                    break;
                                case 5:
                                    j2 = ((long) ((byte) cS2)) << c3;
                                    j3 = 1099511627775L;
                                    j = j2 + (j & j3);
                                    break;
                                case 6:
                                    j2 = ((long) ((byte) cS2)) << c2;
                                    j3 = 281474976710655L;
                                    j = j2 + (j & j3);
                                    break;
                                case 7:
                                    j2 = ((long) ((byte) cS2)) << c;
                                    j3 = 72057594037927935L;
                                    j = j2 + (j & j3);
                                    break;
                                default:
                                    break;
                            }
                            i2++;
                            i7++;
                        }
                    } else if (i7 == 0) {
                        i2 = this.B;
                    } else {
                        this.D = i7;
                        this.C = i2;
                        i2++;
                    }
                }
            }
            if (j == 0) {
                j = -3750763034362895579L;
                i5 = 0;
                while (true) {
                    c8 = cArr[i2];
                    if (c8 == '\\') {
                        this.f = true;
                        int i19 = i2 + 1;
                        c9 = cArr[i19];
                        if (c9 != 'u') {
                            if (c9 != 'x') {
                                cL = l(c9);
                            } else {
                                char c26 = cArr[i2 + 2];
                                i6 = i2 + 3;
                                cS = xf2.R(c26, cArr[i6]);
                            }
                            j = (j ^ ((long) cL)) * 1099511628211L;
                            i2 = i19 + 1;
                        } else {
                            char c27 = cArr[i2 + 2];
                            char c28 = cArr[i2 + 3];
                            char c29 = cArr[i2 + 4];
                            i6 = i2 + 5;
                            cS = xf2.S(c27, c28, c29, cArr[i6]);
                        }
                        char c30 = cS;
                        i19 = i6;
                        cL = c30;
                        j = (j ^ ((long) cL)) * 1099511628211L;
                        i2 = i19 + 1;
                    } else if (c8 == c12) {
                        this.D = i5;
                        this.C = i2;
                        i2++;
                    } else {
                        i2++;
                        j = (j ^ ((long) c8)) * 1099511628211L;
                    }
                    i5++;
                    c4 = c4;
                }
            }
            i3 = this.A;
            c5 = JSONLexer.EOI;
            if (i2 < i3) {
                c6 = cArr[i2];
                for (c7 = c4; c6 <= c7 && ((1 << c6) & 4294981376L) != 0; c7 = ' ') {
                    i2++;
                    c6 = cArr[i2];
                }
            } else {
                c6 = 26;
            }
            if (c6 == ':') {
                he2.a(s0("expect ':', but " + c6));
                return 0L;
            }
            i4 = i2 + 1;
            if (i4 != this.A) {
                c5 = cArr[i4];
            }
            while (c5 <= ' ' && ((1 << c5) & 4294981376L) != 0) {
                i4++;
                c5 = cArr[i4];
            }
            this.c = i4 + 1;
            this.d = c5;
            return j;
        }
        cArr = cArr2;
        i = i9;
        c = '8';
        c2 = '0';
        c3 = '(';
        c4 = ' ';
        j = 0;
        i2 = i;
        if (j == 0) {
            i7 = 0;
            while (i2 < this.A) {
                cS2 = cArr[i2];
                if (cS2 == c12) {
                    if (cS2 == '\\') {
                        this.f = true;
                        i8 = i2 + 1;
                        c10 = cArr[i8];
                        if (c10 != 'u') {
                            char c210 = cArr[i2 + 2];
                            char c211 = cArr[i2 + 3];
                            char c212 = cArr[i2 + 4];
                            i2 += 5;
                            cS2 = xf2.S(c210, c211, c212, cArr[i2]);
                        } else if (c10 != 'x') {
                            cS2 = l(c10);
                            i2 = i8;
                        } else {
                            char c213 = cArr[i2 + 2];
                            i2 += 3;
                            cS2 = xf2.R(c213, cArr[i2]);
                        }
                    }
                    if (cS2 <= 255) {
                    }
                    i2 = this.B;
                    j = 0;
                } else if (i7 == 0) {
                    i2 = this.B;
                } else {
                    this.D = i7;
                    this.C = i2;
                    i2++;
                }
            }
        }
        if (j == 0) {
            j = -3750763034362895579L;
            i5 = 0;
            while (true) {
                c8 = cArr[i2];
                if (c8 == '\\') {
                    this.f = true;
                    int i110 = i2 + 1;
                    c9 = cArr[i110];
                    if (c9 != 'u') {
                        if (c9 != 'x') {
                            cL = l(c9);
                        } else {
                            char c214 = cArr[i2 + 2];
                            i6 = i2 + 3;
                            cS = xf2.R(c214, cArr[i6]);
                        }
                        j = (j ^ ((long) cL)) * 1099511628211L;
                        i2 = i110 + 1;
                    } else {
                        char c215 = cArr[i2 + 2];
                        char c216 = cArr[i2 + 3];
                        char c217 = cArr[i2 + 4];
                        i6 = i2 + 5;
                        cS = xf2.S(c215, c216, c217, cArr[i6]);
                    }
                    char c31 = cS;
                    i110 = i6;
                    cL = c31;
                    j = (j ^ ((long) cL)) * 1099511628211L;
                    i2 = i110 + 1;
                } else if (c8 == c12) {
                    this.D = i5;
                    this.C = i2;
                    i2++;
                } else {
                    i2++;
                    j = (j ^ ((long) c8)) * 1099511628211L;
                }
                i5++;
                c4 = c4;
            }
        }
        i3 = this.A;
        c5 = JSONLexer.EOI;
        if (i2 < i3) {
            c6 = cArr[i2];
            while (c6 <= c7) {
                i2++;
                c6 = cArr[i2];
            }
        } else {
            c6 = 26;
        }
        if (c6 == ':') {
            he2.a(s0("expect ':', but " + c6));
            return 0L;
        }
        i4 = i2 + 1;
        if (i4 != this.A) {
            c5 = cArr[i4];
        }
        while (c5 <= ' ') {
            i4++;
            c5 = cArr[i4];
        }
        this.c = i4 + 1;
        this.d = c5;
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    /* JADX WARN: Code duplicated, block: B:19:0x0036  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072  */
    /* JADX WARN: Code duplicated, block: B:32:0x007d  */
    @Override // defpackage.xf2
    public final ZonedDateTime K2(int i) {
        ZonedDateTime zonedDateTimeI0;
        char[] cArr;
        int i2;
        char[] cArr2;
        int i3;
        char[] cArr3;
        int i4;
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("date only support string input");
            return null;
        }
        if (i < 19) {
            return null;
        }
        if (i == 30) {
            char[] cArr4 = this.x;
            int i5 = this.c;
            if (cArr4[i5 + 29] == 'Z') {
                zonedDateTimeI0 = ZonedDateTime.of(bo0.f0(cArr4, i5), ZoneOffset.UTC);
            } else if (i == 29) {
                cArr3 = this.x;
                i4 = this.c;
                if (cArr3[i4 + 28] == 'Z') {
                    zonedDateTimeI0 = ZonedDateTime.of(bo0.d0(cArr3, i4), ZoneOffset.UTC);
                } else if (i == 28) {
                    cArr2 = this.x;
                    i3 = this.c;
                    if (cArr2[i3 + 27] == 'Z') {
                        zonedDateTimeI0 = ZonedDateTime.of(bo0.b0(cArr2, i3), ZoneOffset.UTC);
                    } else if (i == 27) {
                        cArr = this.x;
                        i2 = this.c;
                        if (cArr[i2 + 26] == 'Z') {
                            zonedDateTimeI0 = ZonedDateTime.of(bo0.Z(cArr, i2), ZoneOffset.UTC);
                        } else {
                            zonedDateTimeI0 = bo0.I0(this.x, this.c, i, this.a.o);
                        }
                    } else {
                        zonedDateTimeI0 = bo0.I0(this.x, this.c, i, this.a.o);
                    }
                } else if (i == 27) {
                    cArr = this.x;
                    i2 = this.c;
                    if (cArr[i2 + 26] == 'Z') {
                        zonedDateTimeI0 = ZonedDateTime.of(bo0.Z(cArr, i2), ZoneOffset.UTC);
                    } else {
                        zonedDateTimeI0 = bo0.I0(this.x, this.c, i, this.a.o);
                    }
                } else {
                    zonedDateTimeI0 = bo0.I0(this.x, this.c, i, this.a.o);
                }
            } else if (i == 28) {
                cArr2 = this.x;
                i3 = this.c;
                if (cArr2[i3 + 27] == 'Z') {
                    zonedDateTimeI0 = ZonedDateTime.of(bo0.b0(cArr2, i3), ZoneOffset.UTC);
                } else if (i == 27) {
                    cArr = this.x;
                    i2 = this.c;
                    if (cArr[i2 + 26] == 'Z') {
                        zonedDateTimeI0 = ZonedDateTime.of(bo0.Z(cArr, i2), ZoneOffset.UTC);
                    } else {
                        zonedDateTimeI0 = bo0.I0(this.x, this.c, i, this.a.o);
                    }
                } else {
                    zonedDateTimeI0 = bo0.I0(this.x, this.c, i, this.a.o);
                }
            } else if (i == 27) {
                cArr = this.x;
                i2 = this.c;
                if (cArr[i2 + 26] == 'Z') {
                    zonedDateTimeI0 = ZonedDateTime.of(bo0.Z(cArr, i2), ZoneOffset.UTC);
                } else {
                    zonedDateTimeI0 = bo0.I0(this.x, this.c, i, this.a.o);
                }
            } else {
                zonedDateTimeI0 = bo0.I0(this.x, this.c, i, this.a.o);
            }
        } else if (i == 29) {
            cArr3 = this.x;
            i4 = this.c;
            if (cArr3[i4 + 28] == 'Z') {
                zonedDateTimeI0 = ZonedDateTime.of(bo0.d0(cArr3, i4), ZoneOffset.UTC);
            } else if (i == 28) {
                cArr2 = this.x;
                i3 = this.c;
                if (cArr2[i3 + 27] == 'Z') {
                    zonedDateTimeI0 = ZonedDateTime.of(bo0.b0(cArr2, i3), ZoneOffset.UTC);
                } else if (i == 27) {
                    cArr = this.x;
                    i2 = this.c;
                    if (cArr[i2 + 26] == 'Z') {
                        zonedDateTimeI0 = ZonedDateTime.of(bo0.Z(cArr, i2), ZoneOffset.UTC);
                    } else {
                        zonedDateTimeI0 = bo0.I0(this.x, this.c, i, this.a.o);
                    }
                } else {
                    zonedDateTimeI0 = bo0.I0(this.x, this.c, i, this.a.o);
                }
            } else if (i == 27) {
                cArr = this.x;
                i2 = this.c;
                if (cArr[i2 + 26] == 'Z') {
                    zonedDateTimeI0 = ZonedDateTime.of(bo0.Z(cArr, i2), ZoneOffset.UTC);
                } else {
                    zonedDateTimeI0 = bo0.I0(this.x, this.c, i, this.a.o);
                }
            } else {
                zonedDateTimeI0 = bo0.I0(this.x, this.c, i, this.a.o);
            }
        } else if (i == 28) {
            cArr2 = this.x;
            i3 = this.c;
            if (cArr2[i3 + 27] == 'Z') {
                zonedDateTimeI0 = ZonedDateTime.of(bo0.b0(cArr2, i3), ZoneOffset.UTC);
            } else if (i == 27) {
                cArr = this.x;
                i2 = this.c;
                if (cArr[i2 + 26] == 'Z') {
                    zonedDateTimeI0 = ZonedDateTime.of(bo0.Z(cArr, i2), ZoneOffset.UTC);
                } else {
                    zonedDateTimeI0 = bo0.I0(this.x, this.c, i, this.a.o);
                }
            } else {
                zonedDateTimeI0 = bo0.I0(this.x, this.c, i, this.a.o);
            }
        } else if (i == 27) {
            cArr = this.x;
            i2 = this.c;
            if (cArr[i2 + 26] == 'Z') {
                zonedDateTimeI0 = ZonedDateTime.of(bo0.Z(cArr, i2), ZoneOffset.UTC);
            } else {
                zonedDateTimeI0 = bo0.I0(this.x, this.c, i, this.a.o);
            }
        } else {
            zonedDateTimeI0 = bo0.I0(this.x, this.c, i, this.a.o);
        }
        if (zonedDateTimeI0 == null) {
            return null;
        }
        this.c += i + 1;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return zonedDateTimeI0;
    }

    @Override // defpackage.xf2
    public final long L1() {
        char c;
        long j;
        char c2;
        long j2;
        long j3;
        this.f = false;
        this.B = this.c - 1;
        char c3 = this.d;
        int i = 0;
        long j4 = 0;
        while (true) {
            int i2 = this.c;
            int i3 = this.A;
            char c4 = JSONLexer.EOI;
            if (i2 <= i3) {
                char cS = this.d;
                if (cS != '\f' && cS != '\r' && cS != 26 && cS != ':' && cS != '[' && cS != ']' && cS != '{' && cS != '}' && cS != ' ' && cS != '!') {
                    switch (cS) {
                        case '\b':
                        case '\t':
                        case '\n':
                            break;
                        default:
                            switch (cS) {
                                case '(':
                                case ')':
                                case '*':
                                case '+':
                                case ',':
                                case '-':
                                case '.':
                                case '/':
                                    break;
                                default:
                                    switch (cS) {
                                        case '<':
                                        case '=':
                                        case '>':
                                            break;
                                        default:
                                            if (cS == '\\') {
                                                this.f = true;
                                                char[] cArr = this.x;
                                                int i4 = i2 + 1;
                                                this.c = i4;
                                                char c5 = cArr[i2];
                                                this.d = c5;
                                                if (c5 == '\"' || c5 == ':' || c5 == '@' || c5 == '\\') {
                                                    cS = c5;
                                                } else if (c5 == 'u') {
                                                    int i5 = i2 + 2;
                                                    this.c = i5;
                                                    char c6 = cArr[i4];
                                                    int i6 = i2 + 3;
                                                    this.c = i6;
                                                    char c7 = cArr[i5];
                                                    int i7 = i2 + 4;
                                                    this.c = i7;
                                                    char c8 = cArr[i6];
                                                    this.c = i2 + 5;
                                                    cS = xf2.S(c6, c7, c8, cArr[i7]);
                                                    this.d = cS;
                                                } else if (c5 == 'x') {
                                                    int i8 = i2 + 2;
                                                    this.c = i8;
                                                    char c9 = cArr[i4];
                                                    this.c = i2 + 3;
                                                    cS = xf2.R(c9, cArr[i8]);
                                                    this.d = cS;
                                                } else if (c5 != '*' && c5 != '+') {
                                                    switch (c5) {
                                                        case '-':
                                                        case '.':
                                                        case '/':
                                                            cS = c5;
                                                            break;
                                                        default:
                                                            switch (c5) {
                                                                case '<':
                                                                case '=':
                                                                case '>':
                                                                    cS = c5;
                                                                    break;
                                                                default:
                                                                    cS = l(c5);
                                                                    this.d = cS;
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    cS = c5;
                                                }
                                            }
                                            if (cS <= 255 && i < 8 && !(i == 0 && cS == 0)) {
                                                byte b = (byte) cS;
                                                switch (i) {
                                                    case 0:
                                                        j4 = b;
                                                        break;
                                                    case 1:
                                                        j2 = b << 8;
                                                        j3 = 255;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 2:
                                                        j2 = b << Command.INFO_FW_CHECKSUM;
                                                        j3 = 65535;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 3:
                                                        j2 = b << 24;
                                                        j3 = 16777215;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 4:
                                                        j2 = ((long) b) << 32;
                                                        j3 = 4294967295L;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 5:
                                                        j2 = ((long) b) << 40;
                                                        j3 = 1099511627775L;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 6:
                                                        j2 = ((long) b) << 48;
                                                        j3 = 281474976710655L;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 7:
                                                        j2 = ((long) b) << 56;
                                                        j3 = 72057594037927935L;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                }
                                                int i9 = this.c;
                                                if (i9 < this.A) {
                                                    char[] cArr2 = this.x;
                                                    this.c = i9 + 1;
                                                    c4 = cArr2[i9];
                                                }
                                                this.d = c4;
                                                i++;
                                            } else {
                                                this.d = c3;
                                                this.c = this.B + 1;
                                                j4 = 0;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                }
                this.D = i;
                if (cS == 26) {
                    this.C = i2;
                } else {
                    this.C = i2 - 1;
                }
                while (true) {
                    char c10 = this.d;
                    if (c10 <= ' ' && ((1 << c10) & 4294981376L) != 0) {
                        N0();
                    }
                }
            }
            if (j4 == 0) {
                j4 = -3750763034362895579L;
                int i10 = 0;
                while (true) {
                    c = this.d;
                    if (c == '\\') {
                        this.f = true;
                        char[] cArr3 = this.x;
                        int i11 = this.c;
                        int i12 = i11 + 1;
                        this.c = i12;
                        char cS2 = cArr3[i11];
                        this.d = cS2;
                        if (cS2 != '\"' && cS2 != ':' && cS2 != '@' && cS2 != '\\') {
                            if (cS2 != 'u') {
                                if (cS2 != 'x') {
                                    if (cS2 != '*' && cS2 != '+') {
                                        switch (cS2) {
                                            case '-':
                                            case '.':
                                            case '/':
                                                break;
                                            default:
                                                switch (cS2) {
                                                    case '<':
                                                    case '=':
                                                    case '>':
                                                        break;
                                                    default:
                                                        cS2 = l(cS2);
                                                        this.d = cS2;
                                                        break;
                                                }
                                                break;
                                        }
                                    }
                                } else {
                                    int i13 = i11 + 2;
                                    this.c = i13;
                                    char c11 = cArr3[i12];
                                    this.c = i11 + 3;
                                    cS2 = xf2.R(c11, cArr3[i13]);
                                    this.d = cS2;
                                }
                            } else {
                                int i14 = i11 + 2;
                                this.c = i14;
                                char c12 = cArr3[i12];
                                int i15 = i11 + 3;
                                this.c = i15;
                                char c13 = cArr3[i14];
                                int i16 = i11 + 4;
                                this.c = i16;
                                char c14 = cArr3[i15];
                                this.c = i11 + 5;
                                cS2 = xf2.S(c12, c13, c14, cArr3[i16]);
                                this.d = cS2;
                            }
                        }
                        j = (((long) cS2) ^ j4) * 1099511628211L;
                        N0();
                    } else if (c != '\f' && c != '\r' && c != 26 && c != ':' && c != '[' && c != ']' && c != '{' && c != '}' && c != ' ' && c != '!') {
                        switch (c) {
                            case '\b':
                            case '\t':
                            case '\n':
                                break;
                            default:
                                switch (c) {
                                    case '(':
                                    case ')':
                                    case '*':
                                    case '+':
                                    case ',':
                                    case '-':
                                    case '.':
                                    case '/':
                                        break;
                                    default:
                                        switch (c) {
                                            case '<':
                                            case '=':
                                            case '>':
                                                break;
                                            default:
                                                j = (((long) c) ^ j4) * 1099511628211L;
                                                int i17 = this.c;
                                                if (i17 >= this.A) {
                                                    c2 = 26;
                                                } else {
                                                    char[] cArr4 = this.x;
                                                    this.c = i17 + 1;
                                                    c2 = cArr4[i17];
                                                }
                                                this.d = c2;
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                    }
                    j4 = j;
                    i10++;
                }
                this.D = i10;
                int i18 = this.c;
                if (c == 26) {
                    this.C = i18;
                } else {
                    this.C = i18 - 1;
                }
                while (true) {
                    char c15 = this.d;
                    if (c15 <= ' ' && ((1 << c15) & 4294981376L) != 0) {
                        N0();
                    }
                }
            }
            if (this.d == ':') {
                int i19 = this.c;
                if (i19 == this.A) {
                    this.d = JSONLexer.EOI;
                } else {
                    char[] cArr5 = this.x;
                    this.c = i19 + 1;
                    this.d = cArr5[i19];
                }
                while (true) {
                    char c16 = this.d;
                    if (c16 <= ' ' && ((1 << c16) & 4294981376L) != 0) {
                        int i20 = this.c;
                        if (i20 == this.A) {
                            this.d = JSONLexer.EOI;
                            return j4;
                        }
                        char[] cArr6 = this.x;
                        this.c = i20 + 1;
                        this.d = cArr6[i20];
                    }
                }
            }
            return j4;
        }
    }

    @Override // defpackage.xf2
    public final void N0() {
        int i;
        int i2 = this.c;
        if (i2 >= this.A) {
            this.d = JSONLexer.EOI;
            return;
        }
        char[] cArr = this.x;
        char c = cArr[i2];
        while (true) {
            if (c != 0 && (c > ' ' || ((1 << c) & 4294981376L) == 0)) {
                this.c = i2 + 1;
                this.d = c;
                while (this.d == '/' && (i = this.c) < cArr.length && cArr[i] == '/') {
                    N2();
                }
                return;
            }
            i2++;
            if (i2 >= this.A) {
                this.c = i2;
                this.d = JSONLexer.EOI;
                return;
            }
            c = cArr[i2];
        }
    }

    @Override // defpackage.xf2
    public final void N2() {
        while (true) {
            char c = this.d;
            int i = this.c;
            if (c == '\n') {
                int i2 = i + 1;
                this.c = i2;
                if (i2 >= this.A) {
                    this.d = JSONLexer.EOI;
                    return;
                }
                this.d = this.x[i2];
                while (true) {
                    char c2 = this.d;
                    if (c2 > ' ' || ((1 << c2) & 4294981376L) == 0) {
                        break;
                    }
                    int i3 = this.c + 1;
                    this.c = i3;
                    if (i3 >= this.A) {
                        this.d = JSONLexer.EOI;
                        return;
                    }
                    this.d = this.x[i3];
                }
                this.c++;
                return;
            }
            int i4 = i + 1;
            this.c = i4;
            if (i4 >= this.A) {
                this.d = JSONLexer.EOI;
                return;
            }
            this.d = this.x[i4];
        }
    }

    @Override // defpackage.xf2
    public final boolean O0() {
        int i;
        char[] cArr = this.x;
        int i2 = this.c;
        char c = this.d;
        if (c == '}' || c == 26) {
            he2.a(r0());
            return false;
        }
        if (c != ']') {
            return false;
        }
        if (i2 >= this.A) {
            this.c = i2;
            this.d = JSONLexer.EOI;
            return true;
        }
        char c2 = cArr[i2];
        while (true) {
            if (c2 != 0 && (c2 > ' ' || ((1 << c2) & 4294981376L) == 0)) {
                break;
            }
            i2++;
            if (i2 >= this.A) {
                this.c = i2;
                this.d = JSONLexer.EOI;
                return true;
            }
            c2 = cArr[i2];
        }
        if (c2 == ',') {
            this.e = true;
            i2++;
            c2 = cArr[i2];
            while (true) {
                if (c2 != 0 && (c2 > ' ' || ((1 << c2) & 4294981376L) == 0)) {
                    break;
                }
                i2++;
                if (i2 >= this.A) {
                    this.c = i2;
                    this.d = JSONLexer.EOI;
                    return true;
                }
                c2 = cArr[i2];
            }
        }
        this.c = i2 + 1;
        this.d = c2;
        while (this.d == '/' && (i = this.c) < cArr.length && cArr[i] == '/') {
            N2();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:167:0x02c1 A[PHI: r4
  0x02c1: PHI (r4v13 float) = (r4v12 float), (r4v16 float) binds: [B:172:0x02d1, B:166:0x02bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:168:0x02c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:171:0x02cb  */
    @Override // defpackage.xf2
    public final float O1() {
        char c;
        char c2;
        float f;
        boolean z;
        float F;
        boolean z2;
        boolean z3;
        char c3;
        float[] fArr;
        int i = 0;
        this.h = false;
        char c4 = this.d;
        float f2 = BitmapDescriptorFactory.HUE_RED;
        if (c4 == '\"' || c4 == '\'') {
            char[] cArr = this.x;
            int i2 = this.c;
            int i3 = i2 + 1;
            this.c = i3;
            c = cArr[i2];
            this.d = c;
            if (c == c4) {
                if (i3 == this.A) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i2 + 2;
                    this.d = cArr[i3];
                }
                Q0();
                this.h = true;
                return BitmapDescriptorFactory.HUE_RED;
            }
        } else {
            c = c4;
            c4 = 0;
        }
        int i4 = this.c;
        if (c == '-') {
            this.j = true;
            char[] cArr2 = this.x;
            this.c = i4 + 1;
            this.d = cArr2[i4];
        } else {
            this.j = false;
            if (c == '+') {
                char[] cArr3 = this.x;
                this.c = i4 + 1;
                this.d = cArr3[i4];
            }
        }
        this.k = (byte) 1;
        boolean z4 = false;
        long j = 0;
        while (true) {
            c2 = this.d;
            f = f2;
            if (c2 < '0' || c2 > '9') {
                break;
            }
            if (!z4) {
                long j2 = (j * 10) + ((long) (c2 - '0'));
                if (j2 < j) {
                    z4 = true;
                } else {
                    j = j2;
                }
            }
            int i5 = this.c;
            if (i5 == this.A) {
                this.d = JSONLexer.EOI;
                this.c = i5 + 1;
                c2 = 26;
                break;
            }
            char[] cArr4 = this.x;
            this.c = i5 + 1;
            this.d = cArr4[i5];
            f2 = f;
        }
        this.m = (byte) 0;
        if (c2 == '.') {
            this.k = (byte) 2;
            char[] cArr5 = this.x;
            int i6 = this.c;
            this.c = i6 + 1;
            this.d = cArr5[i6];
            while (true) {
                c2 = this.d;
                if (c2 < '0' || c2 > '9') {
                    z4 = z4;
                    break;
                }
                this.m = (byte) (this.m + 1);
                if (!z4) {
                    boolean z5 = z4;
                    long j3 = (j * 10) + ((long) (c2 - '0'));
                    if (j3 < j) {
                        z4 = true;
                    } else {
                        j = j3;
                        z4 = z5;
                    }
                }
                int i7 = this.c;
                if (i7 == this.A) {
                    this.d = JSONLexer.EOI;
                    this.c = i7 + 1;
                    c2 = 26;
                    break;
                }
                char[] cArr6 = this.x;
                this.c = i7 + 1;
                this.d = cArr6[i7];
            }
        }
        if (c2 == 'e' || c2 == 'E') {
            char[] cArr7 = this.x;
            int i8 = this.c;
            int i9 = i8 + 1;
            this.c = i9;
            char c5 = cArr7[i8];
            this.d = c5;
            if (c5 == '-') {
                this.c = i8 + 2;
                this.d = cArr7[i9];
                z = true;
                i = 0;
            } else {
                if (c5 == '+') {
                    this.c = i8 + 2;
                    this.d = cArr7[i9];
                }
                i = 0;
                z = false;
            }
            while (true) {
                char c6 = this.d;
                if (c6 < '0' || c6 > '9') {
                    c2 = c6;
                    break;
                }
                i = (i * 10) + (c6 - '0');
                if (i > 1023) {
                    cg2.a("too large exp value : ", i);
                    return f;
                }
                int i10 = this.c;
                if (i10 == this.A) {
                    this.d = JSONLexer.EOI;
                    this.c = i10 + 1;
                    c2 = 26;
                    break;
                }
                char[] cArr8 = this.x;
                this.c = i10 + 1;
                this.d = cArr8[i10];
            }
            if (z) {
                i = -i;
            }
            this.l = (short) i;
            this.k = (byte) 2;
        }
        int i11 = this.c;
        if (i11 != i4) {
            F = f;
            z2 = false;
        } else if (c2 == 'n') {
            char[] cArr9 = this.x;
            int i12 = i11 + 1;
            this.c = i12;
            if (cArr9[i11] == 'u') {
                int i13 = i11 + 2;
                this.c = i13;
                if (cArr9[i12] == 'l') {
                    int i14 = i11 + 3;
                    this.c = i14;
                    if (cArr9[i13] == 'l') {
                        if ((xf2$d.ErrorOnNullForPrimitives.mask & this.a.p) != 0) {
                            he2.a(s0("long value not support input null"));
                            return f;
                        }
                        this.h = true;
                        if (i14 == this.A) {
                            this.d = JSONLexer.EOI;
                            this.c = i11 + 4;
                        } else {
                            this.c = i11 + 4;
                            this.d = cArr9[i14];
                        }
                        F = f;
                        z2 = true;
                    }
                }
            }
            F = f;
            z2 = false;
        } else {
            if (c2 == 't') {
                char[] cArr10 = this.x;
                int i15 = i11 + 1;
                this.c = i15;
                if (cArr10[i11] == 'r') {
                    int i16 = i11 + 2;
                    this.c = i16;
                    if (cArr10[i15] == 'u') {
                        int i17 = i11 + 3;
                        this.c = i17;
                        if (cArr10[i16] == 'e') {
                            if (i17 == this.A) {
                                this.d = JSONLexer.EOI;
                                this.c = i11 + 4;
                            } else {
                                this.c = i11 + 4;
                                this.d = cArr10[i17];
                            }
                            F = 1.0f;
                            z2 = true;
                        }
                    }
                }
            } else if (c2 == 'f') {
                char[] cArr11 = this.x;
                int i18 = i11 + 1;
                this.c = i18;
                if (cArr11[i11] == 'a') {
                    int i19 = i11 + 2;
                    this.c = i19;
                    if (cArr11[i18] == 'l') {
                        int i20 = i11 + 3;
                        this.c = i20;
                        if (cArr11[i19] == 's') {
                            int i21 = i11 + 4;
                            this.c = i21;
                            if (cArr11[i20] == 'e') {
                                if (i21 == this.A) {
                                    this.d = JSONLexer.EOI;
                                    this.c = i11 + 5;
                                } else {
                                    this.c = i11 + 5;
                                    this.d = cArr11[i21];
                                }
                                F = f;
                                z2 = true;
                            }
                        }
                    }
                }
            } else {
                if (c2 == '{' && c4 == 0) {
                    if (!y2().isEmpty()) {
                        he2.a(r0());
                        return f;
                    }
                    this.h = true;
                } else if (c2 == '[' && c4 == 0) {
                    if (!x1().isEmpty()) {
                        he2.a(r0());
                        return f;
                    }
                    this.h = true;
                }
                F = f;
                z2 = true;
            }
            F = f;
            z2 = false;
        }
        int i22 = this.c;
        int i23 = i22 - i4;
        String strE2 = null;
        if (c4 != 0) {
            if (this.d != c4) {
                this.c = i22 - 1;
                this.d = c4;
                strE2 = E2();
                z4 = true;
            }
            int i24 = this.c;
            if (i24 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                char[] cArr12 = this.x;
                this.c = i24 + 1;
                this.d = cArr12[i24];
            }
        }
        if (z2) {
            z3 = true;
        } else {
            if (!z4) {
                int i25 = this.m - i;
                if (i25 == 0) {
                    float f3 = j;
                    if (this.j) {
                        f3 = -f3;
                    }
                    F = f3;
                    z2 = true;
                } else {
                    float f4 = j;
                    if (((long) f4) == j) {
                        if (i25 > 0) {
                            float[] fArr2 = ce2.v;
                            if (i25 < fArr2.length) {
                                F = f4 / fArr2[i25];
                                if (this.j) {
                                    F = -F;
                                }
                            } else if (i25 < 0) {
                                fArr = ce2.v;
                                if (i25 > (-fArr.length)) {
                                    F = fArr[-i25] * f4;
                                    if (this.j) {
                                        F = -F;
                                    }
                                }
                            }
                        } else if (i25 < 0) {
                            fArr = ce2.v;
                            if (i25 > (-fArr.length)) {
                                F = fArr[-i25] * f4;
                                if (this.j) {
                                    F = -F;
                                }
                            }
                        }
                    }
                }
                if (!z2 && i25 > -128 && i25 < 128) {
                    F = c55.g(this.j ? -1 : 1, j, i25);
                    z2 = true;
                }
            }
            if (z2) {
                z3 = true;
            } else if (strE2 != null) {
                try {
                    F = Float.parseFloat(strE2);
                    z3 = true;
                } catch (NumberFormatException e) {
                    od2.a(r0(), e);
                    return f;
                }
            } else {
                z3 = true;
                F = c55.F(this.x, i4 - 1, i23);
            }
            char c7 = this.d;
            if (c7 == 'L' || c7 == 'F' || c7 == 'D' || c7 == 'B' || c7 == 'S') {
                if (c7 == 'B') {
                    this.k = (byte) 9;
                } else if (c7 == 'D') {
                    this.k = Command.INFO_IS_TWS;
                } else if (c7 == 'F') {
                    this.k = (byte) 12;
                } else if (c7 == 'L') {
                    this.k = Command.INFO_AUTO_ANSWER;
                } else if (c7 == 'S') {
                    this.k = (byte) 10;
                }
                int i26 = this.c;
                if (i26 >= this.A) {
                    this.d = JSONLexer.EOI;
                } else {
                    char[] cArr13 = this.x;
                    this.c = i26 + 1;
                    this.d = cArr13[i26];
                }
            }
        }
        while (true) {
            c3 = this.d;
            if (c3 > ' ' || ((1 << c3) & 4294981376L) == 0) {
                break;
            }
            int i27 = this.c;
            if (i27 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                char[] cArr14 = this.x;
                this.c = i27 + 1;
                this.d = cArr14[i27];
            }
        }
        boolean z6 = c3 == ',' ? z3 : false;
        this.e = z6;
        if (z6) {
            int i28 = this.c;
            if (i28 >= this.A) {
                this.d = JSONLexer.EOI;
                return F;
            }
            char[] cArr15 = this.x;
            this.c = i28 + 1;
            this.d = cArr15[i28];
            while (true) {
                char c8 = this.d;
                if (c8 > ' ' || ((1 << c8) & 4294981376L) == 0) {
                    break;
                }
                int i29 = this.c;
                if (i29 >= this.A) {
                    this.d = JSONLexer.EOI;
                } else {
                    char[] cArr16 = this.x;
                    this.c = i29 + 1;
                    this.d = cArr16[i29];
                }
            }
        }
        return F;
    }

    @Override // defpackage.xf2
    public final boolean O2() {
        char[] cArr;
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a(s0("not support unquoted name"));
            return false;
        }
        int i = this.c;
        while (true) {
            cArr = this.x;
            char c2 = cArr[i];
            if (c2 == '\\') {
                int i2 = i + 1;
                char c3 = cArr[i2];
                if (c3 == 'u') {
                    i2 = i + 5;
                } else if (c3 == 'x') {
                    i2 = i + 3;
                }
                i = i2 + 1;
            } else {
                if (c2 == c) {
                    break;
                }
                i++;
            }
        }
        int i3 = i + 1;
        char c4 = cArr[i3];
        while (c4 <= ' ' && ((1 << c4) & 4294981376L) != 0) {
            i3++;
            c4 = this.x[i3];
        }
        if (c4 != ':') {
            throw new ae2("syntax error, expect ',', but '" + c4 + "'");
        }
        int i4 = i3 + 1;
        char c5 = this.x[i4];
        while (c5 <= ' ' && ((1 << c5) & 4294981376L) != 0) {
            i4++;
            c5 = this.x[i4];
        }
        this.c = i4 + 1;
        this.d = c5;
        return true;
    }

    @Override // defpackage.xf2
    public final boolean P0() {
        int i;
        char[] cArr = this.x;
        int i2 = this.c;
        if (this.d != '[') {
            return false;
        }
        if (i2 >= this.A) {
            this.c = i2;
            this.d = JSONLexer.EOI;
            return true;
        }
        char c = cArr[i2];
        while (true) {
            if (c != 0 && (c > ' ' || ((1 << c) & 4294981376L) == 0)) {
                this.c = i2 + 1;
                this.d = c;
                while (this.d == '/' && (i = this.c) < cArr.length && cArr[i] == '/') {
                    N2();
                }
                return true;
            }
            i2++;
            if (i2 >= this.A) {
                this.c = i2;
                this.d = JSONLexer.EOI;
                return true;
            }
            c = cArr[i2];
        }
    }

    @Override // defpackage.xf2
    public final byte[] P1() {
        int i;
        char c;
        int i2;
        if (this.d == 'x') {
            N0();
        }
        char c2 = this.d;
        int i3 = this.c;
        char[] cArr = this.x;
        if (c2 != '\'' && c2 != '\"') {
            gf2.a("illegal state. ", c2);
            return null;
        }
        int i4 = i3 + 1;
        while (true) {
            i = i4 + 1;
            c = cArr[i4];
            if ((c < '0' || c > '9') && (c < 'A' || c > 'F')) {
                break;
            }
            i4 = i;
        }
        if (c != c2) {
            gf2.a("illegal state. ", c);
            return null;
        }
        int i5 = i4 + 2;
        char c3 = cArr[i];
        int i6 = (i5 - i3) - 2;
        if (i6 == 0) {
            return new byte[0];
        }
        if (i6 % 2 != 0) {
            cg2.a("illegal state. ", i6);
            return null;
        }
        int i7 = i6 / 2;
        byte[] bArr = new byte[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            int i9 = (i8 * 2) + i3;
            char c4 = cArr[i9];
            char c5 = cArr[i9 + 1];
            char c6 = '7';
            int i10 = c4 - (c4 <= '9' ? '0' : '7');
            if (c5 <= '9') {
                c6 = '0';
            }
            bArr[i8] = (byte) ((c5 - c6) | (i10 << 4));
        }
        while (true) {
            char c7 = JSONLexer.EOI;
            if (c3 > ' ' || ((1 << c3) & 4294981376L) == 0) {
                break;
            }
            if (i5 < this.A) {
                c7 = cArr[i5];
                i5++;
            }
            c3 = c7;
        }
        if (c3 != ',' || i5 >= this.A) {
            this.c = i5;
            this.d = c3;
            return bArr;
        }
        this.e = true;
        char c8 = cArr[i5];
        while (true) {
            if (c8 != 0 && (c8 > ' ' || ((1 << c8) & 4294981376L) == 0)) {
                this.c = i5 + 1;
                this.d = c8;
                while (this.d == '/' && (i2 = this.c) < cArr.length && cArr[i2] == '/') {
                    N2();
                }
                return bArr;
            }
            i5++;
            if (i5 >= this.A) {
                this.c = i5;
                this.d = JSONLexer.EOI;
                return bArr;
            }
            c8 = cArr[i5];
        }
    }

    @Override // defpackage.xf2
    public final void P2() {
        long j;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6 = this.d;
        if (c6 != '\"') {
            j = 0;
            j2 = 4294981376L;
            j3 = 1;
            if (c6 != '+') {
                if (c6 != 'S') {
                    if (c6 == '[') {
                        N0();
                        int i = 0;
                        while (this.d != ']') {
                            if (i != 0 && !this.e) {
                                throw new hg2(s0("illegal value"));
                            }
                            this.e = false;
                            P2();
                            i++;
                        }
                        N0();
                    } else if (c6 == 'f') {
                        int i2 = this.c;
                        int i3 = i2 + 4;
                        int i4 = this.A;
                        if (i3 > i4) {
                            vf2.a("error, offset ", this.c, this.d);
                            return;
                        }
                        char[] cArr = this.x;
                        if (cArr[i2] != 'a' || cArr[i2 + 1] != 'l' || cArr[i2 + 2] != 's' || cArr[i2 + 3] != 'e') {
                            vf2.a("error, offset ", this.c, this.d);
                            return;
                        }
                        int i5 = i2 + 4;
                        this.c = i5;
                        if (i5 >= i4) {
                            this.d = JSONLexer.EOI;
                            return;
                        }
                        this.c = i2 + 5;
                        this.d = cArr[i5];
                        while (true) {
                            c3 = this.d;
                            if (c3 > ' ' || ((1 << c3) & 4294981376L) == 0) {
                                break;
                            }
                            int i6 = this.c;
                            if (i6 >= this.A) {
                                this.d = JSONLexer.EOI;
                                return;
                            } else {
                                char[] cArr2 = this.x;
                                this.c = i6 + 1;
                                this.d = cArr2[i6];
                            }
                        }
                        if (c3 == '}' || c3 == ']') {
                            return;
                        }
                    } else if (c6 == 'n') {
                        int i7 = this.c;
                        int i8 = i7 + 3;
                        int i9 = this.A;
                        if (i8 > i9) {
                            vf2.a("error, offset ", this.c, this.d);
                            return;
                        }
                        char[] cArr3 = this.x;
                        if (cArr3[i7] != 'u' || cArr3[i7 + 1] != 'l' || cArr3[i7 + 2] != 'l') {
                            vf2.a("error, offset ", this.c, this.d);
                            return;
                        }
                        int i10 = i7 + 3;
                        this.c = i10;
                        if (i10 >= i9) {
                            this.d = JSONLexer.EOI;
                            return;
                        }
                        this.c = i7 + 4;
                        this.d = cArr3[i10];
                        while (true) {
                            c4 = this.d;
                            if (c4 > ' ' || ((1 << c4) & 4294981376L) == 0) {
                                break;
                            }
                            int i11 = this.c;
                            if (i11 >= this.A) {
                                this.d = JSONLexer.EOI;
                                return;
                            } else {
                                char[] cArr4 = this.x;
                                this.c = i11 + 1;
                                this.d = cArr4[i11];
                            }
                        }
                        if (c4 == '}' || c4 == ']') {
                            return;
                        }
                    } else if (c6 == 't') {
                        int i12 = this.c;
                        int i13 = i12 + 3;
                        int i14 = this.A;
                        if (i13 > i14) {
                            vf2.a("error, offset ", this.c, this.d);
                            return;
                        }
                        char[] cArr5 = this.x;
                        if (cArr5[i12] != 'r' || cArr5[i12 + 1] != 'u' || cArr5[i12 + 2] != 'e') {
                            vf2.a("error, offset ", this.c, this.d);
                            return;
                        }
                        int i15 = i12 + 3;
                        this.c = i15;
                        if (i15 >= i14) {
                            this.d = JSONLexer.EOI;
                            return;
                        }
                        this.c = i12 + 4;
                        this.d = cArr5[i15];
                        while (true) {
                            c5 = this.d;
                            if (c5 > ' ' || ((1 << c5) & 4294981376L) == 0) {
                                break;
                            }
                            int i16 = this.c;
                            if (i16 >= this.A) {
                                this.d = JSONLexer.EOI;
                                return;
                            } else {
                                char[] cArr6 = this.x;
                                this.c = i16 + 1;
                                this.d = cArr6[i16];
                            }
                        }
                        if (c5 == '}' || c5 == ']') {
                            return;
                        }
                    } else if (c6 == '{') {
                        N0();
                        while (this.d != '}') {
                            O2();
                            P2();
                        }
                        this.e = false;
                        N0();
                    } else if (c6 != '-' && c6 != '.') {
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
                                break;
                            default:
                                vf2.a("error, offset ", this.c, this.d);
                                return;
                        }
                    }
                } else {
                    if (!d1()) {
                        vf2.a("error, offset ", this.c, this.d);
                        return;
                    }
                    P2();
                }
            }
            if (c6 == '-' || c6 == '+') {
                int i17 = this.c;
                if (i17 >= this.A) {
                    tf2.a("illegal number, offset ", this.c);
                    return;
                }
                char[] cArr7 = this.x;
                this.c = i17 + 1;
                c6 = cArr7[i17];
                this.d = c6;
            }
            if ((c6 == '.') || c6 < '0' || c6 > '9') {
                z = false;
            } else {
                do {
                    int i18 = this.c;
                    if (i18 >= this.A) {
                        this.d = JSONLexer.EOI;
                        return;
                    }
                    char[] cArr8 = this.x;
                    this.c = i18 + 1;
                    c6 = cArr8[i18];
                    this.d = c6;
                    if (c6 >= '0') {
                    }
                    z = true;
                } while (c6 <= '9');
                z = true;
            }
            if (z && (c6 == 'L' || c6 == 'F' || c6 == 'D' || c6 == 'B' || c6 == 'S')) {
                char[] cArr9 = this.x;
                int i19 = this.c;
                this.c = i19 + 1;
                c6 = cArr9[i19];
                this.d = c6;
            }
            if (c6 == '.') {
                int i20 = this.c;
                if (i20 >= this.A) {
                    this.d = JSONLexer.EOI;
                    return;
                }
                char[] cArr10 = this.x;
                this.c = i20 + 1;
                c6 = cArr10[i20];
                this.d = c6;
                if (c6 >= '0' && c6 <= '9') {
                    do {
                        int i21 = this.c;
                        if (i21 >= this.A) {
                            this.d = JSONLexer.EOI;
                            return;
                        }
                        char[] cArr11 = this.x;
                        this.c = i21 + 1;
                        c6 = cArr11[i21];
                        this.d = c6;
                        if (c6 >= '0') {
                        }
                    } while (c6 <= '9');
                }
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z && !z2) {
                vf2.a("illegal number, offset ", this.c, this.d);
                return;
            }
            if (c6 == 'e' || c6 == 'E') {
                char[] cArr12 = this.x;
                int i22 = this.c;
                int i23 = i22 + 1;
                this.c = i23;
                char c7 = cArr12[i22];
                this.d = c7;
                if (c7 != '+' && c7 != '-') {
                    z3 = false;
                } else {
                    if (i23 >= this.A) {
                        tf2.a("illegal number, offset ", this.c);
                        return;
                    }
                    this.c = i22 + 2;
                    c7 = cArr12[i23];
                    this.d = c7;
                    z3 = true;
                }
                if (c7 >= '0' && c7 <= '9') {
                    do {
                        int i24 = this.c;
                        if (i24 >= this.A) {
                            this.d = JSONLexer.EOI;
                            return;
                        }
                        char[] cArr13 = this.x;
                        this.c = i24 + 1;
                        c = cArr13[i24];
                        this.d = c;
                        if (c >= '0') {
                        }
                    } while (c <= '9');
                } else if (z3) {
                    vf2.a("illegal number, offset ", this.c, this.d);
                    return;
                }
            }
            while (true) {
                c2 = this.d;
                if (c2 <= ' ' && ((1 << c2) & 4294981376L) != 0) {
                    int i25 = this.c;
                    if (i25 >= this.A) {
                        this.d = JSONLexer.EOI;
                        return;
                    } else {
                        char[] cArr14 = this.x;
                        this.c = i25 + 1;
                        this.d = cArr14[i25];
                    }
                }
            }
            if (c2 == '}' || c2 == ']') {
                return;
            }
            if (c2 != ',') {
                vf2.a("error, offset ", this.c, this.d);
                return;
            }
            this.e = true;
            int i26 = this.c;
            if (i26 >= this.A) {
                tf2.a("illegal number, offset ", this.c);
                return;
            }
            this.d = this.x[i26];
            while (true) {
                char c8 = this.d;
                if (c8 <= ' ' && ((1 << c8) & 4294981376L) != 0) {
                    int i27 = this.c + 1;
                    this.c = i27;
                    if (i27 >= this.A) {
                        tf2.a("illegal number, offset ", this.c);
                        return;
                    }
                    this.d = this.x[i27];
                }
            }
            this.c++;
            return;
        }
        j = 0;
        j2 = 4294981376L;
        j3 = 1;
        a3();
        char c9 = this.d;
        if (c9 != ',') {
            if (this.e || c9 == '}' || c9 == ']' || c9 == 26) {
                return;
            }
            throw new hg2(s0("illegal ch " + this.d));
        }
        this.e = true;
        int i28 = this.c;
        if (i28 >= this.y) {
            vf2.a("error, offset ", this.c, this.d);
            return;
        }
        this.d = this.x[i28];
        while (true) {
            char c10 = this.d;
            if (c10 > ' ' || ((j3 << c10) & j2) == j) {
                break;
            }
            int i29 = this.c + 1;
            this.c = i29;
            if (i29 >= this.y) {
                vf2.a("error, offset ", this.c, this.d);
                return;
            }
            this.d = this.x[i29];
        }
        this.c++;
    }

    @Override // defpackage.xf2
    public final boolean Q0() {
        int i;
        char[] cArr = this.x;
        int i2 = this.c;
        char c = this.d;
        if (c != ',') {
            this.d = c;
            this.c = i2;
            return false;
        }
        this.e = true;
        if (i2 >= this.A) {
            this.c = i2;
            this.d = JSONLexer.EOI;
            return true;
        }
        char c2 = cArr[i2];
        while (true) {
            if (c2 != 0 && (c2 > ' ' || ((1 << c2) & 4294981376L) == 0)) {
                this.c = i2 + 1;
                this.d = c2;
                while (this.d == '/' && (i = this.c) < cArr.length && cArr[i] == '/') {
                    N2();
                }
                return true;
            }
            i2++;
            if (i2 >= this.A) {
                this.c = i2;
                this.d = JSONLexer.EOI;
                return true;
            }
            c2 = cArr[i2];
        }
    }

    @Override // defpackage.xf2
    public final boolean Q1() {
        char c;
        char c2;
        if (this.d == 'n') {
            char[] cArr = this.x;
            int i = this.c;
            if (cArr[i] == 'u' && cArr[i + 1] == 'l' && cArr[i + 2] == 'l') {
                if (i + 3 == this.A) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.d = cArr[i + 3];
                }
                this.c = i + 4;
                while (true) {
                    c = this.d;
                    if (c > ' ' || ((1 << c) & 4294981376L) == 0) {
                        break;
                    }
                    int i2 = this.c;
                    if (i2 >= this.A) {
                        this.d = JSONLexer.EOI;
                    } else {
                        char[] cArr2 = this.x;
                        this.c = i2 + 1;
                        this.d = cArr2[i2];
                    }
                }
                boolean z = c == ',';
                this.e = z;
                if (z) {
                    int i3 = this.c;
                    if (i3 == this.A) {
                        c2 = 26;
                    } else {
                        char[] cArr3 = this.x;
                        this.c = i3 + 1;
                        c2 = cArr3[i3];
                    }
                    this.d = c2;
                    while (true) {
                        char c3 = this.d;
                        if (c3 > ' ' || ((1 << c3) & 4294981376L) == 0) {
                            break;
                        }
                        int i4 = this.c;
                        if (i4 >= this.A) {
                            this.d = JSONLexer.EOI;
                        } else {
                            char[] cArr4 = this.x;
                            this.c = i4 + 1;
                            this.d = cArr4[i4];
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.xf2
    public final boolean R0() {
        int i;
        int i2;
        char[] cArr = this.x;
        int i3 = this.c;
        if (this.d != 'I' || (i = i3 + 6) >= (i2 = this.A) || cArr[i3] != 'n' || cArr[i3 + 1] != 'f' || cArr[i3 + 2] != 'i' || cArr[i3 + 3] != 'n' || cArr[i3 + 4] != 'i' || cArr[i3 + 5] != 't' || cArr[i] != 'y') {
            return false;
        }
        int i4 = i3 + 7;
        char c = JSONLexer.EOI;
        if (i4 < i2) {
            int i5 = i3 + 8;
            char c2 = cArr[i4];
            while (true) {
                if (c2 > ' ' || ((1 << c2) & 4294981376L) == 0) {
                    c = c2;
                    break;
                }
                if (i5 == this.A) {
                    break;
                }
                c2 = cArr[i5];
                i5++;
            }
            i4 = i5;
        }
        this.c = i4;
        this.d = c;
        return true;
    }

    @Override // defpackage.xf2
    public final Integer S1() {
        int i;
        char c;
        char c2;
        boolean z;
        char c3;
        long j;
        boolean z2;
        char c4;
        int i2 = this.c;
        char c5 = this.d;
        long j2 = 0;
        if (c5 == '\"' || c5 == '\'') {
            char[] cArr = this.x;
            i = i2 + 1;
            this.c = i;
            c = cArr[i2];
            this.d = c;
            if (c == c5) {
                if (i == this.A) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i2 + 2;
                    this.d = cArr[i];
                    while (true) {
                        char c6 = this.d;
                        if (c6 > ' ' || ((1 << c6) & 4294981376L) == 0) {
                            break;
                        }
                        int i3 = this.c;
                        if (i3 >= this.A) {
                            this.d = JSONLexer.EOI;
                        } else {
                            char[] cArr2 = this.x;
                            this.c = i3 + 1;
                            this.d = cArr2[i3];
                        }
                    }
                    Q0();
                }
                return null;
            }
            c2 = c5;
        } else {
            i = i2;
            c = c5;
            c2 = 0;
        }
        if (c == '-') {
            char[] cArr3 = this.x;
            this.c = i + 1;
            this.d = cArr3[i];
            z = true;
        } else {
            if (c == '+') {
                char[] cArr4 = this.x;
                this.c = i + 1;
                this.d = cArr4[i];
            }
            z = false;
        }
        int i4 = 0;
        while (true) {
            c3 = this.d;
            j = j2;
            if (c3 >= '0' && c3 <= '9') {
                int i5 = (i4 * 10) + (c3 - '0');
                if (i5 < i4) {
                    z2 = true;
                    break;
                }
                int i6 = this.c;
                if (i6 == this.A) {
                    this.d = JSONLexer.EOI;
                    this.c = i6 + 1;
                    i4 = i5;
                    c3 = 26;
                } else {
                    char[] cArr5 = this.x;
                    this.c = i6 + 1;
                    this.d = cArr5[i6];
                    i4 = i5;
                    j2 = j;
                }
            }
            z2 = false;
            break;
        }
        if (c3 == '.' || c3 == 'e' || c3 == 'E' || c3 == 't' || c3 == 'f' || c3 == 'n' || c3 == '{' || c3 == '[' || z2 || !(c2 == 0 || c3 == c2)) {
            this.c = i2;
            this.d = c5;
            x2();
            if (this.h) {
                return null;
            }
            return Integer.valueOf(d0());
        }
        if (c2 != 0) {
            int i7 = this.c;
            if (i7 == this.A) {
                this.d = JSONLexer.EOI;
                c3 = 26;
            } else {
                char[] cArr6 = this.x;
                this.c = i7 + 1;
                c3 = cArr6[i7];
                this.d = c3;
            }
        }
        if (c3 == 'L' || c3 == 'F' || c3 == 'D' || c3 == 'B' || c3 == 'S') {
            if (c3 == 'B') {
                this.k = (byte) 9;
            } else if (c3 == 'D') {
                this.k = Command.INFO_IS_TWS;
            } else if (c3 == 'F') {
                this.k = (byte) 12;
            } else if (c3 == 'L') {
                this.k = Command.INFO_AUTO_ANSWER;
            } else if (c3 == 'S') {
                this.k = (byte) 10;
            }
            int i8 = this.c;
            if (i8 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                char[] cArr7 = this.x;
                this.c = i8 + 1;
                this.d = cArr7[i8];
            }
        }
        while (true) {
            c4 = this.d;
            if (c4 > ' ' || ((1 << c4) & 4294981376L) == j) {
                break;
            }
            int i9 = this.c;
            if (i9 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                char[] cArr8 = this.x;
                this.c = i9 + 1;
                this.d = cArr8[i9];
            }
        }
        boolean z3 = c4 == ',';
        this.e = z3;
        if (z3) {
            int i10 = this.c;
            if (i10 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                char[] cArr9 = this.x;
                this.c = i10 + 1;
                this.d = cArr9[i10];
                while (true) {
                    char c7 = this.d;
                    if (c7 > ' ' || ((1 << c7) & 4294981376L) == j) {
                        break;
                    }
                    int i11 = this.c;
                    if (i11 >= this.A) {
                        this.d = JSONLexer.EOI;
                    } else {
                        char[] cArr10 = this.x;
                        this.c = i11 + 1;
                        this.d = cArr10[i11];
                    }
                }
            }
        }
        if (z) {
            i4 = -i4;
        }
        return Integer.valueOf(i4);
    }

    @Override // defpackage.xf2
    public final boolean T0(char c) {
        int i;
        char[] cArr = this.x;
        int i2 = this.c;
        char c2 = this.d;
        while (c2 <= ' ' && ((1 << c2) & 4294981376L) != 0) {
            if (i2 >= this.A) {
                c2 = 26;
            } else {
                c2 = cArr[i2];
                i2++;
            }
        }
        if (c2 != c) {
            return false;
        }
        this.e = c == ',';
        if (i2 >= this.A) {
            this.c = i2;
            this.d = JSONLexer.EOI;
            return true;
        }
        char c3 = cArr[i2];
        while (true) {
            if (c3 != 0 && (c3 > ' ' || ((1 << c3) & 4294981376L) == 0)) {
                this.c = i2 + 1;
                this.d = c3;
                while (this.d == '/' && (i = this.c) < cArr.length && cArr[i] == '/') {
                    N2();
                }
                return true;
            }
            i2++;
            if (i2 >= this.A) {
                this.c = i2;
                this.d = JSONLexer.EOI;
                return true;
            }
            c3 = cArr[i2];
        }
    }

    @Override // defpackage.xf2
    public final int T1() {
        int i;
        char c;
        char c2;
        boolean z;
        char c3;
        boolean z2;
        char c4;
        char c5;
        int i2 = this.c;
        char c6 = this.d;
        char[] cArr = this.x;
        if (c6 == '\"' || c6 == '\'') {
            i = i2 + 1;
            this.c = i;
            c = cArr[i2];
            this.d = c;
            c2 = c6;
        } else {
            i = i2;
            c = c6;
            c2 = 0;
        }
        if (c == '-') {
            this.c = i + 1;
            this.d = cArr[i];
            z = true;
        } else {
            if (c == '+') {
                this.c = i + 1;
                this.d = cArr[i];
            }
            z = false;
        }
        int i3 = 0;
        while (true) {
            c3 = this.d;
            if (c3 >= '0' && c3 <= '9') {
                int i4 = (i3 * 10) + (c3 - '0');
                if (i4 < i3) {
                    z2 = true;
                    break;
                }
                int i5 = this.c;
                if (i5 == this.A) {
                    this.d = JSONLexer.EOI;
                    i3 = i4;
                    c3 = 26;
                } else {
                    this.c = i5 + 1;
                    this.d = cArr[i5];
                    i3 = i4;
                }
            }
            z2 = false;
            break;
        }
        if (c3 == '.' || c3 == 'e' || c3 == 'E' || c3 == 't' || c3 == 'f' || c3 == 'n' || c3 == '{' || c3 == '[' || z2 || !(c2 == 0 || c3 == c2)) {
            this.c = i2;
            this.d = c6;
            x2();
            byte b = this.k;
            if (b == 1) {
                BigInteger bigIntegerA0 = a0();
                try {
                    return bigIntegerA0.intValueExact();
                } catch (ArithmeticException unused) {
                    me2.a("int overflow, value ", bigIntegerA0);
                    return 0;
                }
            }
            if (b != 5 || (this.a.p & xf2$d.ErrorOnNullForPrimitives.mask) == 0) {
                return d0();
            }
            he2.a(s0("int value not support input null"));
            return 0;
        }
        if (c2 != 0) {
            int i6 = i2 + 1;
            int i7 = this.c;
            this.h = i6 == i7;
            if (i7 == this.A) {
                c3 = 26;
            } else {
                this.c = i7 + 1;
                c3 = cArr[i7];
            }
            this.d = c3;
        }
        if (c3 == 'L' || c3 == 'F' || c3 == 'D' || c3 == 'B' || c3 == 'S') {
            if (c3 == 'B') {
                this.k = (byte) 9;
            } else if (c3 == 'D') {
                this.k = Command.INFO_IS_TWS;
            } else if (c3 == 'F') {
                this.k = (byte) 12;
            } else if (c3 == 'L') {
                this.k = Command.INFO_AUTO_ANSWER;
            } else if (c3 == 'S') {
                this.k = (byte) 10;
            }
            int i8 = this.c;
            if (i8 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                this.c = i8 + 1;
                this.d = cArr[i8];
            }
        }
        while (true) {
            c4 = this.d;
            if (c4 > ' ' || ((1 << c4) & 4294981376L) == 0) {
                break;
            }
            int i9 = this.c;
            if (i9 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                this.c = i9 + 1;
                this.d = cArr[i9];
            }
        }
        boolean z3 = c4 == ',';
        this.e = z3;
        if (z3) {
            int i10 = this.c;
            if (i10 == this.A) {
                c5 = 26;
            } else {
                this.c = i10 + 1;
                c5 = cArr[i10];
            }
            this.d = c5;
            while (true) {
                char c7 = this.d;
                if (c7 > ' ' || ((1 << c7) & 4294981376L) == 0) {
                    break;
                }
                int i11 = this.c;
                if (i11 >= this.A) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i11 + 1;
                    this.d = cArr[i11];
                }
            }
        }
        return z ? -i3 : i3;
    }

    @Override // defpackage.xf2
    public final boolean U0(char c, char c2, char c3) {
        int i;
        int i2;
        int i3;
        if (this.d == c && (i2 = (i = this.c) + 2) <= (i3 = this.A)) {
            char[] cArr = this.x;
            if (cArr[i] == c2 && cArr[i + 1] == c3) {
                char c4 = JSONLexer.EOI;
                if (i2 == i3) {
                    this.c = i2;
                    this.d = JSONLexer.EOI;
                    return true;
                }
                char c5 = cArr[i2];
                int i4 = i2;
                while (true) {
                    if (c5 > ' ' || ((1 << c5) & 4294981376L) == 0) {
                        c4 = c5;
                        break;
                    }
                    i4++;
                    if (i4 == this.A) {
                        break;
                    }
                    c5 = this.x[i4];
                }
                if (i4 == i2) {
                    return false;
                }
                this.c = i4 + 1;
                this.d = c4;
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.xf2
    public final Long U1() {
        int i;
        char c;
        char c2;
        boolean z;
        char c3;
        long j;
        boolean z2;
        char c4;
        int i2 = this.c;
        char c5 = this.d;
        long j2 = 1;
        if (c5 == '\"' || c5 == '\'') {
            char[] cArr = this.x;
            i = i2 + 1;
            this.c = i;
            c = cArr[i2];
            this.d = c;
            if (c == c5) {
                if (i == this.A) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i2 + 2;
                    this.d = cArr[i];
                }
                while (true) {
                    char c6 = this.d;
                    if (c6 > ' ' || ((1 << c6) & 4294981376L) == 0) {
                        break;
                    }
                    int i3 = this.c;
                    if (i3 >= this.A) {
                        this.d = JSONLexer.EOI;
                    } else {
                        char[] cArr2 = this.x;
                        this.c = i3 + 1;
                        this.d = cArr2[i3];
                    }
                }
                Q0();
                return null;
            }
            c2 = c5;
        } else {
            i = i2;
            c = c5;
            c2 = 0;
        }
        if (c == '-') {
            char[] cArr3 = this.x;
            this.c = i + 1;
            this.d = cArr3[i];
            z = true;
        } else {
            if (c == '+') {
                char[] cArr4 = this.x;
                this.c = i + 1;
                this.d = cArr4[i];
            }
            z = false;
        }
        long j3 = 0;
        while (true) {
            c3 = this.d;
            if (c3 < '0' || c3 > '9') {
                j = j2;
                z2 = false;
                break;
            }
            j = j2;
            long j4 = (10 * j3) + ((long) (c3 - '0'));
            if (j4 < j3) {
                z2 = true;
                break;
            }
            int i4 = this.c;
            if (i4 == this.A) {
                this.d = JSONLexer.EOI;
                c3 = 26;
                z2 = false;
                j3 = j4;
                break;
            }
            char[] cArr5 = this.x;
            this.c = i4 + 1;
            this.d = cArr5[i4];
            j3 = j4;
            j2 = j;
        }
        if (c3 == '.' || c3 == 'e' || c3 == 'E' || c3 == 't' || c3 == 'f' || c3 == 'n' || c3 == '{' || c3 == '[' || z2 || !(c2 == 0 || c3 == c2)) {
            this.c = i2;
            this.d = c5;
            x2();
            return e0();
        }
        if (c2 != 0) {
            int i5 = this.c;
            if (i5 == this.A) {
                this.d = JSONLexer.EOI;
                c3 = 26;
            } else {
                char[] cArr6 = this.x;
                this.c = i5 + 1;
                c3 = cArr6[i5];
                this.d = c3;
            }
        }
        if (c3 == 'L' || c3 == 'F' || c3 == 'D' || c3 == 'B' || c3 == 'S') {
            if (c3 == 'B') {
                this.k = (byte) 9;
            } else if (c3 == 'D') {
                this.k = Command.INFO_IS_TWS;
            } else if (c3 == 'F') {
                this.k = (byte) 12;
            } else if (c3 == 'L') {
                this.k = Command.INFO_AUTO_ANSWER;
            } else if (c3 == 'S') {
                this.k = (byte) 10;
            }
            int i6 = this.c;
            if (i6 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                char[] cArr7 = this.x;
                this.c = i6 + 1;
                this.d = cArr7[i6];
            }
        }
        while (true) {
            c4 = this.d;
            if (c4 > ' ' || ((j << c4) & 4294981376L) == 0) {
                break;
            }
            int i7 = this.c;
            if (i7 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                char[] cArr8 = this.x;
                this.c = i7 + 1;
                this.d = cArr8[i7];
            }
        }
        boolean z3 = c4 == ',';
        this.e = z3;
        if (z3) {
            int i8 = this.c;
            if (i8 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                char[] cArr9 = this.x;
                this.c = i8 + 1;
                this.d = cArr9[i8];
                while (true) {
                    char c7 = this.d;
                    if (c7 > ' ' || ((j << c7) & 4294981376L) == 0) {
                        break;
                    }
                    int i9 = this.c;
                    if (i9 >= this.A) {
                        this.d = JSONLexer.EOI;
                    } else {
                        char[] cArr10 = this.x;
                        this.c = i9 + 1;
                        this.d = cArr10[i9];
                    }
                }
            }
        }
        if (z) {
            j3 = -j3;
        }
        return Long.valueOf(j3);
    }

    @Override // defpackage.xf2
    public final boolean V0(char c, char c2, char c3, char c4) {
        int i;
        int i2;
        int i3;
        if (this.d == c && (i2 = (i = this.c) + 3) <= (i3 = this.A)) {
            char[] cArr = this.x;
            if (cArr[i] == c2 && cArr[i + 1] == c3 && cArr[i + 2] == c4) {
                char c5 = JSONLexer.EOI;
                if (i2 == i3) {
                    this.c = i2;
                    this.d = JSONLexer.EOI;
                    return true;
                }
                char c6 = cArr[i2];
                int i4 = i2;
                while (true) {
                    if (c6 > ' ' || ((1 << c6) & 4294981376L) == 0) {
                        c5 = c6;
                        break;
                    }
                    i4++;
                    if (i4 == this.A) {
                        break;
                    }
                    c6 = this.x[i4];
                }
                if (i4 == i2 && c5 != '(' && c5 != '[' && c5 != ']' && c5 != ')' && c5 != ':' && c5 != ',') {
                    return false;
                }
                this.c = i4 + 1;
                this.d = c5;
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.xf2
    public final long V1() {
        int i;
        char c;
        char c2;
        boolean z;
        char c3;
        boolean z2;
        char c4;
        char c5;
        int i2 = this.c;
        char c6 = this.d;
        char[] cArr = this.x;
        if (c6 == '\"' || c6 == '\'') {
            i = i2 + 1;
            this.c = i;
            c = cArr[i2];
            this.d = c;
            c2 = c6;
        } else {
            i = i2;
            c = c6;
            c2 = 0;
        }
        if (c == '-') {
            this.c = i + 1;
            this.d = cArr[i];
            z = true;
        } else {
            if (c == '+') {
                this.c = i + 1;
                this.d = cArr[i];
            }
            z = false;
        }
        long j = 0;
        while (true) {
            char c7 = this.d;
            if (c7 < '0' || c7 > '9') {
                c3 = c7;
                z2 = false;
                break;
            }
            long j2 = (10 * j) + ((long) (c7 - '0'));
            if (j2 < j) {
                z2 = true;
                c3 = c7;
                break;
            }
            int i3 = this.c;
            if (i3 >= this.A) {
                this.d = JSONLexer.EOI;
                c3 = 26;
                j = j2;
                z2 = false;
                break;
            }
            this.c = i3 + 1;
            this.d = cArr[i3];
            j = j2;
        }
        if (c3 == '.' || c3 == 'e' || c3 == 'E' || c3 == 't' || c3 == 'f' || c3 == 'n' || c3 == '{' || c3 == '[' || z2 || !(c2 == 0 || c3 == c2)) {
            this.c = i2;
            this.d = c6;
            x2();
            if (this.k != 1) {
                return f0();
            }
            BigInteger bigIntegerA0 = a0();
            try {
                return bigIntegerA0.longValueExact();
            } catch (ArithmeticException unused) {
                me2.a("long overflow, value ", bigIntegerA0);
                return 0L;
            }
        }
        if (c2 != 0) {
            int i4 = i2 + 1;
            int i5 = this.c;
            this.h = i4 == i5;
            if (i5 == this.A) {
                c3 = 26;
            } else {
                this.c = i5 + 1;
                c3 = cArr[i5];
            }
            this.d = c3;
        }
        if (c3 == 'L' || c3 == 'F' || c3 == 'D' || c3 == 'B' || c3 == 'S') {
            if (c3 == 'B') {
                this.k = (byte) 9;
            } else if (c3 == 'D') {
                this.k = Command.INFO_IS_TWS;
            } else if (c3 == 'F') {
                this.k = (byte) 12;
            } else if (c3 == 'L') {
                this.k = Command.INFO_AUTO_ANSWER;
            } else if (c3 == 'S') {
                this.k = (byte) 10;
            }
            int i6 = this.c;
            if (i6 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                this.c = i6 + 1;
                this.d = cArr[i6];
            }
        }
        while (true) {
            c4 = this.d;
            if (c4 > ' ' || ((1 << c4) & 4294981376L) == 0) {
                break;
            }
            int i7 = this.c;
            if (i7 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                this.c = i7 + 1;
                this.d = cArr[i7];
            }
        }
        boolean z3 = c4 == ',';
        this.e = z3;
        if (z3) {
            int i8 = this.c;
            if (i8 == this.A) {
                c5 = 26;
            } else {
                this.c = i8 + 1;
                c5 = cArr[i8];
            }
            this.d = c5;
            while (true) {
                char c8 = this.d;
                if (c8 > ' ' || ((1 << c8) & 4294981376L) == 0) {
                    break;
                }
                int i9 = this.c;
                if (i9 >= this.A) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i9 + 1;
                    this.d = cArr[i9];
                }
            }
        }
        return z ? -j : j;
    }

    @Override // defpackage.xf2
    public final boolean W0(char c, char c2, char c3, char c4, char c5) {
        int i;
        int i2;
        int i3;
        if (this.d == c && (i2 = (i = this.c) + 4) <= (i3 = this.A)) {
            char[] cArr = this.x;
            if (cArr[i] == c2 && cArr[i + 1] == c3 && cArr[i + 2] == c4 && cArr[i + 3] == c5) {
                char c6 = JSONLexer.EOI;
                if (i2 == i3) {
                    this.c = i2;
                    this.d = JSONLexer.EOI;
                    return true;
                }
                char c7 = cArr[i2];
                int i4 = i2;
                while (true) {
                    if (c7 > ' ' || ((1 << c7) & 4294981376L) == 0) {
                        c6 = c7;
                        break;
                    }
                    i4++;
                    if (i4 == this.A) {
                        break;
                    }
                    c7 = this.x[i4];
                }
                if (i4 == i2 && c6 != '(' && c6 != '[' && c6 != ']' && c6 != ')' && c6 != ':' && c6 != ',') {
                    return false;
                }
                this.c = i4 + 1;
                this.d = c6;
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.xf2
    public final boolean X0(char c, char c2, char c3, char c4, char c5, char c6) {
        int i;
        int i2;
        int i3;
        if (this.d == c && (i2 = (i = this.c) + 5) <= (i3 = this.A)) {
            char[] cArr = this.x;
            if (cArr[i] == c2 && cArr[i + 1] == c3 && cArr[i + 2] == c4 && cArr[i + 3] == c5 && cArr[i + 4] == c6) {
                char c7 = JSONLexer.EOI;
                if (i2 == i3) {
                    this.c = i2;
                    this.d = JSONLexer.EOI;
                    return true;
                }
                char c8 = cArr[i2];
                int i4 = i2;
                while (true) {
                    if (c8 > ' ' || ((1 << c8) & 4294981376L) == 0) {
                        c7 = c8;
                        break;
                    }
                    i4++;
                    if (i4 == this.A) {
                        break;
                    }
                    c8 = this.x[i4];
                }
                if (i4 == i2 && c7 != '(' && c7 != '[' && c7 != ']' && c7 != ')' && c7 != ':' && c7 != ',') {
                    return false;
                }
                this.c = i4 + 1;
                this.d = c7;
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.xf2
    public final LocalDate X1() {
        int i;
        int i2;
        char[] cArr = this.x;
        char c = this.d;
        if (c == '\"' || c == '\'') {
            xf2$c xf2_c = this.a;
            if ((xf2_c.a == null || xf2_c.b || xf2_c.c || xf2_c.e || xf2_c.h) && (i2 = (i = this.c) + 10) < cArr.length && i2 < this.A && cArr[i + 4] == '-' && cArr[i + 7] == '-' && cArr[i + 10] == c) {
                char c2 = cArr[i];
                char c3 = cArr[i + 1];
                char c4 = cArr[i + 2];
                char c5 = cArr[i + 3];
                char c6 = cArr[i + 5];
                char c7 = cArr[i + 6];
                char c8 = cArr[i + 8];
                char c9 = cArr[i + 9];
                if (c2 < '0' || c2 > '9' || c3 < '0' || c3 > '9' || c4 < '0' || c4 > '9' || c5 < '0' || c5 > '9') {
                    return super.X1();
                }
                int i3 = ((c2 - '0') * 1000) + ((c3 - '0') * 100) + ((c4 - '0') * 10) + (c5 - '0');
                if (c6 < '0' || c6 > '9' || c7 < '0' || c7 > '9') {
                    return super.X1();
                }
                int i4 = ((c6 - '0') * 10) + (c7 - '0');
                if (c8 < '0' || c8 > '9' || c9 < '0' || c9 > '9') {
                    return super.X1();
                }
                int i5 = ((c8 - '0') * 10) + (c9 - '0');
                LocalDate localDateOf = null;
                if (i3 != 0 || i4 != 0 || i5 != 0) {
                    try {
                        localDateOf = LocalDate.of(i3, i4, i5);
                    } catch (DateTimeException e) {
                        od2.a(s0("read date error"), e);
                        return null;
                    }
                }
                this.c += 11;
                N0();
                boolean z = this.d == ',';
                this.e = z;
                if (z) {
                    N0();
                }
                return localDateOf;
            }
        }
        return super.X1();
    }

    @Override // defpackage.xf2
    public final LocalDate Y1() {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("localDate only support string input");
            return null;
        }
        try {
            LocalDate localDateA = bo0.A(this.x, this.c);
            if (localDateA == null) {
                return null;
            }
            this.c += 11;
            N0();
            boolean z = this.d == ',';
            this.e = z;
            if (z) {
                N0();
            }
            return localDateA;
        } catch (DateTimeException e) {
            od2.a(s0("read date error"), e);
            return null;
        }
    }

    @Override // defpackage.xf2
    public final boolean Z0() {
        if (this.d != 'n') {
            return false;
        }
        int i = this.c;
        if (i + 2 >= this.A || this.x[i] != 'u') {
            return false;
        }
        u2();
        return true;
    }

    @Override // defpackage.xf2
    public final LocalDate Z1() {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("localDate only support string input");
            return null;
        }
        LocalDate localDateC = bo0.C(this.x, this.c);
        if (localDateC == null) {
            return null;
        }
        this.c += 12;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localDateC;
    }

    public final void Z2() {
        char[] cArr;
        String str;
        char c = this.d;
        int i = this.c;
        this.g = false;
        int i2 = i;
        int i3 = 0;
        while (true) {
            cArr = this.x;
            char c2 = cArr[i2];
            if (c2 == '\\') {
                this.g = true;
                int i4 = i2 + 1;
                char c3 = cArr[i4];
                if (c3 == 'u') {
                    i4 = i2 + 5;
                } else if (c3 == 'x') {
                    i4 = i2 + 3;
                }
                i2 = i4 + 1;
            } else if (c2 == c) {
                break;
            } else {
                i2++;
            }
            i3++;
        }
        if (this.g) {
            char[] cArr2 = new char[i3];
            int i5 = 0;
            while (true) {
                char[] cArr3 = this.x;
                char cS = cArr3[i];
                if (cS == '\\') {
                    int i6 = i + 1;
                    char c4 = cArr3[i6];
                    if (c4 == '\"' || c4 == '\\') {
                        i = i6;
                        cS = c4;
                    } else if (c4 == 'u') {
                        char c5 = cArr3[i + 2];
                        char c6 = cArr3[i + 3];
                        char c7 = cArr3[i + 4];
                        i += 5;
                        cS = xf2.S(c5, c6, c7, cArr3[i]);
                    } else if (c4 != 'x') {
                        cS = l(c4);
                        i = i6;
                    } else {
                        char c8 = cArr3[i + 2];
                        i += 3;
                        cS = xf2.R(c8, cArr3[i]);
                    }
                } else if (cS == '\"') {
                    break;
                }
                cArr2[i5] = cS;
                i++;
                i5++;
            }
            str = new String(cArr2);
            i2 = i;
        } else {
            int i7 = this.c;
            str = new String(cArr, i7, i2 - i7);
        }
        int i8 = i2 + 1;
        char c9 = i8 == this.A ? (char) 26 : this.x[i8];
        while (c9 <= ' ' && ((1 << c9) & 4294981376L) != 0) {
            i8++;
            c9 = this.x[i8];
        }
        boolean z = c9 == ',';
        this.e = z;
        if (z) {
            char[] cArr4 = this.x;
            this.c = i8 + 2;
            this.d = cArr4[i8 + 1];
            while (true) {
                char c10 = this.d;
                if (c10 > ' ' || ((1 << c10) & 4294981376L) == 0) {
                    break;
                }
                int i9 = this.c;
                if (i9 >= this.A) {
                    this.d = JSONLexer.EOI;
                } else {
                    char[] cArr5 = this.x;
                    this.c = i9 + 1;
                    this.d = cArr5[i9];
                }
            }
        } else {
            this.c = i8 + 1;
            this.d = c9;
        }
        this.s = str;
    }

    @Override // defpackage.xf2
    public final boolean a1() {
        int i;
        int i2;
        char c = this.d;
        int i3 = this.A;
        int i4 = this.c;
        char[] cArr = this.x;
        if (c == 'n' && (i2 = i4 + 2) < i3 && cArr[i4] == 'u' && cArr[i4 + 1] == 'l' && cArr[i2] == 'l') {
            i = i4 + 3;
        } else {
            if ((c != '\"' && c != '\'') || i4 >= i3 || cArr[i4] != c) {
                return false;
            }
            i = i4 + 1;
        }
        char c2 = i == i3 ? (char) 26 : cArr[i];
        while (c2 <= ' ' && ((1 << c2) & 4294981376L) != 0) {
            i++;
            if (i >= i3) {
                this.d = JSONLexer.EOI;
                this.c = i;
                return true;
            }
            c2 = cArr[i];
        }
        boolean z = c2 == ',';
        this.e = z;
        if (z) {
            i++;
            c2 = i >= i3 ? (char) 26 : cArr[i];
        }
        if (i >= i3) {
            this.d = JSONLexer.EOI;
            this.c = i;
            return true;
        }
        while (c2 <= ' ' && ((1 << c2) & 4294981376L) != 0) {
            i++;
            if (i >= i3) {
                this.d = JSONLexer.EOI;
                return true;
            }
            c2 = cArr[i];
        }
        this.c = i + 1;
        this.d = c2;
        return true;
    }

    @Override // defpackage.xf2
    public final LocalDate a2() {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("localDate only support string input");
            return null;
        }
        try {
            LocalDate localDateE = bo0.E(this.x, this.c);
            this.c += 9;
            N0();
            boolean z = this.d == ',';
            this.e = z;
            if (z) {
                N0();
            }
            return localDateE;
        } catch (DateTimeException e) {
            od2.a(s0("read date error"), e);
            return null;
        }
    }

    @Override // defpackage.xf2
    public final boolean b1() {
        int i;
        char[] cArr = this.x;
        int i2 = this.c;
        if (this.d != '}') {
            return false;
        }
        this.e = false;
        if (i2 >= this.A) {
            this.c = i2;
            this.d = JSONLexer.EOI;
            return true;
        }
        char c = cArr[i2];
        while (true) {
            if (c != 0 && (c > ' ' || ((1 << c) & 4294981376L) == 0)) {
                this.c = i2 + 1;
                this.d = c;
                while (this.d == '/' && (i = this.c) < cArr.length && cArr[i] == '/') {
                    N2();
                }
                return true;
            }
            i2++;
            if (i2 >= this.A) {
                this.c = i2;
                this.d = JSONLexer.EOI;
                return true;
            }
            c = cArr[i2];
        }
    }

    @Override // defpackage.xf2
    public final LocalDate b2() {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("localDate only support string input");
            return null;
        }
        try {
            LocalDate localDateG = bo0.G(this.x, this.c);
            this.c += 10;
            N0();
            boolean z = this.d == ',';
            this.e = z;
            if (z) {
                N0();
            }
            return localDateG;
        } catch (DateTimeException e) {
            od2.a(s0("read date error"), e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0083  */
    /* JADX WARN: Switch 'out' block B:35:0x0083 for B:30:0x0053 already processed. Defaulting to fallback option. */
    @Override // defpackage.xf2
    public final String c0() {
        if (!this.f) {
            String str = this.w;
            if (str != null) {
                return str.substring(this.B, this.C);
            }
            char[] cArr = this.x;
            int i = this.B;
            return new String(cArr, i, this.C - i);
        }
        char[] cArr2 = new char[this.D];
        int i2 = this.B;
        int i3 = 0;
        while (i2 < this.C) {
            char[] cArr3 = this.x;
            char cS = cArr3[i2];
            if (cS == '\\') {
                int i4 = i2 + 1;
                char c = cArr3[i4];
                if (c == '\"' || c == ':' || c == '@' || c == '\\') {
                    i2 = i4;
                    cS = c;
                } else if (c == 'u') {
                    char c2 = cArr3[i2 + 2];
                    char c3 = cArr3[i2 + 3];
                    char c4 = cArr3[i2 + 4];
                    i2 += 5;
                    cS = xf2.S(c2, c3, c4, cArr3[i2]);
                } else if (c == 'x') {
                    char c5 = cArr3[i2 + 2];
                    i2 += 3;
                    cS = xf2.R(c5, cArr3[i2]);
                } else if (c != '*' && c != '+') {
                    switch (c) {
                        default:
                            switch (c) {
                                case '<':
                                case '=':
                                case '>':
                                    break;
                                default:
                                    cS = l(c);
                                    i2 = i4;
                                    continue;
                            }
                        case '-':
                        case '.':
                        case '/':
                            i2 = i4;
                            cS = c;
                            break;
                    }
                } else {
                    i2 = i4;
                    cS = c;
                }
            } else if (cS == '\"') {
                return new String(cArr2);
            }
            cArr2[i3] = cS;
            i2++;
            i3++;
        }
        return new String(cArr2);
    }

    @Override // defpackage.xf2
    public final boolean c1() {
        int i;
        char[] cArr = this.x;
        int i2 = this.c;
        if (this.d != '{') {
            return false;
        }
        this.e = false;
        if (i2 >= this.A) {
            this.c = i2;
            this.d = JSONLexer.EOI;
            return true;
        }
        char c = cArr[i2];
        while (true) {
            if (c != 0 && (c > ' ' || ((1 << c) & 4294981376L) == 0)) {
                this.c = i2 + 1;
                this.d = c;
                while (this.d == '/' && (i = this.c) < cArr.length && cArr[i] == '/') {
                    N2();
                }
                return true;
            }
            i2++;
            if (i2 >= this.A) {
                this.c = i2;
                this.d = JSONLexer.EOI;
                return true;
            }
            c = cArr[i2];
        }
    }

    @Override // defpackage.xf2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i = this.G;
        if (i != -1) {
            ce2.z.lazySet(ce2.y[i], this.x);
        }
        Closeable closeable = this.F;
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // defpackage.xf2
    public final boolean d1() {
        int i;
        int i2;
        char[] cArr = this.x;
        int i3 = this.c;
        if (this.d != 'S' || (i = i3 + 1) >= (i2 = this.A) || cArr[i3] != 'e' || cArr[i] != 't') {
            return false;
        }
        int i4 = i3 + 2;
        char c = JSONLexer.EOI;
        if (i4 < i2) {
            int i5 = i3 + 3;
            char c2 = cArr[i4];
            while (true) {
                if (c2 > ' ' || ((1 << c2) & 4294981376L) == 0) {
                    c = c2;
                    break;
                }
                if (i5 == this.A) {
                    break;
                }
                c2 = cArr[i5];
                i5++;
            }
            i4 = i5;
        }
        this.c = i4;
        this.d = c;
        return true;
    }

    @Override // defpackage.xf2
    public final LocalDateTime d2() {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("date only support string input");
            return null;
        }
        LocalDateTime localDateTimeL = bo0.L(this.x, this.c);
        if (localDateTimeL == null) {
            return null;
        }
        this.c += 13;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localDateTimeL;
    }

    @Override // defpackage.xf2
    public final LocalDateTime e2() {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("date only support string input");
            return null;
        }
        LocalDateTime localDateTimeN = bo0.N(this.x, this.c);
        if (localDateTimeN == null) {
            return null;
        }
        this.c += 15;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localDateTimeN;
    }

    @Override // defpackage.xf2
    public final LocalDateTime f2() {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("date only support string input");
            return null;
        }
        LocalDateTime localDateTimeP = bo0.P(this.x, this.c);
        if (localDateTimeP == null) {
            return null;
        }
        this.c += 17;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localDateTimeP;
    }

    @Override // defpackage.xf2
    public final LocalDateTime g2() {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("date only support string input");
            return null;
        }
        LocalDateTime localDateTimeR = bo0.R(this.x, this.c);
        if (localDateTimeR == null) {
            return null;
        }
        this.c += 18;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localDateTimeR;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x00df  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:61:0x0104  */
    /* JADX WARN: Code duplicated, block: B:62:0x0111  */
    /* JADX WARN: Code duplicated, block: B:63:0x0128  */
    /* JADX WARN: Code duplicated, block: B:68:0x0131 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x0135  */
    /* JADX WARN: Code duplicated, block: B:88:0x0152 A[SYNTHETIC] */
    @Override // defpackage.xf2
    public final long h0() {
        char[] cArr;
        char cS;
        char c;
        int i;
        char c2;
        char c3;
        long j;
        long j2;
        int i2 = this.B;
        int i3 = 0;
        long j3 = 0;
        while (i2 < this.A) {
            char[] cArr2 = this.x;
            char cS2 = cArr2[i2];
            if (cS2 != '\\') {
                if (cS2 == '\"') {
                }
                if (j3 != 0) {
                    return j3;
                }
                long j4 = -3750763034362895579L;
                while (i2 < this.A) {
                    cArr = this.x;
                    cS = cArr[i2];
                    if (cS == '\\') {
                        i = i2 + 1;
                        c2 = cArr[i];
                        if (c2 == 'u') {
                            char c4 = cArr[i2 + 2];
                            char c5 = cArr[i2 + 3];
                            char c6 = cArr[i2 + 4];
                            i2 += 5;
                            cS = xf2.S(c4, c5, c6, cArr[i2]);
                        } else if (c2 != 'x') {
                            cS = l(c2);
                            i2 = i;
                        } else {
                            char c7 = cArr[i2 + 2];
                            i2 += 3;
                            cS = xf2.R(c7, cArr[i2]);
                        }
                    } else if (cS == '\"') {
                        return j4;
                    }
                    i2++;
                    if ((cS == '_' && cS != '-' && cS != ' ') || (c = this.x[i2]) == '\"' || c == '\'' || c == cS) {
                        if (cS >= 'A' && cS <= 'Z') {
                            cS = (char) (cS + ' ');
                        }
                        j4 = (j4 ^ ((long) cS)) * 1099511628211L;
                    }
                }
                return j4;
            }
            int i4 = i2 + 1;
            char c8 = cArr2[i4];
            if (c8 == 'u') {
                char c9 = cArr2[i2 + 2];
                char c10 = cArr2[i2 + 3];
                char c11 = cArr2[i2 + 4];
                i2 += 5;
                cS2 = xf2.S(c9, c10, c11, cArr2[i2]);
            } else if (c8 != 'x') {
                cS2 = l(c8);
                i2 = i4;
            } else {
                char c12 = cArr2[i2 + 2];
                i2 += 3;
                cS2 = xf2.R(c12, cArr2[i2]);
            }
            if (cS2 > 255 || i3 >= 8 || (i3 == 0 && cS2 == 0)) {
                i2 = this.B;
                j3 = 0;
                if (j3 != 0) {
                    return j3;
                }
                long j5 = -3750763034362895579L;
                while (i2 < this.A) {
                    cArr = this.x;
                    cS = cArr[i2];
                    if (cS == '\\') {
                        i = i2 + 1;
                        c2 = cArr[i];
                        if (c2 == 'u') {
                            char c13 = cArr[i2 + 2];
                            char c14 = cArr[i2 + 3];
                            char c15 = cArr[i2 + 4];
                            i2 += 5;
                            cS = xf2.S(c13, c14, c15, cArr[i2]);
                        } else if (c2 != 'x') {
                            cS = l(c2);
                            i2 = i;
                        } else {
                            char c16 = cArr[i2 + 2];
                            i2 += 3;
                            cS = xf2.R(c16, cArr[i2]);
                        }
                    } else if (cS == '\"') {
                        return j5;
                    }
                    i2++;
                    if (cS == '_') {
                    }
                }
                return j5;
            }
            if ((cS2 != '_' && cS2 != '-' && cS2 != ' ') || (c3 = this.x[i2 + 1]) == '\"' || c3 == '\'' || c3 == cS2) {
                if (cS2 >= 'A' && cS2 <= 'Z') {
                    cS2 = (char) (cS2 + ' ');
                }
                switch (i3) {
                    case 0:
                        j3 = (byte) cS2;
                        break;
                    case 1:
                        j = ((byte) cS2) << 8;
                        j2 = 255;
                        j3 = (j3 & j2) + j;
                        break;
                    case 2:
                        j = ((byte) cS2) << Command.INFO_FW_CHECKSUM;
                        j2 = 65535;
                        j3 = (j3 & j2) + j;
                        break;
                    case 3:
                        j = ((byte) cS2) << 24;
                        j2 = 16777215;
                        j3 = (j3 & j2) + j;
                        break;
                    case 4:
                        j = ((long) ((byte) cS2)) << 32;
                        j2 = 4294967295L;
                        j3 = (j3 & j2) + j;
                        break;
                    case 5:
                        j = ((long) ((byte) cS2)) << 40;
                        j2 = 1099511627775L;
                        j3 = (j3 & j2) + j;
                        break;
                    case 6:
                        j = ((long) ((byte) cS2)) << 48;
                        j2 = 281474976710655L;
                        j3 = (j3 & j2) + j;
                        break;
                    case 7:
                        j = ((long) ((byte) cS2)) << 56;
                        j2 = 72057594037927935L;
                        j3 = (j3 & j2) + j;
                        break;
                }
                i3++;
            }
            i2++;
        }
        if (j3 != 0) {
            return j3;
        }
        long j6 = -3750763034362895579L;
        while (i2 < this.A) {
            cArr = this.x;
            cS = cArr[i2];
            if (cS == '\\') {
                i = i2 + 1;
                c2 = cArr[i];
                if (c2 == 'u') {
                    char c17 = cArr[i2 + 2];
                    char c18 = cArr[i2 + 3];
                    char c19 = cArr[i2 + 4];
                    i2 += 5;
                    cS = xf2.S(c17, c18, c19, cArr[i2]);
                } else if (c2 != 'x') {
                    cS = l(c2);
                    i2 = i;
                } else {
                    char c110 = cArr[i2 + 2];
                    i2 += 3;
                    cS = xf2.R(c110, cArr[i2]);
                }
            } else if (cS == '\"') {
                return j6;
            }
            i2++;
            if (cS == '_') {
            }
        }
        return j6;
    }

    @Override // defpackage.xf2
    public final LocalDateTime h2() {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("date only support string input");
            return null;
        }
        LocalDateTime localDateTimeT = bo0.T(this.x, this.c);
        this.c += 19;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localDateTimeT;
    }

    @Override // defpackage.xf2
    public final LocalDateTime i2() {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("date only support string input");
            return null;
        }
        LocalDateTime localDateTimeV = bo0.V(this.x, this.c);
        if (localDateTimeV == null) {
            return null;
        }
        this.c += 20;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localDateTimeV;
    }

    @Override // defpackage.xf2
    public final LocalDateTime j2() {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("date only support string input");
            return null;
        }
        LocalDateTime localDateTimeX = bo0.X(this.x, this.c);
        if (localDateTimeX == null) {
            return null;
        }
        this.c += 21;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localDateTimeX;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xf2
    public final LocalDateTime k2(int i) {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("date only support string input");
            return null;
        }
        char[] cArr = this.x;
        int i2 = this.c;
        LocalDateTime localDateTime = cArr[(i2 + i) - 1] == 'Z' ? bo0.H0(cArr, i2, i).toLocalDateTime() : bo0.h0(cArr, i2, i);
        if (localDateTime == 0) {
            return null;
        }
        this.c += i + 1;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localDateTime;
    }

    @Override // defpackage.xf2
    public final String m0() {
        String str = this.s;
        if (str != null) {
            return str;
        }
        int i = this.C;
        int i2 = this.B;
        int i3 = i - i2;
        if (!this.f) {
            return new String(this.x, i2, i3);
        }
        char[] cArr = new char[this.D];
        int i4 = 0;
        while (true) {
            char[] cArr2 = this.x;
            char cS = cArr2[i2];
            if (cS == '\\') {
                int i5 = i2 + 1;
                char c = cArr2[i5];
                if (c == '\"' || c == '\\') {
                    i2 = i5;
                    cS = c;
                } else if (c == 'u') {
                    char c2 = cArr2[i2 + 2];
                    char c3 = cArr2[i2 + 3];
                    char c4 = cArr2[i2 + 4];
                    i2 += 5;
                    cS = xf2.S(c2, c3, c4, cArr2[i2]);
                } else if (c != 'x') {
                    cS = l(c);
                    i2 = i5;
                } else {
                    char c5 = cArr2[i2 + 2];
                    i2 += 3;
                    cS = xf2.R(c5, cArr2[i2]);
                }
            } else if (cS == '\"') {
                String str2 = new String(cArr);
                this.s = str2;
                return str2;
            }
            cArr[i4] = cS;
            i2++;
            i4++;
        }
    }

    @Override // defpackage.xf2
    public final LocalTime m2() {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("localTime only support string input");
            return null;
        }
        LocalTime localTimeJ0 = bo0.j0(this.x, this.c);
        if (localTimeJ0 == null) {
            return null;
        }
        this.c += 11;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localTimeJ0;
    }

    @Override // defpackage.xf2
    public final int n0() {
        char c = this.d;
        int i = 0;
        if (c != '\"' && c != '\'') {
            he2.a("string length only support string input");
            return 0;
        }
        int i2 = this.c;
        char[] cArr = this.x;
        int i3 = i2 + 8;
        if (i3 < this.A && i3 < cArr.length && cArr[i2] != c && cArr[i2 + 1] != c && cArr[i2 + 2] != c && cArr[i2 + 3] != c && cArr[i2 + 4] != c && cArr[i2 + 5] != c && cArr[i2 + 6] != c && cArr[i2 + 7] != c) {
            i = 8;
            i2 = i3;
        }
        while (i2 < this.A && cArr[i2] != c) {
            i2++;
            i++;
        }
        return i;
    }

    @Override // defpackage.xf2
    public final LocalTime n2() {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("localTime only support string input");
            return null;
        }
        LocalTime localTimeL0 = bo0.l0(this.x, this.c);
        if (localTimeL0 == null) {
            return null;
        }
        this.c += 12;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localTimeL0;
    }

    @Override // defpackage.xf2
    public final LocalTime o2() {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("localTime only support string input");
            return null;
        }
        LocalTime localTimeN0 = bo0.n0(this.x, this.c);
        if (localTimeN0 == null) {
            return null;
        }
        this.c += 13;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localTimeN0;
    }

    @Override // defpackage.xf2
    public final LocalTime p2() {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("localTime only support string input");
            return null;
        }
        LocalTime localTimeP0 = bo0.p0(this.x, this.c);
        if (localTimeP0 == null) {
            return null;
        }
        this.c += 19;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localTimeP0;
    }

    @Override // defpackage.xf2
    public final LocalTime q2() {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("localTime only support string input");
            return null;
        }
        LocalTime localTimeR0 = bo0.r0(this.x, this.c);
        if (localTimeR0 == null) {
            return null;
        }
        this.c += 6;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localTimeR0;
    }

    @Override // defpackage.xf2
    public final LocalTime r2() {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("localTime only support string input");
            return null;
        }
        LocalTime localTimeT0 = bo0.t0(this.x, this.c);
        if (localTimeT0 == null) {
            return null;
        }
        this.c += 9;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localTimeT0;
    }

    @Override // defpackage.xf2
    public final String s0(String str) {
        int i = 1;
        int i2 = 1;
        int i3 = 0;
        while (true) {
            if (!(i3 < this.c) || !(i3 < this.A)) {
                break;
            }
            if (this.x[i3] == '\n') {
                i++;
                i2 = 1;
            }
            i3++;
            i2++;
        }
        StringBuilder sb = new StringBuilder();
        if (str != null && !str.isEmpty()) {
            sb.append(str);
            sb.append(", ");
        }
        sb.append("offset ");
        sb.append(this.c);
        sb.append(", character ");
        sb.append(this.d);
        sb.append(", line ");
        sb.append(i);
        sb.append(", column ");
        sb.append(i2);
        sb.append(", fastjson-version 2.0.37");
        sb.append(i <= 1 ? ' ' : '\n');
        sb.append(this.x, this.z, Math.min(this.y, 65535));
        return sb.toString();
    }

    @Override // defpackage.xf2
    public final long s2() {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("date only support string input");
            return 0L;
        }
        int i = this.c;
        if (i + 18 >= this.A) {
            this.h = true;
            return 0L;
        }
        long jC0 = bo0.C0(this.x, i, this.a.o);
        char[] cArr = this.x;
        int i2 = this.c;
        if (cArr[i2 + 19] != c) {
            he2.a(s0("illegal date input"));
            return 0L;
        }
        this.c = i2 + 20;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return jC0;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x006b -> B:29:0x0057). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:32:0x0060
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // defpackage.xf2
    public final void u2() {
        /*
            r14 = this;
            char[] r0 = r14.x
            int r1 = r14.c
            char r2 = r0[r1]
            r3 = 117(0x75, float:1.64E-43)
            if (r2 != r3) goto L78
            int r2 = r1 + 1
            char r2 = r0[r2]
            r3 = 108(0x6c, float:1.51E-43)
            if (r2 != r3) goto L78
            int r2 = r1 + 2
            char r2 = r0[r2]
            if (r2 != r3) goto L78
            int r2 = r1 + 3
            int r3 = r14.A
            r4 = 26
            if (r2 != r3) goto L22
            r2 = r4
            goto L24
        L22:
            char r2 = r0[r2]
        L24:
            int r1 = r1 + 4
        L26:
            r5 = 0
            r7 = 4294981376(0x100003700, double:2.1220027474E-314)
            r9 = 1
            r3 = 32
            if (r2 > r3) goto L48
            long r11 = r9 << r2
            long r11 = r11 & r7
            int r11 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r11 == 0) goto L48
            int r2 = r14.A
            if (r1 < r2) goto L40
            r2 = r4
            goto L26
        L40:
            int r2 = r1 + 1
            char r1 = r0[r1]
            r13 = r2
            r2 = r1
            r1 = r13
            goto L26
        L48:
            r11 = 44
            if (r2 != r11) goto L4e
            r11 = 1
            goto L4f
        L4e:
            r11 = 0
        L4f:
            r14.e = r11
            if (r11 == 0) goto L73
            int r2 = r14.A
            if (r1 < r2) goto L59
        L57:
            r2 = r4
            goto L60
        L59:
            int r2 = r1 + 1
            char r1 = r0[r1]
        L5d:
            r13 = r2
            r2 = r1
            r1 = r13
        L60:
            if (r2 > r3) goto L73
            long r11 = r9 << r2
            long r11 = r11 & r7
            int r11 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r11 == 0) goto L73
            int r2 = r14.A
            if (r1 < r2) goto L6e
            goto L57
        L6e:
            int r2 = r1 + 1
            char r1 = r0[r1]
            goto L5d
        L73:
            r14.d = r2
            r14.c = r1
            return
        L78:
            java.lang.String r14 = "json syntax error, not match null, offset "
            defpackage.cg2.a(r14, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg2.u2():void");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0043  */
    /* JADX WARN: Code duplicated, block: B:23:0x0057  */
    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ae  */
    @Override // defpackage.xf2
    public final Date v2() {
        char[] cArr;
        char c;
        int i;
        int i2;
        int i3;
        char[] cArr2;
        char c2;
        int i4;
        Date date;
        char c3;
        char c4;
        int i5 = this.c;
        int i6 = i5 + 2;
        int i7 = this.A;
        if (i6 >= i7) {
            if (i5 + 1 < i7) {
                cArr = this.x;
                if (cArr[i5] == 'e') {
                    if (i5 + 3 == i7) {
                        this.d = JSONLexer.EOI;
                    } else {
                        this.d = cArr[i5 + 2];
                    }
                    this.c = i5 + 3;
                    while (true) {
                        c = this.d;
                        if (c > ' ') {
                            break;
                        }
                        break;
                        break;
                    }
                    i = this.c;
                    i2 = i + 4;
                    i3 = this.A;
                    if (i2 < i3) {
                        cArr2 = this.x;
                        if (cArr2[i] == 'a') {
                            if (i + 3 == i3) {
                                this.d = JSONLexer.EOI;
                            } else {
                                this.d = cArr2[i + 3];
                            }
                            this.c = i + 4;
                            while (true) {
                                c2 = this.d;
                                if (c2 > ' ') {
                                    break;
                                }
                                break;
                                break;
                            }
                            if (c2 == '(') {
                            }
                            tf2.a("json syntax error, not match new Date", this.c);
                            return null;
                        }
                    }
                    tf2.a("json syntax error, not match new Date", this.c);
                    return null;
                }
            }
            tf2.a("json syntax error, not match null or new Date", this.c);
            return null;
        }
        char[] cArr3 = this.x;
        if (cArr3[i5] != 'u' || cArr3[i5 + 1] != 'l' || cArr3[i5 + 2] != 'l') {
            if (i5 + 1 < i7) {
                cArr = this.x;
                if (cArr[i5] == 'e' && cArr[i5 + 1] == 'w') {
                    if (i5 + 3 == i7) {
                        this.d = JSONLexer.EOI;
                    } else {
                        this.d = cArr[i5 + 2];
                    }
                    this.c = i5 + 3;
                    while (true) {
                        c = this.d;
                        if (c > ' ' || ((1 << c) & 4294981376L) == 0) {
                            break;
                        }
                        int i8 = this.c;
                        if (i8 >= this.A) {
                            this.d = JSONLexer.EOI;
                        } else {
                            char[] cArr4 = this.x;
                            this.c = i8 + 1;
                            this.d = cArr4[i8];
                        }
                    }
                    i = this.c;
                    i2 = i + 4;
                    i3 = this.A;
                    if (i2 < i3 && c == 'D') {
                        cArr2 = this.x;
                        if (cArr2[i] == 'a' && cArr2[i + 1] == 't' && cArr2[i + 2] == 'e') {
                            if (i + 3 == i3) {
                                this.d = JSONLexer.EOI;
                            } else {
                                this.d = cArr2[i + 3];
                            }
                            this.c = i + 4;
                            while (true) {
                                c2 = this.d;
                                if (c2 > ' ' || ((1 << c2) & 4294981376L) == 0) {
                                    break;
                                }
                                int i9 = this.c;
                                if (i9 >= this.A) {
                                    this.d = JSONLexer.EOI;
                                } else {
                                    char[] cArr5 = this.x;
                                    this.c = i9 + 1;
                                    this.d = cArr5[i9];
                                }
                            }
                            if (c2 == '(' || (i4 = this.c) >= this.A) {
                                tf2.a("json syntax error, not match new Date", this.c);
                                return null;
                            }
                            char[] cArr6 = this.x;
                            this.c = i4 + 1;
                            this.d = cArr6[i4];
                            while (true) {
                                char c5 = this.d;
                                if (c5 > ' ' || ((1 << c5) & 4294981376L) == 0) {
                                    break;
                                }
                                int i10 = this.c;
                                if (i10 >= this.A) {
                                    this.d = JSONLexer.EOI;
                                } else {
                                    char[] cArr7 = this.x;
                                    this.c = i10 + 1;
                                    this.d = cArr7[i10];
                                }
                            }
                            long jV1 = V1();
                            char c6 = this.d;
                            int i11 = this.c;
                            if (c6 != ')') {
                                cg2.a("json syntax error, not match new Date", i11);
                                return null;
                            }
                            if (i11 >= this.A) {
                                this.d = JSONLexer.EOI;
                            } else {
                                char[] cArr8 = this.x;
                                this.c = i11 + 1;
                                this.d = cArr8[i11];
                            }
                            date = new Date(jV1);
                        }
                    }
                    tf2.a("json syntax error, not match new Date", this.c);
                    return null;
                }
            }
            tf2.a("json syntax error, not match null or new Date", this.c);
            return null;
        }
        if (i5 + 3 == i7) {
            this.d = JSONLexer.EOI;
        } else {
            this.d = cArr3[i5 + 3];
        }
        this.c = i5 + 4;
        date = null;
        while (true) {
            c3 = this.d;
            if (c3 > ' ' || ((1 << c3) & 4294981376L) == 0) {
                break;
            }
            int i12 = this.c;
            if (i12 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                char[] cArr9 = this.x;
                this.c = i12 + 1;
                this.d = cArr9[i12];
            }
        }
        boolean z = c3 == ',';
        this.e = z;
        if (z) {
            int i13 = this.c;
            if (i13 == this.A) {
                c4 = 26;
            } else {
                char[] cArr10 = this.x;
                this.c = i13 + 1;
                c4 = cArr10[i13];
            }
            this.d = c4;
            while (true) {
                char c7 = this.d;
                if (c7 > ' ' || ((1 << c7) & 4294981376L) == 0) {
                    break;
                }
                int i14 = this.c;
                if (i14 >= this.A) {
                    this.d = JSONLexer.EOI;
                } else {
                    char[] cArr11 = this.x;
                    this.c = i14 + 1;
                    this.d = cArr11[i14];
                }
            }
        }
        return date;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01cb A[PHI: r9
  0x01cb: PHI (r9v19 int) = (r9v18 int), (r9v21 int) binds: [B:99:0x019d, B:103:0x01ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:111:0x01cd A[PHI: r8
  0x01cd: PHI (r8v10 int) = (r8v9 int), (r8v11 int) binds: [B:119:0x01ee, B:101:0x01a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:141:0x0253 A[PHI: r8
  0x0253: PHI (r8v5 int) = (r8v4 int), (r8v7 int) binds: [B:129:0x021a, B:133:0x022c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cd  */
    @Override // defpackage.xf2
    public final void x2() {
        int i;
        char c;
        char c2;
        byte b;
        int i2;
        boolean z;
        char c3;
        boolean z2;
        char c4;
        int i3;
        this.h = false;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.j = false;
        this.l = (short) 0;
        this.m = (byte) 0;
        int i4 = this.c;
        char c5 = this.d;
        if (c5 == '\"' || c5 == '\'') {
            char[] cArr = this.x;
            i = i4 + 1;
            this.c = i;
            c = cArr[i4];
            this.d = c;
            if (c == c5) {
                if (i == this.A) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i4 + 2;
                    this.d = cArr[i];
                }
                Q0();
                this.h = true;
                return;
            }
        } else {
            i = i4;
            c = c5;
            c5 = 0;
        }
        if (c == '-') {
            this.j = true;
            char[] cArr2 = this.x;
            this.c = i + 1;
            this.d = cArr2[i];
        } else if (c == '+') {
            char[] cArr3 = this.x;
            this.c = i + 1;
            this.d = cArr3[i];
        }
        this.k = (byte) 1;
        boolean z3 = false;
        while (true) {
            c2 = this.d;
            if (c2 < '0' || c2 > '9') {
                b = 10;
                break;
            }
            if (z3) {
                b = 10;
            } else {
                int i5 = c2 - '0';
                b = 10;
                int i6 = this.q * 10;
                this.q = i6;
                if (i6 < -214748364) {
                    z3 = true;
                } else {
                    int i7 = i6 - i5;
                    this.q = i7;
                    if (i7 < -214748364) {
                        z3 = true;
                    }
                }
            }
            int i8 = this.c;
            if (i8 == this.A) {
                this.d = JSONLexer.EOI;
                this.c = i8 + 1;
                c2 = 26;
                break;
            } else {
                char[] cArr4 = this.x;
                this.c = i8 + 1;
                this.d = cArr4[i8];
            }
        }
        if (c2 == '.') {
            this.k = (byte) 2;
            char[] cArr5 = this.x;
            int i9 = this.c;
            this.c = i9 + 1;
            this.d = cArr5[i9];
            while (true) {
                char c6 = this.d;
                if (c6 < '0' || c6 > '9') {
                    break;
                }
                if (!z3) {
                    int i10 = c6 - '0';
                    int i11 = this.q * 10;
                    this.q = i11;
                    if (i11 < -214748364) {
                        z3 = true;
                    } else {
                        int i12 = i11 - i10;
                        this.q = i12;
                        if (i12 < -214748364) {
                            z3 = true;
                        }
                    }
                }
                this.m = (byte) (this.m + 1);
                int i13 = this.c;
                if (i13 == this.A) {
                    this.d = JSONLexer.EOI;
                    this.c = i13 + 1;
                    break;
                } else {
                    char[] cArr6 = this.x;
                    this.c = i13 + 1;
                    this.d = cArr6[i13];
                }
            }
        }
        if (z3) {
            int i14 = this.j ? i : i - 1;
            byte b2 = this.m;
            int i15 = this.c;
            if ((b2 > 0 ? i15 - 2 : i15 - 1) - i14 > 38) {
                this.k = (byte) 8;
                this.s = new String(this.x, i14, (i15 - 1) - i14);
            } else {
                k(this.x, i14, i15 - 1);
            }
        } else {
            this.q = -this.q;
        }
        char c7 = this.d;
        if (c7 == 'e' || c7 == 'E') {
            char[] cArr7 = this.x;
            int i16 = this.c;
            int i17 = i16 + 1;
            this.c = i17;
            char c8 = cArr7[i16];
            this.d = c8;
            if (c8 == '-') {
                this.c = i16 + 2;
                this.d = cArr7[i17];
                z = true;
                i2 = 0;
            } else {
                if (c8 == '+') {
                    this.c = i16 + 2;
                    this.d = cArr7[i17];
                }
                i2 = 0;
                z = false;
            }
            while (true) {
                c3 = this.d;
                if (c3 < '0' || c3 > '9') {
                    break;
                }
                i2 = (i2 * 10) + (c3 - '0');
                if (i2 > 1023) {
                    cg2.a("too large exp value : ", i2);
                    return;
                }
                int i18 = this.c;
                if (i18 == this.A) {
                    this.d = JSONLexer.EOI;
                    c3 = 26;
                    break;
                } else {
                    char[] cArr8 = this.x;
                    this.c = i18 + 1;
                    this.d = cArr8[i18];
                }
            }
            if (z) {
                i2 = -i2;
            }
            this.l = (short) i2;
            this.k = (byte) 2;
            c7 = c3;
        }
        int i19 = this.c;
        if (i19 != i) {
            z2 = false;
        } else if (c7 == 'n') {
            char[] cArr9 = this.x;
            int i20 = i19 + 1;
            this.c = i20;
            if (cArr9[i19] == 'u') {
                i3 = i19 + 2;
                this.c = i3;
                if (cArr9[i20] == 'l') {
                    i20 = i19 + 3;
                    this.c = i20;
                    if (cArr9[i3] == 'l') {
                        this.h = true;
                        this.k = (byte) 5;
                        if (i20 == this.A) {
                            this.d = JSONLexer.EOI;
                            i19 += 4;
                            this.c = i19;
                            c7 = 26;
                        } else {
                            i19 += 4;
                            this.c = i19;
                            c7 = cArr9[i20];
                            this.d = c7;
                        }
                    } else {
                        i19 = i20;
                    }
                } else {
                    i19 = i3;
                }
            } else {
                i19 = i20;
            }
            z2 = false;
        } else if (c7 == 't') {
            char[] cArr10 = this.x;
            int i21 = i19 + 1;
            this.c = i21;
            if (cArr10[i19] == 'r') {
                int i22 = i19 + 2;
                this.c = i22;
                if (cArr10[i21] == 'u') {
                    i3 = i19 + 3;
                    this.c = i3;
                    if (cArr10[i22] == 'e') {
                        this.i = true;
                        this.k = (byte) 4;
                        if (i3 == this.A) {
                            this.d = JSONLexer.EOI;
                            i19 += 4;
                            this.c = i19;
                            c7 = 26;
                        } else {
                            i19 += 4;
                            this.c = i19;
                            c7 = cArr10[i3];
                            this.d = c7;
                        }
                    } else {
                        i19 = i3;
                    }
                } else {
                    i19 = i22;
                }
            } else {
                i19 = i21;
            }
            z2 = false;
        } else if (c7 == 'f') {
            char[] cArr11 = this.x;
            int i23 = i19 + 1;
            this.c = i23;
            if (cArr11[i19] == 'a') {
                int i24 = i19 + 2;
                this.c = i24;
                if (cArr11[i23] == 'l') {
                    i23 = i19 + 3;
                    this.c = i23;
                    if (cArr11[i24] == 's') {
                        int i25 = i19 + 4;
                        this.c = i25;
                        if (cArr11[i23] == 'e') {
                            z2 = false;
                            this.i = false;
                            this.k = (byte) 4;
                            if (i25 == this.A) {
                                this.d = JSONLexer.EOI;
                                i19 += 5;
                                this.c = i19;
                                c7 = 26;
                            } else {
                                i19 += 5;
                                this.c = i19;
                                c7 = cArr11[i25];
                                this.d = c7;
                            }
                        } else {
                            z2 = false;
                            i19 = i25;
                        }
                    } else {
                        z2 = false;
                        i19 = i23;
                    }
                } else {
                    z2 = false;
                    i19 = i24;
                }
            } else {
                z2 = false;
                i19 = i23;
            }
        } else {
            z2 = false;
            if (c7 == '{' && c5 == 0) {
                this.t = y2();
                this.k = (byte) 6;
                return;
            } else if (c7 == '[' && c5 == 0) {
                this.t = x1();
                this.k = (byte) 7;
                return;
            }
        }
        if (c5 != 0) {
            if (c7 != c5) {
                this.c = i4;
                this.d = c5;
                Z2();
                this.k = (byte) 3;
                return;
            }
            if (i19 >= this.A) {
                this.d = JSONLexer.EOI;
                c7 = 26;
            } else {
                char[] cArr12 = this.x;
                int i26 = i19 + 1;
                this.c = i26;
                c7 = cArr12[i19];
                this.d = c7;
                i19 = i26;
            }
        }
        if (c7 == 'L' || c7 == 'F' || c7 == 'D' || c7 == 'B' || c7 == 'S') {
            if (c7 == 'B') {
                this.k = (byte) 9;
            } else if (c7 == 'D') {
                this.k = Command.INFO_IS_TWS;
            } else if (c7 == 'F') {
                this.k = (byte) 12;
            } else if (c7 == 'L') {
                this.k = Command.INFO_AUTO_ANSWER;
            } else if (c7 == 'S') {
                this.k = b;
            }
            if (i19 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                char[] cArr13 = this.x;
                this.c = i19 + 1;
                this.d = cArr13[i19];
            }
        }
        while (true) {
            c4 = this.d;
            if (c4 > ' ' || ((1 << c4) & 4294981376L) == 0) {
                break;
            }
            int i27 = this.c;
            if (i27 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                char[] cArr14 = this.x;
                this.c = i27 + 1;
                this.d = cArr14[i27];
            }
        }
        boolean z4 = c4 == ',' ? true : z2;
        this.e = z4;
        if (!z4) {
            return;
        }
        int i28 = this.c;
        if (i28 >= this.A) {
            this.d = JSONLexer.EOI;
            return;
        }
        char[] cArr15 = this.x;
        this.c = i28 + 1;
        this.d = cArr15[i28];
        while (true) {
            char c9 = this.d;
            if (c9 > ' ' || ((1 << c9) & 4294981376L) == 0) {
                return;
            }
            int i29 = this.c;
            if (i29 >= this.A) {
                this.d = JSONLexer.EOI;
            } else {
                char[] cArr16 = this.x;
                this.c = i29 + 1;
                this.d = cArr16[i29];
            }
        }
    }

    public bg2(xf2$c xf2_c, Reader reader) {
        char c;
        super(xf2_c);
        this.G = -1;
        this.F = reader;
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread());
        ce2$a[] ce2_aArr = ce2.y;
        int length = iIdentityHashCode & (ce2_aArr.length - 1);
        this.G = length;
        char[] cArrCopyOf = (char[]) ce2.z.getAndSet(ce2_aArr[length], null);
        cArrCopyOf = cArrCopyOf == null ? new char[8192] : cArrCopyOf;
        int i = 0;
        while (true) {
            try {
                int i2 = reader.read(cArrCopyOf, i, cArrCopyOf.length - i);
                if (i2 == -1) {
                    break;
                }
                i += i2;
                if (i == cArrCopyOf.length) {
                    int length2 = cArrCopyOf.length;
                    cArrCopyOf = Arrays.copyOf(cArrCopyOf, length2 + (length2 >> 1));
                }
            } catch (IOException e) {
                od2.a("read error", e);
                throw null;
            }
        }
        this.w = null;
        this.x = cArrCopyOf;
        this.c = 0;
        this.y = i;
        this.z = 0;
        this.A = i;
        if (i <= 0) {
            this.d = JSONLexer.EOI;
            return;
        }
        this.d = cArrCopyOf[0];
        while (true) {
            c = this.d;
            if (c > ' ' || ((1 << c) & 4294981376L) == 0) {
                break;
            }
            int i3 = this.c + 1;
            this.c = i3;
            if (i3 >= this.y) {
                this.d = JSONLexer.EOI;
                return;
            }
            this.d = cArrCopyOf[i3];
        }
        this.c++;
        if (c == 65534 || c == 65279) {
            N0();
        }
        while (this.d == '/') {
            N0();
            if (this.d == '/') {
                N2();
            } else {
                wf2.a("input not support ", this.d, this.c);
                throw null;
            }
        }
    }

    public bg2(xf2$c xf2_c, String str, int i, int i2) {
        super(xf2_c);
        this.G = -1;
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread());
        ce2$a[] ce2_aArr = ce2.y;
        int length = iIdentityHashCode & (ce2_aArr.length - 1);
        this.G = length;
        char[] cArr = (char[]) ce2.z.getAndSet(ce2_aArr[length], null);
        cArr = (cArr == null || cArr.length < i2) ? new char[Math.max(i2, 8192)] : cArr;
        str.getChars(i, i2, cArr, 0);
        this.w = str;
        this.x = cArr;
        this.c = 0;
        this.y = i2;
        this.z = 0;
        this.A = i2;
        if (i2 <= 0) {
            this.d = JSONLexer.EOI;
            return;
        }
        this.d = cArr[0];
        while (true) {
            char c = this.d;
            if (c <= ' ' && ((1 << c) & 4294981376L) != 0) {
                int i3 = this.c + 1;
                this.c = i3;
                if (i3 >= this.y) {
                    this.d = JSONLexer.EOI;
                    return;
                }
                this.d = cArr[i3];
            } else {
                this.c++;
                if (c == 65534 || c == 65279) {
                    N0();
                }
                while (this.d == '/') {
                    int i4 = this.c;
                    char[] cArr2 = this.x;
                    if (i4 >= cArr2.length || cArr2[i4] != '/') {
                        return;
                    } else {
                        N2();
                    }
                }
                return;
            }
        }
    }

    public bg2(xf2$c xf2_c, String str, char[] cArr, int i, int i2) {
        char c;
        super(xf2_c);
        this.G = -1;
        this.w = str;
        this.x = cArr;
        this.c = i;
        this.y = i2;
        this.z = i;
        int i3 = i + i2;
        this.A = i3;
        if (i >= i3) {
            this.d = JSONLexer.EOI;
            return;
        }
        this.d = cArr[i];
        while (true) {
            c = this.d;
            if (c > ' ' || ((1 << c) & 4294981376L) == 0) {
                break;
            }
            int i4 = this.c + 1;
            this.c = i4;
            if (i4 >= i2) {
                this.d = JSONLexer.EOI;
                return;
            }
            this.d = cArr[i4];
        }
        this.c++;
        if (c == 65534 || c == 65279) {
            N0();
        }
        while (this.d == '/') {
            int i5 = this.c;
            char[] cArr2 = this.x;
            if (i5 >= cArr2.length || cArr2[i5] != '/') {
                return;
            } else {
                N2();
            }
        }
    }

    public bg2(xf2$c xf2_c, byte[] bArr, int i, int i2) {
        char c;
        super(xf2_c);
        this.G = -1;
        this.w = null;
        this.x = new char[i2 / 2];
        int i3 = i + i2;
        int i4 = 0;
        int i5 = i;
        while (i5 < i3) {
            this.x[i4] = (char) (((bArr[i5] & Command.INFO_MAX_PACKET_SIZE) << 8) | (bArr[i5 + 1] & Command.INFO_MAX_PACKET_SIZE));
            i5 += 2;
            i4++;
        }
        this.z = i;
        this.y = i4;
        this.A = i4;
        int i6 = this.c;
        if (i6 >= i4) {
            this.d = JSONLexer.EOI;
            return;
        }
        this.d = this.x[i6];
        while (true) {
            char c2 = this.d;
            if (c2 > ' ' || ((1 << c2) & 4294981376L) == 0) {
                break;
            }
            int i7 = this.c + 1;
            this.c = i7;
            if (i7 >= i2) {
                this.d = JSONLexer.EOI;
                return;
            }
            this.d = this.x[i7];
        }
        while (true) {
            c = this.d;
            if (c > ' ' || ((1 << c) & 4294981376L) == 0) {
                break;
            }
            int i8 = this.c + 1;
            this.c = i8;
            if (i8 >= i2) {
                this.d = JSONLexer.EOI;
                return;
            }
            this.d = this.x[i8];
        }
        this.c++;
        if (c == 65534 || c == 65279) {
            N0();
        }
        while (this.d == '/') {
            N0();
            if (this.d == '/') {
                N2();
            } else {
                wf2.a("input not support ", this.d, i);
                throw null;
            }
        }
    }
}
