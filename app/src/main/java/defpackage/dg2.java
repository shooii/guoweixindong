package defpackage;

import com.alibaba.fastjson.parser.JSONLexer;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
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
public class dg2 extends xf2 {
    public int A;
    public int B;
    public int C;
    public boolean D;
    public int E;
    public final InputStream F;
    public final ce2$a G;
    public final byte[] w;
    public final int x;
    public final int y;
    public final int z;

    public dg2(xf2$c xf2_c, InputStream inputStream) {
        super(xf2_c);
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread());
        ce2$a[] ce2_aArr = ce2.y;
        ce2$a ce2_a = ce2_aArr[iIdentityHashCode & (ce2_aArr.length - 1)];
        this.G = ce2_a;
        byte[] bArrCopyOf = (byte[]) ce2.A.getAndSet(ce2_a, null);
        int i = xf2_c.m;
        bArrCopyOf = bArrCopyOf == null ? new byte[i] : bArrCopyOf;
        int i2 = 0;
        while (true) {
            try {
                int i3 = inputStream.read(bArrCopyOf, i2, bArrCopyOf.length - i2);
                if (i3 == -1) {
                    break;
                }
                i2 += i3;
                if (i2 == bArrCopyOf.length) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + i);
                }
            } catch (IOException e) {
                od2.a("read error", e);
                throw null;
            }
        }
        this.w = bArrCopyOf;
        this.c = 0;
        this.x = i2;
        this.F = inputStream;
        this.y = 0;
        this.z = i2;
        N0();
        while (this.d == '/') {
            int i4 = this.c;
            byte[] bArr = this.w;
            if (i4 >= bArr.length || bArr[i4] != 47) {
                return;
            } else {
                N2();
            }
        }
    }

    @Override // defpackage.xf2
    public final boolean B0() {
        int i;
        return this.d == 'n' && (i = this.c) < this.z && this.w[i] == 117;
    }

    @Override // defpackage.xf2
    public final BigDecimal B1() {
        char c;
        char c2;
        boolean z;
        boolean z2;
        int i;
        char c3;
        BigDecimal bigDecimalA;
        boolean z3;
        boolean z4;
        char c4;
        byte[] bArr = this.w;
        char c5 = this.d;
        if (c5 == '\"' || c5 == '\'') {
            int i2 = this.c;
            int i3 = i2 + 1;
            this.c = i3;
            c = (char) bArr[i2];
            this.d = c;
            if (c == c5) {
                if (i3 == this.z) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i2 + 2;
                    this.d = (char) bArr[i3];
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
            this.d = (char) bArr[i4];
        } else {
            this.j = false;
            if (c == '+') {
                this.c = i4 + 1;
                this.d = (char) bArr[i4];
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
            if (i5 == this.z) {
                this.d = JSONLexer.EOI;
                this.c = i5 + 1;
                c2 = 26;
                break;
            }
            this.c = i5 + 1;
            this.d = (char) bArr[i5];
            z5 = z;
        }
        this.m = (byte) 0;
        if (c2 == '.') {
            this.k = (byte) 2;
            int i6 = this.c;
            this.c = i6 + 1;
            this.d = (char) bArr[i6];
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
                if (i7 == this.z) {
                    this.d = JSONLexer.EOI;
                    this.c = i7 + 1;
                    c2 = 26;
                    break;
                }
                this.c = i7 + 1;
                this.d = (char) bArr[i7];
            }
        }
        if (c2 == 'e' || c2 == 'E') {
            int i8 = this.c;
            int i9 = i8 + 1;
            this.c = i9;
            char c6 = (char) bArr[i8];
            this.d = c6;
            if (c6 == '-') {
                this.c = i8 + 2;
                this.d = (char) bArr[i9];
                z2 = z;
            } else {
                if (c6 == '+') {
                    this.c = i8 + 2;
                    this.d = (char) bArr[i9];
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
                if (i10 == this.z) {
                    this.d = JSONLexer.EOI;
                    this.c = i10 + 1;
                    c3 = 26;
                    break;
                }
                this.c = i10 + 1;
                this.d = (char) bArr[i10];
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
            bigDecimalA = null;
            z3 = false;
        } else if (c3 == 'n') {
            int i12 = i11 + 1;
            this.c = i12;
            if (bArr[i11] == 117) {
                int i13 = i11 + 2;
                this.c = i13;
                if (bArr[i12] == 108) {
                    int i14 = i11 + 3;
                    this.c = i14;
                    if (bArr[i13] == 108) {
                        if ((this.a.p & xf2$d.ErrorOnNullForPrimitives.mask) != 0) {
                            he2.a(s0("long value not support input null"));
                            return null;
                        }
                        this.h = z;
                        if (i14 == this.z) {
                            this.d = JSONLexer.EOI;
                            this.c = i11 + 4;
                        } else {
                            this.c = i11 + 4;
                            this.d = (char) bArr[i14];
                        }
                        bigDecimalA = null;
                        z3 = true;
                    }
                }
            }
            bigDecimalA = null;
            z3 = false;
        } else if (c3 == 't') {
            int i15 = i11 + 1;
            this.c = i15;
            if (bArr[i11] == 114) {
                int i16 = i11 + 2;
                this.c = i16;
                if (bArr[i15] == 117) {
                    int i17 = i11 + 3;
                    this.c = i17;
                    if (bArr[i16] == 101) {
                        BigDecimal bigDecimal = BigDecimal.ONE;
                        if (i17 == this.z) {
                            this.d = JSONLexer.EOI;
                            this.c = i11 + 4;
                        } else {
                            this.c = i11 + 4;
                            this.d = (char) bArr[i17];
                        }
                        bigDecimalA = bigDecimal;
                        z3 = true;
                    }
                }
            }
            bigDecimalA = null;
            z3 = false;
        } else {
            if (c3 == 'f') {
                int i18 = i11 + 1;
                this.c = i18;
                if (bArr[i11] == 97) {
                    int i19 = i11 + 2;
                    this.c = i19;
                    if (bArr[i18] == 108) {
                        int i20 = i11 + 3;
                        this.c = i20;
                        if (bArr[i19] == 115) {
                            int i21 = i11 + 4;
                            this.c = i21;
                            if (bArr[i20] == 101) {
                                bigDecimalA = BigDecimal.ZERO;
                                if (i21 == this.z) {
                                    this.d = JSONLexer.EOI;
                                    this.c = i11 + 5;
                                } else {
                                    this.c = i11 + 5;
                                    this.d = (char) bArr[i21];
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
                bigDecimalA = bigDecimalV;
                z3 = true;
            } else if (c3 == '[' && c5 == 0) {
                if (!x1().isEmpty()) {
                    he2.a(r0());
                    return null;
                }
                this.h = true;
                bigDecimalA = null;
                z3 = true;
            }
            bigDecimalA = null;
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
            if (i22 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                this.c = i22 + 1;
                this.d = (char) bArr[i22];
            }
        }
        if (z3) {
            z4 = true;
        } else {
            if (i == 0 && !z6 && j != 0) {
                if (this.j) {
                    j = -j;
                }
                bigDecimalA = BigDecimal.valueOf(j, this.m);
                z3 = true;
            }
            z4 = true;
            if (!z3) {
                bigDecimalA = c55.A(bArr, i4 - 1, i23);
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
                if (i24 >= this.z) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i24 + 1;
                    this.d = (char) bArr[i24];
                }
            }
        }
        while (true) {
            c4 = this.d;
            if (c4 > ' ' || ((1 << c4) & 4294981376L) == 0) {
                break;
            }
            int i25 = this.c;
            if (i25 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                this.c = i25 + 1;
                this.d = (char) bArr[i25];
            }
        }
        boolean z7 = c4 == ',' ? z4 : false;
        this.e = z7;
        if (z7) {
            int i26 = this.c;
            if (i26 >= this.z) {
                this.d = JSONLexer.EOI;
                return bigDecimalA;
            }
            this.c = i26 + 1;
            this.d = (char) bArr[i26];
            while (true) {
                char c8 = this.d;
                if (c8 > ' ' || ((1 << c8) & 4294981376L) == 0) {
                    break;
                }
                int i27 = this.c;
                if (i27 >= this.z) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i27 + 1;
                    this.d = (char) bArr[i27];
                }
            }
        }
        return bigDecimalA;
    }

    @Override // defpackage.xf2
    public final OffsetDateTime B2() {
        int i;
        byte b;
        dg2 dg2Var;
        byte[] bArr;
        int i2;
        int i3;
        byte[] bArr2 = this.w;
        int i4 = this.c;
        xf2$c xf2_c = this.a;
        byte b2 = this.d;
        if ((b2 == 34 || b2 == 39) && ((xf2_c.a == null || xf2_c.b || xf2_c.c || xf2_c.e || xf2_c.h) && (i = i4 + 19) < bArr2.length && i < this.z && bArr2[i4 + 4] == 45 && bArr2[i4 + 7] == 45 && (((b = bArr2[i4 + 10]) == 32 || b == 84) && bArr2[i4 + 13] == 58 && bArr2[i4 + 16] == 58))) {
            byte b3 = bArr2[i4];
            byte b4 = bArr2[i4 + 1];
            byte b5 = bArr2[i4 + 2];
            byte b6 = bArr2[i4 + 3];
            byte b7 = bArr2[i4 + 5];
            byte b8 = bArr2[i4 + 6];
            byte b9 = bArr2[i4 + 8];
            byte b10 = bArr2[i4 + 9];
            byte b11 = bArr2[i4 + 11];
            byte b12 = bArr2[i4 + 12];
            byte b13 = bArr2[i4 + 14];
            byte b14 = bArr2[i4 + 15];
            byte b15 = bArr2[i4 + 17];
            byte b16 = b2;
            byte b17 = bArr2[i4 + 18];
            byte[] bArr3 = bArr2;
            if (b3 < 48 || b3 > 57 || b4 < 48 || b4 > 57 || b5 < 48 || b5 > 57 || b6 < 48 || b6 > 57) {
                dg2 dg2Var2 = this;
                return dg2Var2.J2().toOffsetDateTime();
            }
            int i5 = ((b3 - Command.COMMAND_ANC_GAIN) * 1000) + ((b4 - Command.COMMAND_ANC_GAIN) * 100) + ((b5 - Command.COMMAND_ANC_GAIN) * 10) + (b6 - Command.COMMAND_ANC_GAIN);
            if (b7 < 48 || b7 > 57 || b8 < 48 || b8 > 57) {
                return J2().toOffsetDateTime();
            }
            int i6 = ((b7 - Command.COMMAND_ANC_GAIN) * 10) + (b8 - Command.COMMAND_ANC_GAIN);
            if (b9 < 48 || b9 > 57 || b10 < 48 || b10 > 57) {
                return J2().toOffsetDateTime();
            }
            int i7 = ((b9 - Command.COMMAND_ANC_GAIN) * 10) + (b10 - Command.COMMAND_ANC_GAIN);
            if (b11 < 48 || b11 > 57 || b12 < 48 || b12 > 57) {
                return J2().toOffsetDateTime();
            }
            int i8 = ((b11 - Command.COMMAND_ANC_GAIN) * 10) + (b12 - Command.COMMAND_ANC_GAIN);
            if (b13 < 48 || b13 > 57 || b14 < 48 || b14 > 57) {
                return J2().toOffsetDateTime();
            }
            int i9 = ((b13 - Command.COMMAND_ANC_GAIN) * 10) + (b14 - Command.COMMAND_ANC_GAIN);
            if (b15 < 48 || b15 > 57 || b17 < 48 || b17 > 57) {
                return J2().toOffsetDateTime();
            }
            int i10 = ((b15 - Command.COMMAND_ANC_GAIN) * 10) + (b17 - Command.COMMAND_ANC_GAIN);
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
                dg2Var = this;
                if (i12 < i11 && i12 < dg2Var.z) {
                    bArr = bArr3;
                    if (i12 >= bArr.length) {
                        i2 = -1;
                        i3 = 0;
                        break;
                    }
                    byte b18 = b16;
                    if (bArr[i12] == b18 && bArr[i12 - 1] == 90) {
                        i2 = (i12 - i) - 2;
                        i3 = (i12 - i4) + 1;
                        break;
                    }
                    i12++;
                    bArr3 = bArr;
                    b16 = b18;
                } else {
                    bArr = bArr3;
                    i2 = -1;
                    i3 = 0;
                    break;
                }
            }
            if (i2 != -1 || i3 == 21) {
                OffsetDateTime offsetDateTimeOf = OffsetDateTime.of(LocalDateTime.of(localDateOf, LocalTime.of(i8, i9, i10, i2 <= 0 ? 0 : bo0.M0(bArr, i2, i4 + 20))), ZoneOffset.UTC);
                dg2Var.c += i3;
                dg2Var.N0();
                boolean z = dg2Var.d == ',';
                dg2Var.e = z;
                if (z) {
                    dg2Var.N0();
                }
                return offsetDateTimeOf;
            }
        } else {
            dg2Var = this;
        }
        return dg2Var.J2().toOffsetDateTime();
    }

    @Override // defpackage.xf2
    public final String C2() {
        byte[] bArr;
        char c;
        if (this.d != '/') {
            he2.a("illegal pattern");
            return null;
        }
        int i = this.c;
        do {
            bArr = this.w;
            if (((char) bArr[i]) == '/') {
                break;
            }
            i++;
        } while (i < this.z);
        int i2 = this.c;
        String str = new String(bArr, i2, i - i2, StandardCharsets.UTF_8);
        int i3 = i + 1;
        int i4 = this.z;
        if (i3 == i4) {
            this.c = i4;
            this.d = JSONLexer.EOI;
            return str;
        }
        byte b = this.w[i3];
        while (true) {
            c = (char) b;
            if (c > ' ' || ((1 << c) & 4294981376L) == 0) {
                break;
            }
            i3++;
            b = this.w[i3];
        }
        boolean z = c == ',';
        this.e = z;
        if (!z) {
            this.c = i3 + 1;
            this.d = c;
            return str;
        }
        byte[] bArr2 = this.w;
        this.c = i3 + 2;
        this.d = (char) bArr2[i3 + 1];
        while (true) {
            char c2 = this.d;
            if (c2 > ' ' || ((1 << c2) & 4294981376L) == 0) {
                break;
            }
            int i5 = this.c;
            if (i5 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                byte[] bArr3 = this.w;
                this.c = i5 + 1;
                this.d = (char) bArr3[i5];
            }
        }
        return str;
    }

    @Override // defpackage.xf2
    public final String D2() {
        char c;
        char c2;
        int i = this.E;
        if (i == this.z) {
            return null;
        }
        byte[] bArr = this.w;
        this.c = i + 1;
        this.d = (char) bArr[i];
        String strE2 = E2();
        while (true) {
            c = this.d;
            if (c > ' ' || ((1 << c) & 4294981376L) == 0) {
                break;
            }
            int i2 = this.c + 1;
            this.c = i2;
            if (i2 >= this.x) {
                this.d = JSONLexer.EOI;
                return strE2;
            }
            this.d = (char) this.w[i2];
        }
        if (c != '}') {
            me2.a("illegal reference : ", strE2);
            return null;
        }
        int i3 = this.c;
        if (i3 == this.z) {
            this.d = JSONLexer.EOI;
        } else {
            byte[] bArr2 = this.w;
            this.c = i3 + 1;
            this.d = (char) bArr2[i3];
        }
        while (true) {
            c2 = this.d;
            if (c2 > ' ' || ((1 << c2) & 4294981376L) == 0) {
                break;
            }
            int i4 = this.c;
            if (i4 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                byte[] bArr3 = this.w;
                this.c = i4 + 1;
                this.d = (char) bArr3[i4];
            }
        }
        boolean z = c2 == ',';
        this.e = z;
        if (z) {
            byte[] bArr4 = this.w;
            int i5 = this.c;
            int i6 = i5 + 1;
            this.c = i6;
            this.d = (char) bArr4[i5];
            if (i6 >= this.z) {
                this.d = JSONLexer.EOI;
                return strE2;
            }
            while (true) {
                char c3 = this.d;
                if (c3 > ' ' || ((1 << c3) & 4294981376L) == 0) {
                    break;
                }
                int i7 = this.c;
                if (i7 >= this.z) {
                    this.d = JSONLexer.EOI;
                } else {
                    byte[] bArr5 = this.w;
                    this.c = i7 + 1;
                    this.d = (char) bArr5[i7];
                }
            }
        }
        return strE2;
    }

    @Override // defpackage.xf2
    public boolean E0() {
        int i;
        int i2;
        byte[] bArr = this.w;
        char c = this.d;
        int i3 = this.c;
        if (c != '{' || i3 == this.z) {
            return false;
        }
        byte b = bArr[i3];
        while (b >= 0 && b <= 32 && ((1 << b) & 4294981376L) != 0) {
            i3++;
            if (i3 >= this.z) {
                return false;
            }
            b = bArr[i3];
        }
        if (b == 34 || b == 39) {
            int i4 = this.c + 5;
            int i5 = this.z;
            if (i4 < i5 && bArr[i3 + 1] == 36 && bArr[i3 + 2] == 114 && bArr[i3 + 3] == 101 && bArr[i3 + 4] == 102 && bArr[i3 + 5] == b && (i = i3 + 6) < i5) {
                byte b2 = bArr[i];
                while (b2 >= 0 && b2 <= 32 && ((1 << b2) & 4294981376L) != 0) {
                    i++;
                    if (i >= this.z) {
                        return false;
                    }
                    b2 = bArr[i];
                }
                if (b2 == 58 && (i2 = i + 1) < this.z) {
                    byte b3 = bArr[i2];
                    while (b3 >= 0 && b3 <= 32 && ((1 << b3) & 4294981376L) != 0) {
                        i2++;
                        if (i2 >= this.z) {
                            return false;
                        }
                        b3 = bArr[i2];
                    }
                    if (b3 != b) {
                        return false;
                    }
                    this.E = i2;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v12 */
    @Override // defpackage.xf2
    public String E2() {
        ?? r17;
        String str;
        String strH0;
        byte b = this.d;
        String str2 = null;
        if (b != 34 && b != 39) {
            if (b != 43 && b != 45) {
                if (b == 91) {
                    return X2(x1());
                }
                if (b != 102) {
                    if (b == 110) {
                        u2();
                        return null;
                    }
                    if (b != 116) {
                        if (b == 123) {
                            return Y2(y2());
                        }
                        switch (b) {
                            case 48:
                            case 49:
                            case 50:
                            case 51:
                            case 52:
                            case 53:
                            case 54:
                            case 55:
                            case 56:
                            case 57:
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
        this.g = false;
        ?? r9 = 1;
        int i2 = i;
        int i3 = 0;
        boolean z = true;
        while (i2 < this.z) {
            byte[] bArr = this.w;
            byte b2 = bArr[i2];
            String str3 = str2;
            byte b3 = 117;
            byte b4 = 92;
            if (b2 == 92) {
                this.g = r9;
                int i4 = i2 + 1;
                byte b5 = bArr[i4];
                if (b5 == 117) {
                    i4 = i2 + 5;
                } else if (b5 == 120) {
                    i4 = i2 + 3;
                }
                i2 = i4 + r9;
                r17 = r9;
            } else {
                ?? r18 = r9;
                if (b2 < 0) {
                    switch ((b2 & Command.INFO_MAX_PACKET_SIZE) >> 4) {
                        case 12:
                        case 13:
                            i2 += 2;
                            break;
                        case 14:
                            i2 += 3;
                            break;
                        default:
                            if ((b2 >> 3) != -2) {
                                cg2.a("malformed input around byte ", i2);
                                return str3;
                            }
                            i2 += 4;
                            i3++;
                            break;
                            break;
                    }
                    z = false;
                } else {
                    if (b2 == b) {
                        if (this.g) {
                            char[] cArr = new char[i3];
                            int i5 = 0;
                            while (true) {
                                byte[] bArr2 = this.w;
                                byte b6 = bArr2[i];
                                if (b6 == b4) {
                                    int i6 = i + 1;
                                    byte bR = bArr2[i6];
                                    if (bR != 34 && bR != b4) {
                                        if (bR == 98) {
                                            bR = 8;
                                        } else if (bR == 102) {
                                            bR = 12;
                                        } else if (bR == 110) {
                                            bR = 10;
                                        } else if (bR == 114) {
                                            bR = Command.INFO_IS_TWS;
                                        } else if (bR == 120) {
                                            i6 = i + 3;
                                            bR = xf2.R(bArr2[i + 2], bArr2[i6]);
                                        } else if (bR == 116) {
                                            bR = 9;
                                        } else if (bR != b3) {
                                            bR = l(bR);
                                        } else {
                                            byte b7 = bArr2[i + 2];
                                            byte b8 = bArr2[i + 3];
                                            byte b9 = bArr2[i + 4];
                                            int i7 = i + 5;
                                            bR = xf2.S(b7, b8, b9, bArr2[i7]);
                                            i6 = i7;
                                        }
                                    }
                                    cArr[i5] = (char) bR;
                                    i = i6 + 1;
                                } else if (b6 == 34) {
                                    str = new String(cArr);
                                    i2 = i;
                                } else if (b6 < 0) {
                                    switch ((b6 & Command.INFO_MAX_PACKET_SIZE) >> 4) {
                                        case 12:
                                        case 13:
                                            int i8 = i + 1;
                                            i += 2;
                                            cArr[i5] = (char) ((bArr2[i8] & Command.COMMAND_GESTURE_DISABLED) | ((b6 & Command.INFO_BASS_ENGINE_VALUE) << 6));
                                            break;
                                        case 14:
                                            int i9 = i + 2;
                                            byte b10 = bArr2[i + 1];
                                            i += 3;
                                            cArr[i5] = (char) (((b10 & Command.COMMAND_GESTURE_DISABLED) << 6) | ((b6 & 15) << 12) | (bArr2[i9] & Command.COMMAND_GESTURE_DISABLED));
                                            break;
                                        default:
                                            if ((b6 >> 3) != -2) {
                                                cg2.a("malformed input around byte ", i);
                                                return str3;
                                            }
                                            byte b11 = bArr2[i + 1];
                                            int i10 = i + 3;
                                            byte b12 = bArr2[i + 2];
                                            i += 4;
                                            byte b13 = bArr2[i10];
                                            int i11 = (((b6 << 18) ^ (b11 << 12)) ^ (b12 << 6)) ^ (b13 ^ 3678080);
                                            if ((b11 & 192) != 128 || (b12 & 192) != 128 || (b13 & 192) != 128 || i11 < 65536 || i11 >= 1114112) {
                                                cg2.a("malformed input around byte ", i);
                                                return str3;
                                            }
                                            int i12 = i5 + 1;
                                            cArr[i5] = (char) ((i11 >>> 10) + 55232);
                                            cArr[i12] = (char) ((i11 & 1023) + 56320);
                                            i5 = i12;
                                            break;
                                            break;
                                    }
                                } else {
                                    cArr[i5] = (char) b6;
                                    i++;
                                }
                                i5++;
                                b3 = 117;
                                b4 = 92;
                            }
                        } else {
                            int i13 = this.c;
                            if (z) {
                                int i14 = i2 - i13;
                                if (i14 == r18) {
                                    strH0 = c55.g0((char) (bArr[i13] & Command.INFO_MAX_PACKET_SIZE));
                                } else if (i14 == 2) {
                                    strH0 = c55.h0((char) (bArr[i13] & Command.INFO_MAX_PACKET_SIZE), (char) (bArr[i13 + (r18 == true ? 1 : 0)] & Command.INFO_MAX_PACKET_SIZE));
                                } else if (md2.w != null) {
                                    char[] cArr2 = new char[i14];
                                    for (int i15 = 0; i15 < i14; i15++) {
                                        cArr2[i15] = (char) this.w[this.c + i15];
                                    }
                                    strH0 = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                } else {
                                    BiFunction biFunction = md2.x;
                                    if (biFunction != null) {
                                        strH0 = (String) biFunction.apply(Arrays.copyOfRange(bArr, i13, i2), md2.d);
                                    } else {
                                        str = new String(bArr, i13, i2 - i13, StandardCharsets.ISO_8859_1);
                                    }
                                }
                                str = strH0;
                            } else {
                                str = new String(bArr, i13, i2 - i13, StandardCharsets.UTF_8);
                            }
                        }
                        if ((this.a.p & xf2$d.TrimString.mask) != 0) {
                            str = str.trim();
                        }
                        int i16 = i2 + 1;
                        byte b14 = 26;
                        if (i16 != this.z) {
                            int i17 = i2 + 2;
                            byte b15 = this.w[i16];
                            while (b15 <= 32 && ((1 << b15) & 4294981376L) != 0) {
                                if (i17 == this.z) {
                                    i16 = i17;
                                } else {
                                    b15 = this.w[i17];
                                    i17++;
                                }
                            }
                            boolean z2 = b15 == 44;
                            this.e = z2;
                            if (!z2) {
                                b14 = b15;
                            } else if (i17 != this.z) {
                                int i18 = i17 + 1;
                                b15 = this.w[i17];
                                while (true) {
                                    i17 = i18;
                                    if (b15 <= 32 && ((1 << b15) & 4294981376L) != 0) {
                                        if (i17 != this.z) {
                                            i18 = i17 + 1;
                                            b15 = this.w[i17];
                                        }
                                    }
                                }
                                b14 = b15;
                            }
                            this.d = (char) b14;
                            this.c = i17;
                            return str;
                        }
                        this.d = JSONLexer.EOI;
                        this.e = false;
                        this.c = i16;
                        return str;
                    }
                    i2++;
                    z = z;
                }
                r17 = 1;
            }
            i3++;
            str2 = str3;
            r9 = r17;
            z = z;
        }
        String str4 = str2;
        he2.a("invalid escape character EOI");
        return str4;
    }

    /* JADX WARN: Code duplicated, block: B:94:0x0111 A[LOOP:1: B:89:0x0104->B:94:0x0111, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x00e2 -> B:78:0x00e4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x0113 -> B:96:0x0117). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:89:0x0104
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
            Method dump skipped, instruction units count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dg2.F1():boolean");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00f4 -> B:45:0x00e1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x0175 -> B:77:0x0163). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:79:0x0169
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
            Method dump skipped, instruction units count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dg2.H2():java.util.UUID");
    }

    /* JADX WARN: Code duplicated, block: B:162:0x0298  */
    /* JADX WARN: Code duplicated, block: B:177:0x02bc A[PHI: r6
  0x02bc: PHI (r6v6 double) = (r6v4 double), (r6v7 double) binds: [B:183:0x02cf, B:176:0x02ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:178:0x02bf A[PHI: r6
  0x02bf: PHI (r6v5 double) = (r6v4 double), (r6v7 double) binds: [B:183:0x02cf, B:176:0x02ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:179:0x02c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:182:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:187:0x02d5  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xf2
    public final double I1() {
        char c;
        char c2;
        byte b;
        Object[] objArr;
        int i;
        double dC;
        boolean z;
        boolean z2;
        char c3;
        int i2;
        boolean z3;
        double[] dArr;
        double d;
        this.h = false;
        byte[] bArr = this.w;
        char c4 = this.d;
        byte b2 = 1;
        if (c4 == '\"' || c4 == '\'') {
            int i3 = this.c;
            int i4 = i3 + 1;
            this.c = i4;
            c = (char) bArr[i3];
            this.d = c;
            if (c == c4) {
                if (i4 == this.z) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i3 + 2;
                    this.d = (char) bArr[i4];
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
            this.d = (char) bArr[i5];
        } else {
            this.j = false;
            if (c == '+') {
                this.c = i5 + 1;
                this.d = (char) bArr[i5];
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
            if (i6 == this.z) {
                this.d = JSONLexer.EOI;
                this.c = i6 + b;
                c2 = 26;
                break;
            }
            this.c = i6 + 1;
            this.d = (char) bArr[i6];
            b2 = b;
        }
        this.m = (byte) 0;
        if (c2 == '.') {
            this.k = (byte) 2;
            int i7 = this.c;
            this.c = i7 + 1;
            this.d = (char) bArr[i7];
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
                if (i8 == this.z) {
                    this.d = JSONLexer.EOI;
                    this.c = i8 + b;
                    c2 = 26;
                    break;
                }
                this.c = i8 + 1;
                this.d = (char) bArr[i8];
            }
        }
        boolean z4 = b;
        long j4 = j;
        if (c2 == 'e' || c2 == 'E') {
            int i9 = this.c;
            int i10 = i9 + 1;
            this.c = i10;
            char c5 = (char) bArr[i9];
            this.d = c5;
            if (c5 == '-') {
                this.c = i9 + 2;
                this.d = (char) bArr[i10];
                objArr = z4 ? 1 : 0;
            } else {
                if (c5 == '+') {
                    this.c = i9 + 2;
                    this.d = (char) bArr[i10];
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
                if (i11 == this.z) {
                    this.d = JSONLexer.EOI;
                    this.c = i11 + 1;
                    c2 = 26;
                    break;
                }
                this.c = i11 + 1;
                this.d = (char) bArr[i11];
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
            dC = 0.0d;
            z = false;
        } else if (c2 == 'n') {
            int i13 = i12 + 1;
            this.c = i13;
            if (bArr[i12] == 117) {
                int i14 = i12 + 2;
                this.c = i14;
                if (bArr[i13] == 108) {
                    int i15 = i12 + 3;
                    this.c = i15;
                    if (bArr[i14] == 108) {
                        if ((this.a.p & xf2$d.ErrorOnNullForPrimitives.mask) != 0) {
                            he2.a(s0("long value not support input null"));
                            return 0.0d;
                        }
                        this.h = z4;
                        if (i15 == this.z) {
                            this.d = JSONLexer.EOI;
                            this.c = i12 + 4;
                        } else {
                            this.c = i12 + 4;
                            this.d = (char) bArr[i15];
                        }
                        dC = 0.0d;
                        z = true;
                    }
                }
            }
            dC = 0.0d;
            z = false;
        } else {
            if (c2 == 't') {
                int i16 = i12 + 1;
                this.c = i16;
                if (bArr[i12] == 114) {
                    int i17 = i12 + 2;
                    this.c = i17;
                    if (bArr[i16] == 117) {
                        int i18 = i12 + 3;
                        this.c = i18;
                        if (bArr[i17] == 101) {
                            if (i18 == this.z) {
                                this.d = JSONLexer.EOI;
                                this.c = i12 + 4;
                            } else {
                                this.c = i12 + 4;
                                this.d = (char) bArr[i18];
                            }
                            dC = 1.0d;
                            z = true;
                        }
                    }
                }
            } else if (c2 == 'f') {
                int i19 = i12 + 1;
                this.c = i19;
                if (bArr[i12] == 97) {
                    int i20 = i12 + 2;
                    this.c = i20;
                    if (bArr[i19] == 108) {
                        int i21 = i12 + 3;
                        this.c = i21;
                        if (bArr[i20] == 115) {
                            int i22 = i12 + 4;
                            this.c = i22;
                            if (bArr[i21] == 101) {
                                if (i22 == this.z) {
                                    this.d = JSONLexer.EOI;
                                    this.c = i12 + 5;
                                } else {
                                    this.c = i12 + 5;
                                    this.d = (char) bArr[i22];
                                }
                                dC = 0.0d;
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
                dC = 0.0d;
                z = true;
            }
            dC = 0.0d;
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
            if (i25 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                this.c = i25 + 1;
                this.d = (char) bArr[i25];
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
                        dC = d2;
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
                                        dC = -d;
                                    } else {
                                        dC = d;
                                    }
                                } else if (i26 < 0) {
                                    dArr = ce2.w;
                                    if (i26 > (-dArr.length)) {
                                        d = d3 * dArr[-i26];
                                        if (this.j) {
                                            dC = -d;
                                        } else {
                                            dC = d;
                                        }
                                    }
                                    if (z3 && i26 > -128 && i26 < 128) {
                                        dC = c55.e(this.j ? -1 : 1, j4, i26);
                                    }
                                }
                            } else if (i26 < 0) {
                                dArr = ce2.w;
                                if (i26 > (-dArr.length)) {
                                    d = d3 * dArr[-i26];
                                    if (this.j) {
                                        dC = -d;
                                    } else {
                                        dC = d;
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
                    dC = 0.0d;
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
                    dC = Double.parseDouble(strE2);
                    z2 = true;
                } catch (NumberFormatException e) {
                    od2.a(r0(), e);
                    return 0.0d;
                }
            } else {
                z2 = true;
                dC = c55.C(bArr, i2 - 1, i24);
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
                if (i27 >= this.z) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i27 + 1;
                    this.d = (char) bArr[i27];
                }
            }
        }
        while (true) {
            c3 = this.d;
            if (c3 > ' ' || ((1 << c3) & 4294981376L) == 0) {
                break;
            }
            int i28 = this.c;
            if (i28 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                this.c = i28 + 1;
                this.d = (char) bArr[i28];
            }
        }
        boolean z5 = c3 == ',' ? z2 : false;
        this.e = z5;
        if (z5) {
            int i29 = this.c;
            if (i29 >= this.z) {
                this.d = JSONLexer.EOI;
                return dC;
            }
            this.c = i29 + 1;
            this.d = (char) bArr[i29];
            while (true) {
                char c7 = this.d;
                if (c7 > ' ' || ((1 << c7) & 4294981376L) == 0) {
                    break;
                }
                int i30 = this.c;
                if (i30 >= this.z) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i30 + 1;
                    this.d = (char) bArr[i30];
                }
            }
        }
        return dC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v14, types: [int] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r7v6, types: [int] */
    @Override // defpackage.xf2
    public long I2() {
        long j;
        char cS;
        long j2;
        long j3;
        byte b = this.d;
        long j4 = 0;
        byte b2 = 34;
        if (b != 34 && b != 39) {
            he2.a(s0("illegal character " + this.d));
            return 0L;
        }
        ?? r5 = 1;
        ?? r6 = 1;
        this.D = true;
        this.f = false;
        int i = this.c;
        this.A = i;
        long j5 = 0;
        int i2 = 0;
        while (true) {
            if (i < this.z) {
                byte[] bArr = this.w;
                j = j4;
                byte bS = bArr[i];
                if (bS != b) {
                    if (bS == 92) {
                        this.f = true;
                        int i3 = i + 1;
                        byte b3 = bArr[i3];
                        if (b3 == 117) {
                            byte b4 = bArr[i + 2];
                            byte b5 = bArr[i + 3];
                            byte b6 = bArr[i + 4];
                            i += 5;
                            bS = xf2.S(b4, b5, b6, bArr[i]);
                        } else if (b3 != 120) {
                            i = i3;
                            bS = l(b3);
                        } else {
                            byte b7 = bArr[i + 2];
                            i += 3;
                            bS = xf2.R(b7, bArr[i]);
                        }
                    } else if (bS == -61 || bS == -62) {
                        i++;
                        bS = (char) (((bS & Command.INFO_BASS_ENGINE_VALUE) << 6) | (bArr[i] & Command.COMMAND_GESTURE_DISABLED));
                    }
                    if (bS > 255 || bS < 0 || i2 >= 8 || (i2 == 0 && bS == 0)) {
                        i = this.A;
                    } else {
                        switch (i2) {
                            case 0:
                                j5 = bS;
                                continue;
                                i++;
                                i2++;
                                j4 = j;
                                break;
                            case 1:
                                j2 = bS << 8;
                                j3 = 255;
                                break;
                            case 2:
                                j2 = bS << Command.INFO_FW_CHECKSUM;
                                j3 = 65535;
                                break;
                            case 3:
                                j2 = bS << 24;
                                j3 = 16777215;
                                break;
                            case 4:
                                j2 = ((long) bS) << 32;
                                j3 = 4294967295L;
                                break;
                            case 5:
                                j2 = ((long) bS) << 40;
                                j3 = 1099511627775L;
                                break;
                            case 6:
                                j2 = ((long) bS) << 48;
                                j3 = 281474976710655L;
                                break;
                            case 7:
                                j2 = ((long) bS) << 56;
                                j3 = 72057594037927935L;
                                break;
                            default:
                                continue;
                                i++;
                                i2++;
                                j4 = j;
                                break;
                        }
                        j5 = (j5 & j3) + j2;
                        i++;
                        i2++;
                        j4 = j;
                    }
                } else if (i2 == 0) {
                    i = this.A;
                } else {
                    this.C = i2;
                    this.B = i;
                    i++;
                }
                j5 = j;
            } else {
                j = j4;
            }
        }
        if (j5 == j) {
            j5 = -3750763034362895579L;
            int i4 = 0;
            while (true) {
                byte[] bArr2 = this.w;
                byte b8 = bArr2[i];
                if (b8 == 92) {
                    this.f = r6;
                    int i5 = i + 1;
                    byte b9 = bArr2[i5];
                    if (b9 == 117) {
                        byte b10 = bArr2[i + 2];
                        byte b11 = bArr2[i + 3];
                        byte b12 = bArr2[i + 4];
                        int i6 = i + 5;
                        cS = xf2.S(b10, b11, b12, bArr2[i6]);
                        i5 = i6;
                    } else if (b9 != 120) {
                        cS = l(b9);
                    } else {
                        int i7 = i + 3;
                        cS = xf2.R(bArr2[i + 2], bArr2[i7]);
                        i5 = i7;
                    }
                    int i8 = i5 + (r6 == true ? 1 : 0);
                    r6 = r6 == true ? 1 : 0;
                    j5 = (((long) cS) ^ j5) * 1099511628211L;
                    i = i8;
                } else if (b8 == b2) {
                    this.C = i4;
                    this.B = i;
                    i += r6 == true ? 1 : 0;
                    r5 = r6;
                } else {
                    if (b8 < 0) {
                        switch ((b8 & Command.INFO_MAX_PACKET_SIZE) >> 4) {
                            case 12:
                            case 13:
                                byte b13 = bArr2[i + 1];
                                if ((b13 & 192) != 128) {
                                    cg2.a("malformed input around byte ", i);
                                    return j;
                                }
                                b8 = (char) ((b13 & Command.COMMAND_GESTURE_DISABLED) | ((b8 & Command.INFO_BASS_ENGINE_VALUE) << 6));
                                i += 2;
                                this.D = false;
                                break;
                                break;
                            case 14:
                                byte b14 = bArr2[i + 1];
                                byte b15 = bArr2[i + 2];
                                if ((b14 & 192) != 128 || (b15 & 192) != 128) {
                                    cg2.a("malformed input around byte ", i);
                                    return j;
                                }
                                b8 = (char) ((b15 & Command.COMMAND_GESTURE_DISABLED) | ((b8 & 15) << 12) | ((b14 & Command.COMMAND_GESTURE_DISABLED) << 6));
                                i += 3;
                                this.D = false;
                                break;
                                break;
                            default:
                                if ((b8 >> 3) != -2) {
                                    cg2.a("malformed input around byte ", i);
                                    return j;
                                }
                                byte b16 = bArr2[i + 1];
                                int i9 = i + 3;
                                byte b17 = bArr2[i + 2];
                                i += 4;
                                byte b18 = bArr2[i9];
                                int i10 = (((b8 << 18) ^ (b16 << 12)) ^ (b17 << 6)) ^ (b18 ^ 3678080);
                                if ((b16 & 192) != 128 || (b17 & 192) != 128 || (b18 & 192) != 128 || i10 < 65536 || i10 >= 1114112) {
                                    cg2.a("malformed input around byte ", i);
                                    return j;
                                }
                                r6 = r6 == true ? 1 : 0;
                                i4++;
                                j5 = (((long) ((char) ((i10 & 1023) + 56320))) ^ ((((long) ((char) ((i10 >>> 10) + 55232))) ^ j5) * 1099511628211L)) * 1099511628211L;
                                continue;
                                break;
                        }
                    } else {
                        i++;
                    }
                    j5 = (((long) b8) ^ j5) * 1099511628211L;
                }
                i4 += r6;
                r6 = r6;
                b2 = 34;
            }
        }
        byte b19 = i == this.z ? (byte) 26 : this.w[i];
        while (b19 <= 32 && ((1 << b19) & 4294981376L) != j) {
            i++;
            b19 = this.w[i];
        }
        ?? r7 = b19 == 44 ? r5 : 0;
        this.e = r7;
        if (r7 != 0) {
            i++;
            byte b20 = i != this.z ? this.w[i] : (byte) 26;
            while (b20 <= 32 && ((1 << b20) & 4294981376L) != j) {
                i++;
                b20 = this.w[i];
            }
            b19 = b20;
        }
        this.c = i + r5;
        this.d = (char) b19;
        return j5;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x056c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0572  */
    /* JADX WARN: Code duplicated, block: B:106:0x057b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0586  */
    /* JADX WARN: Code duplicated, block: B:110:0x058a  */
    /* JADX WARN: Code duplicated, block: B:112:0x058f A[LOOP:4: B:111:0x058d->B:112:0x058f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:117:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:119:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:123:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:125:0x05cd A[LOOP:5: B:124:0x05cb->B:125:0x05cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:130:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:132:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:134:0x060d  */
    /* JADX WARN: Code duplicated, block: B:138:0x061f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0622  */
    /* JADX WARN: Code duplicated, block: B:142:0x0628  */
    /* JADX WARN: Code duplicated, block: B:144:0x062d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00db  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:69:0x0174  */
    /* JADX WARN: Code duplicated, block: B:70:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:71:0x025b  */
    /* JADX WARN: Code duplicated, block: B:72:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x0320  */
    /* JADX WARN: Code duplicated, block: B:74:0x0377  */
    /* JADX WARN: Code duplicated, block: B:75:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x0413  */
    /* JADX WARN: Code duplicated, block: B:79:0x045e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0499  */
    /* JADX WARN: Code duplicated, block: B:81:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:82:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:84:0x050f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0527  */
    /* JADX WARN: Code duplicated, block: B:89:0x052b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0536  */
    /* JADX WARN: Code duplicated, block: B:93:0x053a  */
    /* JADX WARN: Code duplicated, block: B:95:0x053f A[LOOP:3: B:94:0x053d->B:95:0x053f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x0558  */
    @Override // defpackage.xf2
    public String J1() {
        int i;
        int i2;
        int i3;
        boolean z;
        Charset charset;
        long j;
        int i4;
        byte b;
        long j2;
        long j3;
        byte b2;
        long j4;
        long j5;
        long j6;
        long j7;
        byte b3;
        BiFunction biFunction;
        char[] cArr;
        int i5;
        int length;
        ce2$d ce2_d;
        String str;
        char[] cArr2;
        int i6;
        int length2;
        ce2$c ce2_c;
        String str2;
        char[] cArr3;
        int i7;
        int i8;
        char c = this.d;
        if (c != '\"' && c != '\'') {
            if ((this.a.p & xf2$d.AllowUnQuotedFieldNames.mask) == 0 || !xf2.x0(c)) {
                return null;
            }
            return M1();
        }
        this.D = true;
        this.f = false;
        int i9 = this.c;
        this.A = i9;
        int i10 = 0;
        while (i9 < this.z) {
            byte[] bArr = this.w;
            byte b4 = bArr[i9];
            if (b4 == 92) {
                this.f = true;
                int i11 = i9 + 1;
                byte b5 = bArr[i11];
                if (b5 == 117) {
                    i11 = i9 + 5;
                } else if (b5 == 120) {
                    i11 = i9 + 3;
                }
                i9 = i11 + 1;
            } else {
                if (b4 == c) {
                    this.C = i10;
                    this.B = i9;
                    int i12 = i9 + 1;
                    byte b6 = bArr[i12];
                    while (true) {
                        i8 = b6 & Command.INFO_MAX_PACKET_SIZE;
                        if (i8 <= 32 && ((1 << i8) & 4294981376L) != 0) {
                            i12++;
                            b6 = this.w[i12];
                        }
                    }
                    if (i8 != 58) {
                        cg2.a("syntax error : ", i12);
                        return null;
                    }
                    i9 = i12 + 1;
                    byte b7 = i9 == this.z ? (byte) 26 : this.w[i9];
                    while (b7 <= 32 && ((1 << b7) & 4294981376L) != 0) {
                        i9++;
                        b7 = this.w[i9];
                    }
                    this.c = i9 + 1;
                    this.d = (char) b7;
                    i = this.B;
                    i2 = this.A;
                    if (i >= i2) {
                        cg2.a("syntax error : ", i9);
                        return null;
                    }
                    i3 = i - i2;
                    if (!this.f) {
                        return c0();
                    }
                    z = this.D;
                    if (z) {
                        switch (i3) {
                            case 1:
                                return c55.g0((char) (this.w[i2] & Command.INFO_MAX_PACKET_SIZE));
                            case 2:
                                byte[] bArr2 = this.w;
                                return c55.h0((char) (bArr2[i2] & Command.INFO_MAX_PACKET_SIZE), (char) (bArr2[i2 + 1] & Command.INFO_MAX_PACKET_SIZE));
                            case 3:
                                j = -1;
                                byte[] bArr3 = this.w;
                                i4 = (bArr3[i2 + 2] << Command.INFO_FW_CHECKSUM) + (bArr3[i2 + 1] << 8);
                                b = bArr3[i2];
                                j2 = i4 + b;
                                j4 = j2;
                                j5 = j;
                                if (j4 != j) {
                                    if (j5 != j) {
                                        ce2$c[] ce2_cArr = ce2.m;
                                        length2 = ((int) j5) & (ce2_cArr.length - 1);
                                        ce2_c = ce2_cArr[length2];
                                        if (ce2_c == null) {
                                            if (md2.w != null) {
                                                cArr3 = new char[i3];
                                                for (i7 = 0; i7 < i3; i7++) {
                                                    cArr3[i7] = (char) this.w[this.A + i7];
                                                }
                                                str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                            } else {
                                                str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.m[length2] = new ce2$c(str2, j4, j5);
                                            return str2;
                                        }
                                        if (ce2_c.b == j4 && ce2_c.c == j5) {
                                            return ce2_c.a;
                                        }
                                    } else {
                                        ce2$d[] ce2_dArr = ce2.l;
                                        length = ((int) j4) & (ce2_dArr.length - 1);
                                        ce2_d = ce2_dArr[length];
                                        if (ce2_d == null) {
                                            if (md2.w != null) {
                                                cArr2 = new char[i3];
                                                for (i6 = 0; i6 < i3; i6++) {
                                                    cArr2[i6] = (char) this.w[this.A + i6];
                                                }
                                                str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                            } else {
                                                str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.l[length] = new ce2$d(str, j4);
                                            return str;
                                        }
                                        if (ce2_d.b == j4) {
                                            return ce2_d.a;
                                        }
                                    }
                                }
                                if (md2.w != null) {
                                    cArr = new char[i3];
                                    for (i5 = 0; i5 < i3; i5++) {
                                        cArr[i5] = (char) this.w[this.A + i5];
                                    }
                                    return (String) md2.w.apply(cArr, Boolean.TRUE);
                                }
                                biFunction = md2.x;
                                if (biFunction != null) {
                                    return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                                }
                                break;
                            case 4:
                                j = -1;
                                byte[] bArr4 = this.w;
                                i4 = (bArr4[i2 + 3] << 24) + (bArr4[i2 + 2] << Command.INFO_FW_CHECKSUM) + (bArr4[i2 + 1] << 8);
                                b = bArr4[i2];
                                j2 = i4 + b;
                                j4 = j2;
                                j5 = j;
                                if (j4 != j) {
                                    if (j5 != j) {
                                        ce2$c[] ce2_cArr2 = ce2.m;
                                        length2 = ((int) j5) & (ce2_cArr2.length - 1);
                                        ce2_c = ce2_cArr2[length2];
                                        if (ce2_c == null) {
                                            if (md2.w != null) {
                                                cArr3 = new char[i3];
                                                while (i7 < i3) {
                                                    cArr3[i7] = (char) this.w[this.A + i7];
                                                }
                                                str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                            } else {
                                                str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.m[length2] = new ce2$c(str2, j4, j5);
                                            return str2;
                                        }
                                        if (ce2_c.b == j4) {
                                            return ce2_c.a;
                                        }
                                    } else {
                                        ce2$d[] ce2_dArr2 = ce2.l;
                                        length = ((int) j4) & (ce2_dArr2.length - 1);
                                        ce2_d = ce2_dArr2[length];
                                        if (ce2_d == null) {
                                            if (md2.w != null) {
                                                cArr2 = new char[i3];
                                                while (i6 < i3) {
                                                    cArr2[i6] = (char) this.w[this.A + i6];
                                                }
                                                str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                            } else {
                                                str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.l[length] = new ce2$d(str, j4);
                                            return str;
                                        }
                                        if (ce2_d.b == j4) {
                                            return ce2_d.a;
                                        }
                                    }
                                }
                                if (md2.w != null) {
                                    cArr = new char[i3];
                                    while (i5 < i3) {
                                        cArr[i5] = (char) this.w[this.A + i5];
                                    }
                                    return (String) md2.w.apply(cArr, Boolean.TRUE);
                                }
                                biFunction = md2.x;
                                if (biFunction != null) {
                                    return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                                }
                                break;
                            case 5:
                                j = -1;
                                byte[] bArr5 = this.w;
                                j3 = (((long) bArr5[i2 + 4]) << 32) + (((long) bArr5[i2 + 3]) << 24) + (((long) bArr5[i2 + 2]) << 16) + (((long) bArr5[i2 + 1]) << 8);
                                b2 = bArr5[i2];
                                j2 = j3 + ((long) b2);
                                j4 = j2;
                                j5 = j;
                                if (j4 != j) {
                                    if (j5 != j) {
                                        ce2$c[] ce2_cArr3 = ce2.m;
                                        length2 = ((int) j5) & (ce2_cArr3.length - 1);
                                        ce2_c = ce2_cArr3[length2];
                                        if (ce2_c == null) {
                                            if (md2.w != null) {
                                                cArr3 = new char[i3];
                                                while (i7 < i3) {
                                                    cArr3[i7] = (char) this.w[this.A + i7];
                                                }
                                                str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                            } else {
                                                str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.m[length2] = new ce2$c(str2, j4, j5);
                                            return str2;
                                        }
                                        if (ce2_c.b == j4) {
                                            return ce2_c.a;
                                        }
                                    } else {
                                        ce2$d[] ce2_dArr3 = ce2.l;
                                        length = ((int) j4) & (ce2_dArr3.length - 1);
                                        ce2_d = ce2_dArr3[length];
                                        if (ce2_d == null) {
                                            if (md2.w != null) {
                                                cArr2 = new char[i3];
                                                while (i6 < i3) {
                                                    cArr2[i6] = (char) this.w[this.A + i6];
                                                }
                                                str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                            } else {
                                                str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.l[length] = new ce2$d(str, j4);
                                            return str;
                                        }
                                        if (ce2_d.b == j4) {
                                            return ce2_d.a;
                                        }
                                    }
                                }
                                if (md2.w != null) {
                                    cArr = new char[i3];
                                    while (i5 < i3) {
                                        cArr[i5] = (char) this.w[this.A + i5];
                                    }
                                    return (String) md2.w.apply(cArr, Boolean.TRUE);
                                }
                                biFunction = md2.x;
                                if (biFunction != null) {
                                    return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                                }
                                break;
                            case 6:
                                j = -1;
                                byte[] bArr6 = this.w;
                                j3 = (((long) bArr6[i2 + 5]) << 40) + (((long) bArr6[i2 + 4]) << 32) + (((long) bArr6[i2 + 3]) << 24) + (((long) bArr6[i2 + 2]) << 16) + (((long) bArr6[i2 + 1]) << 8);
                                b2 = bArr6[i2];
                                j2 = j3 + ((long) b2);
                                j4 = j2;
                                j5 = j;
                                if (j4 != j) {
                                    if (j5 != j) {
                                        ce2$c[] ce2_cArr4 = ce2.m;
                                        length2 = ((int) j5) & (ce2_cArr4.length - 1);
                                        ce2_c = ce2_cArr4[length2];
                                        if (ce2_c == null) {
                                            if (md2.w != null) {
                                                cArr3 = new char[i3];
                                                while (i7 < i3) {
                                                    cArr3[i7] = (char) this.w[this.A + i7];
                                                }
                                                str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                            } else {
                                                str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.m[length2] = new ce2$c(str2, j4, j5);
                                            return str2;
                                        }
                                        if (ce2_c.b == j4) {
                                            return ce2_c.a;
                                        }
                                    } else {
                                        ce2$d[] ce2_dArr4 = ce2.l;
                                        length = ((int) j4) & (ce2_dArr4.length - 1);
                                        ce2_d = ce2_dArr4[length];
                                        if (ce2_d == null) {
                                            if (md2.w != null) {
                                                cArr2 = new char[i3];
                                                while (i6 < i3) {
                                                    cArr2[i6] = (char) this.w[this.A + i6];
                                                }
                                                str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                            } else {
                                                str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.l[length] = new ce2$d(str, j4);
                                            return str;
                                        }
                                        if (ce2_d.b == j4) {
                                            return ce2_d.a;
                                        }
                                    }
                                }
                                if (md2.w != null) {
                                    cArr = new char[i3];
                                    while (i5 < i3) {
                                        cArr[i5] = (char) this.w[this.A + i5];
                                    }
                                    return (String) md2.w.apply(cArr, Boolean.TRUE);
                                }
                                biFunction = md2.x;
                                if (biFunction != null) {
                                    return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                                }
                                break;
                            case 7:
                                j = -1;
                                byte[] bArr7 = this.w;
                                j3 = (((long) bArr7[i2 + 6]) << 48) + (((long) bArr7[i2 + 5]) << 40) + (((long) bArr7[i2 + 4]) << 32) + (((long) bArr7[i2 + 3]) << 24) + (((long) bArr7[i2 + 2]) << 16) + (((long) bArr7[i2 + 1]) << 8);
                                b2 = bArr7[i2];
                                j2 = j3 + ((long) b2);
                                j4 = j2;
                                j5 = j;
                                if (j4 != j) {
                                    if (j5 != j) {
                                        ce2$c[] ce2_cArr5 = ce2.m;
                                        length2 = ((int) j5) & (ce2_cArr5.length - 1);
                                        ce2_c = ce2_cArr5[length2];
                                        if (ce2_c == null) {
                                            if (md2.w != null) {
                                                cArr3 = new char[i3];
                                                while (i7 < i3) {
                                                    cArr3[i7] = (char) this.w[this.A + i7];
                                                }
                                                str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                            } else {
                                                str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.m[length2] = new ce2$c(str2, j4, j5);
                                            return str2;
                                        }
                                        if (ce2_c.b == j4) {
                                            return ce2_c.a;
                                        }
                                    } else {
                                        ce2$d[] ce2_dArr5 = ce2.l;
                                        length = ((int) j4) & (ce2_dArr5.length - 1);
                                        ce2_d = ce2_dArr5[length];
                                        if (ce2_d == null) {
                                            if (md2.w != null) {
                                                cArr2 = new char[i3];
                                                while (i6 < i3) {
                                                    cArr2[i6] = (char) this.w[this.A + i6];
                                                }
                                                str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                            } else {
                                                str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.l[length] = new ce2$d(str, j4);
                                            return str;
                                        }
                                        if (ce2_d.b == j4) {
                                            return ce2_d.a;
                                        }
                                    }
                                }
                                if (md2.w != null) {
                                    cArr = new char[i3];
                                    while (i5 < i3) {
                                        cArr[i5] = (char) this.w[this.A + i5];
                                    }
                                    return (String) md2.w.apply(cArr, Boolean.TRUE);
                                }
                                biFunction = md2.x;
                                if (biFunction != null) {
                                    return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                                }
                                break;
                            case 8:
                                j = -1;
                                byte[] bArr8 = this.w;
                                j3 = (((long) bArr8[i2 + 7]) << 56) + (((long) bArr8[i2 + 6]) << 48) + (((long) bArr8[i2 + 5]) << 40) + (((long) bArr8[i2 + 4]) << 32) + (((long) bArr8[i2 + 3]) << 24) + (((long) bArr8[i2 + 2]) << 16) + (((long) bArr8[i2 + 1]) << 8);
                                b2 = bArr8[i2];
                                j2 = j3 + ((long) b2);
                                j4 = j2;
                                j5 = j;
                                if (j4 != j) {
                                    if (j5 != j) {
                                        ce2$c[] ce2_cArr6 = ce2.m;
                                        length2 = ((int) j5) & (ce2_cArr6.length - 1);
                                        ce2_c = ce2_cArr6[length2];
                                        if (ce2_c == null) {
                                            if (md2.w != null) {
                                                cArr3 = new char[i3];
                                                while (i7 < i3) {
                                                    cArr3[i7] = (char) this.w[this.A + i7];
                                                }
                                                str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                            } else {
                                                str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.m[length2] = new ce2$c(str2, j4, j5);
                                            return str2;
                                        }
                                        if (ce2_c.b == j4) {
                                            return ce2_c.a;
                                        }
                                    } else {
                                        ce2$d[] ce2_dArr6 = ce2.l;
                                        length = ((int) j4) & (ce2_dArr6.length - 1);
                                        ce2_d = ce2_dArr6[length];
                                        if (ce2_d == null) {
                                            if (md2.w != null) {
                                                cArr2 = new char[i3];
                                                while (i6 < i3) {
                                                    cArr2[i6] = (char) this.w[this.A + i6];
                                                }
                                                str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                            } else {
                                                str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.l[length] = new ce2$d(str, j4);
                                            return str;
                                        }
                                        if (ce2_d.b == j4) {
                                            return ce2_d.a;
                                        }
                                    }
                                }
                                if (md2.w != null) {
                                    cArr = new char[i3];
                                    while (i5 < i3) {
                                        cArr[i5] = (char) this.w[this.A + i5];
                                    }
                                    return (String) md2.w.apply(cArr, Boolean.TRUE);
                                }
                                biFunction = md2.x;
                                if (biFunction != null) {
                                    return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                                }
                                break;
                            case 9:
                                j = -1;
                                byte[] bArr9 = this.w;
                                j6 = bArr9[i2];
                                j7 = (((long) bArr9[i2 + 8]) << 56) + (((long) bArr9[i2 + 7]) << 48) + (((long) bArr9[i2 + 6]) << 40) + (((long) bArr9[i2 + 5]) << 32) + (((long) bArr9[i2 + 4]) << 24) + (((long) bArr9[i2 + 3]) << 16) + (((long) bArr9[i2 + 2]) << 8);
                                b3 = bArr9[i2 + 1];
                                j4 = j6;
                                j5 = j7 + ((long) b3);
                                if (j4 != j) {
                                    if (j5 != j) {
                                        ce2$c[] ce2_cArr7 = ce2.m;
                                        length2 = ((int) j5) & (ce2_cArr7.length - 1);
                                        ce2_c = ce2_cArr7[length2];
                                        if (ce2_c == null) {
                                            if (md2.w != null) {
                                                cArr3 = new char[i3];
                                                while (i7 < i3) {
                                                    cArr3[i7] = (char) this.w[this.A + i7];
                                                }
                                                str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                            } else {
                                                str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.m[length2] = new ce2$c(str2, j4, j5);
                                            return str2;
                                        }
                                        if (ce2_c.b == j4) {
                                            return ce2_c.a;
                                        }
                                    } else {
                                        ce2$d[] ce2_dArr7 = ce2.l;
                                        length = ((int) j4) & (ce2_dArr7.length - 1);
                                        ce2_d = ce2_dArr7[length];
                                        if (ce2_d == null) {
                                            if (md2.w != null) {
                                                cArr2 = new char[i3];
                                                while (i6 < i3) {
                                                    cArr2[i6] = (char) this.w[this.A + i6];
                                                }
                                                str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                            } else {
                                                str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.l[length] = new ce2$d(str, j4);
                                            return str;
                                        }
                                        if (ce2_d.b == j4) {
                                            return ce2_d.a;
                                        }
                                    }
                                }
                                if (md2.w != null) {
                                    cArr = new char[i3];
                                    while (i5 < i3) {
                                        cArr[i5] = (char) this.w[this.A + i5];
                                    }
                                    return (String) md2.w.apply(cArr, Boolean.TRUE);
                                }
                                biFunction = md2.x;
                                if (biFunction != null) {
                                    return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                                }
                                break;
                            case 10:
                                j = -1;
                                byte[] bArr10 = this.w;
                                j6 = (bArr10[i2 + 1] << 8) + bArr10[i2];
                                j7 = (((long) bArr10[i2 + 9]) << 56) + (((long) bArr10[i2 + 8]) << 48) + (((long) bArr10[i2 + 7]) << 40) + (((long) bArr10[i2 + 6]) << 32) + (((long) bArr10[i2 + 5]) << 24) + (((long) bArr10[i2 + 4]) << 16) + (((long) bArr10[i2 + 3]) << 8);
                                b3 = bArr10[i2 + 2];
                                j4 = j6;
                                j5 = j7 + ((long) b3);
                                if (j4 != j) {
                                    if (j5 != j) {
                                        ce2$c[] ce2_cArr8 = ce2.m;
                                        length2 = ((int) j5) & (ce2_cArr8.length - 1);
                                        ce2_c = ce2_cArr8[length2];
                                        if (ce2_c == null) {
                                            if (md2.w != null) {
                                                cArr3 = new char[i3];
                                                while (i7 < i3) {
                                                    cArr3[i7] = (char) this.w[this.A + i7];
                                                }
                                                str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                            } else {
                                                str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.m[length2] = new ce2$c(str2, j4, j5);
                                            return str2;
                                        }
                                        if (ce2_c.b == j4) {
                                            return ce2_c.a;
                                        }
                                    } else {
                                        ce2$d[] ce2_dArr8 = ce2.l;
                                        length = ((int) j4) & (ce2_dArr8.length - 1);
                                        ce2_d = ce2_dArr8[length];
                                        if (ce2_d == null) {
                                            if (md2.w != null) {
                                                cArr2 = new char[i3];
                                                while (i6 < i3) {
                                                    cArr2[i6] = (char) this.w[this.A + i6];
                                                }
                                                str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                            } else {
                                                str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.l[length] = new ce2$d(str, j4);
                                            return str;
                                        }
                                        if (ce2_d.b == j4) {
                                            return ce2_d.a;
                                        }
                                    }
                                }
                                if (md2.w != null) {
                                    cArr = new char[i3];
                                    while (i5 < i3) {
                                        cArr[i5] = (char) this.w[this.A + i5];
                                    }
                                    return (String) md2.w.apply(cArr, Boolean.TRUE);
                                }
                                biFunction = md2.x;
                                if (biFunction != null) {
                                    return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                                }
                                break;
                            case 11:
                                j = -1;
                                byte[] bArr11 = this.w;
                                j6 = (bArr11[i2 + 2] << Command.INFO_FW_CHECKSUM) + (bArr11[i2 + 1] << 8) + bArr11[i2];
                                j7 = (((long) bArr11[i2 + 10]) << 56) + (((long) bArr11[i2 + 9]) << 48) + (((long) bArr11[i2 + 8]) << 40) + (((long) bArr11[i2 + 7]) << 32) + (((long) bArr11[i2 + 6]) << 24) + (((long) bArr11[i2 + 5]) << 16) + (((long) bArr11[i2 + 4]) << 8);
                                b3 = bArr11[i2 + 3];
                                j4 = j6;
                                j5 = j7 + ((long) b3);
                                if (j4 != j) {
                                    if (j5 != j) {
                                        ce2$c[] ce2_cArr9 = ce2.m;
                                        length2 = ((int) j5) & (ce2_cArr9.length - 1);
                                        ce2_c = ce2_cArr9[length2];
                                        if (ce2_c == null) {
                                            if (md2.w != null) {
                                                cArr3 = new char[i3];
                                                while (i7 < i3) {
                                                    cArr3[i7] = (char) this.w[this.A + i7];
                                                }
                                                str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                            } else {
                                                str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.m[length2] = new ce2$c(str2, j4, j5);
                                            return str2;
                                        }
                                        if (ce2_c.b == j4) {
                                            return ce2_c.a;
                                        }
                                    } else {
                                        ce2$d[] ce2_dArr9 = ce2.l;
                                        length = ((int) j4) & (ce2_dArr9.length - 1);
                                        ce2_d = ce2_dArr9[length];
                                        if (ce2_d == null) {
                                            if (md2.w != null) {
                                                cArr2 = new char[i3];
                                                while (i6 < i3) {
                                                    cArr2[i6] = (char) this.w[this.A + i6];
                                                }
                                                str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                            } else {
                                                str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.l[length] = new ce2$d(str, j4);
                                            return str;
                                        }
                                        if (ce2_d.b == j4) {
                                            return ce2_d.a;
                                        }
                                    }
                                }
                                if (md2.w != null) {
                                    cArr = new char[i3];
                                    while (i5 < i3) {
                                        cArr[i5] = (char) this.w[this.A + i5];
                                    }
                                    return (String) md2.w.apply(cArr, Boolean.TRUE);
                                }
                                biFunction = md2.x;
                                if (biFunction != null) {
                                    return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                                }
                                break;
                            case 12:
                                j = -1;
                                byte[] bArr12 = this.w;
                                j6 = (bArr12[i2 + 3] << 24) + (bArr12[i2 + 2] << Command.INFO_FW_CHECKSUM) + (bArr12[i2 + 1] << 8) + bArr12[i2];
                                j7 = (((long) bArr12[i2 + 11]) << 56) + (((long) bArr12[i2 + 10]) << 48) + (((long) bArr12[i2 + 9]) << 40) + (((long) bArr12[i2 + 8]) << 32) + (((long) bArr12[i2 + 7]) << 24) + (((long) bArr12[i2 + 6]) << 16) + (((long) bArr12[i2 + 5]) << 8);
                                b3 = bArr12[i2 + 4];
                                j4 = j6;
                                j5 = j7 + ((long) b3);
                                if (j4 != j) {
                                    if (j5 != j) {
                                        ce2$c[] ce2_cArr10 = ce2.m;
                                        length2 = ((int) j5) & (ce2_cArr10.length - 1);
                                        ce2_c = ce2_cArr10[length2];
                                        if (ce2_c == null) {
                                            if (md2.w != null) {
                                                cArr3 = new char[i3];
                                                while (i7 < i3) {
                                                    cArr3[i7] = (char) this.w[this.A + i7];
                                                }
                                                str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                            } else {
                                                str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.m[length2] = new ce2$c(str2, j4, j5);
                                            return str2;
                                        }
                                        if (ce2_c.b == j4) {
                                            return ce2_c.a;
                                        }
                                    } else {
                                        ce2$d[] ce2_dArr10 = ce2.l;
                                        length = ((int) j4) & (ce2_dArr10.length - 1);
                                        ce2_d = ce2_dArr10[length];
                                        if (ce2_d == null) {
                                            if (md2.w != null) {
                                                cArr2 = new char[i3];
                                                while (i6 < i3) {
                                                    cArr2[i6] = (char) this.w[this.A + i6];
                                                }
                                                str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                            } else {
                                                str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.l[length] = new ce2$d(str, j4);
                                            return str;
                                        }
                                        if (ce2_d.b == j4) {
                                            return ce2_d.a;
                                        }
                                    }
                                }
                                if (md2.w != null) {
                                    cArr = new char[i3];
                                    while (i5 < i3) {
                                        cArr[i5] = (char) this.w[this.A + i5];
                                    }
                                    return (String) md2.w.apply(cArr, Boolean.TRUE);
                                }
                                biFunction = md2.x;
                                if (biFunction != null) {
                                    return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                                }
                                break;
                            case 13:
                                j = -1;
                                byte[] bArr13 = this.w;
                                j6 = (((long) bArr13[i2 + 4]) << 32) + (((long) bArr13[i2 + 3]) << 24) + (((long) bArr13[i2 + 2]) << 16) + (((long) bArr13[i2 + 1]) << 8) + ((long) bArr13[i2]);
                                j7 = (((long) bArr13[i2 + 12]) << 56) + (((long) bArr13[i2 + 11]) << 48) + (((long) bArr13[i2 + 10]) << 40) + (((long) bArr13[i2 + 9]) << 32) + (((long) bArr13[i2 + 8]) << 24) + (((long) bArr13[i2 + 7]) << 16) + (((long) bArr13[i2 + 6]) << 8);
                                b3 = bArr13[i2 + 5];
                                j4 = j6;
                                j5 = j7 + ((long) b3);
                                if (j4 != j) {
                                    if (j5 != j) {
                                        ce2$c[] ce2_cArr11 = ce2.m;
                                        length2 = ((int) j5) & (ce2_cArr11.length - 1);
                                        ce2_c = ce2_cArr11[length2];
                                        if (ce2_c == null) {
                                            if (md2.w != null) {
                                                cArr3 = new char[i3];
                                                while (i7 < i3) {
                                                    cArr3[i7] = (char) this.w[this.A + i7];
                                                }
                                                str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                            } else {
                                                str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.m[length2] = new ce2$c(str2, j4, j5);
                                            return str2;
                                        }
                                        if (ce2_c.b == j4) {
                                            return ce2_c.a;
                                        }
                                    } else {
                                        ce2$d[] ce2_dArr11 = ce2.l;
                                        length = ((int) j4) & (ce2_dArr11.length - 1);
                                        ce2_d = ce2_dArr11[length];
                                        if (ce2_d == null) {
                                            if (md2.w != null) {
                                                cArr2 = new char[i3];
                                                while (i6 < i3) {
                                                    cArr2[i6] = (char) this.w[this.A + i6];
                                                }
                                                str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                            } else {
                                                str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.l[length] = new ce2$d(str, j4);
                                            return str;
                                        }
                                        if (ce2_d.b == j4) {
                                            return ce2_d.a;
                                        }
                                    }
                                }
                                if (md2.w != null) {
                                    cArr = new char[i3];
                                    while (i5 < i3) {
                                        cArr[i5] = (char) this.w[this.A + i5];
                                    }
                                    return (String) md2.w.apply(cArr, Boolean.TRUE);
                                }
                                biFunction = md2.x;
                                if (biFunction != null) {
                                    return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                                }
                                break;
                            case 14:
                                j = -1;
                                byte[] bArr14 = this.w;
                                j6 = (((long) bArr14[i2 + 5]) << 40) + (((long) bArr14[i2 + 4]) << 32) + (((long) bArr14[i2 + 3]) << 24) + (((long) bArr14[i2 + 2]) << 16) + (((long) bArr14[i2 + 1]) << 8) + ((long) bArr14[i2]);
                                j7 = (((long) bArr14[i2 + 13]) << 56) + (((long) bArr14[i2 + 12]) << 48) + (((long) bArr14[i2 + 11]) << 40) + (((long) bArr14[i2 + 10]) << 32) + (((long) bArr14[i2 + 9]) << 24) + (((long) bArr14[i2 + 8]) << 16) + (((long) bArr14[i2 + 8]) << 8);
                                b3 = bArr14[i2 + 6];
                                j4 = j6;
                                j5 = j7 + ((long) b3);
                                if (j4 != j) {
                                    if (j5 != j) {
                                        ce2$c[] ce2_cArr12 = ce2.m;
                                        length2 = ((int) j5) & (ce2_cArr12.length - 1);
                                        ce2_c = ce2_cArr12[length2];
                                        if (ce2_c == null) {
                                            if (md2.w != null) {
                                                cArr3 = new char[i3];
                                                while (i7 < i3) {
                                                    cArr3[i7] = (char) this.w[this.A + i7];
                                                }
                                                str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                            } else {
                                                str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.m[length2] = new ce2$c(str2, j4, j5);
                                            return str2;
                                        }
                                        if (ce2_c.b == j4) {
                                            return ce2_c.a;
                                        }
                                    } else {
                                        ce2$d[] ce2_dArr12 = ce2.l;
                                        length = ((int) j4) & (ce2_dArr12.length - 1);
                                        ce2_d = ce2_dArr12[length];
                                        if (ce2_d == null) {
                                            if (md2.w != null) {
                                                cArr2 = new char[i3];
                                                while (i6 < i3) {
                                                    cArr2[i6] = (char) this.w[this.A + i6];
                                                }
                                                str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                            } else {
                                                str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.l[length] = new ce2$d(str, j4);
                                            return str;
                                        }
                                        if (ce2_d.b == j4) {
                                            return ce2_d.a;
                                        }
                                    }
                                }
                                if (md2.w != null) {
                                    cArr = new char[i3];
                                    while (i5 < i3) {
                                        cArr[i5] = (char) this.w[this.A + i5];
                                    }
                                    return (String) md2.w.apply(cArr, Boolean.TRUE);
                                }
                                biFunction = md2.x;
                                if (biFunction != null) {
                                    return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                                }
                                break;
                            case 15:
                                j = -1;
                                byte[] bArr15 = this.w;
                                j6 = (((long) bArr15[i2 + 6]) << 48) + (((long) bArr15[i2 + 5]) << 40) + (((long) bArr15[i2 + 4]) << 32) + (((long) bArr15[i2 + 3]) << 24) + (((long) bArr15[i2 + 2]) << 16) + (((long) bArr15[i2 + 1]) << 8) + ((long) bArr15[i2]);
                                j7 = (((long) bArr15[i2 + 14]) << 56) + (((long) bArr15[i2 + 13]) << 48) + (((long) bArr15[i2 + 12]) << 40) + (((long) bArr15[i2 + 11]) << 32) + (((long) bArr15[i2 + 10]) << 24) + (((long) bArr15[i2 + 9]) << 16) + (((long) bArr15[i2 + 8]) << 8);
                                b3 = bArr15[i2 + 7];
                                j4 = j6;
                                j5 = j7 + ((long) b3);
                                if (j4 != j) {
                                    if (j5 != j) {
                                        ce2$c[] ce2_cArr13 = ce2.m;
                                        length2 = ((int) j5) & (ce2_cArr13.length - 1);
                                        ce2_c = ce2_cArr13[length2];
                                        if (ce2_c == null) {
                                            if (md2.w != null) {
                                                cArr3 = new char[i3];
                                                while (i7 < i3) {
                                                    cArr3[i7] = (char) this.w[this.A + i7];
                                                }
                                                str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                            } else {
                                                str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.m[length2] = new ce2$c(str2, j4, j5);
                                            return str2;
                                        }
                                        if (ce2_c.b == j4) {
                                            return ce2_c.a;
                                        }
                                    } else {
                                        ce2$d[] ce2_dArr13 = ce2.l;
                                        length = ((int) j4) & (ce2_dArr13.length - 1);
                                        ce2_d = ce2_dArr13[length];
                                        if (ce2_d == null) {
                                            if (md2.w != null) {
                                                cArr2 = new char[i3];
                                                while (i6 < i3) {
                                                    cArr2[i6] = (char) this.w[this.A + i6];
                                                }
                                                str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                            } else {
                                                str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.l[length] = new ce2$d(str, j4);
                                            return str;
                                        }
                                        if (ce2_d.b == j4) {
                                            return ce2_d.a;
                                        }
                                    }
                                }
                                if (md2.w != null) {
                                    cArr = new char[i3];
                                    while (i5 < i3) {
                                        cArr[i5] = (char) this.w[this.A + i5];
                                    }
                                    return (String) md2.w.apply(cArr, Boolean.TRUE);
                                }
                                biFunction = md2.x;
                                if (biFunction != null) {
                                    return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                                }
                                break;
                            case 16:
                                byte[] bArr16 = this.w;
                                j = -1;
                                j6 = (((long) bArr16[i2 + 7]) << 56) + (((long) bArr16[i2 + 6]) << 48) + (((long) bArr16[i2 + 5]) << 40) + (((long) bArr16[i2 + 4]) << 32) + (((long) bArr16[i2 + 3]) << 24) + (((long) bArr16[i2 + 2]) << 16) + (((long) bArr16[i2 + 1]) << 8) + ((long) bArr16[i2]);
                                j7 = (((long) bArr16[i2 + 15]) << 56) + (((long) bArr16[i2 + 14]) << 48) + (((long) bArr16[i2 + 13]) << 40) + (((long) bArr16[i2 + 12]) << 32) + (((long) bArr16[i2 + 11]) << 24) + (((long) bArr16[i2 + 10]) << 16) + (((long) bArr16[i2 + 9]) << 8);
                                b3 = bArr16[i2 + 8];
                                j4 = j6;
                                j5 = j7 + ((long) b3);
                                if (j4 != j) {
                                    if (j5 != j) {
                                        ce2$c[] ce2_cArr14 = ce2.m;
                                        length2 = ((int) j5) & (ce2_cArr14.length - 1);
                                        ce2_c = ce2_cArr14[length2];
                                        if (ce2_c == null) {
                                            if (md2.w != null) {
                                                cArr3 = new char[i3];
                                                while (i7 < i3) {
                                                    cArr3[i7] = (char) this.w[this.A + i7];
                                                }
                                                str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                            } else {
                                                str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.m[length2] = new ce2$c(str2, j4, j5);
                                            return str2;
                                        }
                                        if (ce2_c.b == j4) {
                                            return ce2_c.a;
                                        }
                                    } else {
                                        ce2$d[] ce2_dArr14 = ce2.l;
                                        length = ((int) j4) & (ce2_dArr14.length - 1);
                                        ce2_d = ce2_dArr14[length];
                                        if (ce2_d == null) {
                                            if (md2.w != null) {
                                                cArr2 = new char[i3];
                                                while (i6 < i3) {
                                                    cArr2[i6] = (char) this.w[this.A + i6];
                                                }
                                                str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                            } else {
                                                str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.l[length] = new ce2$d(str, j4);
                                            return str;
                                        }
                                        if (ce2_d.b == j4) {
                                            return ce2_d.a;
                                        }
                                    }
                                }
                                if (md2.w != null) {
                                    cArr = new char[i3];
                                    while (i5 < i3) {
                                        cArr[i5] = (char) this.w[this.A + i5];
                                    }
                                    return (String) md2.w.apply(cArr, Boolean.TRUE);
                                }
                                biFunction = md2.x;
                                if (biFunction != null) {
                                    return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                                }
                                break;
                            default:
                                j4 = -1;
                                j5 = -1;
                                j = -1;
                                if (j4 != j) {
                                    if (j5 != j) {
                                        ce2$c[] ce2_cArr15 = ce2.m;
                                        length2 = ((int) j5) & (ce2_cArr15.length - 1);
                                        ce2_c = ce2_cArr15[length2];
                                        if (ce2_c == null) {
                                            if (md2.w != null) {
                                                cArr3 = new char[i3];
                                                while (i7 < i3) {
                                                    cArr3[i7] = (char) this.w[this.A + i7];
                                                }
                                                str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                            } else {
                                                str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.m[length2] = new ce2$c(str2, j4, j5);
                                            return str2;
                                        }
                                        if (ce2_c.b == j4) {
                                            return ce2_c.a;
                                        }
                                    } else {
                                        ce2$d[] ce2_dArr15 = ce2.l;
                                        length = ((int) j4) & (ce2_dArr15.length - 1);
                                        ce2_d = ce2_dArr15[length];
                                        if (ce2_d == null) {
                                            if (md2.w != null) {
                                                cArr2 = new char[i3];
                                                while (i6 < i3) {
                                                    cArr2[i6] = (char) this.w[this.A + i6];
                                                }
                                                str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                            } else {
                                                str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                            }
                                            ce2.l[length] = new ce2$d(str, j4);
                                            return str;
                                        }
                                        if (ce2_d.b == j4) {
                                            return ce2_d.a;
                                        }
                                    }
                                }
                                if (md2.w != null) {
                                    cArr = new char[i3];
                                    while (i5 < i3) {
                                        cArr[i5] = (char) this.w[this.A + i5];
                                    }
                                    return (String) md2.w.apply(cArr, Boolean.TRUE);
                                }
                                biFunction = md2.x;
                                if (biFunction != null) {
                                    return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                                }
                                break;
                        }
                    }
                    byte[] bArr17 = this.w;
                    if (z) {
                        charset = StandardCharsets.ISO_8859_1;
                    } else {
                        charset = StandardCharsets.UTF_8;
                    }
                    return new String(bArr17, i2, i3, charset);
                }
                if (b4 >= 0) {
                    i9++;
                } else {
                    if (this.D) {
                        this.D = false;
                    }
                    switch ((b4 & Command.INFO_MAX_PACKET_SIZE) >> 4) {
                        case 12:
                        case 13:
                            i9 += 2;
                            break;
                        case 14:
                            i9 += 3;
                            break;
                        default:
                            cg2.a("malformed input around byte ", i9);
                            return null;
                    }
                }
            }
            i10++;
        }
        i = this.B;
        i2 = this.A;
        if (i >= i2) {
            cg2.a("syntax error : ", i9);
            return null;
        }
        i3 = i - i2;
        if (!this.f) {
            return c0();
        }
        z = this.D;
        if (z) {
            switch (i3) {
                case 1:
                    return c55.g0((char) (this.w[i2] & Command.INFO_MAX_PACKET_SIZE));
                case 2:
                    byte[] bArr18 = this.w;
                    return c55.h0((char) (bArr18[i2] & Command.INFO_MAX_PACKET_SIZE), (char) (bArr18[i2 + 1] & Command.INFO_MAX_PACKET_SIZE));
                case 3:
                    j = -1;
                    byte[] bArr19 = this.w;
                    i4 = (bArr19[i2 + 2] << Command.INFO_FW_CHECKSUM) + (bArr19[i2 + 1] << 8);
                    b = bArr19[i2];
                    j2 = i4 + b;
                    j4 = j2;
                    j5 = j;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr16 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr16.length - 1);
                            ce2_c = ce2_cArr16[length2];
                            if (ce2_c == null) {
                                if (md2.w != null) {
                                    cArr3 = new char[i3];
                                    while (i7 < i3) {
                                        cArr3[i7] = (char) this.w[this.A + i7];
                                    }
                                    str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                } else {
                                    str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.m[length2] = new ce2$c(str2, j4, j5);
                                return str2;
                            }
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            ce2$d[] ce2_dArr16 = ce2.l;
                            length = ((int) j4) & (ce2_dArr16.length - 1);
                            ce2_d = ce2_dArr16[length];
                            if (ce2_d == null) {
                                if (md2.w != null) {
                                    cArr2 = new char[i3];
                                    while (i6 < i3) {
                                        cArr2[i6] = (char) this.w[this.A + i6];
                                    }
                                    str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.l[length] = new ce2$d(str, j4);
                                return str;
                            }
                            if (ce2_d.b == j4) {
                                return ce2_d.a;
                            }
                        }
                    }
                    if (md2.w != null) {
                        cArr = new char[i3];
                        while (i5 < i3) {
                            cArr[i5] = (char) this.w[this.A + i5];
                        }
                        return (String) md2.w.apply(cArr, Boolean.TRUE);
                    }
                    biFunction = md2.x;
                    if (biFunction != null) {
                        return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                    }
                    break;
                case 4:
                    j = -1;
                    byte[] bArr20 = this.w;
                    i4 = (bArr20[i2 + 3] << 24) + (bArr20[i2 + 2] << Command.INFO_FW_CHECKSUM) + (bArr20[i2 + 1] << 8);
                    b = bArr20[i2];
                    j2 = i4 + b;
                    j4 = j2;
                    j5 = j;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr17 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr17.length - 1);
                            ce2_c = ce2_cArr17[length2];
                            if (ce2_c == null) {
                                if (md2.w != null) {
                                    cArr3 = new char[i3];
                                    while (i7 < i3) {
                                        cArr3[i7] = (char) this.w[this.A + i7];
                                    }
                                    str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                } else {
                                    str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.m[length2] = new ce2$c(str2, j4, j5);
                                return str2;
                            }
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            ce2$d[] ce2_dArr17 = ce2.l;
                            length = ((int) j4) & (ce2_dArr17.length - 1);
                            ce2_d = ce2_dArr17[length];
                            if (ce2_d == null) {
                                if (md2.w != null) {
                                    cArr2 = new char[i3];
                                    while (i6 < i3) {
                                        cArr2[i6] = (char) this.w[this.A + i6];
                                    }
                                    str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.l[length] = new ce2$d(str, j4);
                                return str;
                            }
                            if (ce2_d.b == j4) {
                                return ce2_d.a;
                            }
                        }
                    }
                    if (md2.w != null) {
                        cArr = new char[i3];
                        while (i5 < i3) {
                            cArr[i5] = (char) this.w[this.A + i5];
                        }
                        return (String) md2.w.apply(cArr, Boolean.TRUE);
                    }
                    biFunction = md2.x;
                    if (biFunction != null) {
                        return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                    }
                    break;
                case 5:
                    j = -1;
                    byte[] bArr21 = this.w;
                    j3 = (((long) bArr21[i2 + 4]) << 32) + (((long) bArr21[i2 + 3]) << 24) + (((long) bArr21[i2 + 2]) << 16) + (((long) bArr21[i2 + 1]) << 8);
                    b2 = bArr21[i2];
                    j2 = j3 + ((long) b2);
                    j4 = j2;
                    j5 = j;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr18 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr18.length - 1);
                            ce2_c = ce2_cArr18[length2];
                            if (ce2_c == null) {
                                if (md2.w != null) {
                                    cArr3 = new char[i3];
                                    while (i7 < i3) {
                                        cArr3[i7] = (char) this.w[this.A + i7];
                                    }
                                    str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                } else {
                                    str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.m[length2] = new ce2$c(str2, j4, j5);
                                return str2;
                            }
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            ce2$d[] ce2_dArr18 = ce2.l;
                            length = ((int) j4) & (ce2_dArr18.length - 1);
                            ce2_d = ce2_dArr18[length];
                            if (ce2_d == null) {
                                if (md2.w != null) {
                                    cArr2 = new char[i3];
                                    while (i6 < i3) {
                                        cArr2[i6] = (char) this.w[this.A + i6];
                                    }
                                    str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.l[length] = new ce2$d(str, j4);
                                return str;
                            }
                            if (ce2_d.b == j4) {
                                return ce2_d.a;
                            }
                        }
                    }
                    if (md2.w != null) {
                        cArr = new char[i3];
                        while (i5 < i3) {
                            cArr[i5] = (char) this.w[this.A + i5];
                        }
                        return (String) md2.w.apply(cArr, Boolean.TRUE);
                    }
                    biFunction = md2.x;
                    if (biFunction != null) {
                        return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                    }
                    break;
                case 6:
                    j = -1;
                    byte[] bArr22 = this.w;
                    j3 = (((long) bArr22[i2 + 5]) << 40) + (((long) bArr22[i2 + 4]) << 32) + (((long) bArr22[i2 + 3]) << 24) + (((long) bArr22[i2 + 2]) << 16) + (((long) bArr22[i2 + 1]) << 8);
                    b2 = bArr22[i2];
                    j2 = j3 + ((long) b2);
                    j4 = j2;
                    j5 = j;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr19 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr19.length - 1);
                            ce2_c = ce2_cArr19[length2];
                            if (ce2_c == null) {
                                if (md2.w != null) {
                                    cArr3 = new char[i3];
                                    while (i7 < i3) {
                                        cArr3[i7] = (char) this.w[this.A + i7];
                                    }
                                    str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                } else {
                                    str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.m[length2] = new ce2$c(str2, j4, j5);
                                return str2;
                            }
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            ce2$d[] ce2_dArr19 = ce2.l;
                            length = ((int) j4) & (ce2_dArr19.length - 1);
                            ce2_d = ce2_dArr19[length];
                            if (ce2_d == null) {
                                if (md2.w != null) {
                                    cArr2 = new char[i3];
                                    while (i6 < i3) {
                                        cArr2[i6] = (char) this.w[this.A + i6];
                                    }
                                    str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.l[length] = new ce2$d(str, j4);
                                return str;
                            }
                            if (ce2_d.b == j4) {
                                return ce2_d.a;
                            }
                        }
                    }
                    if (md2.w != null) {
                        cArr = new char[i3];
                        while (i5 < i3) {
                            cArr[i5] = (char) this.w[this.A + i5];
                        }
                        return (String) md2.w.apply(cArr, Boolean.TRUE);
                    }
                    biFunction = md2.x;
                    if (biFunction != null) {
                        return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                    }
                    break;
                case 7:
                    j = -1;
                    byte[] bArr23 = this.w;
                    j3 = (((long) bArr23[i2 + 6]) << 48) + (((long) bArr23[i2 + 5]) << 40) + (((long) bArr23[i2 + 4]) << 32) + (((long) bArr23[i2 + 3]) << 24) + (((long) bArr23[i2 + 2]) << 16) + (((long) bArr23[i2 + 1]) << 8);
                    b2 = bArr23[i2];
                    j2 = j3 + ((long) b2);
                    j4 = j2;
                    j5 = j;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr110 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr110.length - 1);
                            ce2_c = ce2_cArr110[length2];
                            if (ce2_c == null) {
                                if (md2.w != null) {
                                    cArr3 = new char[i3];
                                    while (i7 < i3) {
                                        cArr3[i7] = (char) this.w[this.A + i7];
                                    }
                                    str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                } else {
                                    str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.m[length2] = new ce2$c(str2, j4, j5);
                                return str2;
                            }
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            ce2$d[] ce2_dArr110 = ce2.l;
                            length = ((int) j4) & (ce2_dArr110.length - 1);
                            ce2_d = ce2_dArr110[length];
                            if (ce2_d == null) {
                                if (md2.w != null) {
                                    cArr2 = new char[i3];
                                    while (i6 < i3) {
                                        cArr2[i6] = (char) this.w[this.A + i6];
                                    }
                                    str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.l[length] = new ce2$d(str, j4);
                                return str;
                            }
                            if (ce2_d.b == j4) {
                                return ce2_d.a;
                            }
                        }
                    }
                    if (md2.w != null) {
                        cArr = new char[i3];
                        while (i5 < i3) {
                            cArr[i5] = (char) this.w[this.A + i5];
                        }
                        return (String) md2.w.apply(cArr, Boolean.TRUE);
                    }
                    biFunction = md2.x;
                    if (biFunction != null) {
                        return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                    }
                    break;
                case 8:
                    j = -1;
                    byte[] bArr24 = this.w;
                    j3 = (((long) bArr24[i2 + 7]) << 56) + (((long) bArr24[i2 + 6]) << 48) + (((long) bArr24[i2 + 5]) << 40) + (((long) bArr24[i2 + 4]) << 32) + (((long) bArr24[i2 + 3]) << 24) + (((long) bArr24[i2 + 2]) << 16) + (((long) bArr24[i2 + 1]) << 8);
                    b2 = bArr24[i2];
                    j2 = j3 + ((long) b2);
                    j4 = j2;
                    j5 = j;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr111 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr111.length - 1);
                            ce2_c = ce2_cArr111[length2];
                            if (ce2_c == null) {
                                if (md2.w != null) {
                                    cArr3 = new char[i3];
                                    while (i7 < i3) {
                                        cArr3[i7] = (char) this.w[this.A + i7];
                                    }
                                    str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                } else {
                                    str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.m[length2] = new ce2$c(str2, j4, j5);
                                return str2;
                            }
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            ce2$d[] ce2_dArr111 = ce2.l;
                            length = ((int) j4) & (ce2_dArr111.length - 1);
                            ce2_d = ce2_dArr111[length];
                            if (ce2_d == null) {
                                if (md2.w != null) {
                                    cArr2 = new char[i3];
                                    while (i6 < i3) {
                                        cArr2[i6] = (char) this.w[this.A + i6];
                                    }
                                    str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.l[length] = new ce2$d(str, j4);
                                return str;
                            }
                            if (ce2_d.b == j4) {
                                return ce2_d.a;
                            }
                        }
                    }
                    if (md2.w != null) {
                        cArr = new char[i3];
                        while (i5 < i3) {
                            cArr[i5] = (char) this.w[this.A + i5];
                        }
                        return (String) md2.w.apply(cArr, Boolean.TRUE);
                    }
                    biFunction = md2.x;
                    if (biFunction != null) {
                        return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                    }
                    break;
                case 9:
                    j = -1;
                    byte[] bArr25 = this.w;
                    j6 = bArr25[i2];
                    j7 = (((long) bArr25[i2 + 8]) << 56) + (((long) bArr25[i2 + 7]) << 48) + (((long) bArr25[i2 + 6]) << 40) + (((long) bArr25[i2 + 5]) << 32) + (((long) bArr25[i2 + 4]) << 24) + (((long) bArr25[i2 + 3]) << 16) + (((long) bArr25[i2 + 2]) << 8);
                    b3 = bArr25[i2 + 1];
                    j4 = j6;
                    j5 = j7 + ((long) b3);
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr112 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr112.length - 1);
                            ce2_c = ce2_cArr112[length2];
                            if (ce2_c == null) {
                                if (md2.w != null) {
                                    cArr3 = new char[i3];
                                    while (i7 < i3) {
                                        cArr3[i7] = (char) this.w[this.A + i7];
                                    }
                                    str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                } else {
                                    str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.m[length2] = new ce2$c(str2, j4, j5);
                                return str2;
                            }
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            ce2$d[] ce2_dArr112 = ce2.l;
                            length = ((int) j4) & (ce2_dArr112.length - 1);
                            ce2_d = ce2_dArr112[length];
                            if (ce2_d == null) {
                                if (md2.w != null) {
                                    cArr2 = new char[i3];
                                    while (i6 < i3) {
                                        cArr2[i6] = (char) this.w[this.A + i6];
                                    }
                                    str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.l[length] = new ce2$d(str, j4);
                                return str;
                            }
                            if (ce2_d.b == j4) {
                                return ce2_d.a;
                            }
                        }
                    }
                    if (md2.w != null) {
                        cArr = new char[i3];
                        while (i5 < i3) {
                            cArr[i5] = (char) this.w[this.A + i5];
                        }
                        return (String) md2.w.apply(cArr, Boolean.TRUE);
                    }
                    biFunction = md2.x;
                    if (biFunction != null) {
                        return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                    }
                    break;
                case 10:
                    j = -1;
                    byte[] bArr110 = this.w;
                    j6 = (bArr110[i2 + 1] << 8) + bArr110[i2];
                    j7 = (((long) bArr110[i2 + 9]) << 56) + (((long) bArr110[i2 + 8]) << 48) + (((long) bArr110[i2 + 7]) << 40) + (((long) bArr110[i2 + 6]) << 32) + (((long) bArr110[i2 + 5]) << 24) + (((long) bArr110[i2 + 4]) << 16) + (((long) bArr110[i2 + 3]) << 8);
                    b3 = bArr110[i2 + 2];
                    j4 = j6;
                    j5 = j7 + ((long) b3);
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr113 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr113.length - 1);
                            ce2_c = ce2_cArr113[length2];
                            if (ce2_c == null) {
                                if (md2.w != null) {
                                    cArr3 = new char[i3];
                                    while (i7 < i3) {
                                        cArr3[i7] = (char) this.w[this.A + i7];
                                    }
                                    str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                } else {
                                    str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.m[length2] = new ce2$c(str2, j4, j5);
                                return str2;
                            }
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            ce2$d[] ce2_dArr113 = ce2.l;
                            length = ((int) j4) & (ce2_dArr113.length - 1);
                            ce2_d = ce2_dArr113[length];
                            if (ce2_d == null) {
                                if (md2.w != null) {
                                    cArr2 = new char[i3];
                                    while (i6 < i3) {
                                        cArr2[i6] = (char) this.w[this.A + i6];
                                    }
                                    str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.l[length] = new ce2$d(str, j4);
                                return str;
                            }
                            if (ce2_d.b == j4) {
                                return ce2_d.a;
                            }
                        }
                    }
                    if (md2.w != null) {
                        cArr = new char[i3];
                        while (i5 < i3) {
                            cArr[i5] = (char) this.w[this.A + i5];
                        }
                        return (String) md2.w.apply(cArr, Boolean.TRUE);
                    }
                    biFunction = md2.x;
                    if (biFunction != null) {
                        return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                    }
                    break;
                case 11:
                    j = -1;
                    byte[] bArr111 = this.w;
                    j6 = (bArr111[i2 + 2] << Command.INFO_FW_CHECKSUM) + (bArr111[i2 + 1] << 8) + bArr111[i2];
                    j7 = (((long) bArr111[i2 + 10]) << 56) + (((long) bArr111[i2 + 9]) << 48) + (((long) bArr111[i2 + 8]) << 40) + (((long) bArr111[i2 + 7]) << 32) + (((long) bArr111[i2 + 6]) << 24) + (((long) bArr111[i2 + 5]) << 16) + (((long) bArr111[i2 + 4]) << 8);
                    b3 = bArr111[i2 + 3];
                    j4 = j6;
                    j5 = j7 + ((long) b3);
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr114 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr114.length - 1);
                            ce2_c = ce2_cArr114[length2];
                            if (ce2_c == null) {
                                if (md2.w != null) {
                                    cArr3 = new char[i3];
                                    while (i7 < i3) {
                                        cArr3[i7] = (char) this.w[this.A + i7];
                                    }
                                    str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                } else {
                                    str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.m[length2] = new ce2$c(str2, j4, j5);
                                return str2;
                            }
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            ce2$d[] ce2_dArr114 = ce2.l;
                            length = ((int) j4) & (ce2_dArr114.length - 1);
                            ce2_d = ce2_dArr114[length];
                            if (ce2_d == null) {
                                if (md2.w != null) {
                                    cArr2 = new char[i3];
                                    while (i6 < i3) {
                                        cArr2[i6] = (char) this.w[this.A + i6];
                                    }
                                    str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.l[length] = new ce2$d(str, j4);
                                return str;
                            }
                            if (ce2_d.b == j4) {
                                return ce2_d.a;
                            }
                        }
                    }
                    if (md2.w != null) {
                        cArr = new char[i3];
                        while (i5 < i3) {
                            cArr[i5] = (char) this.w[this.A + i5];
                        }
                        return (String) md2.w.apply(cArr, Boolean.TRUE);
                    }
                    biFunction = md2.x;
                    if (biFunction != null) {
                        return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                    }
                    break;
                case 12:
                    j = -1;
                    byte[] bArr112 = this.w;
                    j6 = (bArr112[i2 + 3] << 24) + (bArr112[i2 + 2] << Command.INFO_FW_CHECKSUM) + (bArr112[i2 + 1] << 8) + bArr112[i2];
                    j7 = (((long) bArr112[i2 + 11]) << 56) + (((long) bArr112[i2 + 10]) << 48) + (((long) bArr112[i2 + 9]) << 40) + (((long) bArr112[i2 + 8]) << 32) + (((long) bArr112[i2 + 7]) << 24) + (((long) bArr112[i2 + 6]) << 16) + (((long) bArr112[i2 + 5]) << 8);
                    b3 = bArr112[i2 + 4];
                    j4 = j6;
                    j5 = j7 + ((long) b3);
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr115 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr115.length - 1);
                            ce2_c = ce2_cArr115[length2];
                            if (ce2_c == null) {
                                if (md2.w != null) {
                                    cArr3 = new char[i3];
                                    while (i7 < i3) {
                                        cArr3[i7] = (char) this.w[this.A + i7];
                                    }
                                    str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                } else {
                                    str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.m[length2] = new ce2$c(str2, j4, j5);
                                return str2;
                            }
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            ce2$d[] ce2_dArr115 = ce2.l;
                            length = ((int) j4) & (ce2_dArr115.length - 1);
                            ce2_d = ce2_dArr115[length];
                            if (ce2_d == null) {
                                if (md2.w != null) {
                                    cArr2 = new char[i3];
                                    while (i6 < i3) {
                                        cArr2[i6] = (char) this.w[this.A + i6];
                                    }
                                    str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.l[length] = new ce2$d(str, j4);
                                return str;
                            }
                            if (ce2_d.b == j4) {
                                return ce2_d.a;
                            }
                        }
                    }
                    if (md2.w != null) {
                        cArr = new char[i3];
                        while (i5 < i3) {
                            cArr[i5] = (char) this.w[this.A + i5];
                        }
                        return (String) md2.w.apply(cArr, Boolean.TRUE);
                    }
                    biFunction = md2.x;
                    if (biFunction != null) {
                        return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                    }
                    break;
                case 13:
                    j = -1;
                    byte[] bArr113 = this.w;
                    j6 = (((long) bArr113[i2 + 4]) << 32) + (((long) bArr113[i2 + 3]) << 24) + (((long) bArr113[i2 + 2]) << 16) + (((long) bArr113[i2 + 1]) << 8) + ((long) bArr113[i2]);
                    j7 = (((long) bArr113[i2 + 12]) << 56) + (((long) bArr113[i2 + 11]) << 48) + (((long) bArr113[i2 + 10]) << 40) + (((long) bArr113[i2 + 9]) << 32) + (((long) bArr113[i2 + 8]) << 24) + (((long) bArr113[i2 + 7]) << 16) + (((long) bArr113[i2 + 6]) << 8);
                    b3 = bArr113[i2 + 5];
                    j4 = j6;
                    j5 = j7 + ((long) b3);
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr116 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr116.length - 1);
                            ce2_c = ce2_cArr116[length2];
                            if (ce2_c == null) {
                                if (md2.w != null) {
                                    cArr3 = new char[i3];
                                    while (i7 < i3) {
                                        cArr3[i7] = (char) this.w[this.A + i7];
                                    }
                                    str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                } else {
                                    str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.m[length2] = new ce2$c(str2, j4, j5);
                                return str2;
                            }
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            ce2$d[] ce2_dArr116 = ce2.l;
                            length = ((int) j4) & (ce2_dArr116.length - 1);
                            ce2_d = ce2_dArr116[length];
                            if (ce2_d == null) {
                                if (md2.w != null) {
                                    cArr2 = new char[i3];
                                    while (i6 < i3) {
                                        cArr2[i6] = (char) this.w[this.A + i6];
                                    }
                                    str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.l[length] = new ce2$d(str, j4);
                                return str;
                            }
                            if (ce2_d.b == j4) {
                                return ce2_d.a;
                            }
                        }
                    }
                    if (md2.w != null) {
                        cArr = new char[i3];
                        while (i5 < i3) {
                            cArr[i5] = (char) this.w[this.A + i5];
                        }
                        return (String) md2.w.apply(cArr, Boolean.TRUE);
                    }
                    biFunction = md2.x;
                    if (biFunction != null) {
                        return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                    }
                    break;
                case 14:
                    j = -1;
                    byte[] bArr114 = this.w;
                    j6 = (((long) bArr114[i2 + 5]) << 40) + (((long) bArr114[i2 + 4]) << 32) + (((long) bArr114[i2 + 3]) << 24) + (((long) bArr114[i2 + 2]) << 16) + (((long) bArr114[i2 + 1]) << 8) + ((long) bArr114[i2]);
                    j7 = (((long) bArr114[i2 + 13]) << 56) + (((long) bArr114[i2 + 12]) << 48) + (((long) bArr114[i2 + 11]) << 40) + (((long) bArr114[i2 + 10]) << 32) + (((long) bArr114[i2 + 9]) << 24) + (((long) bArr114[i2 + 8]) << 16) + (((long) bArr114[i2 + 8]) << 8);
                    b3 = bArr114[i2 + 6];
                    j4 = j6;
                    j5 = j7 + ((long) b3);
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr117 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr117.length - 1);
                            ce2_c = ce2_cArr117[length2];
                            if (ce2_c == null) {
                                if (md2.w != null) {
                                    cArr3 = new char[i3];
                                    while (i7 < i3) {
                                        cArr3[i7] = (char) this.w[this.A + i7];
                                    }
                                    str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                } else {
                                    str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.m[length2] = new ce2$c(str2, j4, j5);
                                return str2;
                            }
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            ce2$d[] ce2_dArr117 = ce2.l;
                            length = ((int) j4) & (ce2_dArr117.length - 1);
                            ce2_d = ce2_dArr117[length];
                            if (ce2_d == null) {
                                if (md2.w != null) {
                                    cArr2 = new char[i3];
                                    while (i6 < i3) {
                                        cArr2[i6] = (char) this.w[this.A + i6];
                                    }
                                    str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.l[length] = new ce2$d(str, j4);
                                return str;
                            }
                            if (ce2_d.b == j4) {
                                return ce2_d.a;
                            }
                        }
                    }
                    if (md2.w != null) {
                        cArr = new char[i3];
                        while (i5 < i3) {
                            cArr[i5] = (char) this.w[this.A + i5];
                        }
                        return (String) md2.w.apply(cArr, Boolean.TRUE);
                    }
                    biFunction = md2.x;
                    if (biFunction != null) {
                        return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                    }
                    break;
                case 15:
                    j = -1;
                    byte[] bArr115 = this.w;
                    j6 = (((long) bArr115[i2 + 6]) << 48) + (((long) bArr115[i2 + 5]) << 40) + (((long) bArr115[i2 + 4]) << 32) + (((long) bArr115[i2 + 3]) << 24) + (((long) bArr115[i2 + 2]) << 16) + (((long) bArr115[i2 + 1]) << 8) + ((long) bArr115[i2]);
                    j7 = (((long) bArr115[i2 + 14]) << 56) + (((long) bArr115[i2 + 13]) << 48) + (((long) bArr115[i2 + 12]) << 40) + (((long) bArr115[i2 + 11]) << 32) + (((long) bArr115[i2 + 10]) << 24) + (((long) bArr115[i2 + 9]) << 16) + (((long) bArr115[i2 + 8]) << 8);
                    b3 = bArr115[i2 + 7];
                    j4 = j6;
                    j5 = j7 + ((long) b3);
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr118 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr118.length - 1);
                            ce2_c = ce2_cArr118[length2];
                            if (ce2_c == null) {
                                if (md2.w != null) {
                                    cArr3 = new char[i3];
                                    while (i7 < i3) {
                                        cArr3[i7] = (char) this.w[this.A + i7];
                                    }
                                    str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                } else {
                                    str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.m[length2] = new ce2$c(str2, j4, j5);
                                return str2;
                            }
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            ce2$d[] ce2_dArr118 = ce2.l;
                            length = ((int) j4) & (ce2_dArr118.length - 1);
                            ce2_d = ce2_dArr118[length];
                            if (ce2_d == null) {
                                if (md2.w != null) {
                                    cArr2 = new char[i3];
                                    while (i6 < i3) {
                                        cArr2[i6] = (char) this.w[this.A + i6];
                                    }
                                    str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.l[length] = new ce2$d(str, j4);
                                return str;
                            }
                            if (ce2_d.b == j4) {
                                return ce2_d.a;
                            }
                        }
                    }
                    if (md2.w != null) {
                        cArr = new char[i3];
                        while (i5 < i3) {
                            cArr[i5] = (char) this.w[this.A + i5];
                        }
                        return (String) md2.w.apply(cArr, Boolean.TRUE);
                    }
                    biFunction = md2.x;
                    if (biFunction != null) {
                        return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                    }
                    break;
                case 16:
                    byte[] bArr116 = this.w;
                    j = -1;
                    j6 = (((long) bArr116[i2 + 7]) << 56) + (((long) bArr116[i2 + 6]) << 48) + (((long) bArr116[i2 + 5]) << 40) + (((long) bArr116[i2 + 4]) << 32) + (((long) bArr116[i2 + 3]) << 24) + (((long) bArr116[i2 + 2]) << 16) + (((long) bArr116[i2 + 1]) << 8) + ((long) bArr116[i2]);
                    j7 = (((long) bArr116[i2 + 15]) << 56) + (((long) bArr116[i2 + 14]) << 48) + (((long) bArr116[i2 + 13]) << 40) + (((long) bArr116[i2 + 12]) << 32) + (((long) bArr116[i2 + 11]) << 24) + (((long) bArr116[i2 + 10]) << 16) + (((long) bArr116[i2 + 9]) << 8);
                    b3 = bArr116[i2 + 8];
                    j4 = j6;
                    j5 = j7 + ((long) b3);
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr119 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr119.length - 1);
                            ce2_c = ce2_cArr119[length2];
                            if (ce2_c == null) {
                                if (md2.w != null) {
                                    cArr3 = new char[i3];
                                    while (i7 < i3) {
                                        cArr3[i7] = (char) this.w[this.A + i7];
                                    }
                                    str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                } else {
                                    str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.m[length2] = new ce2$c(str2, j4, j5);
                                return str2;
                            }
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            ce2$d[] ce2_dArr119 = ce2.l;
                            length = ((int) j4) & (ce2_dArr119.length - 1);
                            ce2_d = ce2_dArr119[length];
                            if (ce2_d == null) {
                                if (md2.w != null) {
                                    cArr2 = new char[i3];
                                    while (i6 < i3) {
                                        cArr2[i6] = (char) this.w[this.A + i6];
                                    }
                                    str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.l[length] = new ce2$d(str, j4);
                                return str;
                            }
                            if (ce2_d.b == j4) {
                                return ce2_d.a;
                            }
                        }
                    }
                    if (md2.w != null) {
                        cArr = new char[i3];
                        while (i5 < i3) {
                            cArr[i5] = (char) this.w[this.A + i5];
                        }
                        return (String) md2.w.apply(cArr, Boolean.TRUE);
                    }
                    biFunction = md2.x;
                    if (biFunction != null) {
                        return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                    }
                    break;
                default:
                    j4 = -1;
                    j5 = -1;
                    j = -1;
                    if (j4 != j) {
                        if (j5 != j) {
                            ce2$c[] ce2_cArr1110 = ce2.m;
                            length2 = ((int) j5) & (ce2_cArr1110.length - 1);
                            ce2_c = ce2_cArr1110[length2];
                            if (ce2_c == null) {
                                if (md2.w != null) {
                                    cArr3 = new char[i3];
                                    while (i7 < i3) {
                                        cArr3[i7] = (char) this.w[this.A + i7];
                                    }
                                    str2 = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                } else {
                                    str2 = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.m[length2] = new ce2$c(str2, j4, j5);
                                return str2;
                            }
                            if (ce2_c.b == j4) {
                                return ce2_c.a;
                            }
                        } else {
                            ce2$d[] ce2_dArr1110 = ce2.l;
                            length = ((int) j4) & (ce2_dArr1110.length - 1);
                            ce2_d = ce2_dArr1110[length];
                            if (ce2_d == null) {
                                if (md2.w != null) {
                                    cArr2 = new char[i3];
                                    while (i6 < i3) {
                                        cArr2[i6] = (char) this.w[this.A + i6];
                                    }
                                    str = (String) md2.w.apply(cArr2, Boolean.TRUE);
                                } else {
                                    str = new String(this.w, i2, i3, StandardCharsets.ISO_8859_1);
                                }
                                ce2.l[length] = new ce2$d(str, j4);
                                return str;
                            }
                            if (ce2_d.b == j4) {
                                return ce2_d.a;
                            }
                        }
                    }
                    if (md2.w != null) {
                        cArr = new char[i3];
                        while (i5 < i3) {
                            cArr[i5] = (char) this.w[this.A + i5];
                        }
                        return (String) md2.w.apply(cArr, Boolean.TRUE);
                    }
                    biFunction = md2.x;
                    if (biFunction != null) {
                        return (String) biFunction.apply(Arrays.copyOfRange(this.w, i2, i), md2.d);
                    }
                    break;
            }
        }
        byte[] bArr117 = this.w;
        if (z) {
            charset = StandardCharsets.ISO_8859_1;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr117, i2, i3, charset);
    }

    /* JADX WARN: Code duplicated, block: B:141:0x0250  */
    /* JADX WARN: Code duplicated, block: B:144:0x0255  */
    /* JADX WARN: Code duplicated, block: B:147:0x025b  */
    /* JADX WARN: Code duplicated, block: B:148:0x025f  */
    /* JADX WARN: Code duplicated, block: B:149:0x0267  */
    /* JADX WARN: Code duplicated, block: B:151:0x026d  */
    /* JADX WARN: Code duplicated, block: B:153:0x0276 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x0278  */
    /* JADX WARN: Code duplicated, block: B:155:0x0282  */
    /* JADX WARN: Code duplicated, block: B:156:0x028f  */
    /* JADX WARN: Code duplicated, block: B:158:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:159:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:161:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:163:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:165:0x02c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:188:0x0332  */
    /* JADX WARN: Code duplicated, block: B:191:0x0343  */
    /* JADX WARN: Code duplicated, block: B:193:0x034c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:194:0x034e  */
    /* JADX WARN: Code duplicated, block: B:196:0x0355  */
    /* JADX WARN: Code duplicated, block: B:197:0x0367  */
    /* JADX WARN: Code duplicated, block: B:199:0x038d  */
    /* JADX WARN: Code duplicated, block: B:205:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:210:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:212:0x03be  */
    /* JADX WARN: Code duplicated, block: B:214:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:216:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:221:0x03de  */
    /* JADX WARN: Code duplicated, block: B:223:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:225:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:226:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:230:0x040e  */
    /* JADX WARN: Code duplicated, block: B:232:0x041c  */
    /* JADX WARN: Code duplicated, block: B:237:0x043b  */
    /* JADX WARN: Code duplicated, block: B:239:0x0445  */
    /* JADX WARN: Code duplicated, block: B:245:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x0329 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x0391 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x040a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x0437 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x0461 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:221:0x03de, please report this as an issue */
    @Override // defpackage.xf2
    public long K1() {
        char c;
        char c2;
        char c3;
        byte b;
        long j;
        int i;
        int i2;
        byte b2;
        int i3;
        byte b3;
        int i4;
        char c4;
        byte b4;
        byte b5;
        int i5;
        int i6;
        char cR;
        int i7;
        char cS;
        long j2;
        long j3;
        int i8;
        int i9;
        char c5;
        String strC0;
        byte[] bArr = this.w;
        char c6 = this.d;
        if (c6 != '\"' && c6 != '\'') {
            if ((this.a.p & xf2$d.AllowUnQuotedFieldNames.mask) != 0 && xf2.x0(c6)) {
                return L1();
            }
            if (this.d == '}' || B0()) {
                return -1L;
            }
            he2.a(s0((this.d != '[' || this.A <= 0 || (strC0 = c0()) == null) ? "illegal fieldName input" + this.d : "illegal fieldName input " + this.d + ", previous fieldName " + strC0));
            return 0L;
        }
        this.D = true;
        this.f = false;
        int i10 = this.c;
        this.A = i10;
        int i11 = i10 + 9;
        if (i11 < this.z) {
            char c7 = bArr[i10];
            if (c7 != c6) {
                c = '8';
                int i12 = i10 + 1;
                c2 = '0';
                char c8 = bArr[i12];
                if (c8 != c6 || c7 == '\\' || c7 <= 0) {
                    int i13 = i10 + 2;
                    c3 = '(';
                    char c9 = bArr[i13];
                    if (c9 != c6 || c7 == '\\' || c8 == '\\' || c7 < 0 || c8 <= 0) {
                        int i14 = i10 + 3;
                        b = 32;
                        char c10 = bArr[i14];
                        if (c10 != c6 || c7 == '\\' || c8 == '\\' || c9 == '\\' || c7 < 0 || c8 < 0 || c9 <= 0) {
                            int i15 = i10 + 4;
                            char c11 = bArr[i15];
                            if (c11 != c6 || c7 == '\\' || c8 == '\\' || c9 == '\\' || c10 == '\\' || c7 < 0 || c8 < 0 || c9 < 0 || c10 <= 0) {
                                int i16 = i10 + 5;
                                char c12 = bArr[i16];
                                if (c12 != c6 || c7 == '\\' || c8 == '\\' || c9 == '\\' || c10 == '\\' || c11 == '\\' || c7 < 0 || c8 < 0 || c9 < 0 || c10 < 0 || c11 <= 0) {
                                    int i17 = i10 + 6;
                                    char c13 = bArr[i17];
                                    if (c13 != c6 || c7 == '\\' || c8 == '\\' || c9 == '\\' || c10 == '\\' || c11 == '\\' || c12 == '\\' || c7 < 0 || c8 < 0 || c9 < 0 || c10 < 0 || c11 < 0 || c12 <= 0) {
                                        int i18 = i10 + 7;
                                        char c14 = bArr[i18];
                                        if (c14 != c6 || c7 == '\\') {
                                            c5 = c8;
                                        } else {
                                            c5 = c8;
                                            if (c5 != '\\' && c9 != '\\' && c10 != '\\' && c11 != '\\' && c12 != '\\' && c13 != '\\' && c7 >= 0 && c5 >= 0 && c9 >= 0 && c10 >= 0 && c11 >= 0 && c12 >= 0 && c13 > 0) {
                                                j = (((long) c13) << 48) + (((long) c12) << 40) + (((long) c11) << 32) + ((long) (c10 << 24)) + ((long) (c9 << 16)) + ((long) (c5 << '\b')) + ((long) c7);
                                                this.C = 7;
                                                this.B = i18;
                                                i10 += 8;
                                            }
                                        }
                                        int i19 = i10 + 8;
                                        if (bArr[i19] == c6 && c7 != '\\' && c5 != '\\' && c9 != '\\' && c10 != '\\' && c11 != 92 && c12 != '\\' && c13 != '\\' && c14 != '\\' && c7 >= 0 && c5 >= 0 && c9 >= 0 && c10 >= 0 && c11 >= 0 && c12 >= 0 && c13 >= 0 && c14 > 0) {
                                            this.C = 8;
                                            this.B = i19;
                                            i10 = i11;
                                            j = ((long) c7) + (((long) c14) << 56) + (((long) c13) << 48) + (((long) c12) << 40) + (((long) c11) << 32) + ((long) (c10 << 24)) + ((long) (c9 << 16)) + ((long) (c5 << '\b'));
                                        }
                                    } else {
                                        j = ((long) c7) + (((long) c12) << 40) + (((long) c11) << 32) + ((long) (c10 << 24)) + ((long) (c9 << 16)) + ((long) (c8 << '\b'));
                                        this.C = 6;
                                        this.B = i17;
                                        i10 += 7;
                                    }
                                } else {
                                    j = ((long) c7) + (((long) c11) << 32) + ((long) (c10 << 24)) + ((long) (c9 << 16)) + ((long) (c8 << '\b'));
                                    this.C = 5;
                                    this.B = i16;
                                    i10 += 6;
                                }
                            } else {
                                j = (c10 << 24) + (c9 << 16) + (c8 << '\b') + c7;
                                this.C = 4;
                                this.B = i15;
                                i10 += 5;
                            }
                        } else {
                            j = (c9 << 16) + (c8 << '\b') + c7;
                            this.C = 3;
                            this.B = i14;
                            i10 += 4;
                        }
                    } else {
                        j = (c8 << '\b') + c7;
                        this.C = 2;
                        this.B = i13;
                        i10 += 3;
                        b = 32;
                    }
                } else {
                    j = c7;
                    this.C = 1;
                    this.B = i12;
                    i10 += 2;
                }
                i = 120;
                i2 = 117;
                if (j == 0) {
                    i7 = 0;
                    while (i10 < this.z) {
                        cS = bArr[i10];
                        if (cS != c6) {
                            if (cS == '\\') {
                                this.f = true;
                                i8 = i10 + 1;
                                i9 = bArr[i8];
                                if (i9 == 117) {
                                    byte b6 = bArr[i10 + 2];
                                    byte b7 = bArr[i10 + 3];
                                    byte b8 = bArr[i10 + 4];
                                    i10 += 5;
                                    cS = xf2.S(b6, b7, b8, bArr[i10]);
                                } else if (i9 != 120) {
                                    i10 = i8;
                                    cS = l(i9);
                                } else {
                                    byte b9 = bArr[i10 + 2];
                                    i10 += 3;
                                    cS = xf2.R(b9, bArr[i10]);
                                }
                                if (cS > 255) {
                                    this.D = false;
                                }
                            } else if (cS != 65475 || cS == 65474) {
                                i10++;
                                cS = (char) (((cS & 31) << 6) | (bArr[i10] & Command.COMMAND_GESTURE_DISABLED));
                                this.D = false;
                            }
                            if (cS <= 255 || cS < 0 || i7 >= 8 || (i7 == 0 && cS == 0)) {
                                i10 = this.A;
                                j = 0;
                            } else {
                                switch (i7) {
                                    case 0:
                                        j = (byte) cS;
                                        break;
                                    case 1:
                                        j = ((long) (((byte) cS) << 8)) + (j & 255);
                                        break;
                                    case 2:
                                        j2 = ((byte) cS) << Command.INFO_FW_CHECKSUM;
                                        j3 = 65535;
                                        j = j2 + (j & j3);
                                        break;
                                    case 3:
                                        j2 = ((byte) cS) << 24;
                                        j3 = 16777215;
                                        j = j2 + (j & j3);
                                        break;
                                    case 4:
                                        j2 = ((long) ((byte) cS)) << b;
                                        j3 = 4294967295L;
                                        j = j2 + (j & j3);
                                        break;
                                    case 5:
                                        j2 = ((long) ((byte) cS)) << c3;
                                        j3 = 1099511627775L;
                                        j = j2 + (j & j3);
                                        break;
                                    case 6:
                                        j2 = ((long) ((byte) cS)) << c2;
                                        j3 = 281474976710655L;
                                        j = j2 + (j & j3);
                                        break;
                                    case 7:
                                        j2 = ((long) ((byte) cS)) << c;
                                        j3 = 72057594037927935L;
                                        j = j2 + (j & j3);
                                        break;
                                    default:
                                        break;
                                }
                                i10++;
                                i7++;
                            }
                        } else if (i7 == 0) {
                            i10 = this.A;
                        } else {
                            this.C = i7;
                            this.B = i10;
                            i10++;
                        }
                    }
                }
                if (j == 0) {
                    j = -3750763034362895579L;
                    i4 = 0;
                    while (true) {
                        c4 = bArr[i10];
                        if (c4 == '\\') {
                            this.f = true;
                            i5 = i10 + 1;
                            i6 = bArr[i5];
                            if (i6 == i2) {
                                byte b10 = bArr[i10 + 2];
                                byte b11 = bArr[i10 + 3];
                                byte b12 = bArr[i10 + 4];
                                int i20 = i10 + 5;
                                char cS2 = xf2.S(b10, b11, b12, bArr[i20]);
                                i5 = i20;
                                cR = cS2;
                            } else if (i6 != i) {
                                cR = l(i6);
                            } else {
                                byte b13 = bArr[i10 + 2];
                                int i21 = i10 + 3;
                                cR = xf2.R(b13, bArr[i21]);
                                i5 = i21;
                            }
                            j = (j ^ ((long) cR)) * 1099511628211L;
                            i10 = i5 + 1;
                        } else if (c4 == c6) {
                            this.C = i4;
                            this.B = i10;
                            i10++;
                        } else {
                            if (c4 >= 0) {
                                i10++;
                            } else {
                                switch ((c4 & 255) >> 4) {
                                    case 12:
                                    case 13:
                                        b4 = bArr[i10 + 1];
                                        if ((b4 & 192) != 128) {
                                            cg2.a("malformed input around byte ", i10);
                                            return 0L;
                                        }
                                        c4 = (char) ((b4 & Command.COMMAND_GESTURE_DISABLED) | ((c4 & 31) << 6));
                                        i10 += 2;
                                        this.D = false;
                                        break;
                                        break;
                                    case 14:
                                        b5 = bArr[i10 + 1];
                                        byte b14 = bArr[i10 + 2];
                                        if ((b5 & 192) == 128 || (b14 & 192) != 128) {
                                            cg2.a("malformed input around byte ", i10);
                                            return 0L;
                                        }
                                        c4 = (char) (((b5 & Command.COMMAND_GESTURE_DISABLED) << 6) | ((c4 & 15) << 12) | (b14 & Command.COMMAND_GESTURE_DISABLED));
                                        i10 += 3;
                                        this.D = false;
                                        break;
                                    default:
                                        cg2.a("malformed input around byte ", i10);
                                        return 0L;
                                }
                            }
                            j = (((long) c4) ^ j) * 1099511628211L;
                        }
                        i4++;
                        b = b;
                        i = 120;
                        i2 = 117;
                    }
                }
                b2 = bArr[i10];
                while (b2 <= b && ((1 << b2) & 4294981376L) != 0) {
                    i10++;
                    b2 = bArr[i10];
                    b = 32;
                }
                if (b2 != 58) {
                    he2.a(s0("expect ':', but " + ((int) b2)));
                    return 0L;
                }
                i3 = i10 + 1;
                if (i3 == this.z) {
                    b3 = 26;
                } else {
                    b3 = bArr[i3];
                }
                while (b3 <= 32 && ((1 << b3) & 4294981376L) != 0) {
                    i3++;
                    b3 = bArr[i3];
                }
                this.c = i3 + 1;
                this.d = (char) b3;
                return j;
            }
            j = 0;
            c = '8';
            c2 = '0';
            c3 = '(';
            b = 32;
            i = 120;
            i2 = 117;
            if (j == 0) {
                i7 = 0;
                while (i10 < this.z) {
                    cS = bArr[i10];
                    if (cS != c6) {
                        if (cS == '\\') {
                            this.f = true;
                            i8 = i10 + 1;
                            i9 = bArr[i8];
                            if (i9 == 117) {
                                byte b15 = bArr[i10 + 2];
                                byte b16 = bArr[i10 + 3];
                                byte b17 = bArr[i10 + 4];
                                i10 += 5;
                                cS = xf2.S(b15, b16, b17, bArr[i10]);
                            } else if (i9 != 120) {
                                i10 = i8;
                                cS = l(i9);
                            } else {
                                byte b18 = bArr[i10 + 2];
                                i10 += 3;
                                cS = xf2.R(b18, bArr[i10]);
                            }
                            if (cS > 255) {
                                this.D = false;
                            }
                        } else if (cS != 65475) {
                            i10++;
                            cS = (char) (((cS & 31) << 6) | (bArr[i10] & Command.COMMAND_GESTURE_DISABLED));
                            this.D = false;
                        } else {
                            i10++;
                            cS = (char) (((cS & 31) << 6) | (bArr[i10] & Command.COMMAND_GESTURE_DISABLED));
                            this.D = false;
                        }
                        if (cS <= 255) {
                        }
                        i10 = this.A;
                        j = 0;
                    } else if (i7 == 0) {
                        i10 = this.A;
                    } else {
                        this.C = i7;
                        this.B = i10;
                        i10++;
                    }
                }
            }
            if (j == 0) {
                j = -3750763034362895579L;
                i4 = 0;
                while (true) {
                    c4 = bArr[i10];
                    if (c4 == '\\') {
                        this.f = true;
                        i5 = i10 + 1;
                        i6 = bArr[i5];
                        if (i6 == i2) {
                            byte b19 = bArr[i10 + 2];
                            byte b110 = bArr[i10 + 3];
                            byte b111 = bArr[i10 + 4];
                            int i22 = i10 + 5;
                            char cS3 = xf2.S(b19, b110, b111, bArr[i22]);
                            i5 = i22;
                            cR = cS3;
                        } else if (i6 != i) {
                            cR = l(i6);
                        } else {
                            byte b112 = bArr[i10 + 2];
                            int i23 = i10 + 3;
                            cR = xf2.R(b112, bArr[i23]);
                            i5 = i23;
                        }
                        j = (j ^ ((long) cR)) * 1099511628211L;
                        i10 = i5 + 1;
                    } else if (c4 == c6) {
                        this.C = i4;
                        this.B = i10;
                        i10++;
                    } else {
                        if (c4 >= 0) {
                            i10++;
                        } else {
                            switch ((c4 & 255) >> 4) {
                                case 12:
                                case 13:
                                    b4 = bArr[i10 + 1];
                                    if ((b4 & 192) != 128) {
                                        cg2.a("malformed input around byte ", i10);
                                        return 0L;
                                    }
                                    c4 = (char) ((b4 & Command.COMMAND_GESTURE_DISABLED) | ((c4 & 31) << 6));
                                    i10 += 2;
                                    this.D = false;
                                    break;
                                    break;
                                case 14:
                                    b5 = bArr[i10 + 1];
                                    byte b113 = bArr[i10 + 2];
                                    if ((b5 & 192) == 128) {
                                    }
                                    cg2.a("malformed input around byte ", i10);
                                    return 0L;
                                default:
                                    cg2.a("malformed input around byte ", i10);
                                    return 0L;
                            }
                        }
                        j = (((long) c4) ^ j) * 1099511628211L;
                    }
                    i4++;
                    b = b;
                    i = 120;
                    i2 = 117;
                }
            }
            b2 = bArr[i10];
            while (b2 <= b) {
                i10++;
                b2 = bArr[i10];
                b = 32;
            }
            if (b2 != 58) {
                he2.a(s0("expect ':', but " + ((int) b2)));
                return 0L;
            }
            i3 = i10 + 1;
            if (i3 == this.z) {
                b3 = 26;
            } else {
                b3 = bArr[i3];
            }
            while (b3 <= 32) {
                i3++;
                b3 = bArr[i3];
            }
            this.c = i3 + 1;
            this.d = (char) b3;
            return j;
        }
        c = '8';
        c2 = '0';
        c3 = '(';
        b = 32;
        j = 0;
        i = 120;
        i2 = 117;
        if (j == 0) {
            i7 = 0;
            while (i10 < this.z) {
                cS = bArr[i10];
                if (cS != c6) {
                    if (cS == '\\') {
                        this.f = true;
                        i8 = i10 + 1;
                        i9 = bArr[i8];
                        if (i9 == 117) {
                            byte b114 = bArr[i10 + 2];
                            byte b115 = bArr[i10 + 3];
                            byte b116 = bArr[i10 + 4];
                            i10 += 5;
                            cS = xf2.S(b114, b115, b116, bArr[i10]);
                        } else if (i9 != 120) {
                            i10 = i8;
                            cS = l(i9);
                        } else {
                            byte b117 = bArr[i10 + 2];
                            i10 += 3;
                            cS = xf2.R(b117, bArr[i10]);
                        }
                        if (cS > 255) {
                            this.D = false;
                        }
                    } else if (cS != 65475) {
                        i10++;
                        cS = (char) (((cS & 31) << 6) | (bArr[i10] & Command.COMMAND_GESTURE_DISABLED));
                        this.D = false;
                    } else {
                        i10++;
                        cS = (char) (((cS & 31) << 6) | (bArr[i10] & Command.COMMAND_GESTURE_DISABLED));
                        this.D = false;
                    }
                    if (cS <= 255) {
                    }
                    i10 = this.A;
                    j = 0;
                } else if (i7 == 0) {
                    i10 = this.A;
                } else {
                    this.C = i7;
                    this.B = i10;
                    i10++;
                }
            }
        }
        if (j == 0) {
            j = -3750763034362895579L;
            i4 = 0;
            while (true) {
                c4 = bArr[i10];
                if (c4 == '\\') {
                    this.f = true;
                    i5 = i10 + 1;
                    i6 = bArr[i5];
                    if (i6 == i2) {
                        byte b118 = bArr[i10 + 2];
                        byte b119 = bArr[i10 + 3];
                        byte b1110 = bArr[i10 + 4];
                        int i24 = i10 + 5;
                        char cS4 = xf2.S(b118, b119, b1110, bArr[i24]);
                        i5 = i24;
                        cR = cS4;
                    } else if (i6 != i) {
                        cR = l(i6);
                    } else {
                        byte b1111 = bArr[i10 + 2];
                        int i25 = i10 + 3;
                        cR = xf2.R(b1111, bArr[i25]);
                        i5 = i25;
                    }
                    j = (j ^ ((long) cR)) * 1099511628211L;
                    i10 = i5 + 1;
                } else if (c4 == c6) {
                    this.C = i4;
                    this.B = i10;
                    i10++;
                } else {
                    if (c4 >= 0) {
                        i10++;
                    } else {
                        switch ((c4 & 255) >> 4) {
                            case 12:
                            case 13:
                                b4 = bArr[i10 + 1];
                                if ((b4 & 192) != 128) {
                                    cg2.a("malformed input around byte ", i10);
                                    return 0L;
                                }
                                c4 = (char) ((b4 & Command.COMMAND_GESTURE_DISABLED) | ((c4 & 31) << 6));
                                i10 += 2;
                                this.D = false;
                                break;
                                break;
                            case 14:
                                b5 = bArr[i10 + 1];
                                byte b1112 = bArr[i10 + 2];
                                if ((b5 & 192) == 128) {
                                }
                                cg2.a("malformed input around byte ", i10);
                                return 0L;
                            default:
                                cg2.a("malformed input around byte ", i10);
                                return 0L;
                        }
                    }
                    j = (((long) c4) ^ j) * 1099511628211L;
                }
                i4++;
                b = b;
                i = 120;
                i2 = 117;
            }
        }
        b2 = bArr[i10];
        while (b2 <= b) {
            i10++;
            b2 = bArr[i10];
            b = 32;
        }
        if (b2 != 58) {
            he2.a(s0("expect ':', but " + ((int) b2)));
            return 0L;
        }
        i3 = i10 + 1;
        if (i3 == this.z) {
            b3 = 26;
        } else {
            b3 = bArr[i3];
        }
        while (b3 <= 32) {
            i3++;
            b3 = bArr[i3];
        }
        this.c = i3 + 1;
        this.d = (char) b3;
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    @Override // defpackage.xf2
    public final ZonedDateTime K2(int i) {
        ZonedDateTime zonedDateTimeG0;
        byte[] bArr;
        int i2;
        byte[] bArr2;
        int i3;
        byte[] bArr3;
        int i4;
        if (!F0()) {
            he2.a("date only support string input");
            return null;
        }
        if (i < 19) {
            return null;
        }
        if (i == 30) {
            byte[] bArr4 = this.w;
            int i5 = this.c;
            if (bArr4[i5 + 29] == 90) {
                zonedDateTimeG0 = ZonedDateTime.of(bo0.e0(bArr4, i5), ZoneOffset.UTC);
            } else if (i == 29) {
                bArr3 = this.w;
                i4 = this.c;
                if (bArr3[i4 + 28] == 90) {
                    zonedDateTimeG0 = ZonedDateTime.of(bo0.c0(bArr3, i4), ZoneOffset.UTC);
                } else if (i == 28) {
                    bArr2 = this.w;
                    i3 = this.c;
                    if (bArr2[i3 + 27] == 90) {
                        zonedDateTimeG0 = ZonedDateTime.of(bo0.a0(bArr2, i3), ZoneOffset.UTC);
                    } else if (i == 27) {
                        bArr = this.w;
                        i2 = this.c;
                        if (bArr[i2 + 26] == 90) {
                            zonedDateTimeG0 = ZonedDateTime.of(bo0.Y(bArr, i2), ZoneOffset.UTC);
                        } else {
                            zonedDateTimeG0 = bo0.G0(this.w, this.c, i, this.a.o);
                        }
                    } else {
                        zonedDateTimeG0 = bo0.G0(this.w, this.c, i, this.a.o);
                    }
                } else if (i == 27) {
                    bArr = this.w;
                    i2 = this.c;
                    if (bArr[i2 + 26] == 90) {
                        zonedDateTimeG0 = ZonedDateTime.of(bo0.Y(bArr, i2), ZoneOffset.UTC);
                    } else {
                        zonedDateTimeG0 = bo0.G0(this.w, this.c, i, this.a.o);
                    }
                } else {
                    zonedDateTimeG0 = bo0.G0(this.w, this.c, i, this.a.o);
                }
            } else if (i == 28) {
                bArr2 = this.w;
                i3 = this.c;
                if (bArr2[i3 + 27] == 90) {
                    zonedDateTimeG0 = ZonedDateTime.of(bo0.a0(bArr2, i3), ZoneOffset.UTC);
                } else if (i == 27) {
                    bArr = this.w;
                    i2 = this.c;
                    if (bArr[i2 + 26] == 90) {
                        zonedDateTimeG0 = ZonedDateTime.of(bo0.Y(bArr, i2), ZoneOffset.UTC);
                    } else {
                        zonedDateTimeG0 = bo0.G0(this.w, this.c, i, this.a.o);
                    }
                } else {
                    zonedDateTimeG0 = bo0.G0(this.w, this.c, i, this.a.o);
                }
            } else if (i == 27) {
                bArr = this.w;
                i2 = this.c;
                if (bArr[i2 + 26] == 90) {
                    zonedDateTimeG0 = ZonedDateTime.of(bo0.Y(bArr, i2), ZoneOffset.UTC);
                } else {
                    zonedDateTimeG0 = bo0.G0(this.w, this.c, i, this.a.o);
                }
            } else {
                zonedDateTimeG0 = bo0.G0(this.w, this.c, i, this.a.o);
            }
        } else if (i == 29) {
            bArr3 = this.w;
            i4 = this.c;
            if (bArr3[i4 + 28] == 90) {
                zonedDateTimeG0 = ZonedDateTime.of(bo0.c0(bArr3, i4), ZoneOffset.UTC);
            } else if (i == 28) {
                bArr2 = this.w;
                i3 = this.c;
                if (bArr2[i3 + 27] == 90) {
                    zonedDateTimeG0 = ZonedDateTime.of(bo0.a0(bArr2, i3), ZoneOffset.UTC);
                } else if (i == 27) {
                    bArr = this.w;
                    i2 = this.c;
                    if (bArr[i2 + 26] == 90) {
                        zonedDateTimeG0 = ZonedDateTime.of(bo0.Y(bArr, i2), ZoneOffset.UTC);
                    } else {
                        zonedDateTimeG0 = bo0.G0(this.w, this.c, i, this.a.o);
                    }
                } else {
                    zonedDateTimeG0 = bo0.G0(this.w, this.c, i, this.a.o);
                }
            } else if (i == 27) {
                bArr = this.w;
                i2 = this.c;
                if (bArr[i2 + 26] == 90) {
                    zonedDateTimeG0 = ZonedDateTime.of(bo0.Y(bArr, i2), ZoneOffset.UTC);
                } else {
                    zonedDateTimeG0 = bo0.G0(this.w, this.c, i, this.a.o);
                }
            } else {
                zonedDateTimeG0 = bo0.G0(this.w, this.c, i, this.a.o);
            }
        } else if (i == 28) {
            bArr2 = this.w;
            i3 = this.c;
            if (bArr2[i3 + 27] == 90) {
                zonedDateTimeG0 = ZonedDateTime.of(bo0.a0(bArr2, i3), ZoneOffset.UTC);
            } else if (i == 27) {
                bArr = this.w;
                i2 = this.c;
                if (bArr[i2 + 26] == 90) {
                    zonedDateTimeG0 = ZonedDateTime.of(bo0.Y(bArr, i2), ZoneOffset.UTC);
                } else {
                    zonedDateTimeG0 = bo0.G0(this.w, this.c, i, this.a.o);
                }
            } else {
                zonedDateTimeG0 = bo0.G0(this.w, this.c, i, this.a.o);
            }
        } else if (i == 27) {
            bArr = this.w;
            i2 = this.c;
            if (bArr[i2 + 26] == 90) {
                zonedDateTimeG0 = ZonedDateTime.of(bo0.Y(bArr, i2), ZoneOffset.UTC);
            } else {
                zonedDateTimeG0 = bo0.G0(this.w, this.c, i, this.a.o);
            }
        } else {
            zonedDateTimeG0 = bo0.G0(this.w, this.c, i, this.a.o);
        }
        if (zonedDateTimeG0 == null) {
            return null;
        }
        this.c += i + 1;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return zonedDateTimeG0;
    }

    @Override // defpackage.xf2
    public final long L1() {
        char c;
        long j;
        char c2;
        long j2;
        long j3;
        this.f = false;
        this.A = this.c - 1;
        char c3 = this.d;
        int i = 0;
        long j4 = 0;
        while (true) {
            int i2 = this.c;
            int i3 = this.z;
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
                                                byte[] bArr = this.w;
                                                int i4 = i2 + 1;
                                                this.c = i4;
                                                char c5 = (char) bArr[i2];
                                                this.d = c5;
                                                if (c5 == '\"' || c5 == ':' || c5 == '@' || c5 == '\\') {
                                                    cS = c5;
                                                } else if (c5 == 'u') {
                                                    int i5 = i2 + 2;
                                                    this.c = i5;
                                                    byte b = bArr[i4];
                                                    int i6 = i2 + 3;
                                                    this.c = i6;
                                                    byte b2 = bArr[i5];
                                                    int i7 = i2 + 4;
                                                    this.c = i7;
                                                    byte b3 = bArr[i6];
                                                    this.c = i2 + 5;
                                                    cS = xf2.S(b, b2, b3, bArr[i7]);
                                                    this.d = cS;
                                                } else if (c5 == 'x') {
                                                    int i8 = i2 + 2;
                                                    this.c = i8;
                                                    byte b4 = bArr[i4];
                                                    this.c = i2 + 3;
                                                    cS = xf2.R(b4, bArr[i8]);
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
                                            if (cS <= 127 && i < 8 && !(i == 0 && cS == 0)) {
                                                byte b5 = (byte) cS;
                                                switch (i) {
                                                    case 0:
                                                        j4 = b5;
                                                        break;
                                                    case 1:
                                                        j2 = b5 << 8;
                                                        j3 = 255;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 2:
                                                        j2 = b5 << Command.INFO_FW_CHECKSUM;
                                                        j3 = 65535;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 3:
                                                        j2 = b5 << 24;
                                                        j3 = 16777215;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 4:
                                                        j2 = ((long) b5) << 32;
                                                        j3 = 4294967295L;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 5:
                                                        j2 = ((long) b5) << 40;
                                                        j3 = 1099511627775L;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 6:
                                                        j2 = ((long) b5) << 48;
                                                        j3 = 281474976710655L;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 7:
                                                        j2 = ((long) b5) << 56;
                                                        j3 = 72057594037927935L;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                }
                                                int i9 = this.c;
                                                if (i9 < this.z) {
                                                    byte[] bArr2 = this.w;
                                                    this.c = i9 + 1;
                                                    c4 = (char) bArr2[i9];
                                                }
                                                this.d = c4;
                                                i++;
                                            } else {
                                                this.d = c3;
                                                this.c = this.A + 1;
                                                j4 = 0;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                }
                this.C = i;
                if (cS == 26) {
                    this.B = i2;
                } else {
                    this.B = i2 - 1;
                }
                while (true) {
                    char c6 = this.d;
                    if (c6 <= ' ' && ((1 << c6) & 4294981376L) != 0) {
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
                        byte[] bArr3 = this.w;
                        int i11 = this.c;
                        int i12 = i11 + 1;
                        this.c = i12;
                        char cS2 = (char) bArr3[i11];
                        this.d = cS2;
                        if (cS2 != '\"' && cS2 != ':' && cS2 != '@') {
                            if (cS2 != '\\') {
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
                                        char c7 = (char) bArr3[i12];
                                        this.c = i11 + 3;
                                        cS2 = xf2.R(c7, (char) bArr3[i13]);
                                        this.d = cS2;
                                    }
                                } else {
                                    int i14 = i11 + 2;
                                    this.c = i14;
                                    char c8 = (char) bArr3[i12];
                                    int i15 = i11 + 3;
                                    this.c = i15;
                                    char c9 = (char) bArr3[i14];
                                    int i16 = i11 + 4;
                                    this.c = i16;
                                    char c10 = (char) bArr3[i15];
                                    this.c = i11 + 5;
                                    cS2 = xf2.S(c8, c9, c10, (char) bArr3[i16]);
                                    this.d = cS2;
                                }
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
                                                if (i17 >= this.z) {
                                                    c2 = 26;
                                                } else {
                                                    byte[] bArr4 = this.w;
                                                    this.c = i17 + 1;
                                                    c2 = (char) bArr4[i17];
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
                this.C = i10;
                int i18 = this.c;
                if (c == 26) {
                    this.B = i18;
                } else {
                    this.B = i18 - 1;
                }
                while (true) {
                    char c11 = this.d;
                    if (c11 <= ' ' && ((1 << c11) & 4294981376L) != 0) {
                        N0();
                    }
                }
            }
            if (this.d == ':') {
                int i19 = this.c;
                if (i19 == this.z) {
                    this.d = JSONLexer.EOI;
                } else {
                    byte[] bArr5 = this.w;
                    this.c = i19 + 1;
                    this.d = (char) bArr5[i19];
                }
                while (true) {
                    char c12 = this.d;
                    if (c12 <= ' ' && ((1 << c12) & 4294981376L) != 0) {
                        int i20 = this.c;
                        if (i20 == this.z) {
                            this.d = JSONLexer.EOI;
                            return j4;
                        }
                        byte[] bArr6 = this.w;
                        this.c = i20 + 1;
                        this.d = (char) bArr6[i20];
                    }
                }
            }
            return j4;
        }
    }

    @Override // defpackage.xf2
    public void N0() {
        int i;
        int i2;
        int i3;
        int i4;
        byte[] bArr = this.w;
        int i5 = this.c;
        if (i5 >= this.z) {
            this.d = JSONLexer.EOI;
            return;
        }
        byte b = bArr[i5];
        while (true) {
            if (b != 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                if (b >= 0) {
                    this.c = i5 + 1;
                    this.d = (char) b;
                    while (this.d == '/' && (i4 = this.c) < bArr.length && bArr[i4] == 47) {
                        N2();
                    }
                    return;
                }
                switch ((b & Command.INFO_MAX_PACKET_SIZE) >> 4) {
                    case 12:
                    case 13:
                        i = i5 + 2;
                        byte b2 = bArr[i5 + 1];
                        if ((b2 & 192) != 128) {
                            cg2.a("malformed input around byte ", i);
                            return;
                        }
                        i2 = (b2 & Command.COMMAND_GESTURE_DISABLED) | ((b & Command.INFO_BASS_ENGINE_VALUE) << 6);
                        break;
                    case 14:
                        i = i5 + 3;
                        byte b3 = bArr[i5 + 1];
                        int i6 = i5 + 2;
                        byte b4 = bArr[i6];
                        if ((b3 & 192) != 128 || (b4 & 192) != 128) {
                            cg2.a("malformed input around byte ", i6);
                            return;
                        }
                        i2 = ((b & 15) << 12) | ((b3 & Command.COMMAND_GESTURE_DISABLED) << 6) | (b4 & Command.COMMAND_GESTURE_DISABLED);
                        break;
                    default:
                        cg2.a("malformed input around byte ", i5);
                        return;
                }
                this.c = i;
                this.d = (char) i2;
                while (this.d == '/' && (i3 = this.c) < bArr.length && bArr[i3] == 47) {
                    N2();
                }
                return;
            }
            i5++;
            if (i5 >= this.z) {
                this.d = JSONLexer.EOI;
                return;
            }
            b = bArr[i5];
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
                if (i2 >= this.z) {
                    this.d = JSONLexer.EOI;
                    return;
                }
                this.d = (char) this.w[i2];
                while (true) {
                    char c2 = this.d;
                    if (c2 > ' ' || ((1 << c2) & 4294981376L) == 0) {
                        break;
                    }
                    int i3 = this.c + 1;
                    this.c = i3;
                    if (i3 >= this.z) {
                        this.d = JSONLexer.EOI;
                        return;
                    }
                    this.d = (char) this.w[i3];
                }
                this.c++;
                return;
            }
            int i4 = i + 1;
            this.c = i4;
            if (i4 >= this.z) {
                this.d = JSONLexer.EOI;
                return;
            }
            this.d = (char) this.w[i4];
        }
    }

    @Override // defpackage.xf2
    public boolean O0() {
        int i;
        int i2;
        byte[] bArr = this.w;
        int i3 = this.c;
        char c = this.d;
        if (c == '}' || c == 26) {
            he2.a(r0());
            return false;
        }
        if (c != ']') {
            return false;
        }
        if (i3 >= this.z) {
            this.c = i3;
            this.d = JSONLexer.EOI;
            return true;
        }
        int i4 = bArr[i3];
        while (true) {
            if (i4 != 0 && (i4 > 32 || ((1 << i4) & 4294981376L) == 0)) {
                break;
            }
            i3++;
            if (i3 >= this.z) {
                this.c = i3;
                this.d = JSONLexer.EOI;
                return true;
            }
            i4 = bArr[i3];
        }
        if (i4 == 44) {
            this.e = true;
            i3++;
            i4 = bArr[i3];
            while (true) {
                if (i4 != 0 && (i4 > 32 || ((1 << i4) & 4294981376L) == 0)) {
                    break;
                }
                i3++;
                if (i3 >= this.z) {
                    this.c = i3;
                    this.d = JSONLexer.EOI;
                    return true;
                }
                i4 = bArr[i3];
            }
        }
        if (i4 >= 0) {
            i2 = i3 + 1;
        } else {
            switch ((i4 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) >> 4) {
                case 12:
                case 13:
                    i = i3 + 2;
                    char c2 = bArr[i3 + 1];
                    if ((c2 & 192) != 128) {
                        cg2.a("malformed input around byte ", i);
                        return false;
                    }
                    i4 = ((i4 & 31) << 6) | (c2 & '?');
                    break;
                    break;
                case 14:
                    i = i3 + 3;
                    char c3 = bArr[i3 + 1];
                    int i5 = i3 + 2;
                    char c4 = bArr[i5];
                    if ((c3 & 192) != 128 || (c4 & 192) != 128) {
                        cg2.a("malformed input around byte ", i5);
                        return false;
                    }
                    i4 = (c4 & '?') | ((i4 & 15) << 12) | ((c3 & '?') << 6);
                    break;
                    break;
                default:
                    cg2.a("malformed input around byte ", i3);
                    return false;
            }
            i2 = i;
        }
        this.c = i2;
        this.d = (char) i4;
        while (this.d == '/' && i2 < bArr.length && bArr[i2] == '/') {
            N2();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:167:0x02d0 A[PHI: r4
  0x02d0: PHI (r4v13 float) = (r4v12 float), (r4v16 float) binds: [B:172:0x02e0, B:166:0x02ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:168:0x02d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:171:0x02da  */
    @Override // defpackage.xf2
    public final float O1() {
        char c;
        char c2;
        float f;
        boolean z;
        float fE;
        boolean z2;
        boolean z3;
        char c3;
        float[] fArr;
        int i = 0;
        this.h = false;
        char c4 = this.d;
        float f2 = BitmapDescriptorFactory.HUE_RED;
        if (c4 == '\"' || c4 == '\'') {
            byte[] bArr = this.w;
            int i2 = this.c;
            int i3 = i2 + 1;
            this.c = i3;
            c = (char) bArr[i2];
            this.d = c;
            if (c == c4) {
                if (i3 == this.z) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i2 + 2;
                    this.d = (char) bArr[i3];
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
            byte[] bArr2 = this.w;
            this.c = i4 + 1;
            this.d = (char) bArr2[i4];
        } else {
            this.j = false;
            if (c == '+') {
                byte[] bArr3 = this.w;
                this.c = i4 + 1;
                this.d = (char) bArr3[i4];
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
            if (i5 == this.z) {
                this.d = JSONLexer.EOI;
                this.c = i5 + 1;
                c2 = 26;
                break;
            }
            byte[] bArr4 = this.w;
            this.c = i5 + 1;
            this.d = (char) bArr4[i5];
            f2 = f;
        }
        this.m = (byte) 0;
        if (c2 == '.') {
            this.k = (byte) 2;
            byte[] bArr5 = this.w;
            int i6 = this.c;
            this.c = i6 + 1;
            this.d = (char) bArr5[i6];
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
                if (i7 == this.z) {
                    this.d = JSONLexer.EOI;
                    this.c = i7 + 1;
                    c2 = 26;
                    break;
                }
                byte[] bArr6 = this.w;
                this.c = i7 + 1;
                this.d = (char) bArr6[i7];
            }
        }
        if (c2 == 'e' || c2 == 'E') {
            byte[] bArr7 = this.w;
            int i8 = this.c;
            int i9 = i8 + 1;
            this.c = i9;
            char c5 = (char) bArr7[i8];
            this.d = c5;
            if (c5 == '-') {
                this.c = i8 + 2;
                this.d = (char) bArr7[i9];
                z = true;
                i = 0;
            } else {
                if (c5 == '+') {
                    this.c = i8 + 2;
                    this.d = (char) bArr7[i9];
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
                if (i10 == this.z) {
                    this.d = JSONLexer.EOI;
                    this.c = i10 + 1;
                    c2 = 26;
                    break;
                }
                byte[] bArr8 = this.w;
                this.c = i10 + 1;
                this.d = (char) bArr8[i10];
            }
            if (z) {
                i = -i;
            }
            this.l = (short) i;
            this.k = (byte) 2;
        }
        int i11 = this.c;
        if (i11 != i4) {
            fE = f;
            z2 = false;
        } else if (c2 == 'n') {
            byte[] bArr9 = this.w;
            int i12 = i11 + 1;
            this.c = i12;
            if (bArr9[i11] == 117) {
                int i13 = i11 + 2;
                this.c = i13;
                if (bArr9[i12] == 108) {
                    int i14 = i11 + 3;
                    this.c = i14;
                    if (bArr9[i13] == 108) {
                        if ((xf2$d.ErrorOnNullForPrimitives.mask & this.a.p) != 0) {
                            he2.a(s0("long value not support input null"));
                            return f;
                        }
                        this.h = true;
                        if (i14 == this.z) {
                            this.d = JSONLexer.EOI;
                            this.c = i11 + 4;
                        } else {
                            this.c = i11 + 4;
                            this.d = (char) bArr9[i14];
                        }
                        fE = f;
                        z2 = true;
                    }
                }
            }
            fE = f;
            z2 = false;
        } else {
            if (c2 == 't') {
                byte[] bArr10 = this.w;
                int i15 = i11 + 1;
                this.c = i15;
                if (bArr10[i11] == 114) {
                    int i16 = i11 + 2;
                    this.c = i16;
                    if (bArr10[i15] == 117) {
                        int i17 = i11 + 3;
                        this.c = i17;
                        if (bArr10[i16] == 101) {
                            if (i17 == this.z) {
                                this.d = JSONLexer.EOI;
                                this.c = i11 + 4;
                            } else {
                                this.c = i11 + 4;
                                this.d = (char) bArr10[i17];
                            }
                            fE = 1.0f;
                            z2 = true;
                        }
                    }
                }
            } else if (c2 == 'f') {
                byte[] bArr11 = this.w;
                int i18 = i11 + 1;
                this.c = i18;
                if (bArr11[i11] == 97) {
                    int i19 = i11 + 2;
                    this.c = i19;
                    if (bArr11[i18] == 108) {
                        int i20 = i11 + 3;
                        this.c = i20;
                        if (bArr11[i19] == 115) {
                            int i21 = i11 + 4;
                            this.c = i21;
                            if (bArr11[i20] == 101) {
                                if (i21 == this.z) {
                                    this.d = JSONLexer.EOI;
                                    this.c = i11 + 5;
                                } else {
                                    this.c = i11 + 5;
                                    this.d = (char) bArr11[i21];
                                }
                                fE = f;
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
                fE = f;
                z2 = true;
            }
            fE = f;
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
            if (i24 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                byte[] bArr12 = this.w;
                this.c = i24 + 1;
                this.d = (char) bArr12[i24];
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
                    fE = f3;
                    z2 = true;
                } else {
                    float f4 = j;
                    if (((long) f4) == j) {
                        if (i25 > 0) {
                            float[] fArr2 = ce2.v;
                            if (i25 < fArr2.length) {
                                fE = f4 / fArr2[i25];
                                if (this.j) {
                                    fE = -fE;
                                }
                            } else if (i25 < 0) {
                                fArr = ce2.v;
                                if (i25 > (-fArr.length)) {
                                    fE = fArr[-i25] * f4;
                                    if (this.j) {
                                        fE = -fE;
                                    }
                                }
                            }
                        } else if (i25 < 0) {
                            fArr = ce2.v;
                            if (i25 > (-fArr.length)) {
                                fE = fArr[-i25] * f4;
                                if (this.j) {
                                    fE = -fE;
                                }
                            }
                        }
                    }
                }
                if (!z2 && i25 > -128 && i25 < 128) {
                    fE = c55.g(this.j ? -1 : 1, j, i25);
                    z2 = true;
                }
            }
            if (z2) {
                z3 = true;
            } else if (strE2 != null) {
                try {
                    fE = Float.parseFloat(strE2);
                    z3 = true;
                } catch (NumberFormatException e) {
                    od2.a(r0(), e);
                    return f;
                }
            } else {
                z3 = true;
                fE = c55.E(this.w, i4 - 1, i23);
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
                if (i26 >= this.z) {
                    this.d = JSONLexer.EOI;
                } else {
                    byte[] bArr13 = this.w;
                    this.c = i26 + 1;
                    this.d = (char) bArr13[i26];
                }
            }
        }
        while (true) {
            c3 = this.d;
            if (c3 > ' ' || ((1 << c3) & 4294981376L) == 0) {
                break;
            }
            int i27 = this.c;
            if (i27 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                byte[] bArr14 = this.w;
                this.c = i27 + 1;
                this.d = (char) bArr14[i27];
            }
        }
        boolean z6 = c3 == ',' ? z3 : false;
        this.e = z6;
        if (z6) {
            int i28 = this.c;
            if (i28 >= this.z) {
                this.d = JSONLexer.EOI;
                return fE;
            }
            byte[] bArr15 = this.w;
            this.c = i28 + 1;
            this.d = (char) bArr15[i28];
            while (true) {
                char c8 = this.d;
                if (c8 > ' ' || ((1 << c8) & 4294981376L) == 0) {
                    break;
                }
                int i29 = this.c;
                if (i29 >= this.z) {
                    this.d = JSONLexer.EOI;
                } else {
                    byte[] bArr16 = this.w;
                    this.c = i29 + 1;
                    this.d = (char) bArr16[i29];
                }
            }
        }
        return fE;
    }

    @Override // defpackage.xf2
    public final boolean O2() {
        byte[] bArr;
        if (this.d != '\"') {
            he2.a("not support unquoted name");
            return false;
        }
        int i = this.c;
        while (true) {
            bArr = this.w;
            byte b = bArr[i];
            if (b == 92) {
                i += 2;
            } else {
                if (b == 34) {
                    break;
                }
                i++;
            }
        }
        int i2 = i + 1;
        byte b2 = bArr[i2];
        while (b2 <= 32 && ((1 << b2) & 4294981376L) != 0) {
            i2++;
            b2 = this.w[i2];
        }
        if (b2 != 58) {
            throw new ae2("syntax error, expect ',', but '" + ((int) b2) + "'");
        }
        int i3 = i2 + 1;
        byte b3 = this.w[i3];
        while (b3 <= 32 && ((1 << b3) & 4294981376L) != 0) {
            i3++;
            b3 = this.w[i3];
        }
        this.c = i3 + 1;
        this.d = (char) b3;
        return true;
    }

    @Override // defpackage.xf2
    public boolean P0() {
        int i;
        int i2;
        byte[] bArr = this.w;
        int i3 = this.c;
        if (this.d != '[') {
            return false;
        }
        if (i3 >= this.z) {
            this.c = i3;
            this.d = JSONLexer.EOI;
            return true;
        }
        int i4 = bArr[i3];
        while (true) {
            if (i4 != 0 && (i4 > 32 || ((1 << i4) & 4294981376L) == 0)) {
                break;
            }
            i3++;
            if (i3 >= this.z) {
                this.c = i3;
                this.d = JSONLexer.EOI;
                return true;
            }
            i4 = bArr[i3];
        }
        if (i4 >= 0) {
            i2 = i3 + 1;
        } else {
            switch ((i4 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) >> 4) {
                case 12:
                case 13:
                    i = i3 + 2;
                    char c = bArr[i3 + 1];
                    if ((c & 192) != 128) {
                        cg2.a("malformed input around byte ", i);
                        return false;
                    }
                    i4 = ((i4 & 31) << 6) | (c & '?');
                    break;
                    break;
                case 14:
                    i = i3 + 3;
                    char c2 = bArr[i3 + 1];
                    int i5 = i3 + 2;
                    char c3 = bArr[i5];
                    if ((c2 & 192) != 128 || (c3 & 192) != 128) {
                        cg2.a("malformed input around byte ", i5);
                        return false;
                    }
                    i4 = (c3 & '?') | ((i4 & 15) << 12) | ((c2 & '?') << 6);
                    break;
                    break;
                default:
                    cg2.a("malformed input around byte ", i3);
                    return false;
            }
            i2 = i;
        }
        this.c = i2;
        this.d = (char) i4;
        while (this.d == '/' && i2 < bArr.length && bArr[i2] == '/') {
            N2();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xf2
    public final byte[] P1() {
        int i;
        char c;
        int i2;
        int i3;
        int i4;
        int i5;
        if (this.d == 'x') {
            N0();
        }
        char c2 = this.d;
        int i6 = this.c;
        byte[] bArr = this.w;
        if (c2 != '\'' && c2 != '\"') {
            cg2.a("illegal state. ", c2);
            return null;
        }
        int i7 = i6 + 1;
        while (true) {
            i = i7 + 1;
            c = (char) bArr[i7];
            if ((c < '0' || c > '9') && (c < 'A' || c > 'F')) {
                break;
            }
            i7 = i;
        }
        if (c != c2) {
            cg2.a("illegal state. ", c);
            return null;
        }
        int i8 = i7 + 2;
        int i9 = bArr[i];
        int i10 = (i8 - i6) - 2;
        if (i10 == 0) {
            return new byte[0];
        }
        if (i10 % 2 != 0) {
            cg2.a("illegal state. ", i10);
            return null;
        }
        int i11 = i10 / 2;
        byte[] bArr2 = new byte[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            byte[] bArr3 = this.w;
            int i13 = (i12 * 2) + i6;
            byte b = bArr3[i13];
            byte b2 = bArr3[i13 + 1];
            byte b3 = Command.COMMAND_LE_AUDIO_BIS_STATUS;
            int i14 = b - (b <= 57 ? (byte) 48 : (byte) 55);
            if (b2 <= 57) {
                b3 = 48;
            }
            bArr2[i12] = (byte) ((b2 - b3) | (i14 << 4));
        }
        while (true) {
            char c3 = JSONLexer.EOI;
            if (i9 > 32 || ((1 << i9) & 4294981376L) == 0) {
                break;
            }
            if (i8 < this.z) {
                c3 = (char) (bArr[i8] & 255);
                i8++;
            }
            i9 = c3;
        }
        if (i9 != 44 || i8 >= this.z) {
            this.c = i8;
            this.d = (char) i9;
            return bArr2;
        }
        this.e = true;
        while (true) {
            if (i9 != 0 && (i9 > 32 || ((1 << (i9 == true ? 1L : 0L)) & 4294981376L) == 0)) {
                break;
            }
            i8++;
            if (i8 >= this.z) {
                this.c = i8;
                this.d = JSONLexer.EOI;
                return bArr2;
            }
            i9 = bArr[i8];
        }
        if (i9 >= 0) {
            i5 = i8 + 1;
        } else {
            switch (((i9 == true ? 1 : 0) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) >> 4) {
                case 12:
                case 13:
                    i2 = i8 + 2;
                    char c4 = bArr[i8 + 1];
                    if ((c4 & 192) != 128) {
                        cg2.a("malformed input around byte ", i2);
                        return null;
                    }
                    i3 = ((i9 == true ? 1 : 0) & 31) << 6;
                    i4 = c4 & '?';
                    break;
                    break;
                case 14:
                    i2 = i8 + 3;
                    char c5 = bArr[i8 + 1];
                    int i15 = i8 + 2;
                    char c6 = bArr[i15];
                    if ((c5 & 192) != 128 || (c6 & 192) != 128) {
                        cg2.a("malformed input around byte ", i15);
                        return null;
                    }
                    i3 = (((i9 == true ? 1 : 0) & 15) << 12) | ((c5 & '?') << 6);
                    i4 = c6 & '?';
                    break;
                    break;
                default:
                    cg2.a("malformed input around byte ", i8);
                    return null;
            }
            i9 = i3 | i4;
            i5 = i2;
        }
        this.c = i5;
        this.d = (char) i9;
        while (this.d == '/' && i5 < bArr.length && bArr[i5] == '/') {
            N2();
        }
        return bArr2;
    }

    @Override // defpackage.xf2
    public final void P2() {
        long j;
        long j2;
        boolean z;
        boolean z2;
        boolean z3;
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        this.e = false;
        char c6 = this.d;
        if (c6 != '\"') {
            j = 4294981376L;
            j2 = 1;
            if (c6 != '+') {
                if (c6 != 'S') {
                    if (c6 == '[') {
                        N0();
                        int i = 0;
                        while (this.d != ']') {
                            if (i != 0 && !this.e) {
                                throw new hg2("offset " + this.c);
                            }
                            this.e = false;
                            P2();
                            i++;
                        }
                        N0();
                    } else if (c6 == 'f') {
                        int i2 = this.c;
                        int i3 = i2 + 4;
                        int i4 = this.z;
                        if (i3 > i4) {
                            vf2.a("error, offset ", this.c, this.d);
                            return;
                        }
                        byte[] bArr = this.w;
                        if (bArr[i2] != 97 || bArr[i2 + 1] != 108 || bArr[i2 + 2] != 115 || bArr[i2 + 3] != 101) {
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
                        this.d = (char) (bArr[i5] & Command.INFO_MAX_PACKET_SIZE);
                        while (true) {
                            c3 = this.d;
                            if (c3 > ' ' || ((1 << c3) & 4294981376L) == 0) {
                                break;
                            }
                            int i6 = this.c;
                            if (i6 >= this.z) {
                                this.d = JSONLexer.EOI;
                                return;
                            } else {
                                byte[] bArr2 = this.w;
                                this.c = i6 + 1;
                                this.d = (char) (bArr2[i6] & Command.INFO_MAX_PACKET_SIZE);
                            }
                        }
                        if (c3 == '}' || c3 == ']') {
                            return;
                        }
                    } else if (c6 == 'n') {
                        int i7 = this.c;
                        int i8 = i7 + 3;
                        int i9 = this.z;
                        if (i8 > i9) {
                            vf2.a("error, offset ", this.c, this.d);
                            return;
                        }
                        byte[] bArr3 = this.w;
                        if (bArr3[i7] != 117 || bArr3[i7 + 1] != 108 || bArr3[i7 + 2] != 108) {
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
                        this.d = (char) (bArr3[i10] & Command.INFO_MAX_PACKET_SIZE);
                        while (true) {
                            c4 = this.d;
                            if (c4 > ' ' || ((1 << c4) & 4294981376L) == 0) {
                                break;
                            }
                            int i11 = this.c;
                            if (i11 >= this.z) {
                                this.d = JSONLexer.EOI;
                                return;
                            } else {
                                byte[] bArr4 = this.w;
                                this.c = i11 + 1;
                                this.d = (char) (bArr4[i11] & Command.INFO_MAX_PACKET_SIZE);
                            }
                        }
                        if (c4 == '}' || c4 == ']') {
                            return;
                        }
                    } else if (c6 == 't') {
                        int i12 = this.c;
                        int i13 = i12 + 3;
                        int i14 = this.z;
                        if (i13 > i14) {
                            vf2.a("error, offset ", this.c, this.d);
                            return;
                        }
                        byte[] bArr5 = this.w;
                        if (bArr5[i12] != 114 || bArr5[i12 + 1] != 117 || bArr5[i12 + 2] != 101) {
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
                        this.d = (char) (bArr5[i15] & Command.INFO_MAX_PACKET_SIZE);
                        while (true) {
                            c5 = this.d;
                            if (c5 > ' ' || ((1 << c5) & 4294981376L) == 0) {
                                break;
                            }
                            int i16 = this.c;
                            if (i16 >= this.z) {
                                this.d = JSONLexer.EOI;
                                return;
                            } else {
                                byte[] bArr6 = this.w;
                                this.c = i16 + 1;
                                this.d = (char) (bArr6[i16] & Command.INFO_MAX_PACKET_SIZE);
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
                                ne2.a("TODO : ", this.d);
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
                if (i17 >= this.z) {
                    tf2.a("illegal number, offset ", this.c);
                    return;
                }
                byte[] bArr7 = this.w;
                this.c = i17 + 1;
                c6 = (char) (bArr7[i17] & Command.INFO_MAX_PACKET_SIZE);
                this.d = c6;
            }
            if ((c6 == '.') || c6 < '0' || c6 > '9') {
                z = false;
            } else {
                do {
                    int i18 = this.c;
                    if (i18 >= this.z) {
                        this.d = JSONLexer.EOI;
                        return;
                    }
                    byte[] bArr8 = this.w;
                    this.c = i18 + 1;
                    c6 = (char) (bArr8[i18] & Command.INFO_MAX_PACKET_SIZE);
                    this.d = c6;
                    if (c6 >= '0') {
                    }
                    z = true;
                } while (c6 <= '9');
                z = true;
            }
            if (z && (c6 == 'L' || c6 == 'F' || c6 == 'D' || c6 == 'B' || c6 == 'S')) {
                N0();
            }
            char c7 = this.d;
            if (c7 == '.') {
                int i19 = this.c;
                if (i19 >= this.z) {
                    this.d = JSONLexer.EOI;
                    return;
                }
                byte[] bArr9 = this.w;
                this.c = i19 + 1;
                c7 = (char) (bArr9[i19] & Command.INFO_MAX_PACKET_SIZE);
                this.d = c7;
                if (c7 >= '0' && c7 <= '9') {
                    do {
                        int i20 = this.c;
                        if (i20 >= this.z) {
                            this.d = JSONLexer.EOI;
                            return;
                        }
                        byte[] bArr10 = this.w;
                        this.c = i20 + 1;
                        c7 = (char) (bArr10[i20] & Command.INFO_MAX_PACKET_SIZE);
                        this.d = c7;
                        if (c7 >= '0') {
                        }
                    } while (c7 <= '9');
                }
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z && !z2) {
                vf2.a("illegal number, offset ", this.c, this.d);
                return;
            }
            if (c7 == 'e' || c7 == 'E') {
                byte[] bArr11 = this.w;
                int i21 = this.c;
                int i22 = i21 + 1;
                this.c = i22;
                char c8 = (char) (bArr11[i21] & Command.INFO_MAX_PACKET_SIZE);
                this.d = c8;
                if (c8 != '+' && c8 != '-') {
                    z3 = false;
                } else {
                    if (i22 >= this.z) {
                        tf2.a("illegal number, offset ", this.c);
                        return;
                    }
                    this.c = i21 + 2;
                    c8 = (char) (bArr11[i22] & Command.INFO_MAX_PACKET_SIZE);
                    this.d = c8;
                    z3 = true;
                }
                if (c8 >= '0' && c8 <= '9') {
                    do {
                        int i23 = this.c;
                        if (i23 >= this.z) {
                            this.d = JSONLexer.EOI;
                            return;
                        }
                        byte[] bArr12 = this.w;
                        this.c = i23 + 1;
                        c = (char) (bArr12[i23] & Command.INFO_MAX_PACKET_SIZE);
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
                    int i24 = this.c;
                    if (i24 >= this.z) {
                        this.d = JSONLexer.EOI;
                        return;
                    } else {
                        byte[] bArr13 = this.w;
                        this.c = i24 + 1;
                        this.d = (char) (bArr13[i24] & Command.INFO_MAX_PACKET_SIZE);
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
            int i25 = this.c;
            if (i25 >= this.z) {
                tf2.a("illegal number, offset ", this.c);
                return;
            }
            this.d = (char) (this.w[i25] & Command.INFO_MAX_PACKET_SIZE);
            while (true) {
                char c9 = this.d;
                if (c9 <= ' ' && ((1 << c9) & 4294981376L) != 0) {
                    int i26 = this.c + 1;
                    this.c = i26;
                    if (i26 >= this.z) {
                        tf2.a("illegal number, offset ", this.c);
                        return;
                    }
                    this.d = (char) (this.w[i26] & Command.INFO_MAX_PACKET_SIZE);
                }
            }
            this.e = true;
            this.c++;
            return;
        }
        j = 4294981376L;
        j2 = 1;
        a3();
        char c10 = this.d;
        if (c10 != ',') {
            if (this.e || c10 == '}' || c10 == ']' || c10 == 26) {
                return;
            }
            throw new hg2("offset " + this.c);
        }
        this.e = true;
        int i27 = this.c;
        if (i27 >= this.z) {
            vf2.a("error, offset ", this.c, this.d);
            return;
        }
        this.d = (char) this.w[i27];
        while (true) {
            char c11 = this.d;
            if (c11 > ' ' || ((j2 << c11) & j) == 0) {
                break;
            }
            int i28 = this.c + 1;
            this.c = i28;
            if (i28 >= this.z) {
                vf2.a("error, offset ", this.c, this.d);
                return;
            }
            this.d = (char) this.w[i28];
        }
        this.c++;
    }

    @Override // defpackage.xf2
    public boolean Q0() {
        int i;
        int i2;
        byte[] bArr = this.w;
        int i3 = this.c;
        char c = this.d;
        if (c != ',') {
            this.c = i3;
            this.d = c;
            return false;
        }
        this.e = true;
        if (i3 >= this.z) {
            this.c = i3;
            this.d = JSONLexer.EOI;
            return true;
        }
        int i4 = bArr[i3];
        while (true) {
            if (i4 != 0 && (i4 > 32 || ((1 << i4) & 4294981376L) == 0)) {
                break;
            }
            i3++;
            if (i3 >= this.z) {
                this.c = i3;
                this.d = JSONLexer.EOI;
                return true;
            }
            i4 = bArr[i3];
        }
        if (i4 >= 0) {
            i2 = i3 + 1;
        } else {
            switch ((i4 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) >> 4) {
                case 12:
                case 13:
                    i = i3 + 2;
                    char c2 = bArr[i3 + 1];
                    if ((c2 & 192) != 128) {
                        cg2.a("malformed input around byte ", i);
                        return false;
                    }
                    i4 = ((i4 & 31) << 6) | (c2 & '?');
                    break;
                    break;
                case 14:
                    i = i3 + 3;
                    char c3 = bArr[i3 + 1];
                    int i5 = i3 + 2;
                    char c4 = bArr[i5];
                    if ((c3 & 192) != 128 || (c4 & 192) != 128) {
                        cg2.a("malformed input around byte ", i5);
                        return false;
                    }
                    i4 = (c4 & '?') | ((i4 & 15) << 12) | ((c3 & '?') << 6);
                    break;
                    break;
                default:
                    cg2.a("malformed input around byte ", i3);
                    return false;
            }
            i2 = i;
        }
        this.c = i2;
        this.d = (char) i4;
        while (this.d == '/' && i2 < bArr.length && bArr[i2] == '/') {
            N2();
        }
        return true;
    }

    @Override // defpackage.xf2
    public final boolean Q1() {
        char c;
        char c2;
        if (this.d == 'n') {
            byte[] bArr = this.w;
            int i = this.c;
            if (bArr[i] == 117 && bArr[i + 1] == 108 && bArr[i + 2] == 108) {
                if (i + 3 == this.z) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.d = (char) bArr[i + 3];
                }
                this.c = i + 4;
                while (true) {
                    c = this.d;
                    if (c > ' ' || ((1 << c) & 4294981376L) == 0) {
                        break;
                    }
                    int i2 = this.c;
                    if (i2 >= this.z) {
                        this.d = JSONLexer.EOI;
                    } else {
                        byte[] bArr2 = this.w;
                        this.c = i2 + 1;
                        this.d = (char) bArr2[i2];
                    }
                }
                boolean z = c == ',';
                this.e = z;
                if (z) {
                    int i3 = this.c;
                    if (i3 == this.z) {
                        c2 = 26;
                    } else {
                        byte[] bArr3 = this.w;
                        this.c = i3 + 1;
                        c2 = (char) bArr3[i3];
                    }
                    this.d = c2;
                    while (true) {
                        char c3 = this.d;
                        if (c3 > ' ' || ((1 << c3) & 4294981376L) == 0) {
                            break;
                        }
                        int i4 = this.c;
                        if (i4 >= this.z) {
                            this.d = JSONLexer.EOI;
                        } else {
                            byte[] bArr4 = this.w;
                            this.c = i4 + 1;
                            this.d = (char) bArr4[i4];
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
        byte[] bArr = this.w;
        int i3 = this.c;
        if (((byte) this.d) != 73 || (i = i3 + 6) >= (i2 = this.z) || bArr[i3] != 110 || bArr[i3 + 1] != 102 || bArr[i3 + 2] != 105 || bArr[i3 + 3] != 110 || bArr[i3 + 4] != 105 || bArr[i3 + 5] != 116 || bArr[i] != 121) {
            return false;
        }
        int i4 = i3 + 7;
        byte b = 26;
        if (i4 < i2) {
            int i5 = i3 + 8;
            byte b2 = bArr[i4];
            while (true) {
                if (b2 > 32 || ((1 << b2) & 4294981376L) == 0) {
                    b = b2;
                    break;
                }
                if (i5 == this.z) {
                    break;
                }
                b2 = bArr[i5];
                i5++;
            }
            i4 = i5;
        }
        this.c = i4;
        this.d = (char) b;
        return true;
    }

    @Override // defpackage.xf2
    public final Integer S1() {
        long j;
        int i;
        char c;
        char c2;
        boolean z;
        char c3;
        boolean z2;
        char c4;
        int i2 = this.c;
        char c5 = this.d;
        long j2 = 1;
        if (c5 == '\"' || c5 == '\'') {
            byte[] bArr = this.w;
            j = 0;
            i = i2 + 1;
            this.c = i;
            c = (char) bArr[i2];
            this.d = c;
            if (c == c5) {
                if (i == this.z) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i2 + 2;
                    this.d = (char) bArr[i];
                    while (true) {
                        char c6 = this.d;
                        if (c6 > ' ' || ((1 << c6) & 4294981376L) == 0) {
                            break;
                        }
                        int i3 = this.c;
                        if (i3 >= this.z) {
                            this.d = JSONLexer.EOI;
                        } else {
                            byte[] bArr2 = this.w;
                            this.c = i3 + 1;
                            this.d = (char) bArr2[i3];
                        }
                    }
                    Q0();
                }
                return null;
            }
            c2 = c5;
        } else {
            if (c5 == ',' || c5 == '\r' || c5 == '\n') {
                return null;
            }
            i = i2;
            c = c5;
            c2 = 0;
            j = 0;
        }
        if (c == '-') {
            byte[] bArr3 = this.w;
            this.c = i + 1;
            this.d = (char) bArr3[i];
            z = true;
        } else {
            if (c == '+') {
                byte[] bArr4 = this.w;
                this.c = i + 1;
                this.d = (char) bArr4[i];
            }
            z = false;
        }
        int i4 = 0;
        while (true) {
            c3 = this.d;
            if (c3 < '0' || c3 > '9') {
                z2 = false;
                break;
            }
            int i5 = (i4 * 10) + (c3 - '0');
            if (i5 < i4) {
                j2 = j2;
                z2 = true;
                break;
            }
            int i6 = this.c;
            if (i6 == this.z) {
                this.d = JSONLexer.EOI;
                this.c = i6 + 1;
                i4 = i5;
                c3 = 26;
                z2 = false;
                break;
            }
            byte[] bArr5 = this.w;
            this.c = i6 + 1;
            this.d = (char) bArr5[i6];
            i4 = i5;
            j2 = j2;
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
            if (i7 >= this.z) {
                this.d = JSONLexer.EOI;
                c3 = 26;
            } else {
                byte[] bArr6 = this.w;
                this.c = i7 + 1;
                c3 = (char) bArr6[i7];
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
            if (i8 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                byte[] bArr7 = this.w;
                this.c = i8 + 1;
                this.d = (char) bArr7[i8];
            }
        }
        while (true) {
            c4 = this.d;
            if (c4 > ' ' || ((j2 << c4) & 4294981376L) == j) {
                break;
            }
            int i9 = this.c;
            if (i9 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                byte[] bArr8 = this.w;
                this.c = i9 + 1;
                this.d = (char) bArr8[i9];
            }
        }
        boolean z3 = c4 == ',';
        this.e = z3;
        if (z3) {
            int i10 = this.c;
            if (i10 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                byte[] bArr9 = this.w;
                this.c = i10 + 1;
                this.d = (char) bArr9[i10];
                while (true) {
                    char c7 = this.d;
                    if (c7 > ' ' || ((j2 << c7) & 4294981376L) == j) {
                        break;
                    }
                    int i11 = this.c;
                    if (i11 >= this.z) {
                        this.d = JSONLexer.EOI;
                    } else {
                        byte[] bArr10 = this.w;
                        this.c = i11 + 1;
                        this.d = (char) bArr10[i11];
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
    public boolean T0(char c) {
        int i;
        int i2;
        byte[] bArr = this.w;
        int i3 = this.c;
        char c2 = this.d;
        while (c2 <= ' ' && ((1 << c2) & 4294981376L) != 0) {
            if (i3 >= this.z) {
                c2 = 26;
            } else {
                c2 = bArr[i3];
                i3++;
            }
        }
        if (c2 != c) {
            return false;
        }
        this.e = c2 == ',';
        if (i3 >= this.z) {
            this.c = i3;
            this.d = JSONLexer.EOI;
            return true;
        }
        int i4 = bArr[i3];
        while (true) {
            if (i4 != 0 && (i4 > 32 || ((1 << i4) & 4294981376L) == 0)) {
                break;
            }
            i3++;
            if (i3 >= this.z) {
                this.c = i3;
                this.d = JSONLexer.EOI;
                return true;
            }
            i4 = bArr[i3];
        }
        if (i4 >= 0) {
            i2 = i3 + 1;
        } else {
            switch ((i4 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) >> 4) {
                case 12:
                case 13:
                    i = i3 + 2;
                    char c3 = bArr[i3 + 1];
                    if ((c3 & 192) != 128) {
                        cg2.a("malformed input around byte ", i);
                        return false;
                    }
                    i4 = ((i4 & 31) << 6) | (c3 & '?');
                    break;
                    break;
                case 14:
                    i = i3 + 3;
                    char c4 = bArr[i3 + 1];
                    int i5 = i3 + 2;
                    char c5 = bArr[i5];
                    if ((c4 & 192) != 128 || (c5 & 192) != 128) {
                        cg2.a("malformed input around byte ", i5);
                        return false;
                    }
                    i4 = (c5 & '?') | ((i4 & 15) << 12) | ((c4 & '?') << 6);
                    break;
                    break;
                default:
                    cg2.a("malformed input around byte ", i3);
                    return false;
            }
            i2 = i;
        }
        this.c = i2;
        this.d = (char) i4;
        while (this.d == '/' && i2 < bArr.length && bArr[i2] == '/') {
            N2();
        }
        return true;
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
        byte[] bArr = this.w;
        if (c6 == '\"' || c6 == '\'') {
            i = i2 + 1;
            this.c = i;
            c = (char) bArr[i2];
            this.d = c;
            c2 = c6;
        } else {
            i = i2;
            c = c6;
            c2 = 0;
        }
        if (c == '-') {
            this.c = i + 1;
            this.d = (char) bArr[i];
            z = true;
        } else {
            if (c == '+') {
                this.c = i + 1;
                this.d = (char) bArr[i];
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
                if (i5 == this.z) {
                    this.d = JSONLexer.EOI;
                    i3 = i4;
                    c3 = 26;
                } else {
                    this.c = i5 + 1;
                    this.d = (char) bArr[i5];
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
            if (this.k != 1) {
                return d0();
            }
            BigInteger bigIntegerA0 = a0();
            try {
                return bigIntegerA0.intValueExact();
            } catch (ArithmeticException unused) {
                me2.a("int overflow, value ", bigIntegerA0);
                return 0;
            }
        }
        if (c2 != 0) {
            int i6 = i2 + 1;
            int i7 = this.c;
            this.h = i6 == i7;
            if (i7 == this.z) {
                c3 = 26;
            } else {
                this.c = i7 + 1;
                c3 = (char) bArr[i7];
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
            if (i8 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                this.c = i8 + 1;
                this.d = (char) bArr[i8];
            }
        }
        while (true) {
            c4 = this.d;
            if (c4 > ' ' || ((1 << c4) & 4294981376L) == 0) {
                break;
            }
            int i9 = this.c;
            if (i9 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                this.c = i9 + 1;
                this.d = (char) bArr[i9];
            }
        }
        boolean z3 = c4 == ',';
        this.e = z3;
        if (z3) {
            int i10 = this.c;
            if (i10 == this.z) {
                c5 = 26;
            } else {
                this.c = i10 + 1;
                c5 = (char) bArr[i10];
            }
            this.d = c5;
            while (true) {
                char c7 = this.d;
                if (c7 > ' ' || ((1 << c7) & 4294981376L) == 0) {
                    break;
                }
                int i11 = this.c;
                if (i11 >= this.z) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i11 + 1;
                    this.d = (char) bArr[i11];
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
        if (this.d == c && (i2 = (i = this.c) + 2) <= (i3 = this.z)) {
            byte[] bArr = this.w;
            if (bArr[i] == c2 && bArr[i + 1] == c3) {
                char c4 = JSONLexer.EOI;
                if (i2 == i3) {
                    this.c = i2;
                    this.d = JSONLexer.EOI;
                    return true;
                }
                char c5 = (char) bArr[i2];
                int i4 = i2;
                while (true) {
                    if (c5 > ' ' || ((1 << c5) & 4294981376L) == 0) {
                        c4 = c5;
                        break;
                    }
                    i4++;
                    if (i4 == this.z) {
                        break;
                    }
                    c5 = (char) this.w[i4];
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
        long j;
        int i;
        char c;
        char c2;
        boolean z;
        char c3;
        long j2;
        boolean z2;
        char c4;
        int i2 = this.c;
        char c5 = this.d;
        long j3 = 0;
        if (c5 == '\"' || c5 == '\'') {
            byte[] bArr = this.w;
            j = 4294981376L;
            i = i2 + 1;
            this.c = i;
            c = (char) bArr[i2];
            this.d = c;
            if (c == c5) {
                if (i == this.z) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i2 + 2;
                    this.d = (char) bArr[i];
                }
                while (true) {
                    char c6 = this.d;
                    if (c6 > ' ' || ((1 << c6) & 4294981376L) == 0) {
                        break;
                    }
                    int i3 = this.c;
                    if (i3 >= this.z) {
                        this.d = JSONLexer.EOI;
                    } else {
                        byte[] bArr2 = this.w;
                        this.c = i3 + 1;
                        this.d = (char) bArr2[i3];
                    }
                }
                Q0();
                return null;
            }
            c2 = c5;
        } else {
            if (c5 == ',' || c5 == '\r' || c5 == '\n') {
                return null;
            }
            i = i2;
            c = c5;
            c2 = 0;
            j = 4294981376L;
        }
        if (c == '-') {
            byte[] bArr3 = this.w;
            int i4 = i + 1;
            this.c = i4;
            char c7 = (char) bArr3[i];
            this.d = c7;
            if (c7 == c2) {
                if (i4 == this.z) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i + 2;
                    this.d = (char) bArr3[i4];
                }
                Q0();
                return null;
            }
            z = true;
        } else {
            if (c == '+') {
                byte[] bArr4 = this.w;
                this.c = i + 1;
                this.d = (char) bArr4[i];
            }
            z = false;
        }
        long j4 = 0;
        while (true) {
            c3 = this.d;
            if (c3 < '0' || c3 > '9') {
                j2 = j3;
                z2 = false;
                break;
            }
            j2 = j3;
            long j5 = (10 * j4) + ((long) (c3 - '0'));
            if (j5 < j4) {
                z2 = true;
                break;
            }
            int i5 = this.c;
            if (i5 == this.z) {
                this.d = JSONLexer.EOI;
                c3 = 26;
                j4 = j5;
                z2 = false;
                break;
            }
            byte[] bArr5 = this.w;
            this.c = i5 + 1;
            this.d = (char) bArr5[i5];
            j4 = j5;
            j3 = j2;
        }
        if (c3 == '.' || c3 == 'e' || c3 == 'E' || c3 == 't' || c3 == 'f' || c3 == 'n' || c3 == '{' || c3 == '[' || z2 || !(c2 == 0 || c3 == c2)) {
            this.c = i2;
            this.d = c5;
            x2();
            return e0();
        }
        if (c2 != 0) {
            int i6 = this.c;
            if (i6 >= this.z) {
                this.d = JSONLexer.EOI;
                c3 = 26;
            } else {
                byte[] bArr6 = this.w;
                this.c = i6 + 1;
                c3 = (char) bArr6[i6];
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
            int i7 = this.c;
            if (i7 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                byte[] bArr7 = this.w;
                this.c = i7 + 1;
                this.d = (char) bArr7[i7];
            }
        }
        while (true) {
            c4 = this.d;
            if (c4 > ' ' || ((1 << c4) & j) == j2) {
                break;
            }
            int i8 = this.c;
            if (i8 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                byte[] bArr8 = this.w;
                this.c = i8 + 1;
                this.d = (char) bArr8[i8];
            }
        }
        boolean z3 = c4 == ',';
        this.e = z3;
        if (z3) {
            int i9 = this.c;
            if (i9 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                byte[] bArr9 = this.w;
                this.c = i9 + 1;
                this.d = (char) bArr9[i9];
                while (true) {
                    char c8 = this.d;
                    if (c8 > ' ' || ((1 << c8) & j) == j2) {
                        break;
                    }
                    int i10 = this.c;
                    if (i10 >= this.z) {
                        this.d = JSONLexer.EOI;
                    } else {
                        byte[] bArr10 = this.w;
                        this.c = i10 + 1;
                        this.d = (char) bArr10[i10];
                    }
                }
            }
        }
        if (z) {
            j4 = -j4;
        }
        return Long.valueOf(j4);
    }

    @Override // defpackage.xf2
    public final boolean V0(char c, char c2, char c3, char c4) {
        int i;
        int i2;
        int i3;
        if (this.d == c && (i2 = (i = this.c) + 3) <= (i3 = this.z)) {
            byte[] bArr = this.w;
            if (bArr[i] == c2 && bArr[i + 1] == c3 && bArr[i + 2] == c4) {
                char c5 = JSONLexer.EOI;
                if (i2 == i3) {
                    this.c = i2;
                    this.d = JSONLexer.EOI;
                    return true;
                }
                char c6 = (char) bArr[i2];
                int i4 = i2;
                while (true) {
                    if (c6 > ' ' || ((1 << c6) & 4294981376L) == 0) {
                        c5 = c6;
                        break;
                    }
                    i4++;
                    if (i4 == this.z) {
                        break;
                    }
                    c6 = (char) this.w[i4];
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
        byte[] bArr = this.w;
        if (c6 == '\"' || c6 == '\'') {
            i = i2 + 1;
            this.c = i;
            c = (char) bArr[i2];
            this.d = c;
            c2 = c6;
        } else {
            i = i2;
            c = c6;
            c2 = 0;
        }
        if (c == '-') {
            this.c = i + 1;
            this.d = (char) bArr[i];
            z = true;
        } else {
            if (c == '+') {
                this.c = i + 1;
                this.d = (char) bArr[i];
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
            if (i3 == this.z) {
                this.d = JSONLexer.EOI;
                c3 = 26;
                j = j2;
                z2 = false;
                break;
            }
            this.c = i3 + 1;
            this.d = (char) bArr[i3];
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
            if (i5 == this.z) {
                c3 = 26;
            } else {
                this.c = i5 + 1;
                c3 = (char) bArr[i5];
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
            if (i6 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                this.c = i6 + 1;
                this.d = (char) bArr[i6];
            }
        }
        while (true) {
            c4 = this.d;
            if (c4 > ' ' || ((1 << c4) & 4294981376L) == 0) {
                break;
            }
            int i7 = this.c;
            if (i7 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                this.c = i7 + 1;
                this.d = (char) bArr[i7];
            }
        }
        boolean z3 = c4 == ',';
        this.e = z3;
        if (z3) {
            int i8 = this.c;
            if (i8 == this.z) {
                c5 = 26;
            } else {
                this.c = i8 + 1;
                c5 = (char) bArr[i8];
            }
            this.d = c5;
            while (true) {
                char c8 = this.d;
                if (c8 > ' ' || ((1 << c8) & 4294981376L) == 0) {
                    break;
                }
                int i9 = this.c;
                if (i9 >= this.z) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i9 + 1;
                    this.d = (char) bArr[i9];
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
        if (this.d == c && (i2 = (i = this.c) + 4) <= (i3 = this.z)) {
            byte[] bArr = this.w;
            if (bArr[i] == c2 && bArr[i + 1] == c3 && bArr[i + 2] == c4 && bArr[i + 3] == c5) {
                char c6 = JSONLexer.EOI;
                if (i2 == i3) {
                    this.c = i2;
                    this.d = JSONLexer.EOI;
                    return true;
                }
                char c7 = (char) bArr[i2];
                int i4 = i2;
                while (true) {
                    if (c7 > ' ' || ((1 << c7) & 4294981376L) == 0) {
                        c6 = c7;
                        break;
                    }
                    i4++;
                    if (i4 == this.z) {
                        break;
                    }
                    c7 = (char) this.w[i4];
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
        if (this.d == c && (i2 = (i = this.c) + 5) <= (i3 = this.z)) {
            byte[] bArr = this.w;
            if (bArr[i] == c2 && bArr[i + 1] == c3 && bArr[i + 2] == c4 && bArr[i + 3] == c5 && bArr[i + 4] == c6) {
                char c7 = JSONLexer.EOI;
                if (i2 == i3) {
                    this.c = i2;
                    this.d = JSONLexer.EOI;
                    return true;
                }
                char c8 = (char) bArr[i2];
                int i4 = i2;
                while (true) {
                    if (c8 > ' ' || ((1 << c8) & 4294981376L) == 0) {
                        c7 = c8;
                        break;
                    }
                    i4++;
                    if (i4 == this.z) {
                        break;
                    }
                    c8 = (char) this.w[i4];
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
        byte[] bArr = this.w;
        int i2 = this.c;
        byte b = this.d;
        if (b == 34 || b == 39) {
            xf2$c xf2_c = this.a;
            if ((xf2_c.a == null || xf2_c.b || xf2_c.c || xf2_c.e || xf2_c.h) && (i = i2 + 10) < bArr.length && i < this.z && bArr[i2 + 4] == 45 && bArr[i2 + 7] == 45 && bArr[i] == b) {
                byte b2 = bArr[i2];
                byte b3 = bArr[i2 + 1];
                byte b4 = bArr[i2 + 2];
                byte b5 = bArr[i2 + 3];
                byte b6 = bArr[i2 + 5];
                byte b7 = bArr[i2 + 6];
                byte b8 = bArr[i2 + 8];
                byte b9 = bArr[i2 + 9];
                if (b2 >= 48 && b2 <= 57 && b3 >= 48 && b3 <= 57 && b4 >= 48 && b4 <= 57 && b5 >= 48 && b5 <= 57) {
                    int i3 = ((b2 - Command.COMMAND_ANC_GAIN) * 1000) + ((b3 - Command.COMMAND_ANC_GAIN) * 100) + ((b4 - Command.COMMAND_ANC_GAIN) * 10) + (b5 - Command.COMMAND_ANC_GAIN);
                    if (b6 >= 48 && b6 <= 57 && b7 >= 48 && b7 <= 57) {
                        int i4 = ((b6 - Command.COMMAND_ANC_GAIN) * 10) + (b7 - Command.COMMAND_ANC_GAIN);
                        if (b8 >= 48 && b8 <= 57 && b9 >= 48 && b9 <= 57) {
                            int i5 = ((b8 - Command.COMMAND_ANC_GAIN) * 10) + (b9 - Command.COMMAND_ANC_GAIN);
                            LocalDate localDateOf = null;
                            if (i3 != 0 || i4 != 0 || i5 != 0) {
                                try {
                                    localDateOf = LocalDate.of(i3, i4, i5);
                                } catch (DateTimeException e) {
                                    od2.a(s0("read date error"), e);
                                    return null;
                                }
                            }
                            this.c = i2 + 11;
                            N0();
                            boolean z = this.d == ',';
                            this.e = z;
                            if (z) {
                                N0();
                            }
                            return localDateOf;
                        }
                    }
                }
            }
        }
        return super.X1();
    }

    @Override // defpackage.xf2
    public final LocalDate Y1() {
        if (!F0()) {
            he2.a("localDate only support string input");
            return null;
        }
        try {
            LocalDate localDateZ = bo0.z(this.w, this.c);
            if (localDateZ == null) {
                return null;
            }
            this.c += 11;
            N0();
            boolean z = this.d == ',';
            this.e = z;
            if (z) {
                N0();
            }
            return localDateZ;
        } catch (DateTimeException e) {
            od2.a(s0("read date error"), e);
            return null;
        }
    }

    @Override // defpackage.xf2
    public final boolean Z0() {
        int i = this.c;
        byte[] bArr = this.w;
        if (this.d != 'n' || i + 2 >= this.z || bArr[i] != 117) {
            return false;
        }
        u2();
        return true;
    }

    @Override // defpackage.xf2
    public final LocalDate Z1() {
        if (!F0()) {
            he2.a("localDate only support string input");
            return null;
        }
        LocalDate localDateB = bo0.B(this.w, this.c);
        if (localDateB == null) {
            return null;
        }
        this.c += 11;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localDateB;
    }

    public void Z2() {
        String str;
        int i;
        byte b = this.d;
        int i2 = this.c;
        this.g = false;
        int i3 = i2;
        int i4 = 0;
        boolean z = true;
        while (true) {
            byte[] bArr = this.w;
            byte b2 = bArr[i3];
            if (b2 == 92) {
                this.g = true;
                int i5 = i3 + 1;
                byte b3 = bArr[i5];
                if (b3 == 117) {
                    i5 = i3 + 5;
                } else if (b3 == 120) {
                    i5 = i3 + 3;
                }
                i3 = i5 + 1;
            } else if (b2 < 0) {
                switch ((b2 & Command.INFO_MAX_PACKET_SIZE) >> 4) {
                    case 12:
                    case 13:
                        i3 += 2;
                        break;
                    case 14:
                        i3 += 3;
                        break;
                    default:
                        if ((b2 >> 3) != -2) {
                            cg2.a("malformed input around byte ", i3);
                            return;
                        } else {
                            i3 += 4;
                            i4++;
                        }
                        break;
                }
                z = false;
            } else {
                if (b2 == b) {
                    if (this.g) {
                        char[] cArr = new char[i4];
                        int i6 = 0;
                        while (true) {
                            byte[] bArr2 = this.w;
                            byte b4 = bArr2[i2];
                            if (b4 == 92) {
                                int i7 = i2 + 1;
                                char cS = bArr2[i7];
                                if (cS != '\"' && cS != '\\') {
                                    if (cS == 'u') {
                                        byte b5 = bArr2[i2 + 2];
                                        byte b6 = bArr2[i2 + 3];
                                        byte b7 = bArr2[i2 + 4];
                                        i = i2 + 5;
                                        cS = xf2.S(b5, b6, b7, bArr2[i]);
                                    } else if (cS != 'x') {
                                        cS = l(cS);
                                    } else {
                                        byte b8 = bArr2[i2 + 2];
                                        i = i2 + 3;
                                        cS = xf2.R(b8, bArr2[i]);
                                    }
                                    i7 = i;
                                }
                                cArr[i6] = cS;
                                i2 = i7 + 1;
                            } else if (b4 == 34) {
                                i3 = i2;
                                str = new String(cArr);
                            } else if (b4 < 0) {
                                switch ((b4 & Command.INFO_MAX_PACKET_SIZE) >> 4) {
                                    case 12:
                                    case 13:
                                        int i8 = i2 + 1;
                                        i2 += 2;
                                        cArr[i6] = (char) ((bArr2[i8] & Command.COMMAND_GESTURE_DISABLED) | ((b4 & Command.INFO_BASS_ENGINE_VALUE) << 6));
                                        break;
                                    case 14:
                                        int i9 = i2 + 2;
                                        byte b9 = bArr2[i2 + 1];
                                        i2 += 3;
                                        cArr[i6] = (char) ((bArr2[i9] & Command.COMMAND_GESTURE_DISABLED) | ((b4 & 15) << 12) | ((b9 & Command.COMMAND_GESTURE_DISABLED) << 6));
                                        break;
                                    default:
                                        if ((b4 >> 3) != -2) {
                                            cg2.a("malformed input around byte ", i2);
                                            return;
                                        }
                                        byte b10 = bArr2[i2 + 1];
                                        int i10 = i2 + 3;
                                        byte b11 = bArr2[i2 + 2];
                                        i2 += 4;
                                        byte b12 = bArr2[i10];
                                        int i11 = (((b4 << 18) ^ (b10 << 12)) ^ (b11 << 6)) ^ (3678080 ^ b12);
                                        if ((b10 & 192) != 128 || (b11 & 192) != 128 || (b12 & 192) != 128 || i11 < 65536 || i11 >= 1114112) {
                                            cg2.a("malformed input around byte ", i2);
                                            return;
                                        }
                                        int i12 = i6 + 1;
                                        cArr[i6] = (char) ((i11 >>> 10) + 55232);
                                        cArr[i12] = (char) ((i11 & 1023) + 56320);
                                        i6 = i12;
                                        break;
                                        break;
                                }
                            } else {
                                cArr[i6] = (char) b4;
                                i2++;
                            }
                            i6++;
                        }
                    } else {
                        int i13 = this.c;
                        str = z ? new String(bArr, i13, i3 - i13, StandardCharsets.ISO_8859_1) : new String(bArr, i13, i3 - i13, StandardCharsets.UTF_8);
                    }
                    int i14 = i3 + 1;
                    byte b13 = this.w[i14];
                    while (b13 <= 32 && ((1 << b13) & 4294981376L) != 0) {
                        i14++;
                        b13 = this.w[i14];
                    }
                    this.e = b13 == 44;
                    if (b13 == 44) {
                        this.c = i14 + 1;
                        N0();
                    } else {
                        this.c = i14 + 1;
                        this.d = (char) b13;
                    }
                    this.s = str;
                    return;
                }
                i3++;
            }
            i4++;
        }
    }

    @Override // defpackage.xf2
    public boolean a1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.d;
        int i6 = this.z;
        int i7 = this.c;
        byte[] bArr = this.w;
        if (b != 110 || (i5 = i7 + 2) >= i6 || bArr[i7] != 117 || bArr[i7 + 1] != 108 || bArr[i5] != 108) {
            if ((b == 34 || b == 39) && i7 < i6 && bArr[i7] == b) {
                i = i7 + 1;
            }
            return false;
        }
        i = i7 + 3;
        byte b2 = i == i6 ? (byte) 26 : (char) bArr[i];
        while (b2 >= 0 && b2 <= 32 && ((1 << b2) & 4294981376L) != 0) {
            i++;
            if (i >= i6) {
                this.d = JSONLexer.EOI;
                this.c = i;
                return true;
            }
            b2 = bArr[i];
        }
        boolean z = b2 == 44;
        this.e = z;
        if (z) {
            i++;
            b2 = i >= i6 ? (byte) 26 : bArr[i];
        }
        if (i >= i6) {
            this.d = JSONLexer.EOI;
            this.c = i;
            return true;
        }
        while (b2 >= 0 && b2 <= 32 && ((1 << b2) & 4294981376L) != 0) {
            i++;
            if (i >= i6) {
                this.d = JSONLexer.EOI;
                return true;
            }
            b2 = bArr[i];
        }
        if (b2 >= 0) {
            this.c = i + 1;
            this.d = (char) b2;
            return true;
        }
        switch ((b2 & Command.INFO_MAX_PACKET_SIZE) >> 4) {
            case 12:
            case 13:
                i2 = i + 2;
                byte b3 = bArr[i + 1];
                if ((b3 & 192) != 128) {
                    cg2.a("malformed input around byte ", i2);
                    return false;
                }
                i3 = (b2 & Command.INFO_BASS_ENGINE_VALUE) << 6;
                i4 = b3 & Command.COMMAND_GESTURE_DISABLED;
                char c = (char) (i3 | i4);
                this.c = i2;
                this.d = c;
                return true;
            case 14:
                i2 = i + 3;
                byte b4 = bArr[i + 1];
                int i8 = i + 2;
                byte b5 = bArr[i8];
                if ((b4 & 192) != 128 || (b5 & 192) != 128) {
                    cg2.a("malformed input around byte ", i8);
                    return false;
                }
                i3 = ((b2 & 15) << 12) | ((b4 & Command.COMMAND_GESTURE_DISABLED) << 6);
                i4 = b5 & Command.COMMAND_GESTURE_DISABLED;
                char c2 = (char) (i3 | i4);
                this.c = i2;
                this.d = c2;
                return true;
            default:
                cg2.a("malformed input around byte ", i);
                return false;
        }
    }

    @Override // defpackage.xf2
    public final LocalDate a2() {
        if (!F0()) {
            he2.a("localDate only support string input");
            return null;
        }
        try {
            LocalDate localDateD = bo0.D(this.w, this.c);
            this.c += 9;
            N0();
            boolean z = this.d == ',';
            this.e = z;
            if (z) {
                N0();
            }
            return localDateD;
        } catch (DateTimeException e) {
            od2.a(s0("read date error"), e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0072  */
    /* JADX WARN: Code duplicated, block: B:36:0x0076  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0060 -> B:27:0x0064). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:39:0x007d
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
    public final void a3() {
        /*
            r17 = this;
            r0 = r17
            char r1 = r0.d
            byte r1 = (byte) r1
            byte[] r2 = r0.w
            int r3 = r0.c
            int r4 = r3 + 1
            r3 = r2[r3]
        Ld:
            r5 = 92
            if (r3 != r5) goto L32
            int r3 = r4 + 1
            r6 = r2[r4]
            if (r6 == r5) goto L2d
            r5 = 34
            if (r6 != r5) goto L1c
            goto L2d
        L1c:
            r5 = 117(0x75, float:1.64E-43)
            if (r6 != r5) goto L27
            int r3 = r4 + 5
            int r4 = r4 + 6
            r3 = r2[r3]
            goto Ld
        L27:
            r0.l(r6)
            r4 = r3
            r3 = r6
            goto Ld
        L2d:
            int r4 = r4 + 2
            r3 = r2[r3]
            goto Ld
        L32:
            int r5 = r0.z
            r6 = 26
            if (r3 != r1) goto L3f
            if (r4 >= r5) goto L4b
            int r1 = r4 + 1
            r3 = r2[r4]
            goto L64
        L3f:
            if (r4 >= r5) goto L4b
            int r3 = r4 + 1
            r4 = r2[r4]
            r16 = r4
            r4 = r3
            r3 = r16
            goto Ld
        L4b:
            r3 = r6
        L4c:
            r7 = 0
            r9 = 4294981376(0x100003700, double:2.1220027474E-314)
            r11 = 1
            r1 = 32
            if (r3 > r1) goto L66
            long r13 = r11 << r3
            long r13 = r13 & r9
            int r5 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r5 == 0) goto L66
            int r1 = r4 + 1
            r3 = r2[r4]
        L64:
            r4 = r1
            goto L4c
        L66:
            r5 = 44
            r13 = 1
            if (r3 != r5) goto L6d
            r5 = r13
            goto L6e
        L6d:
            r5 = 0
        L6e:
            r0.e = r5
            if (r5 == 0) goto L95
            int r3 = r0.z
            if (r4 < r3) goto L7b
            r0.c = r4
            r0.d = r6
            return
        L7b:
            r3 = r2[r4]
        L7d:
            if (r3 > r1) goto L94
            long r14 = r11 << r3
            long r14 = r14 & r9
            int r5 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            if (r5 == 0) goto L94
            int r4 = r4 + 1
            int r3 = r0.z
            if (r4 < r3) goto L91
            r0.d = r6
            r0.c = r4
            return
        L91:
            r3 = r2[r4]
            goto L7d
        L94:
            int r4 = r4 + r13
        L95:
            r0.c = r4
            char r1 = (char) r3
            r0.d = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dg2.a3():void");
    }

    @Override // defpackage.xf2
    public boolean b1() {
        int i;
        int i2;
        byte[] bArr = this.w;
        int i3 = this.c;
        if (this.d != '}') {
            return false;
        }
        if (i3 >= this.z) {
            this.c = i3;
            this.d = JSONLexer.EOI;
            return true;
        }
        int i4 = bArr[i3];
        while (true) {
            if (i4 != 0 && (i4 > 32 || ((1 << i4) & 4294981376L) == 0)) {
                break;
            }
            i3++;
            if (i3 >= this.z) {
                this.c = i3;
                this.d = JSONLexer.EOI;
                return true;
            }
            i4 = bArr[i3];
        }
        if (i4 >= 0) {
            i2 = i3 + 1;
        } else {
            switch ((i4 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) >> 4) {
                case 12:
                case 13:
                    i = i3 + 2;
                    char c = bArr[i3 + 1];
                    if ((c & 192) != 128) {
                        cg2.a("malformed input around byte ", i);
                        return false;
                    }
                    i4 = ((i4 & 31) << 6) | (c & '?');
                    break;
                    break;
                case 14:
                    i = i3 + 3;
                    char c2 = bArr[i3 + 1];
                    int i5 = i3 + 2;
                    char c3 = bArr[i5];
                    if ((c2 & 192) != 128 || (c3 & 192) != 128) {
                        cg2.a("malformed input around byte ", i5);
                        return false;
                    }
                    i4 = (c3 & '?') | ((i4 & 15) << 12) | ((c2 & '?') << 6);
                    break;
                    break;
                default:
                    cg2.a("malformed input around byte ", i3);
                    return false;
            }
            i2 = i;
        }
        this.c = i2;
        this.d = (char) i4;
        while (this.d == '/' && i2 < bArr.length && bArr[i2] == '/') {
            N2();
        }
        return true;
    }

    @Override // defpackage.xf2
    public final LocalDate b2() {
        if (!F0()) {
            he2.a("localDate only support string input");
            return null;
        }
        try {
            LocalDate localDateF = bo0.F(this.w, this.c);
            this.c += 10;
            N0();
            boolean z = this.d == ',';
            this.e = z;
            if (z) {
                N0();
            }
            return localDateF;
        } catch (DateTimeException e) {
            od2.a(s0("read date error"), e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0103  */
    @Override // defpackage.xf2
    public String c0() {
        int i;
        int i2 = this.B;
        int i3 = this.A;
        int i4 = i2 - i3;
        int i5 = 0;
        if (!this.f) {
            boolean z = this.D;
            if (z) {
                if (md2.w != null) {
                    char[] cArr = new char[i4];
                    while (i5 < i4) {
                        cArr[i5] = (char) this.w[this.A + i5];
                        i5++;
                    }
                    return (String) md2.w.apply(cArr, Boolean.TRUE);
                }
                BiFunction biFunction = md2.x;
                if (biFunction != null) {
                    return (String) biFunction.apply(Arrays.copyOfRange(this.w, i3, i2), md2.d);
                }
            }
            return new String(this.w, i3, i4, z ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8);
        }
        char[] cArr2 = new char[this.C];
        while (i3 < this.B) {
            byte[] bArr = this.w;
            byte bS = bArr[i3];
            if (bS < 0) {
                switch ((bS & Command.INFO_MAX_PACKET_SIZE) >> 4) {
                    case 12:
                    case 13:
                        byte b = bArr[i3 + 1];
                        if ((b & 192) != 128) {
                            cg2.a("malformed input around byte ", i3);
                            return null;
                        }
                        i = (b & Command.COMMAND_GESTURE_DISABLED) | ((bS & Command.INFO_BASS_ENGINE_VALUE) << 6);
                        i3 += 2;
                        break;
                        break;
                    case 14:
                        byte b2 = bArr[i3 + 1];
                        int i6 = i3 + 2;
                        byte b3 = bArr[i6];
                        if ((b2 & 192) != 128 || (b3 & 192) != 128) {
                            cg2.a("malformed input around byte ", i6);
                            return null;
                        }
                        i = (b3 & Command.COMMAND_GESTURE_DISABLED) | ((bS & 15) << 12) | ((b2 & Command.COMMAND_GESTURE_DISABLED) << 6);
                        i3 += 3;
                        break;
                        break;
                    default:
                        cg2.a("malformed input around byte ", i3);
                        return null;
                }
                cArr2[i5] = (char) i;
            } else {
                if (bS == 92) {
                    int i7 = i3 + 1;
                    byte b4 = (char) bArr[i7];
                    if (b4 == 34 || b4 == 58 || b4 == 64 || b4 == 92) {
                        i3 = i7;
                        bS = b4;
                    } else if (b4 == 117) {
                        byte b5 = bArr[i3 + 2];
                        byte b6 = bArr[i3 + 3];
                        byte b7 = bArr[i3 + 4];
                        i3 += 5;
                        bS = xf2.S(b5, b6, b7, bArr[i3]);
                    } else if (b4 == 120) {
                        byte b8 = bArr[i3 + 2];
                        i3 += 3;
                        bS = xf2.R(b8, bArr[i3]);
                    } else if (b4 != 42 && b4 != 43) {
                        switch (b4) {
                            default:
                                switch (b4) {
                                    case 60:
                                    case 61:
                                    case 62:
                                        break;
                                    default:
                                        bS = l(b4);
                                        i3 = i7;
                                        break;
                                }
                            case 45:
                            case 46:
                            case 47:
                                i3 = i7;
                                bS = b4;
                                break;
                        }
                    } else {
                        i3 = i7;
                        bS = b4;
                    }
                } else if (bS == 34) {
                    return new String(cArr2);
                }
                cArr2[i5] = (char) bS;
                i3++;
            }
            i5++;
        }
        return new String(cArr2);
    }

    @Override // defpackage.xf2
    public boolean c1() {
        int i;
        int i2;
        byte[] bArr = this.w;
        int i3 = this.c;
        if (this.d != '{') {
            return false;
        }
        if (i3 >= this.z) {
            this.c = i3;
            this.d = JSONLexer.EOI;
            return true;
        }
        int i4 = bArr[i3];
        while (true) {
            if (i4 != 0 && (i4 > 32 || ((1 << i4) & 4294981376L) == 0)) {
                break;
            }
            i3++;
            if (i3 >= this.z) {
                this.c = i3;
                this.d = JSONLexer.EOI;
                return true;
            }
            i4 = bArr[i3];
        }
        if (i4 >= 0) {
            i2 = i3 + 1;
        } else {
            switch ((i4 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) >> 4) {
                case 12:
                case 13:
                    i = i3 + 2;
                    char c = bArr[i3 + 1];
                    if ((c & 192) != 128) {
                        cg2.a("malformed input around byte ", i);
                        return false;
                    }
                    i4 = ((i4 & 31) << 6) | (c & '?');
                    break;
                    break;
                case 14:
                    i = i3 + 3;
                    char c2 = bArr[i3 + 1];
                    int i5 = i3 + 2;
                    char c3 = bArr[i5];
                    if ((c2 & 192) != 128 || (c3 & 192) != 128) {
                        cg2.a("malformed input around byte ", i5);
                        return false;
                    }
                    i4 = (c3 & '?') | ((i4 & 15) << 12) | ((c2 & '?') << 6);
                    break;
                    break;
                default:
                    cg2.a("malformed input around byte ", i3);
                    return false;
            }
            i2 = i;
        }
        this.c = i2;
        this.d = (char) i4;
        while (this.d == '/' && i2 < bArr.length && bArr[i2] == '/') {
            N2();
        }
        return true;
    }

    @Override // defpackage.xf2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ce2$a ce2_a = this.G;
        if (ce2_a != null) {
            ce2.A.lazySet(ce2_a, this.w);
        }
        InputStream inputStream = this.F;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // defpackage.xf2
    public final boolean d1() {
        int i;
        int i2;
        byte[] bArr = this.w;
        int i3 = this.c;
        if (((byte) this.d) != 83 || (i = i3 + 1) >= (i2 = this.z) || bArr[i3] != 101 || bArr[i] != 116) {
            return false;
        }
        int i4 = i3 + 2;
        byte b = 26;
        if (i4 < i2) {
            int i5 = i3 + 3;
            byte b2 = bArr[i4];
            while (true) {
                if (b2 > 32 || ((1 << b2) & 4294981376L) == 0) {
                    b = b2;
                    break;
                }
                if (i5 == this.z) {
                    break;
                }
                b2 = bArr[i5];
                i5++;
            }
            i4 = i5;
        }
        this.c = i4;
        this.d = (char) b;
        return true;
    }

    @Override // defpackage.xf2
    public final LocalDateTime d2() {
        if (!F0()) {
            he2.a("date only support string input");
            return null;
        }
        LocalDateTime localDateTimeK = bo0.K(this.w, this.c);
        if (localDateTimeK == null) {
            return null;
        }
        this.c += 13;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localDateTimeK;
    }

    @Override // defpackage.xf2
    public final LocalDateTime e2() {
        if (!F0()) {
            he2.a("date only support string input");
            return null;
        }
        LocalDateTime localDateTimeM = bo0.M(this.w, this.c);
        if (localDateTimeM == null) {
            return null;
        }
        this.c += 15;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localDateTimeM;
    }

    @Override // defpackage.xf2
    public final LocalDateTime f2() {
        if (!F0()) {
            he2.a("date only support string input");
            return null;
        }
        LocalDateTime localDateTimeO = bo0.O(this.w, this.c);
        if (localDateTimeO == null) {
            return null;
        }
        this.c += 17;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localDateTimeO;
    }

    @Override // defpackage.xf2
    public final LocalDateTime g2() {
        if (!F0()) {
            he2.a("date only support string input");
            return null;
        }
        LocalDateTime localDateTimeQ = bo0.Q(this.w, this.c);
        if (localDateTimeQ == null) {
            return null;
        }
        this.c += 18;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localDateTimeQ;
    }

    @Override // defpackage.xf2
    public long h0() {
        char c;
        char c2;
        long j;
        char c3;
        int i;
        int i2;
        char cR;
        byte b;
        char c4;
        long j2;
        long j3;
        int i3 = this.A;
        int i4 = 0;
        long j4 = 0;
        while (true) {
            c = '\"';
            c2 = ' ';
            if (i3 < this.z) {
                byte[] bArr = this.w;
                char cS = bArr[i3];
                if (cS == '\\') {
                    int i5 = i3 + 1;
                    int i6 = bArr[i5];
                    if (i6 == 117) {
                        byte b2 = bArr[i3 + 2];
                        byte b3 = bArr[i3 + 3];
                        byte b4 = bArr[i3 + 4];
                        i3 += 5;
                        cS = xf2.S(b2, b3, b4, bArr[i3]);
                    } else if (i6 != 120) {
                        cS = l(i6);
                        i3 = i5;
                    } else {
                        byte b5 = bArr[i3 + 2];
                        i3 += 3;
                        cS = xf2.R(b5, bArr[i3]);
                    }
                } else if (cS == 65475 || cS == 65474) {
                    i3++;
                    cS = (char) ((bArr[i3] & Command.COMMAND_GESTURE_DISABLED) | ((cS & 31) << 6));
                } else if (cS == '\"') {
                }
                if (i4 >= 8 || cS > 255 || cS < 0 || (i4 == 0 && cS == 0)) {
                    i3 = this.A;
                    j4 = 0;
                } else {
                    if ((cS != '_' && cS != '-' && cS != ' ') || (c4 = this.w[i3 + 1]) == '\"' || c4 == '\'' || c4 == cS) {
                        if (cS >= 'A' && cS <= 'Z') {
                            cS = (char) (cS + ' ');
                        }
                        switch (i4) {
                            case 0:
                                j4 = (byte) cS;
                                break;
                            case 1:
                                j2 = ((byte) cS) << 8;
                                j3 = 255;
                                j4 = (j4 & j3) + j2;
                                break;
                            case 2:
                                j2 = ((byte) cS) << Command.INFO_FW_CHECKSUM;
                                j3 = 65535;
                                j4 = (j4 & j3) + j2;
                                break;
                            case 3:
                                j2 = ((byte) cS) << 24;
                                j3 = 16777215;
                                j4 = (j4 & j3) + j2;
                                break;
                            case 4:
                                j2 = ((long) ((byte) cS)) << 32;
                                j3 = 4294967295L;
                                j4 = (j4 & j3) + j2;
                                break;
                            case 5:
                                j2 = ((long) ((byte) cS)) << 40;
                                j3 = 1099511627775L;
                                j4 = (j4 & j3) + j2;
                                break;
                            case 6:
                                j2 = ((long) ((byte) cS)) << 48;
                                j3 = 281474976710655L;
                                j4 = (j4 & j3) + j2;
                                break;
                            case 7:
                                j2 = ((long) ((byte) cS)) << 56;
                                j3 = 72057594037927935L;
                                j4 = (j4 & j3) + j2;
                                break;
                        }
                        i4++;
                    }
                    i3++;
                }
            }
        }
        if (j4 != 0) {
            return j4;
        }
        long j5 = 1099511628211L;
        long j6 = -3750763034362895579L;
        if (this.D && !this.f) {
            for (int i7 = this.A; i7 < this.B; i7++) {
                byte[] bArr2 = this.w;
                byte b6 = (char) bArr2[i7];
                if (b6 >= 65 && b6 <= 90) {
                    b6 = (char) (b6 + 32);
                }
                if ((b6 != 95 && b6 != 45 && b6 != 32) || (b = bArr2[i7 + 1]) == 34 || b == 39 || b == b6) {
                    j6 = (((long) b6) ^ j6) * 1099511628211L;
                }
            }
            return j6;
        }
        while (true) {
            byte[] bArr3 = this.w;
            char c5 = bArr3[i3];
            if (c5 == '\\') {
                int i8 = i3 + 1;
                int i9 = (char) bArr3[i8];
                if (i9 != 117) {
                    j = j5;
                    if (i9 != 120) {
                        cR = l(i9);
                    } else {
                        i8 = i3 + 3;
                        cR = xf2.R(bArr3[i3 + 2], bArr3[i8]);
                    }
                } else {
                    j = j5;
                    byte b7 = bArr3[i3 + 2];
                    byte b8 = bArr3[i3 + 3];
                    byte b9 = bArr3[i3 + 4];
                    int i10 = i3 + 5;
                    char cS2 = xf2.S(b7, b8, b9, bArr3[i10]);
                    i8 = i10;
                    cR = cS2;
                }
                i2 = i8 + 1;
            } else {
                j = j5;
                if (c5 == c) {
                    return j6;
                }
                if (c5 >= 0) {
                    if (c5 >= 'A' && c5 <= 'Z') {
                        c5 = (char) (c5 + ' ');
                    }
                    char c6 = c5;
                    i2 = i3 + 1;
                    cR = c6;
                } else {
                    switch ((c5 & 255) >> 4) {
                        case 12:
                        case 13:
                            c3 = (char) ((bArr3[i3 + 1] & Command.COMMAND_GESTURE_DISABLED) | ((c5 & 31) << 6));
                            i = i3 + 2;
                            break;
                        case 14:
                            c3 = (char) ((bArr3[i3 + 2] & Command.COMMAND_GESTURE_DISABLED) | ((bArr3[i3 + 1] & Command.COMMAND_GESTURE_DISABLED) << 6) | ((c5 & 15) << 12));
                            i = i3 + 3;
                            break;
                        default:
                            cg2.a("malformed input around byte ", i3);
                            return 0L;
                    }
                    i2 = i;
                    cR = c3;
                }
            }
            if (cR != '_' && cR != '-' && cR != c2) {
                j6 = (j6 ^ ((long) cR)) * j;
            }
            i3 = i2;
            j5 = j;
            c = '\"';
            c2 = ' ';
        }
    }

    @Override // defpackage.xf2
    public final LocalDateTime h2() {
        if (!F0()) {
            he2.a("date only support string input");
            return null;
        }
        LocalDateTime localDateTimeS = bo0.S(this.w, this.c);
        this.c += 19;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localDateTimeS;
    }

    @Override // defpackage.xf2
    public final LocalDateTime i2() {
        if (!F0()) {
            he2.a("date only support string input");
            return null;
        }
        LocalDateTime localDateTimeU = bo0.U(this.w, this.c);
        if (localDateTimeU == null) {
            return null;
        }
        this.c += 20;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localDateTimeU;
    }

    @Override // defpackage.xf2
    public final LocalDateTime j2() {
        if (!F0()) {
            he2.a("date only support string input");
            return null;
        }
        LocalDateTime localDateTimeW = bo0.W(this.w, this.c);
        if (localDateTimeW == null) {
            return null;
        }
        this.c += 21;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localDateTimeW;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xf2
    public final LocalDateTime k2(int i) {
        if (!F0()) {
            he2.a("date only support string input");
            return null;
        }
        byte[] bArr = this.w;
        int i2 = this.c;
        LocalDateTime localDateTime = bArr[(i2 + i) - 1] == 90 ? bo0.F0(bArr, i2, i).toLocalDateTime() : bo0.g0(bArr, i2, i);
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
        int i = this.B;
        int i2 = this.A;
        int i3 = i - i2;
        if (!this.f) {
            return new String(this.w, i2, i3, this.D ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8);
        }
        char[] cArr = new char[this.C];
        int i4 = 0;
        while (true) {
            byte[] bArr = this.w;
            byte bS = bArr[i2];
            if (bS < 0) {
                int i5 = bS & Command.INFO_MAX_PACKET_SIZE;
                switch (i5 >> 4) {
                    case 12:
                    case 13:
                        byte b = bArr[i2 + 1];
                        if ((b & 192) != 128) {
                            cg2.a("malformed input around byte ", i2);
                            return null;
                        }
                        i5 = ((bS & Command.INFO_BASS_ENGINE_VALUE) << 6) | (b & Command.COMMAND_GESTURE_DISABLED);
                        i2 += 2;
                        cArr[i4] = (char) i5;
                        break;
                        break;
                    case 14:
                        byte b2 = bArr[i2 + 1];
                        int i6 = i2 + 2;
                        byte b3 = bArr[i6];
                        if ((b2 & 192) != 128 || (b3 & 192) != 128) {
                            cg2.a("malformed input around byte ", i6);
                            return null;
                        }
                        i5 = ((bS & 15) << 12) | ((b2 & Command.COMMAND_GESTURE_DISABLED) << 6) | (b3 & Command.COMMAND_GESTURE_DISABLED);
                        i2 += 3;
                        cArr[i4] = (char) i5;
                        break;
                        break;
                    default:
                        if ((bS >> 3) != -2) {
                            i2++;
                            cArr[i4] = (char) i5;
                        } else {
                            byte b4 = bArr[i2 + 1];
                            int i7 = i2 + 3;
                            byte b5 = bArr[i2 + 2];
                            i2 += 4;
                            byte b6 = bArr[i7];
                            int i8 = (((bS << 18) ^ (b4 << 12)) ^ (b5 << 6)) ^ (3678080 ^ b6);
                            if ((b4 & 192) == 128 && (b5 & 192) == 128 && (b6 & 192) == 128 && i8 >= 65536 && i8 < 1114112) {
                                int i9 = i4 + 1;
                                cArr[i4] = (char) ((i8 >>> 10) + 55232);
                                cArr[i9] = (char) ((i8 & 1023) + 56320);
                                i4 = i9;
                            }
                        }
                        break;
                }
            } else {
                if (bS == 92) {
                    int i10 = i2 + 1;
                    byte b7 = (char) bArr[i10];
                    if (b7 == 34 || b7 == 92) {
                        i2 = i10;
                        bS = b7;
                    } else if (b7 == 117) {
                        byte b8 = bArr[i2 + 2];
                        byte b9 = bArr[i2 + 3];
                        byte b10 = bArr[i2 + 4];
                        i2 += 5;
                        bS = xf2.S(b8, b9, b10, bArr[i2]);
                    } else if (b7 != 120) {
                        bS = l(b7);
                        i2 = i10;
                    } else {
                        byte b11 = bArr[i2 + 2];
                        i2 += 3;
                        bS = xf2.R(b11, bArr[i2]);
                    }
                } else if (bS == 34) {
                    String str2 = new String(cArr);
                    this.s = str2;
                    return str2;
                }
                cArr[i4] = (char) bS;
                i2++;
            }
            i4++;
        }
        cg2.a("malformed input around byte ", i2);
        return null;
    }

    @Override // defpackage.xf2
    public final LocalTime m2() {
        if (!F0()) {
            he2.a("localTime only support string input");
            return null;
        }
        LocalTime localTimeI0 = bo0.i0(this.w, this.c);
        if (localTimeI0 == null) {
            return null;
        }
        this.c += 11;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localTimeI0;
    }

    @Override // defpackage.xf2
    public final int n0() {
        byte b = this.d;
        int i = 0;
        if (b != 34 && b != 39) {
            he2.a("string length only support string input");
            return 0;
        }
        int i2 = this.c;
        byte[] bArr = this.w;
        int i3 = i2 + 8;
        if (i3 < this.z && i3 < bArr.length && bArr[i2] != b && bArr[i2 + 1] != b && bArr[i2 + 2] != b && bArr[i2 + 3] != b && bArr[i2 + 4] != b && bArr[i2 + 5] != b && bArr[i2 + 6] != b && bArr[i2 + 7] != b) {
            i = 8;
            i2 = i3;
        }
        while (i2 < this.z && bArr[i2] != b) {
            i2++;
            i++;
        }
        return i;
    }

    @Override // defpackage.xf2
    public final LocalTime n2() {
        if (!F0()) {
            he2.a("localTime only support string input");
            return null;
        }
        LocalTime localTimeK0 = bo0.k0(this.w, this.c);
        if (localTimeK0 == null) {
            return null;
        }
        this.c += 12;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localTimeK0;
    }

    @Override // defpackage.xf2
    public final LocalTime o2() {
        if (!F0()) {
            he2.a("localTime only support string input");
            return null;
        }
        LocalTime localTimeM0 = bo0.m0(this.w, this.c);
        if (localTimeM0 == null) {
            return null;
        }
        this.c += 13;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localTimeM0;
    }

    @Override // defpackage.xf2
    public final LocalTime p2() {
        if (!F0()) {
            he2.a("localTime only support string input");
            return null;
        }
        LocalTime localTimeO0 = bo0.o0(this.w, this.c);
        if (localTimeO0 == null) {
            return null;
        }
        this.c += 19;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localTimeO0;
    }

    @Override // defpackage.xf2
    public final LocalTime q2() {
        char c = this.d;
        if (c != '\"' && c != '\'') {
            he2.a("localTime only support string input");
            return null;
        }
        LocalTime localTimeQ0 = bo0.q0(this.w, this.c);
        if (localTimeQ0 == null) {
            return null;
        }
        this.c += 6;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localTimeQ0;
    }

    @Override // defpackage.xf2
    public final LocalTime r2() {
        if (!F0()) {
            he2.a("localTime only support string input");
            return null;
        }
        LocalTime localTimeS0 = bo0.s0(this.w, this.c);
        if (localTimeS0 == null) {
            return null;
        }
        this.c += 9;
        N0();
        boolean z = this.d == ',';
        this.e = z;
        if (z) {
            N0();
        }
        return localTimeS0;
    }

    @Override // defpackage.xf2
    public final String s0(String str) {
        int i = 0;
        int i2 = 1;
        int i3 = 1;
        while (true) {
            if (i >= this.c || i >= this.z) {
                break;
            }
            if (this.w[i] == 10) {
                i2++;
                i3 = 1;
            }
            i++;
            i3++;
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
        sb.append(i2);
        sb.append(", column ");
        sb.append(i3);
        sb.append(", fastjson-version 2.0.37");
        sb.append(i2 <= 1 ? ' ' : '\n');
        sb.append(new String(this.w, this.y, Math.min(this.x, 65535)));
        return sb.toString();
    }

    @Override // defpackage.xf2
    public final long s2() {
        byte b = this.d;
        if (b != 34 && b != 39) {
            he2.a("date only support string input");
            return 0L;
        }
        int i = this.c;
        if (i + 18 >= this.z) {
            this.h = true;
            return 0L;
        }
        long jB0 = bo0.B0(this.w, i, this.a.o);
        byte[] bArr = this.w;
        int i2 = this.c;
        if (bArr[i2 + 19] != b) {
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
        return jB0;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x006e -> B:29:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:32:0x0063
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
            byte[] r0 = r14.w
            int r1 = r14.c
            r2 = r0[r1]
            r3 = 117(0x75, float:1.64E-43)
            if (r2 != r3) goto L7b
            int r2 = r1 + 1
            r2 = r0[r2]
            r3 = 108(0x6c, float:1.51E-43)
            if (r2 != r3) goto L7b
            int r2 = r1 + 2
            r2 = r0[r2]
            if (r2 != r3) goto L7b
            int r2 = r1 + 3
            int r3 = r14.z
            r4 = 26
            if (r2 != r3) goto L22
            r2 = r4
            goto L25
        L22:
            r2 = r0[r2]
            char r2 = (char) r2
        L25:
            int r1 = r1 + 4
        L27:
            r5 = 0
            r7 = 4294981376(0x100003700, double:2.1220027474E-314)
            r9 = 1
            r3 = 32
            if (r2 > r3) goto L4a
            long r11 = r9 << r2
            long r11 = r11 & r7
            int r11 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r11 == 0) goto L4a
            int r2 = r14.z
            if (r1 < r2) goto L41
            r2 = r4
            goto L27
        L41:
            int r2 = r1 + 1
            r1 = r0[r1]
            char r1 = (char) r1
            r13 = r2
            r2 = r1
            r1 = r13
            goto L27
        L4a:
            r11 = 44
            if (r2 != r11) goto L50
            r11 = 1
            goto L51
        L50:
            r11 = 0
        L51:
            r14.e = r11
            if (r11 == 0) goto L76
            int r2 = r14.z
            if (r1 < r2) goto L5b
        L59:
            r2 = r4
            goto L63
        L5b:
            int r2 = r1 + 1
            r1 = r0[r1]
        L5f:
            char r1 = (char) r1
            r13 = r2
            r2 = r1
            r1 = r13
        L63:
            if (r2 > r3) goto L76
            long r11 = r9 << r2
            long r11 = r11 & r7
            int r11 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r11 == 0) goto L76
            int r2 = r14.z
            if (r1 < r2) goto L71
            goto L59
        L71:
            int r2 = r1 + 1
            r1 = r0[r1]
            goto L5f
        L76:
            r14.d = r2
            r14.c = r1
            return
        L7b:
            java.lang.String r14 = "json syntax error, not match null"
            defpackage.cg2.a(r14, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dg2.u2():void");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0040  */
    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b1  */
    @Override // defpackage.xf2
    public final Date v2() {
        byte[] bArr;
        char c;
        int i;
        int i2;
        int i3;
        byte[] bArr2;
        char c2;
        int i4;
        Date date;
        char c3;
        char c4;
        int i5 = this.c;
        int i6 = i5 + 2;
        int i7 = this.z;
        if (i6 >= i7) {
            if (i5 + 1 < i7) {
                bArr = this.w;
                if (bArr[i5] == 101) {
                    if (i5 + 3 == i7) {
                        this.d = JSONLexer.EOI;
                    } else {
                        this.d = (char) bArr[i5 + 2];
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
                    i3 = this.z;
                    if (i2 < i3) {
                        bArr2 = this.w;
                        if (bArr2[i] == 97) {
                            if (i + 3 == i3) {
                                this.d = JSONLexer.EOI;
                            } else {
                                this.d = (char) bArr2[i + 3];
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
        byte[] bArr3 = this.w;
        if (bArr3[i5] != 117 || bArr3[i5 + 1] != 108 || bArr3[i5 + 2] != 108) {
            if (i5 + 1 < i7) {
                bArr = this.w;
                if (bArr[i5] == 101 && bArr[i5 + 1] == 119) {
                    if (i5 + 3 == i7) {
                        this.d = JSONLexer.EOI;
                    } else {
                        this.d = (char) bArr[i5 + 2];
                    }
                    this.c = i5 + 3;
                    while (true) {
                        c = this.d;
                        if (c > ' ' || ((1 << c) & 4294981376L) == 0) {
                            break;
                        }
                        int i8 = this.c;
                        if (i8 >= this.z) {
                            this.d = JSONLexer.EOI;
                        } else {
                            byte[] bArr4 = this.w;
                            this.c = i8 + 1;
                            this.d = (char) bArr4[i8];
                        }
                    }
                    i = this.c;
                    i2 = i + 4;
                    i3 = this.z;
                    if (i2 < i3 && c == 'D') {
                        bArr2 = this.w;
                        if (bArr2[i] == 97 && bArr2[i + 1] == 116 && bArr2[i + 2] == 101) {
                            if (i + 3 == i3) {
                                this.d = JSONLexer.EOI;
                            } else {
                                this.d = (char) bArr2[i + 3];
                            }
                            this.c = i + 4;
                            while (true) {
                                c2 = this.d;
                                if (c2 > ' ' || ((1 << c2) & 4294981376L) == 0) {
                                    break;
                                }
                                int i9 = this.c;
                                if (i9 >= this.z) {
                                    this.d = JSONLexer.EOI;
                                } else {
                                    byte[] bArr5 = this.w;
                                    this.c = i9 + 1;
                                    this.d = (char) bArr5[i9];
                                }
                            }
                            if (c2 == '(' || (i4 = this.c) >= this.z) {
                                tf2.a("json syntax error, not match new Date", this.c);
                                return null;
                            }
                            byte[] bArr6 = this.w;
                            this.c = i4 + 1;
                            this.d = (char) bArr6[i4];
                            while (true) {
                                char c5 = this.d;
                                if (c5 > ' ' || ((1 << c5) & 4294981376L) == 0) {
                                    break;
                                }
                                int i10 = this.c;
                                if (i10 >= this.z) {
                                    this.d = JSONLexer.EOI;
                                } else {
                                    byte[] bArr7 = this.w;
                                    this.c = i10 + 1;
                                    this.d = (char) bArr7[i10];
                                }
                            }
                            long jV1 = V1();
                            char c6 = this.d;
                            int i11 = this.c;
                            if (c6 != ')') {
                                cg2.a("json syntax error, not match new Date", i11);
                                return null;
                            }
                            if (i11 >= this.z) {
                                this.d = JSONLexer.EOI;
                            } else {
                                byte[] bArr8 = this.w;
                                this.c = i11 + 1;
                                this.d = (char) bArr8[i11];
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
            this.d = (char) bArr3[i5 + 3];
        }
        this.c = i5 + 4;
        date = null;
        while (true) {
            c3 = this.d;
            if (c3 > ' ' || ((1 << c3) & 4294981376L) == 0) {
                break;
            }
            int i12 = this.c;
            if (i12 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                byte[] bArr9 = this.w;
                this.c = i12 + 1;
                this.d = (char) bArr9[i12];
            }
        }
        boolean z = c3 == ',';
        this.e = z;
        if (z) {
            int i13 = this.c;
            if (i13 == this.z) {
                c4 = 26;
            } else {
                byte[] bArr10 = this.w;
                this.c = i13 + 1;
                c4 = (char) bArr10[i13];
            }
            this.d = c4;
            while (true) {
                char c7 = this.d;
                if (c7 > ' ' || ((1 << c7) & 4294981376L) == 0) {
                    break;
                }
                int i14 = this.c;
                if (i14 >= this.z) {
                    this.d = JSONLexer.EOI;
                } else {
                    byte[] bArr11 = this.w;
                    this.c = i14 + 1;
                    this.d = (char) bArr11[i14];
                }
            }
        }
        return date;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01ed A[PHI: r7
  0x01ed: PHI (r7v10 int) = (r7v9 int), (r7v12 int) binds: [B:103:0x01be, B:107:0x01ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:115:0x01ef A[PHI: r6
  0x01ef: PHI (r6v10 int) = (r6v9 int), (r6v11 int) binds: [B:123:0x0210, B:105:0x01c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:145:0x0277 A[PHI: r6
  0x0277: PHI (r6v5 int) = (r6v4 int), (r6v7 int) binds: [B:133:0x023d, B:137:0x024f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x009c  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e9  */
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
        byte b2 = 10;
        if (c5 == '\"' || c5 == '\'') {
            byte[] bArr = this.w;
            i = i4 + 1;
            this.c = i;
            c = (char) bArr[i4];
            this.d = c;
            if (c == c5) {
                if (i == this.z) {
                    this.d = JSONLexer.EOI;
                } else {
                    this.c = i4 + 2;
                    this.d = (char) bArr[i];
                }
                Q0();
                this.h = true;
                return;
            }
        } else if (c5 == ',' || c5 == '\r' || c5 == '\n') {
            this.h = true;
            this.k = (byte) 5;
            return;
        } else {
            i = i4;
            c = c5;
            c5 = 0;
        }
        if (c == '-') {
            this.j = true;
            byte[] bArr2 = this.w;
            this.c = i + 1;
            this.d = (char) bArr2[i];
        } else if (c == '+') {
            byte[] bArr3 = this.w;
            this.c = i + 1;
            this.d = (char) bArr3[i];
        }
        this.k = (byte) 1;
        boolean z3 = false;
        while (true) {
            c2 = this.d;
            b = b2;
            if (c2 < '0' || c2 > '9') {
                break;
            }
            if (!z3) {
                int i5 = c2 - '0';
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
            if (i8 == this.z) {
                this.d = JSONLexer.EOI;
                this.c = i8 + 1;
                c2 = 26;
                break;
            } else {
                byte[] bArr4 = this.w;
                this.c = i8 + 1;
                this.d = (char) bArr4[i8];
                b2 = b;
            }
        }
        if (c2 == '.') {
            this.k = (byte) 2;
            byte[] bArr5 = this.w;
            int i9 = this.c;
            this.c = i9 + 1;
            this.d = (char) bArr5[i9];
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
                if (i13 == this.z) {
                    this.d = JSONLexer.EOI;
                    this.c = i13 + 1;
                    break;
                } else {
                    byte[] bArr6 = this.w;
                    this.c = i13 + 1;
                    this.d = (char) bArr6[i13];
                }
            }
        }
        if (z3) {
            int i14 = this.j ? i : i - 1;
            byte b3 = this.m;
            int i15 = this.c;
            if ((b3 > 0 ? i15 - 2 : i15 - 1) - i14 > 38) {
                this.k = (byte) 8;
                this.s = new String(this.w, i14, (i15 - 1) - i14);
            } else {
                j(this.w, i14, i15 - 1);
            }
        } else {
            this.q = -this.q;
        }
        char c7 = this.d;
        if (c7 == 'e' || c7 == 'E') {
            byte[] bArr7 = this.w;
            int i16 = this.c;
            int i17 = i16 + 1;
            this.c = i17;
            char c8 = (char) bArr7[i16];
            this.d = c8;
            if (c8 == '-') {
                this.c = i16 + 2;
                this.d = (char) bArr7[i17];
                z = true;
                i2 = 0;
            } else {
                if (c8 == '+') {
                    this.c = i16 + 2;
                    this.d = (char) bArr7[i17];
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
                if (i18 == this.z) {
                    this.d = JSONLexer.EOI;
                    c3 = 26;
                    break;
                } else {
                    byte[] bArr8 = this.w;
                    this.c = i18 + 1;
                    this.d = (char) bArr8[i18];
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
            byte[] bArr9 = this.w;
            int i20 = i19 + 1;
            this.c = i20;
            if (bArr9[i19] == 117) {
                i3 = i19 + 2;
                this.c = i3;
                if (bArr9[i20] == 108) {
                    i20 = i19 + 3;
                    this.c = i20;
                    if (bArr9[i3] == 108) {
                        this.h = true;
                        this.k = (byte) 5;
                        if (i20 == this.z) {
                            this.d = JSONLexer.EOI;
                            i19 += 4;
                            this.c = i19;
                            c7 = 26;
                        } else {
                            i19 += 4;
                            this.c = i19;
                            c7 = (char) bArr9[i20];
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
            byte[] bArr10 = this.w;
            int i21 = i19 + 1;
            this.c = i21;
            if (bArr10[i19] == 114) {
                int i22 = i19 + 2;
                this.c = i22;
                if (bArr10[i21] == 117) {
                    i3 = i19 + 3;
                    this.c = i3;
                    if (bArr10[i22] == 101) {
                        this.i = true;
                        this.k = (byte) 4;
                        if (i3 == this.z) {
                            this.d = JSONLexer.EOI;
                            i19 += 4;
                            this.c = i19;
                            c7 = 26;
                        } else {
                            i19 += 4;
                            this.c = i19;
                            c7 = (char) bArr10[i3];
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
            byte[] bArr11 = this.w;
            int i23 = i19 + 1;
            this.c = i23;
            if (bArr11[i19] == 97) {
                int i24 = i19 + 2;
                this.c = i24;
                if (bArr11[i23] == 108) {
                    i23 = i19 + 3;
                    this.c = i23;
                    if (bArr11[i24] == 115) {
                        int i25 = i19 + 4;
                        this.c = i25;
                        if (bArr11[i23] == 101) {
                            z2 = false;
                            this.i = false;
                            this.k = (byte) 4;
                            if (i25 == this.z) {
                                this.d = JSONLexer.EOI;
                                i19 += 5;
                                this.c = i19;
                                c7 = 26;
                            } else {
                                i19 += 5;
                                this.c = i19;
                                c7 = (char) bArr11[i25];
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
            if (i19 >= this.z) {
                this.d = JSONLexer.EOI;
                c7 = 26;
            } else {
                byte[] bArr12 = this.w;
                int i26 = i19 + 1;
                this.c = i26;
                c7 = (char) bArr12[i19];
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
            if (i19 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                byte[] bArr13 = this.w;
                this.c = i19 + 1;
                this.d = (char) bArr13[i19];
            }
        }
        while (true) {
            c4 = this.d;
            if (c4 > ' ' || ((1 << c4) & 4294981376L) == 0) {
                break;
            }
            int i27 = this.c;
            if (i27 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                byte[] bArr14 = this.w;
                this.c = i27 + 1;
                this.d = (char) bArr14[i27];
            }
        }
        boolean z4 = c4 == ',' ? true : z2;
        this.e = z4;
        if (!z4) {
            return;
        }
        int i28 = this.c;
        if (i28 >= this.z) {
            this.d = JSONLexer.EOI;
            return;
        }
        byte[] bArr15 = this.w;
        this.c = i28 + 1;
        this.d = (char) bArr15[i28];
        while (true) {
            char c9 = this.d;
            if (c9 > ' ' || ((1 << c9) & 4294981376L) == 0) {
                return;
            }
            int i29 = this.c;
            if (i29 >= this.z) {
                this.d = JSONLexer.EOI;
            } else {
                byte[] bArr16 = this.w;
                this.c = i29 + 1;
                this.d = (char) bArr16[i29];
            }
        }
    }

    public dg2(xf2$c xf2_c, String str, byte[] bArr, int i, int i2) {
        super(xf2_c);
        this.w = bArr;
        this.c = i;
        this.x = i2;
        this.F = null;
        this.y = i;
        this.z = i + i2;
        this.G = null;
        N0();
    }
}
