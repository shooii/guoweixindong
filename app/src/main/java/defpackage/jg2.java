package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.UUID;
import java.util.function.Function;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jg2 extends ig2 {
    public final ce2$a t;
    public byte[] u;
    public iv4 v;
    public int w;
    public long x;
    public static final byte[] y = wd2.b("Asia/Shanghai");
    public static final byte[] z = wd2.b("+08:00");
    public static final long A = ig2$b.WriteEnumUsingToString.mask | ig2$b.WriteEnumsUsingName.mask;
    public static final long B = ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullNumberAsZero.mask;

    public jg2(ig2$a ig2_a, iu4 iu4Var) {
        super(ig2_a, iu4Var, true, StandardCharsets.UTF_8);
        ce2$a[] ce2_aArr = ce2.y;
        ce2$a ce2_a = ce2_aArr[System.identityHashCode(Thread.currentThread()) & (ce2_aArr.length - 1)];
        this.t = ce2_a;
        byte[] bArr = (byte[]) ce2.A.getAndSet(ce2_a, null);
        this.u = bArr == null ? new byte[8192] : bArr;
    }

    public static int f2(byte[] bArr, int i, int i2) {
        if (i2 <= 262143) {
            bArr[i] = 121;
            bArr[i + 1] = (byte) ((i2 >> 16) + 68);
            bArr[i + 2] = (byte) (i2 >> 8);
            bArr[i + 3] = (byte) i2;
            return 4;
        }
        bArr[i] = 121;
        bArr[i + 1] = 72;
        Unsafe unsafe = md2.a;
        long j = md2.b + ((long) i) + 2;
        if (!md2.t) {
            i2 = Integer.reverseBytes(i2);
        }
        unsafe.putInt(bArr, j, i2);
        return 6;
    }

    public static void g2(byte[] bArr, int i, int i2) {
        bArr[i] = 121;
        bArr[i + 1] = (byte) ((i2 >> 8) + 56);
        bArr[i + 2] = (byte) i2;
    }

    public static int h2(int i) {
        if (i >= -16 && i <= 47) {
            return 1;
        }
        if (i < -2048 || i > 2047) {
            return (i < -262144 || i > 262143) ? 5 : 3;
        }
        return 2;
    }

    public static int j2(byte[] bArr, int i, int i2) {
        if (i2 >= -16 && i2 <= 47) {
            bArr[i] = (byte) i2;
            return 1;
        }
        if (i2 >= -2048 && i2 <= 2047) {
            bArr[i] = (byte) ((i2 >> 8) + 56);
            bArr[i + 1] = (byte) i2;
            return 2;
        }
        if (i2 >= -262144 && i2 <= 262143) {
            bArr[i] = (byte) ((i2 >> 16) + 68);
            bArr[i + 1] = (byte) (i2 >> 8);
            bArr[i + 2] = (byte) i2;
            return 3;
        }
        bArr[i] = 72;
        Unsafe unsafe = md2.a;
        long j = md2.b + ((long) i) + 1;
        if (!md2.t) {
            i2 = Integer.reverseBytes(i2);
        }
        unsafe.putInt(bArr, j, i2);
        return 5;
    }

    public static int k2(byte[] bArr, int i, long j) {
        bArr[i] = -66;
        Unsafe unsafe = md2.a;
        long j2 = md2.b + ((long) i) + 1;
        if (!md2.t) {
            j = Long.reverseBytes(j);
        }
        unsafe.putLong(bArr, j2, j);
        return 9;
    }

    public static int n2(byte[] bArr, int i, byte[] bArr2) {
        bArr[i] = md2.t ? (byte) 125 : (byte) 124;
        int iJ2 = j2(bArr, i + 1, bArr2.length);
        System.arraycopy(bArr2, 0, bArr, i + iJ2 + 1, bArr2.length);
        return bArr2.length + iJ2 + 1;
    }

    public static int o2(byte[] bArr, int i, byte[] bArr2, int i2, int i3, int i4) {
        byte b;
        if (i2 * 2 != bArr2.length) {
            b = 122;
        } else {
            if (i3 <= 47) {
                bArr[i] = (byte) (i2 + 73);
                int i5 = i + 1;
                System.arraycopy(bArr, i4 + i5, bArr, i5, i2);
                return i2 + 1;
            }
            b = 121;
        }
        int iH2 = h2(i2);
        if (i4 != iH2) {
            System.arraycopy(bArr, i4 + i + 1, bArr, iH2 + i + 1, i2);
        }
        bArr[i] = b;
        return j2(bArr, i + 1, i2) + i2 + 1;
    }

    @Override // defpackage.ig2
    public void B1(String str) {
        S1(str);
    }

    @Override // defpackage.ig2
    public void C0() {
        throw new ae2("unsupported operation");
    }

    @Override // defpackage.ig2
    public void D0(int i) {
        int i2 = this.k;
        if (i2 == this.u.length) {
            e2(i2 + 1);
        }
        byte[] bArr = this.u;
        boolean z2 = i <= 15;
        bArr[i2] = z2 ? (byte) (i + wt3.ERROR_CODE_SETUP_REQUIRED) : (byte) -92;
        this.k = i2 + 1;
        if (z2) {
            return;
        }
        m1(i);
    }

    @Override // defpackage.ig2
    public void D1(byte[] bArr) {
        M1(bArr);
    }

    @Override // defpackage.ig2
    public void E0() {
        int i = this.j;
        if (i >= this.a.m) {
            tf2.a("level too large : ", this.j);
            return;
        }
        this.j = i + 1;
        int i2 = this.k;
        if (i2 == this.u.length) {
            e2(i2 + 1);
        }
        this.u[i2] = -90;
        this.k = i2 + 1;
    }

    @Override // defpackage.ig2
    public void E1(byte[] bArr, long j) {
        boolean z2;
        int iF;
        int i = this.k;
        int length = bArr.length + i + 2;
        if (length >= this.u.length) {
            e2(length);
        }
        byte[] bArr2 = this.u;
        if ((this.a.k & ig2$b.WriteNameAsSymbol.mask) == 0) {
            System.arraycopy(bArr, 0, bArr2, i, bArr.length);
            this.k = i + bArr.length;
            return;
        }
        iv4 iv4Var = this.v;
        if (iv4Var != null) {
            iF = iv4Var.f(j, this.w);
            int i2 = this.w;
            z2 = true;
            if (iF == i2) {
                this.w = i2 + 1;
                z2 = false;
            }
        } else {
            iv4 iv4Var2 = new iv4();
            this.v = iv4Var2;
            int i3 = this.w;
            this.w = i3 + 1;
            iv4Var2.e(j, i3);
            z2 = false;
            iF = i3;
        }
        if (z2) {
            int i4 = -iF;
            int i5 = i + 1;
            bArr2[i] = 127;
            int i6 = -i4;
            if (i6 < -16 || i6 > 47) {
                this.k = i5;
                m1(i6);
                return;
            } else {
                bArr2[i5] = (byte) i6;
                this.k = i + 2;
                return;
            }
        }
        int i7 = i + 1;
        bArr2[i] = 127;
        System.arraycopy(bArr, 0, bArr2, i7, bArr.length);
        int length2 = i7 + bArr.length;
        this.k = length2;
        if (iF < -16 || iF > 47) {
            m1(iF);
        } else {
            this.k = length2 + 1;
            bArr2[length2] = (byte) iF;
        }
    }

    @Override // defpackage.ig2
    public void F0(ie2 ie2Var) {
        if (ie2Var == null) {
            G1();
            return;
        }
        E0();
        Iterator it = ie2Var.entrySet().iterator();
        while (it.hasNext()) {
            Map$Entry map$Entry = (Map$Entry) it.next();
            J0(map$Entry.getKey());
            J0(map$Entry.getValue());
        }
        i();
    }

    @Override // defpackage.ig2
    public void F1(char[] cArr) {
        throw new ae2("UnsupportedOperation");
    }

    @Override // defpackage.ig2
    public void G0(List list) {
        if (list == null) {
            K0();
            return;
        }
        D0(list.size());
        for (int i = 0; i < list.size(); i++) {
            J0(list.get(i));
        }
    }

    @Override // defpackage.ig2
    public void G1() {
        int i = this.k;
        if (i == this.u.length) {
            e2(i + 1);
        }
        byte[] bArr = this.u;
        int i2 = this.k;
        this.k = i2 + 1;
        bArr[i2] = -81;
    }

    @Override // defpackage.ig2
    public void H0(Map map) {
        if (map == null) {
            G1();
            return;
        }
        E0();
        for (Map$Entry map$Entry : map.entrySet()) {
            J0(map$Entry.getKey());
            J0(map$Entry.getValue());
        }
        i();
    }

    @Override // defpackage.ig2
    public void I0(char c) {
        throw new ae2("unsupported operation");
    }

    @Override // defpackage.ig2
    public void I1(OffsetDateTime offsetDateTime) {
        if (offsetDateTime == null) {
            G1();
            return;
        }
        int i = this.k;
        int i2 = i + 8;
        e2(i2);
        byte[] bArr = this.u;
        bArr[i] = -86;
        int year = offsetDateTime.getYear();
        bArr[i + 1] = (byte) (year >>> 8);
        bArr[i + 2] = (byte) year;
        bArr[i + 3] = (byte) offsetDateTime.getMonthValue();
        bArr[i + 4] = (byte) offsetDateTime.getDayOfMonth();
        bArr[i + 5] = (byte) offsetDateTime.getHour();
        bArr[i + 6] = (byte) offsetDateTime.getMinute();
        bArr[i + 7] = (byte) offsetDateTime.getSecond();
        this.k = i2;
        m1(offsetDateTime.getNano());
        String id = offsetDateTime.getOffset().getId();
        if (id.equals("+08:00")) {
            M1(z);
        } else {
            S1(id);
        }
    }

    @Override // defpackage.ig2
    public void J0(Object obj) {
        if (obj == null) {
            G1();
            return;
        }
        boolean z2 = (this.a.k & ig2$b.FieldBased.mask) != 0;
        Class<?> cls = obj.getClass();
        be3 be3VarJ = this.a.a.j(cls, cls, z2);
        if (Z()) {
            be3VarJ.writeArrayMappingJSONB(this, obj, null, null, 0L);
        } else {
            be3VarJ.writeJSONB(this, obj, null, null, 0L);
        }
    }

    @Override // defpackage.ig2
    public void J1(byte b) {
        int i = this.k;
        if (i == this.u.length) {
            e2(i + 1);
        }
        byte[] bArr = this.u;
        int i2 = this.k;
        this.k = i2 + 1;
        bArr[i2] = b;
    }

    @Override // defpackage.ig2
    public void K0() {
        int i = this.k;
        if (i == this.u.length) {
            e2(i + 1);
        }
        byte[] bArr = this.u;
        int i2 = this.k;
        this.k = i2 + 1;
        bArr[i2] = (this.a.k & ig2.r) != 0 ? (byte) -108 : (byte) -81;
    }

    @Override // defpackage.ig2
    public void K1(char c) {
        throw new ae2("UnsupportedOperation");
    }

    @Override // defpackage.ig2
    public void L0(byte[] bArr) {
        throw new ae2("UnsupportedOperation");
    }

    @Override // defpackage.ig2
    public void L1(String str) {
        throw new ae2("unsupported operation");
    }

    @Override // defpackage.ig2
    public void M0(BigInteger bigInteger, long j) {
        if (bigInteger == null) {
            G1();
            return;
        }
        if (c55.s(bigInteger)) {
            int i = this.k;
            if (i == this.u.length) {
                e2(i + 1);
            }
            byte[] bArr = this.u;
            int i2 = this.k;
            this.k = i2 + 1;
            bArr[i2] = -70;
            q1(bigInteger.longValue());
            return;
        }
        byte[] byteArray = bigInteger.toByteArray();
        e2(this.k + 5 + byteArray.length);
        byte[] bArr2 = this.u;
        int i3 = this.k;
        this.k = i3 + 1;
        bArr2[i3] = -69;
        m1(byteArray.length);
        System.arraycopy(byteArray, 0, this.u, this.k, byteArray.length);
        this.k += byteArray.length;
    }

    @Override // defpackage.ig2
    public void M1(byte[] bArr) {
        int length = this.k + bArr.length;
        if (length - this.u.length > 0) {
            e2(length);
        }
        System.arraycopy(bArr, 0, this.u, this.k, bArr.length);
        this.k += bArr.length;
    }

    @Override // defpackage.ig2
    public void N0(byte[] bArr) {
        if (bArr == null) {
            G1();
            return;
        }
        e2(this.k + 6 + bArr.length);
        byte[] bArr2 = this.u;
        int i = this.k;
        this.k = i + 1;
        bArr2[i] = -111;
        m1(bArr.length);
        System.arraycopy(bArr, 0, this.u, this.k, bArr.length);
        this.k += bArr.length;
    }

    @Override // defpackage.ig2
    public void O0(boolean z2) {
        int i = this.k;
        if (i == this.u.length) {
            e2(i + 1);
        }
        byte[] bArr = this.u;
        int i2 = this.k;
        this.k = i2 + 1;
        bArr[i2] = z2 ? (byte) -79 : (byte) -80;
    }

    @Override // defpackage.ig2
    public void P0(boolean[] zArr) {
        if (zArr == null) {
            G1();
            return;
        }
        D0(zArr.length);
        for (boolean z2 : zArr) {
            O0(z2);
        }
        e();
    }

    @Override // defpackage.ig2
    public void P1(String str) {
        int i = this.k;
        if (i == this.u.length) {
            e2(i + 1);
        }
        byte[] bArr = this.u;
        int i2 = this.k;
        this.k = i2 + 1;
        bArr[i2] = -109;
        if (str == this.o) {
            S1("#-1");
        } else {
            S1(str);
        }
        this.o = str;
    }

    @Override // defpackage.ig2
    public byte[] R(Charset charset) {
        throw new ae2("not support operator");
    }

    @Override // defpackage.ig2
    public void R0(char c) {
        int i = this.k;
        if (i == this.u.length) {
            e2(i + 1);
        }
        byte[] bArr = this.u;
        int i2 = this.k;
        this.k = i2 + 1;
        bArr[i2] = -112;
        m1(c);
    }

    @Override // defpackage.ig2
    public void S0() {
        throw new ae2("UnsupportedOperation");
    }

    @Override // defpackage.ig2
    public void S1(String str) {
        int iF2;
        if (str == null) {
            G1();
            return;
        }
        Function function = md2.z;
        if (function != null) {
            int iApplyAsInt = md2.y.applyAsInt(str);
            byte[] bArr = (byte[]) function.apply(str);
            if (iApplyAsInt == 0) {
                int i = this.k;
                int length = bArr.length;
                int length2 = bArr.length + i + 6;
                if (length2 - this.u.length > 0) {
                    e2(length2);
                }
                byte[] bArr2 = this.u;
                if (length <= 47) {
                    iF2 = i + 1;
                    bArr2[i] = (byte) (length + 73);
                } else if (length <= 2047) {
                    g2(bArr2, i, length);
                    iF2 = i + 3;
                } else {
                    iF2 = f2(bArr2, i, length) + i;
                }
                System.arraycopy(bArr, 0, bArr2, iF2, bArr.length);
                this.k = iF2 + length;
                return;
            }
            if (i2(bArr)) {
                return;
            }
        }
        l2(md2.b(str));
    }

    @Override // defpackage.ig2
    public void T0() {
        throw new ae2("unsupported operation");
    }

    @Override // defpackage.ig2
    public void T1(List list) {
        if (list == null) {
            K0();
            return;
        }
        D0(list.size());
        if (md2.z != null && md2.y != null) {
            int i = this.k;
            for (int i2 = 0; i2 < list.size(); i2++) {
                String str = (String) list.get(i2);
                if (str == null) {
                    G1();
                }
                if (md2.y.applyAsInt(str) != 0) {
                    this.k = i;
                } else {
                    int length = str.length();
                    int i3 = length + 3;
                    if (i3 > this.u.length) {
                        e2(i3);
                    }
                    if (length <= 47) {
                        byte[] bArr = this.u;
                        int i4 = this.k;
                        this.k = i4 + 1;
                        bArr[i4] = (byte) (length + 73);
                    } else if (length <= 2047) {
                        int i5 = this.k;
                        byte[] bArr2 = this.u;
                        bArr2[i5] = 121;
                        bArr2[i5 + 1] = (byte) ((length >> 8) + 56);
                        bArr2[i5 + 2] = (byte) length;
                        this.k = i5 + 3;
                    } else {
                        byte[] bArr3 = this.u;
                        int i6 = this.k;
                        this.k = i6 + 1;
                        bArr3[i6] = 121;
                        m1(length);
                    }
                    byte[] bArr4 = (byte[]) md2.z.apply(str);
                    System.arraycopy(bArr4, 0, this.u, this.k, bArr4.length);
                    this.k += length;
                }
            }
            return;
        }
        for (int i7 = 0; i7 < list.size(); i7++) {
            S1((String) list.get(i7));
        }
    }

    @Override // defpackage.ig2
    public void U0(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = this.k;
        int i8 = i7 + 8;
        e2(i8);
        byte[] bArr = this.u;
        bArr[i7] = -88;
        bArr[i7 + 1] = (byte) (i >>> 8);
        bArr[i7 + 2] = (byte) i;
        bArr[i7 + 3] = (byte) i2;
        bArr[i7 + 4] = (byte) i3;
        bArr[i7 + 5] = (byte) i4;
        bArr[i7 + 6] = (byte) i5;
        bArr[i7 + 7] = (byte) i6;
        this.k = i8;
        m1(0);
    }

    @Override // defpackage.ig2
    public void U1(char[] cArr, int i, int i2) {
        boolean z2;
        if (cArr == null) {
            G1();
            return;
        }
        if (i2 < 47) {
            int i3 = this.k;
            int i4 = i3 + 1 + i2;
            if (i4 - this.u.length > 0) {
                e2(i4);
            }
            byte[] bArr = this.u;
            int i5 = this.k;
            this.k = i5 + 1;
            bArr[i5] = (byte) (i2 + 73);
            int i6 = i;
            while (true) {
                if (i6 >= i2) {
                    z2 = true;
                    break;
                }
                char c = cArr[i6];
                if (c > 255) {
                    z2 = false;
                    break;
                }
                byte[] bArr2 = this.u;
                int i7 = this.k;
                this.k = i7 + 1;
                bArr2[i7] = (byte) c;
                i6++;
            }
            if (z2) {
                return;
            } else {
                this.k = i3;
            }
        } else {
            z2 = true;
        }
        int length = cArr.length & (-4);
        while (i < length) {
            char c2 = cArr[i];
            char c3 = cArr[i + 1];
            char c4 = cArr[i + 2];
            char c5 = cArr[i + 3];
            if (c2 > 255 || c3 > 255 || c4 > 255 || c5 > 255) {
                z2 = false;
                break;
            }
            i += 4;
        }
        if (z2) {
            while (i < cArr.length) {
                if (cArr[i] > 255) {
                    z2 = false;
                    break;
                }
                i++;
            }
        }
        int i8 = (z2 ? i2 : i2 * 3) + this.k + 6;
        if (i8 - this.u.length > 0) {
            e2(i8);
        }
        if (z2) {
            byte[] bArr3 = this.u;
            if (i2 <= 47) {
                int i9 = this.k;
                this.k = i9 + 1;
                bArr3[i9] = (byte) (i2 + 73);
            } else {
                int i10 = this.k;
                if (i2 <= 2047) {
                    bArr3[i10] = 121;
                    bArr3[i10 + 1] = (byte) ((i2 >> 8) + 56);
                    bArr3[i10 + 2] = (byte) i2;
                    this.k = i10 + 3;
                } else {
                    this.k = i10 + 1;
                    bArr3[i10] = 121;
                    m1(i2);
                }
            }
            for (char c6 : cArr) {
                int i11 = this.k;
                this.k = i11 + 1;
                bArr3[i11] = (byte) c6;
            }
            return;
        }
        int length2 = cArr.length * 3;
        int iH2 = h2(length2);
        e2(this.k + length2 + iH2 + 1);
        int iE = ((h52.e(cArr, 0, cArr.length, this.u, (this.k + iH2) + 1) - this.k) - iH2) - 1;
        int iH3 = h2(iE);
        if (iH2 != iH3) {
            byte[] bArr4 = this.u;
            int i12 = this.k;
            System.arraycopy(bArr4, iH2 + i12 + 1, bArr4, i12 + iH3 + 1, iE);
        }
        byte[] bArr5 = this.u;
        int i13 = this.k;
        int i14 = i13 + 1;
        this.k = i14;
        bArr5[i13] = 122;
        if (iE >= -16 && iE <= 47) {
            this.k = i13 + 2;
            bArr5[i14] = (byte) iE;
        } else if (iE < -2048 || iE > 2047) {
            m1(iE);
        } else {
            bArr5[i14] = (byte) ((iE >> 8) + 56);
            bArr5[i13 + 2] = (byte) iE;
            this.k = i13 + 3;
        }
        this.k += iE;
    }

    @Override // defpackage.ig2
    public void V0(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = this.k;
        int i8 = i7 + 8;
        e2(i8);
        byte[] bArr = this.u;
        bArr[i7] = -88;
        bArr[i7 + 1] = (byte) (i >>> 8);
        bArr[i7 + 2] = (byte) i;
        bArr[i7 + 3] = (byte) i2;
        bArr[i7 + 4] = (byte) i3;
        bArr[i7 + 5] = (byte) i4;
        bArr[i7 + 6] = (byte) i5;
        bArr[i7 + 7] = (byte) i6;
        this.k = i8;
        m1(0);
    }

    @Override // defpackage.ig2
    public void V1(char[] cArr, int i, int i2, boolean z2) {
        if (cArr == null) {
            G1();
            return;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (cArr[i3 + i] > 255) {
                S1(new String(cArr, i, i2));
                return;
            }
        }
        byte[] bArr = this.u;
        if (i2 <= 47) {
            int i4 = this.k;
            this.k = i4 + 1;
            bArr[i4] = (byte) (i2 + 73);
        } else {
            int i5 = this.k;
            this.k = i5 + 1;
            bArr[i5] = 121;
            m1(i2);
        }
        for (int i6 = 0; i6 < i2; i6++) {
            byte[] bArr2 = this.u;
            int i7 = this.k;
            this.k = i7 + 1;
            bArr2[i7] = (byte) cArr[i + i6];
        }
    }

    @Override // defpackage.ig2
    public void W0(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z2) {
        throw new ae2("unsupported operation");
    }

    @Override // defpackage.ig2
    public void W1(String[] strArr) {
        if (strArr == null) {
            K0();
            return;
        }
        D0(strArr.length);
        for (String str : strArr) {
            if (str == null) {
                X1();
            } else {
                S1(str);
            }
        }
    }

    @Override // defpackage.ig2
    public void X0(int i, int i2, int i3) {
        throw new ae2("unsupported operation");
    }

    @Override // defpackage.ig2
    public void X1() {
        int i = this.k;
        if (i == this.u.length) {
            e2(i + 1);
        }
        byte[] bArr = this.u;
        int i2 = this.k;
        this.k = i2 + 1;
        bArr[i2] = -81;
    }

    @Override // defpackage.ig2
    public void Y0(int i, int i2, int i3) {
        int i4 = this.k;
        int i5 = i4 + 5;
        e2(i5);
        byte[] bArr = this.u;
        bArr[i4] = -87;
        bArr[i4 + 1] = (byte) (i >>> 8);
        bArr[i4 + 2] = (byte) i;
        bArr[i4 + 3] = (byte) i2;
        bArr[i4 + 4] = (byte) i3;
        this.k = i5;
    }

    @Override // defpackage.ig2
    public void Y1(String str) {
        if (str == null) {
            G1();
        } else {
            S1(str);
        }
    }

    @Override // defpackage.ig2
    public void Z0(BigDecimal bigDecimal, long j, DecimalFormat decimalFormat) {
        if (bigDecimal == null) {
            G1();
            return;
        }
        int iPrecision = bigDecimal.precision();
        int iScale = bigDecimal.scale();
        if (iPrecision < 19) {
            long j2 = md2.i;
            if (j2 != -1) {
                long j3 = md2.a.getLong(bigDecimal, j2);
                int i = this.k;
                if (iScale == 0) {
                    e2(i + 1);
                    byte[] bArr = this.u;
                    int i2 = this.k;
                    this.k = i2 + 1;
                    bArr[i2] = -72;
                    q1(j3);
                    return;
                }
                e2(i + 1);
                byte[] bArr2 = this.u;
                int i3 = this.k;
                this.k = i3 + 1;
                bArr2[i3] = -71;
                m1(iScale);
                if (j3 < -2147483648L || j3 > 2147483647L) {
                    q1(j3);
                    return;
                } else {
                    m1((int) j3);
                    return;
                }
            }
        }
        BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
        if (iScale == 0 && c55.s(bigIntegerUnscaledValue)) {
            e2(this.k + 1);
            byte[] bArr3 = this.u;
            int i4 = this.k;
            this.k = i4 + 1;
            bArr3[i4] = -72;
            q1(bigIntegerUnscaledValue.longValue());
            return;
        }
        e2(this.k + 1);
        byte[] bArr4 = this.u;
        int i5 = this.k;
        this.k = i5 + 1;
        bArr4[i5] = -71;
        m1(iScale);
        if (c55.r(bigIntegerUnscaledValue)) {
            m1(bigIntegerUnscaledValue.intValue());
        } else if (c55.s(bigIntegerUnscaledValue)) {
            q1(bigIntegerUnscaledValue.longValue());
        } else {
            M0(bigIntegerUnscaledValue, 0L);
        }
    }

    @Override // defpackage.ig2
    public void Z1(int i, int i2, int i3) {
        throw new ae2("unsupported operation");
    }

    @Override // defpackage.ig2
    public void a1(double d) {
        int i = this.k;
        if (d == 0.0d) {
            e2(i + 1);
            byte[] bArr = this.u;
            int i2 = this.k;
            this.k = i2 + 1;
            bArr[i2] = -78;
            return;
        }
        if (d == 1.0d) {
            int i3 = i + 1;
            e2(i3);
            this.u[i] = -77;
            this.k = i3;
            return;
        }
        if (d >= -2.147483648E9d && d <= 2.147483647E9d) {
            long j = (long) d;
            if (j == d) {
                int i4 = i + 1;
                e2(i4);
                this.u[i] = -76;
                this.k = i4;
                q1(j);
                return;
            }
        }
        int i5 = i + 9;
        e2(i5);
        byte[] bArr2 = this.u;
        bArr2[i] = -75;
        long jDoubleToLongBits = Double.doubleToLongBits(d);
        Unsafe unsafe = md2.a;
        long j2 = md2.b + ((long) i) + 1;
        if (!md2.t) {
            jDoubleToLongBits = Long.reverseBytes(jDoubleToLongBits);
        }
        unsafe.putLong(bArr2, j2, jDoubleToLongBits);
        this.k = i5;
    }

    @Override // defpackage.ig2
    public void a2(String str) {
        int i = this.k;
        if (i == this.u.length) {
            e2(i + 1);
        }
        byte[] bArr = this.u;
        int i2 = this.k;
        this.k = i2 + 1;
        bArr[i2] = -110;
        long jA = wq1.a(str);
        iv4 iv4Var = this.v;
        int iB = iv4Var != null ? iv4Var.b(jA) : -1;
        if (iB != -1) {
            int i3 = this.k;
            if (i3 == this.u.length) {
                e2(i3 + 1);
            }
            m1(iB);
            return;
        }
        iv4 iv4Var2 = this.v;
        if (iv4Var2 == null) {
            iv4Var2 = new iv4();
            this.v = iv4Var2;
        }
        int i4 = this.w;
        this.w = i4 + 1;
        iv4Var2.e(jA, i4);
        S1(str);
        m1(i4);
    }

    @Override // defpackage.ig2
    public boolean b2(byte[] bArr, long j) {
        int iF;
        boolean z2;
        if (this.x == j) {
            z2 = true;
            iF = 0;
        } else {
            iv4 iv4Var = this.v;
            iF = this.w;
            if (iv4Var != null) {
                iF = iv4Var.f(j, iF);
                int i = this.w;
                if (iF != i) {
                    z2 = true;
                } else {
                    this.w = i + 1;
                }
            } else {
                this.w = iF + 1;
                if (iF == 0) {
                    this.x = j;
                }
                if (iF != 0 || (this.a.k & ig2$b.WriteNameAsSymbol.mask) != 0) {
                    this.v = new iv4(j, iF);
                }
            }
            z2 = false;
        }
        if (z2) {
            m2(-iF);
            return false;
        }
        int i2 = this.k;
        int length = i2 + 2 + bArr.length;
        if (length > this.u.length) {
            e2(length);
        }
        byte[] bArr2 = this.u;
        int i3 = i2 + 1;
        bArr2[i2] = -110;
        System.arraycopy(bArr, 0, bArr2, i3, bArr.length);
        int length2 = i3 + bArr.length;
        if (iF < -16 || iF > 47) {
            this.k = length2;
            m1(iF);
        } else {
            bArr2[length2] = (byte) iF;
            this.k = length2 + 1;
        }
        return false;
    }

    @Override // defpackage.ig2
    public void c1(double[] dArr) {
        if (dArr == null) {
            G1();
            return;
        }
        D0(dArr.length);
        for (double d : dArr) {
            a1(d);
        }
        e();
    }

    @Override // defpackage.ig2
    public void c2(UUID uuid) {
        if (uuid == null) {
            G1();
            return;
        }
        int i = this.k;
        int i2 = i + 18;
        e2(i2);
        byte[] bArr = this.u;
        bArr[i] = -111;
        bArr[i + 1] = Command.INFO_FW_CHECKSUM;
        long mostSignificantBits = uuid.getMostSignificantBits();
        Unsafe unsafe = md2.a;
        long j = md2.b;
        long j2 = i;
        long j3 = j + j2 + 2;
        boolean z2 = md2.t;
        if (!z2) {
            mostSignificantBits = Long.reverseBytes(mostSignificantBits);
        }
        unsafe.putLong(bArr, j3, mostSignificantBits);
        long leastSignificantBits = uuid.getLeastSignificantBits();
        long j4 = j + j2 + 10;
        if (!z2) {
            leastSignificantBits = Long.reverseBytes(leastSignificantBits);
        }
        unsafe.putLong(bArr, j4, leastSignificantBits);
        this.k = i2;
    }

    @Override // defpackage.ig2, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        byte[] bArr = this.u;
        if (bArr.length < 1048576) {
            ce2.A.lazySet(this.t, bArr);
        }
    }

    @Override // defpackage.ig2
    public void d2(ZonedDateTime zonedDateTime) {
        if (zonedDateTime == null) {
            G1();
            return;
        }
        int i = this.k;
        int i2 = i + 8;
        e2(i2);
        byte[] bArr = this.u;
        bArr[i] = -86;
        int year = zonedDateTime.getYear();
        bArr[i + 1] = (byte) (year >>> 8);
        bArr[i + 2] = (byte) year;
        bArr[i + 3] = (byte) zonedDateTime.getMonthValue();
        bArr[i + 4] = (byte) zonedDateTime.getDayOfMonth();
        bArr[i + 5] = (byte) zonedDateTime.getHour();
        bArr[i + 6] = (byte) zonedDateTime.getMinute();
        bArr[i + 7] = (byte) zonedDateTime.getSecond();
        this.k = i2;
        m1(zonedDateTime.getNano());
        String id = zonedDateTime.getZone().getId();
        if (id.equals("Asia/Shanghai")) {
            M1(y);
        } else {
            S1(id);
        }
    }

    @Override // defpackage.ig2
    public void e1(Enum r7) {
        if (r7 == null) {
            G1();
            return;
        }
        long j = this.a.k;
        if ((A & j) != 0) {
            S1((j & ig2$b.WriteEnumUsingToString.mask) != 0 ? r7.toString() : r7.name());
            return;
        }
        int iOrdinal = r7.ordinal();
        if (iOrdinal > 47) {
            m1(iOrdinal);
            return;
        }
        int i = this.k;
        if (i == this.u.length) {
            e2(i + 1);
        }
        byte[] bArr = this.u;
        int i2 = this.k;
        this.k = i2 + 1;
        bArr[i2] = (byte) iOrdinal;
    }

    public void e2(int i) {
        byte[] bArr = this.u;
        if (i >= bArr.length) {
            int length = bArr.length;
            int i2 = length + (length >> 1);
            if (i2 - i >= 0) {
                i = i2;
            }
            if (i > this.h) {
                throw new OutOfMemoryError();
            }
            this.u = Arrays.copyOf(bArr, i);
        }
    }

    @Override // defpackage.ig2
    public void f1(float f) {
        int i = this.k;
        int iJ2 = i + 5;
        if (iJ2 >= this.u.length) {
            e2(iJ2);
        }
        byte[] bArr = this.u;
        int i2 = (int) f;
        if (i2 != f || f < -262144.0f || f > 262143.0f) {
            bArr[i] = -73;
            int iFloatToIntBits = Float.floatToIntBits(f);
            Unsafe unsafe = md2.a;
            long j = md2.b + ((long) i) + 1;
            if (!md2.t) {
                iFloatToIntBits = Integer.reverseBytes(iFloatToIntBits);
            }
            unsafe.putInt(bArr, j, iFloatToIntBits);
        } else {
            bArr[i] = -74;
            iJ2 = i + j2(bArr, i + 1, i2) + 1;
        }
        this.k = iJ2;
    }

    @Override // defpackage.ig2
    public void h1(float[] fArr) {
        if (fArr == null) {
            G1();
            return;
        }
        D0(fArr.length);
        for (float f : fArr) {
            f1(f);
        }
        e();
    }

    @Override // defpackage.ig2
    public void i() {
        this.j--;
        int i = this.k;
        if (i == this.u.length) {
            e2(i + 1);
        }
        this.u[i] = -91;
        this.k = i + 1;
    }

    public final boolean i2(byte[] bArr) {
        int length = 128 > bArr.length ? bArr.length : 128;
        if ((length & 1) == 1) {
            length--;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 2;
            if (i3 > length) {
                break;
            }
            byte b = bArr[i];
            byte b2 = bArr[i + 1];
            if (b == 0 || b2 == 0) {
                i2++;
            }
            i = i3;
        }
        boolean z2 = bArr.length != 0 && (i2 == 0 || (length >> 1) / i2 >= 3);
        int i4 = this.k;
        int length2 = i4 + 6 + (bArr.length * 2) + 1;
        if (length2 >= this.u.length) {
            e2(length2);
        }
        byte[] bArr2 = this.u;
        if (!z2) {
            int iH2 = h2(bArr.length + (bArr.length >> 2));
            int iD = h52.d(bArr, 0, bArr.length, bArr2, i4 + iH2 + 1);
            int i5 = ((iD - i4) - iH2) - 1;
            if (i5 > bArr.length) {
                z2 = true;
            } else if (iD != -1) {
                this.k = i4 + o2(bArr2, i4, bArr, i5, i2, iH2);
                return true;
            }
        }
        if (!z2) {
            return false;
        }
        this.k = i4 + n2(bArr2, i4, bArr);
        return true;
    }

    @Override // defpackage.ig2
    public int j(OutputStream outputStream, Charset charset) {
        throw new ae2("UnsupportedOperation");
    }

    @Override // defpackage.ig2
    public void j1(byte[] bArr) {
        N0(bArr);
    }

    @Override // defpackage.ig2
    public void k1(Instant instant) {
        if (instant == null) {
            G1();
            return;
        }
        e2(this.k + 1);
        byte[] bArr = this.u;
        int i = this.k;
        this.k = i + 1;
        bArr[i] = -82;
        long epochSecond = instant.getEpochSecond();
        int nano = instant.getNano();
        q1(epochSecond);
        m1(nano);
    }

    @Override // defpackage.ig2
    public byte[] l() {
        return Arrays.copyOf(this.u, this.k);
    }

    @Override // defpackage.ig2
    public void l1(short s) {
        int i = this.k;
        int i2 = i + 3;
        if (i2 >= this.u.length) {
            e2(i2);
        }
        byte[] bArr = this.u;
        bArr[i] = -68;
        bArr[i + 1] = (byte) (s >>> 8);
        bArr[i + 2] = (byte) s;
        this.k = i2;
    }

    public void l2(char[] cArr) {
        boolean z2;
        int iJ2;
        int iF2;
        boolean z3;
        if (cArr == null) {
            G1();
            return;
        }
        int i = this.k;
        int length = cArr.length;
        int i2 = 0;
        if (cArr.length < 47) {
            int i3 = i + 1;
            int i4 = i3 + length;
            if (i4 - this.u.length > 0) {
                e2(i4);
            }
            this.u[i] = (byte) (length + 73);
            int i5 = 0;
            while (true) {
                if (i5 >= cArr.length) {
                    z3 = true;
                    break;
                }
                char c = cArr[i5];
                if (c > 255) {
                    z3 = false;
                    break;
                } else {
                    this.u[i3] = (byte) c;
                    i5++;
                    i3++;
                }
            }
            if (z3) {
                this.k = i3;
                return;
            } else {
                z2 = z3;
                i = this.k;
            }
        } else {
            z2 = true;
        }
        int length2 = cArr.length & (-4);
        int i6 = 0;
        while (i6 < length2) {
            char c2 = cArr[i6];
            char c3 = cArr[i6 + 1];
            char c4 = cArr[i6 + 2];
            char c5 = cArr[i6 + 3];
            if (c2 > 255 || c3 > 255 || c4 > 255 || c5 > 255) {
                z2 = false;
                break;
            }
            i6 += 4;
        }
        if (z2) {
            while (i6 < cArr.length) {
                if (cArr[i6] > 255) {
                    z2 = false;
                    break;
                }
                i6++;
            }
        }
        int i7 = (z2 ? length : length * 3) + i + 6;
        if (i7 - this.u.length > 0) {
            e2(i7);
        }
        if (z2) {
            if (length <= 47) {
                iF2 = i + 1;
                this.u[i] = (byte) (length + 73);
            } else {
                byte[] bArr = this.u;
                if (length <= 2047) {
                    g2(bArr, i, length);
                    iF2 = i + 3;
                } else {
                    iF2 = i + f2(bArr, i, length);
                }
            }
            while (i2 < cArr.length) {
                this.u[iF2] = (byte) cArr[i2];
                i2++;
                iF2++;
            }
        } else {
            int length3 = cArr.length * 3;
            int iH2 = h2(length3);
            e2(length3 + i + iH2 + 1);
            int i8 = i + iH2 + 1;
            int iE = ((h52.e(cArr, 0, cArr.length, this.u, i8) - i) - iH2) - 1;
            int iH3 = h2(iE);
            if (iH2 != iH3) {
                byte[] bArr2 = this.u;
                System.arraycopy(bArr2, i8, bArr2, iH3 + i + 1, iE);
            }
            byte[] bArr3 = this.u;
            int i9 = i + 1;
            bArr3[i] = 122;
            if (iE >= -16 && iE <= 47) {
                iJ2 = i + 2;
                bArr3[i9] = (byte) iE;
            } else if (iE < -2048 || iE > 2047) {
                iJ2 = j2(bArr3, i9, iE) + i9;
            } else {
                bArr3[i9] = (byte) ((iE >> 8) + 56);
                bArr3[i + 2] = (byte) iE;
                iJ2 = i + 3;
            }
            iF2 = iJ2 + iE;
        }
        this.k = iF2;
    }

    @Override // defpackage.ig2
    public void m1(int i) {
        int i2 = 5;
        int i3 = this.k + 5;
        if (i3 >= this.u.length) {
            e2(i3);
        }
        byte[] bArr = this.u;
        int i4 = this.k;
        if (i >= -16 && i <= 47) {
            bArr[i4] = (byte) i;
            i2 = 1;
        } else if (i >= -2048 && i <= 2047) {
            bArr[i4] = (byte) ((i >> 8) + 56);
            bArr[i4 + 1] = (byte) i;
            i2 = 2;
        } else if (i < -262144 || i > 262143) {
            bArr[i4] = 72;
            Unsafe unsafe = md2.a;
            long j = md2.b + ((long) i4) + 1;
            if (!md2.t) {
                i = Integer.reverseBytes(i);
            }
            unsafe.putInt(bArr, j, i);
        } else {
            bArr[i4] = (byte) ((i >> 16) + 68);
            bArr[i4 + 1] = (byte) (i >> 8);
            bArr[i4 + 2] = (byte) i;
            i2 = 3;
        }
        this.k += i2;
    }

    public final boolean m2(int i) {
        int i2 = this.k;
        int i3 = i2 + 2;
        if (i3 >= this.u.length) {
            e2(i3);
        }
        this.u[i2] = -110;
        this.k = i2 + 1;
        m1(-i);
        return false;
    }

    @Override // defpackage.ig2
    public void o1(Integer num) {
        int i = 5;
        int i2 = this.k + 5;
        if (i2 >= this.u.length) {
            e2(i2);
        }
        byte[] bArr = this.u;
        int i3 = this.k;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue >= -16 && iIntValue <= 47) {
                bArr[i3] = (byte) iIntValue;
            } else if (iIntValue >= -2048 && iIntValue <= 2047) {
                bArr[i3] = (byte) ((iIntValue >> 8) + 56);
                bArr[i3 + 1] = (byte) iIntValue;
                i = 2;
            } else if (iIntValue < -262144 || iIntValue > 262143) {
                bArr[i3] = 72;
                Unsafe unsafe = md2.a;
                long j = md2.b + ((long) i3) + 1;
                if (!md2.t) {
                    iIntValue = Integer.reverseBytes(iIntValue);
                }
                unsafe.putInt(bArr, j, iIntValue);
            } else {
                bArr[i3] = (byte) ((iIntValue >> 16) + 68);
                bArr[i3 + 1] = (byte) (iIntValue >> 8);
                bArr[i3 + 2] = (byte) iIntValue;
                i = 3;
            }
            this.k += i;
        }
        if ((this.a.k & (ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullNumberAsZero.mask)) == 0) {
            bArr[i3] = -81;
        } else {
            bArr[i3] = 0;
        }
        i = 1;
        this.k += i;
    }

    @Override // defpackage.ig2
    public void p1(int[] iArr) {
        if (iArr == null) {
            K0();
            return;
        }
        int length = iArr.length;
        int i = this.k;
        if (i == this.u.length) {
            e2(i + 1);
        }
        byte[] bArr = this.u;
        if (length <= 15) {
            int i2 = this.k;
            this.k = i2 + 1;
            bArr[i2] = (byte) (length + wt3.ERROR_CODE_SETUP_REQUIRED);
        } else {
            int i3 = this.k;
            this.k = i3 + 1;
            bArr[i3] = -92;
            m1(length);
        }
        int i4 = this.k;
        int length2 = (iArr.length * 5) + i4;
        if (length2 - this.u.length > 0) {
            e2(length2);
        }
        byte[] bArr2 = this.u;
        for (int iReverseBytes : iArr) {
            if (iReverseBytes >= -16 && iReverseBytes <= 47) {
                bArr2[i4] = (byte) iReverseBytes;
                i4++;
            } else if (iReverseBytes >= -2048 && iReverseBytes <= 2047) {
                int i5 = i4 + 1;
                bArr2[i4] = (byte) ((iReverseBytes >> 8) + 56);
                i4 += 2;
                bArr2[i5] = (byte) iReverseBytes;
            } else if (iReverseBytes < -262144 || iReverseBytes > 262143) {
                bArr2[i4] = 72;
                Unsafe unsafe = md2.a;
                long j = md2.b + ((long) i4) + 1;
                if (!md2.t) {
                    iReverseBytes = Integer.reverseBytes(iReverseBytes);
                }
                unsafe.putInt(bArr2, j, iReverseBytes);
                i4 += 5;
            } else {
                bArr2[i4] = (byte) ((iReverseBytes >> 16) + 68);
                bArr2[i4 + 1] = (byte) (iReverseBytes >> 8);
                bArr2[i4 + 2] = (byte) iReverseBytes;
                i4 += 3;
            }
        }
        this.k = i4;
    }

    @Override // defpackage.ig2
    public void q1(long j) {
        int i = 9;
        int i2 = this.k + 9;
        if (i2 > this.u.length) {
            e2(i2);
        }
        byte[] bArr = this.u;
        int i3 = this.k;
        if (j >= -8 && j <= 15) {
            bArr[i3] = (byte) (j - 32);
            i = 1;
        } else if (j >= -2048 && j <= 2047) {
            bArr[i3] = (byte) ((j >> 8) - 48);
            bArr[i3 + 1] = (byte) j;
            i = 2;
        } else if (j >= -262144 && j <= 262143) {
            bArr[i3] = (byte) ((j >> 16) - 60);
            bArr[i3 + 1] = (byte) (j >> 8);
            bArr[i3 + 2] = (byte) j;
            i = 3;
        } else if (j < -2147483648L || j > 2147483647L) {
            bArr[i3] = -66;
            Unsafe unsafe = md2.a;
            long j2 = 1 + md2.b + ((long) i3);
            if (!md2.t) {
                j = Long.reverseBytes(j);
            }
            unsafe.putLong(bArr, j2, j);
        } else {
            bArr[i3] = -65;
            Unsafe unsafe2 = md2.a;
            long j3 = md2.b + ((long) i3) + 1;
            int iReverseBytes = (int) j;
            if (!md2.t) {
                iReverseBytes = Integer.reverseBytes(iReverseBytes);
            }
            unsafe2.putInt(bArr, j3, iReverseBytes);
            i = 5;
        }
        this.k = i3 + i;
    }

    @Override // defpackage.ig2
    public void r1(Long l) {
        int i = this.k + 9;
        if (i > this.u.length) {
            e2(i);
        }
        byte[] bArr = this.u;
        int i2 = this.k;
        int iK2 = 1;
        if (l == null) {
            bArr[i2] = (this.a.k & B) == 0 ? (byte) -81 : (byte) -32;
        } else {
            long jLongValue = l.longValue();
            if (jLongValue >= -8 && jLongValue <= 15) {
                bArr[i2] = (byte) (jLongValue - 32);
            } else if (jLongValue >= -2048 && jLongValue <= 2047) {
                bArr[i2] = (byte) ((jLongValue >> 8) - 48);
                bArr[i2 + 1] = (byte) jLongValue;
                iK2 = 2;
            } else if (jLongValue >= -262144 && jLongValue <= 262143) {
                bArr[i2] = (byte) ((jLongValue >> 16) - 60);
                bArr[i2 + 1] = (byte) (jLongValue >> 8);
                bArr[i2 + 2] = (byte) jLongValue;
                iK2 = 3;
            } else if (jLongValue < -2147483648L || jLongValue > 2147483647L) {
                iK2 = k2(bArr, i2, jLongValue);
            } else {
                bArr[i2] = -65;
                md2.a.putInt(bArr, md2.b + ((long) i2) + 1, md2.t ? (int) jLongValue : Integer.reverseBytes((int) jLongValue));
                iK2 = 5;
            }
        }
        this.k = i2 + iK2;
    }

    @Override // defpackage.ig2
    public void s1(long[] jArr) {
        int iJ2;
        if (jArr == null) {
            K0();
            return;
        }
        int length = jArr.length;
        int i = this.k;
        int i2 = (length * 9) + i + 5;
        if (i2 >= this.u.length) {
            e2(i2);
        }
        byte[] bArr = this.u;
        if (length <= 15) {
            iJ2 = i + 1;
            bArr[i] = (byte) (length + wt3.ERROR_CODE_SETUP_REQUIRED);
        } else {
            bArr[i] = -92;
            iJ2 = i + j2(bArr, i + 1, length) + 1;
        }
        for (long j : jArr) {
            if (j >= -8 && j <= 15) {
                bArr[iJ2] = (byte) (j - 32);
                iJ2++;
            } else if (j >= -2048 && j <= 2047) {
                bArr[iJ2] = (byte) ((j >> 8) - 48);
                bArr[iJ2 + 1] = (byte) j;
                iJ2 += 2;
            } else if (j >= -262144 && j <= 262143) {
                bArr[iJ2] = (byte) ((j >> 16) - 60);
                bArr[iJ2 + 1] = (byte) (j >> 8);
                bArr[iJ2 + 2] = (byte) j;
                iJ2 += 3;
            } else if (j < -2147483648L || j > 2147483647L) {
                bArr[iJ2] = -66;
                long jReverseBytes = j;
                Unsafe unsafe = md2.a;
                long j2 = 1 + md2.b + ((long) iJ2);
                if (!md2.t) {
                    jReverseBytes = Long.reverseBytes(jReverseBytes);
                }
                unsafe.putLong(bArr, j2, jReverseBytes);
                iJ2 += 9;
            } else {
                bArr[iJ2] = -65;
                Unsafe unsafe2 = md2.a;
                long j3 = md2.b + ((long) iJ2) + 1;
                int iReverseBytes = (int) j;
                if (!md2.t) {
                    iReverseBytes = Integer.reverseBytes(iReverseBytes);
                }
                unsafe2.putInt(bArr, j3, iReverseBytes);
                iJ2 += 5;
            }
        }
        this.k = iJ2;
    }

    @Override // defpackage.ig2
    public void t1(byte b) {
        int i = this.k;
        int i2 = i + 2;
        if (i2 - this.u.length > 0) {
            e2(i2);
        }
        byte[] bArr = this.u;
        bArr[i] = -67;
        bArr[i + 1] = b;
        this.k = i2;
    }

    public String toString() {
        if (this.u.length == 0) {
            return "<empty>";
        }
        xf2 xf2VarP1 = xf2.p1(l());
        ig2 ig2VarQ0 = ig2.q0();
        try {
            ig2VarQ0.J0(xf2VarP1.w1());
            return ig2VarQ0.toString();
        } catch (Exception unused) {
            return wd2.a(this.u[0]) + ", bytes length " + this.k;
        }
    }

    @Override // defpackage.ig2
    public void u1(LocalDate localDate) {
        if (localDate == null) {
            G1();
            return;
        }
        int i = this.k;
        int i2 = i + 5;
        e2(i2);
        byte[] bArr = this.u;
        bArr[i] = -87;
        int year = localDate.getYear();
        bArr[i + 1] = (byte) (year >>> 8);
        bArr[i + 2] = (byte) year;
        bArr[i + 3] = (byte) localDate.getMonthValue();
        bArr[i + 4] = (byte) localDate.getDayOfMonth();
        this.k = i2;
    }

    @Override // defpackage.ig2
    public void v1(LocalDateTime localDateTime) {
        if (localDateTime == null) {
            G1();
            return;
        }
        int i = this.k;
        int i2 = i + 8;
        e2(i2);
        byte[] bArr = this.u;
        bArr[i] = -88;
        int year = localDateTime.getYear();
        bArr[i + 1] = (byte) (year >>> 8);
        bArr[i + 2] = (byte) year;
        bArr[i + 3] = (byte) localDateTime.getMonthValue();
        bArr[i + 4] = (byte) localDateTime.getDayOfMonth();
        bArr[i + 5] = (byte) localDateTime.getHour();
        bArr[i + 6] = (byte) localDateTime.getMinute();
        bArr[i + 7] = (byte) localDateTime.getSecond();
        this.k = i2;
        m1(localDateTime.getNano());
    }

    @Override // defpackage.ig2
    public void x1(LocalTime localTime) {
        if (localTime == null) {
            G1();
            return;
        }
        int i = this.k;
        int i2 = i + 4;
        e2(i2);
        byte[] bArr = this.u;
        bArr[i] = -89;
        bArr[i + 1] = (byte) localTime.getHour();
        bArr[i + 2] = (byte) localTime.getMinute();
        bArr[i + 3] = (byte) localTime.getSecond();
        this.k = i2;
        m1(localTime.getNano());
    }

    @Override // defpackage.ig2
    public void y1(long j) {
        int i = this.k;
        int i2 = i + 9;
        if (i2 >= this.u.length) {
            e2(i2);
        }
        byte[] bArr = this.u;
        if (j % 1000 == 0) {
            long j2 = j / 1000;
            if (j2 >= -2147483648L && j2 <= 2147483647L) {
                int iReverseBytes = (int) j2;
                bArr[i] = -84;
                Unsafe unsafe = md2.a;
                long j3 = md2.b + ((long) i) + 1;
                if (!md2.t) {
                    iReverseBytes = Integer.reverseBytes(iReverseBytes);
                }
                unsafe.putInt(bArr, j3, iReverseBytes);
                this.k = i + 5;
                return;
            }
            if (j2 % 60 == 0) {
                long j4 = j2 / 60;
                if (j4 >= -2147483648L && j4 <= 2147483647L) {
                    int iReverseBytes2 = (int) j4;
                    bArr[i] = -83;
                    Unsafe unsafe2 = md2.a;
                    long j5 = md2.b + ((long) i) + 1;
                    if (!md2.t) {
                        iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
                    }
                    unsafe2.putInt(bArr, j5, iReverseBytes2);
                    this.k = i + 5;
                    return;
                }
            }
        }
        bArr[i] = -85;
        md2.a.putLong(bArr, md2.b + ((long) i) + 1, md2.t ? j : Long.reverseBytes(j));
        this.k = i2;
    }

    @Override // defpackage.ig2
    public void e() {
    }
}
