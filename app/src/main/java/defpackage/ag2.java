package defpackage;

import cn.jiguang.internal.JConstants;
import com.alibaba.fastjson.parser.JSONToken;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.BiFunction;
import java.util.function.Supplier;
import org.repackage.com.miui.deviceid.BuildConfig;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ag2 extends xf2 {
    public static final long K = md2.a.arrayBaseOffset(byte[].class);
    public static final byte[] L = wd2.b("Asia/Shanghai");
    public static Charset M;
    public int A;
    public byte B;
    public int C;
    public byte[] D;
    public final ce2$a E;
    public long F;
    public int G;
    public int H;
    public byte I;
    public long[] J;
    public final byte[] w;
    public final int x;
    public final int y;
    public byte z;

    public ag2(xf2$c xf2_c, byte[] bArr, int i, int i2) {
        super(xf2_c);
        this.w = bArr;
        this.c = i;
        this.x = i2;
        this.y = i + i2;
        xf2_c.getClass();
        ce2$a[] ce2_aArr = ce2.y;
        this.E = ce2_aArr[System.identityHashCode(Thread.currentThread()) & (ce2_aArr.length - 1)];
    }

    public static int c3(byte[] bArr, int i) {
        int i2 = md2.a.getInt(bArr, md2.b + ((long) i));
        return md2.t ? i2 : Integer.reverseBytes(i2);
    }

    public static int d3(byte[] bArr, int i, int i2) {
        return ((i2 - 68) << 16) + ((bArr[i] & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) << 8) + (bArr[i + 1] & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
    }

    @Override // defpackage.xf2
    public boolean A0() {
        return true;
    }

    @Override // defpackage.xf2
    public boolean B0() {
        return this.w[this.c] == -81;
    }

    @Override // defpackage.xf2
    public BigDecimal B1() {
        byte[] bArr = this.w;
        int i = this.c;
        this.c = i + 1;
        byte b = bArr[i];
        if (b != -71) {
            return b == -72 ? BigDecimal.valueOf(V1()) : i3(b);
        }
        int iT1 = T1();
        byte[] bArr2 = this.w;
        int i2 = this.c;
        byte b2 = bArr2[i2];
        if (b2 == -70) {
            this.c = i2 + 1;
            return BigDecimal.valueOf(V1(), iT1);
        }
        if (b2 == 72) {
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(c3(bArr2, i2 + 1), iT1);
            this.c += 5;
            return bigDecimalValueOf;
        }
        if (b2 != -66) {
            BigInteger bigIntegerC1 = C1();
            return iT1 == 0 ? new BigDecimal(bigIntegerC1) : new BigDecimal(bigIntegerC1, iT1);
        }
        long jReverseBytes = md2.a.getLong(bArr2, md2.b + ((long) i2) + 1);
        if (!md2.t) {
            jReverseBytes = Long.reverseBytes(jReverseBytes);
        }
        BigDecimal bigDecimalValueOf2 = BigDecimal.valueOf(jReverseBytes, iT1);
        this.c += 9;
        return bigDecimalValueOf2;
    }

    @Override // defpackage.xf2
    public OffsetDateTime B2() {
        return J2().toOffsetDateTime();
    }

    @Override // defpackage.xf2
    public boolean C0() {
        byte b = this.w[this.c];
        return b >= -78 && b <= 72;
    }

    @Override // defpackage.xf2
    public BigInteger C1() {
        byte[] bArr = this.w;
        int i = this.c;
        this.c = i + 1;
        byte b = bArr[i];
        if (b == -70) {
            return BigInteger.valueOf(V1());
        }
        if (b != -69) {
            return g3(b);
        }
        int iT1 = T1();
        byte[] bArr2 = new byte[iT1];
        System.arraycopy(this.w, this.c, bArr2, 0, iT1);
        this.c += iT1;
        return new BigInteger(bArr2);
    }

    @Override // defpackage.xf2
    public String C2() {
        throw new ae2("UnsupportedOperation");
    }

    @Override // defpackage.xf2
    public boolean D0() {
        int i = this.c;
        return i < this.y && this.w[i] == -90;
    }

    @Override // defpackage.xf2
    public byte[] D1() {
        byte[] bArr = this.w;
        int i = this.c;
        this.c = i + 1;
        byte b = bArr[i];
        if (b != -111) {
            le2.a("not support input : ", wd2.a(b));
            return null;
        }
        int iQ3 = q3();
        byte[] bArr2 = new byte[iQ3];
        System.arraycopy(this.w, this.c, bArr2, 0, iQ3);
        this.c += iQ3;
        return bArr2;
    }

    @Override // defpackage.xf2
    public String D2() {
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != -109) {
            return null;
        }
        this.c = i + 1;
        if (F0()) {
            return E2();
        }
        le2.a("reference not support input ", b3(this.z));
        return null;
    }

    @Override // defpackage.xf2
    public boolean E0() {
        int i = this.c;
        byte[] bArr = this.w;
        return i < bArr.length && bArr[i] == -109;
    }

    @Override // defpackage.xf2
    public Boolean E1() {
        byte[] bArr = this.w;
        int i = this.c;
        this.c = i + 1;
        byte b = bArr[i];
        if (b == -81) {
            return null;
        }
        if (b == -79) {
            return Boolean.TRUE;
        }
        return b == -80 ? Boolean.FALSE : Boolean.valueOf(h3(b));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    @Override // defpackage.xf2
    public String E2() {
        int iQ3;
        String str;
        byte[] bArr = this.w;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        byte b = bArr[i];
        this.B = b;
        if (b == -81) {
            return null;
        }
        this.C = i2;
        boolean z = false;
        z = false;
        if (b >= 73 && b <= 121) {
            if (b == 121) {
                iQ3 = bArr[i2];
                if (iQ3 < -16 || iQ3 > 47) {
                    iQ3 = q3();
                } else {
                    this.c = i + 2;
                }
                i2 = this.c;
                this.C = i2;
            } else {
                iQ3 = b - 73;
            }
            this.A = iQ3;
            if (iQ3 < 0) {
                str = null;
            } else if (md2.w != null) {
                char[] cArr = new char[iQ3];
                for (int i3 = 0; i3 < iQ3; i3++) {
                    cArr[i3] = (char) (this.w[this.c + i3] & Command.INFO_MAX_PACKET_SIZE);
                }
                this.c += iQ3;
                str = (String) md2.w.apply(cArr, Boolean.TRUE);
            } else {
                BiFunction biFunction = md2.x;
                if (biFunction != null) {
                    byte[] bArr2 = new byte[iQ3];
                    System.arraycopy(this.w, i2, bArr2, 0, iQ3);
                    String str2 = (String) biFunction.apply(bArr2, md2.d);
                    this.c += iQ3;
                    str = str2;
                } else {
                    str = null;
                }
            }
            if (str != null) {
                return (this.a.p & xf2$d.TrimString.mask) != 0 ? str.trim() : str;
            }
            z = true;
        }
        return t3(null, z);
    }

    @Override // defpackage.xf2
    public boolean F0() {
        int i = this.c;
        byte[] bArr = this.w;
        if (i >= bArr.length) {
            return false;
        }
        byte b = bArr[i];
        this.z = b;
        return b >= 73;
    }

    @Override // defpackage.xf2
    public boolean F1() {
        this.h = false;
        byte[] bArr = this.w;
        int i = this.c;
        this.c = i + 1;
        byte b = bArr[i];
        if (b == -79) {
            return true;
        }
        if (b == -80) {
            return false;
        }
        return h3(b);
    }

    @Override // defpackage.xf2
    public String[] F2() {
        if (S0((byte) -110) && G2() != wc3.d) {
            he2.a(s0("not support type " + m0()));
            return null;
        }
        int iQ2 = Q2();
        if (iQ2 == -1) {
            return null;
        }
        String[] strArr = new String[iQ2];
        for (int i = 0; i < iQ2; i++) {
            strArr[i] = E2();
        }
        return strArr;
    }

    @Override // defpackage.xf2
    public char G1() {
        int iT1;
        byte[] bArr = this.w;
        int i = this.c;
        byte b = bArr[i];
        if (b == -112) {
            this.c = i + 1;
            iT1 = T1();
        } else {
            if (b == 73) {
                this.c = i + 1;
                return (char) 0;
            }
            if (b <= 73 || b >= 120) {
                String strE2 = E2();
                if (strE2 == null || strE2.isEmpty()) {
                    return (char) 0;
                }
                return strE2.charAt(0);
            }
            this.c = i + 2;
            iT1 = bArr[i + 1] & Command.INFO_MAX_PACKET_SIZE;
        }
        return (char) iT1;
    }

    /* JADX WARN: Code duplicated, block: B:141:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:143:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:145:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:147:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:148:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:150:0x02cc  */
    @Override // defpackage.xf2
    public long G2() {
        int i;
        long j;
        long j2;
        long j3;
        byte b;
        int iT1;
        int i2;
        int i3;
        long[] jArrCopyOf;
        int iT2;
        long jA;
        int iT3;
        byte[] bArr = this.w;
        int i4 = this.c;
        byte b2 = bArr[i4];
        this.B = b2;
        byte b3 = b2;
        if (b2 == 127) {
            int i5 = i4 + 1;
            this.c = i5;
            byte b4 = bArr[i5];
            this.B = b4;
            if (b4 >= -16 && b4 <= 72) {
                if (b4 <= 47) {
                    this.c = i4 + 2;
                    iT3 = b4;
                } else {
                    iT3 = T1();
                }
                if (iT3 < 0) {
                    throw null;
                }
                if (iT3 == 0) {
                    this.B = this.I;
                    this.A = this.H;
                    this.C = this.G;
                    long j4 = this.F;
                    if (j4 != 0) {
                        return j4;
                    }
                    long jE3 = e3();
                    this.F = jE3;
                    return jE3;
                }
                int i6 = iT3 * 2;
                long[] jArr = this.J;
                long j5 = jArr[i6 + 1];
                int i7 = (int) j5;
                this.B = (byte) i7;
                this.A = i7 >> 8;
                this.C = (int) (j5 >> 32);
                long j6 = jArr[i6];
                if (j6 != 0) {
                    return j6;
                }
                long jE4 = e3();
                this.J[i6] = jE4;
                return jE4;
            }
            i4 = i5;
            b3 = b4;
        }
        if (b3 >= -16 && b3 <= 72) {
            if (b3 <= 47) {
                this.c = i4 + 1;
                iT2 = b3;
            } else if (b3 <= 63) {
                this.c = i4 + 2;
                iT2 = ((b3 - 56) << 8) + (bArr[i4 + 1] & Command.INFO_MAX_PACKET_SIZE);
            } else {
                iT2 = T1();
            }
            if (iT2 == 0) {
                this.B = this.I;
                this.A = this.H;
                this.C = this.G;
                jA = this.F;
                if (jA == 0) {
                    jA = wq1.a(m0());
                    this.F = jA;
                }
            } else {
                if (iT2 < 0) {
                    this.A = this.B;
                    throw null;
                }
                long[] jArr2 = this.J;
                int i8 = iT2 * 2;
                long j7 = jArr2[i8];
                if (j7 == 0) {
                    long j8 = jArr2[i8 + 1];
                    int i9 = (int) j8;
                    this.B = (byte) i9;
                    this.A = i9 >> 8;
                    this.C = (int) (j8 >> 32);
                    jA = wq1.a(m0());
                } else {
                    jA = j7;
                }
            }
            if (jA != -1) {
                return jA;
            }
            cg2.a("type ref not found : ", iT2);
            return 0L;
        }
        int i10 = i4 + 1;
        this.c = i10;
        this.C = i10;
        if (b3 >= 73 && b3 <= 120) {
            i = b3 - 73;
            this.A = i;
        } else {
            if (b3 != 121 && b3 != 122 && b3 != 123 && b3 != 124 && b3 != 125) {
                zf2.a("string value not support input ", wd2.a(this.z), " offset ", this.c, bArr.length);
                return 0L;
            }
            i = bArr[i10];
            if (i >= -16 && i <= 47) {
                this.c = i4 + 2;
                this.A = i;
            } else if (i < 48 || i > 63) {
                int iQ3 = q3();
                this.A = iQ3;
                i = iQ3;
            } else {
                this.c = i4 + 3;
                i = ((i - 56) << 8) + (bArr[i4 + 2] & Command.INFO_MAX_PACKET_SIZE);
                this.A = i;
            }
            i10 = this.c;
            this.C = i10;
        }
        if (i < 0) {
            throw null;
        }
        byte b5 = this.B;
        long j9 = -3750763034362895579L;
        if (b5 == 122) {
            int i11 = i10 + i;
            while (true) {
                int i12 = this.c;
                if (i12 < i11) {
                    byte b6 = bArr[i12];
                    if (b6 >= 0) {
                        this.c = i12 + 1;
                    } else {
                        switch ((b6 & Command.INFO_MAX_PACKET_SIZE) >> 4) {
                            case 12:
                            case 13:
                                byte b7 = bArr[i12 + 1];
                                if ((b7 & 192) != 128) {
                                    tf2.a("malformed input around byte ", this.c);
                                    return 0L;
                                }
                                b6 = (char) (((b6 & Command.INFO_BASS_ENGINE_VALUE) << 6) | (b7 & Command.COMMAND_GESTURE_DISABLED));
                                this.c = i12 + 2;
                                break;
                                break;
                            case 14:
                                byte b8 = bArr[i12 + 1];
                                byte b9 = bArr[i12 + 2];
                                if ((b8 & 192) != 128 || (b9 & 192) != 128) {
                                    tf2.a("malformed input around byte ", this.c);
                                    return 0L;
                                }
                                b6 = (char) (((b6 & 15) << 12) | ((b8 & Command.COMMAND_GESTURE_DISABLED) << 6) | (b9 & Command.COMMAND_GESTURE_DISABLED));
                                this.c = i12 + 3;
                                break;
                                break;
                            default:
                                tf2.a("malformed input around byte ", this.c);
                                return 0L;
                        }
                    }
                    j9 = (j9 ^ ((long) b6)) * 1099511628211L;
                }
            }
        } else {
            int i13 = 0;
            if (b5 == 123 || b5 == 125) {
                while (i13 < this.A) {
                    int i14 = this.c;
                    j9 = (j9 ^ ((long) ((char) ((bArr[(i14 + i13) + 1] & Command.INFO_MAX_PACKET_SIZE) | ((bArr[i14 + i13] & Command.INFO_MAX_PACKET_SIZE) << 8))))) * 1099511628211L;
                    i13 += 2;
                }
            } else {
                if (b5 != 124) {
                    if (i <= 8) {
                        j = 0;
                        for (int i15 = 0; i15 < this.A; i15++) {
                            int i16 = this.c;
                            byte b10 = bArr[i16];
                            if (b10 < 0 || (b10 == 0 && bArr[i10] == 0)) {
                                this.c = i10;
                                j = 0;
                            } else {
                                switch (i15) {
                                    case 0:
                                        j = b10;
                                        continue;
                                        this.c = i16 + 1;
                                        break;
                                    case 1:
                                        j2 = b10 << 8;
                                        j3 = 255;
                                        break;
                                    case 2:
                                        j2 = b10 << Command.INFO_FW_CHECKSUM;
                                        j3 = 65535;
                                        break;
                                    case 3:
                                        j2 = b10 << 24;
                                        j3 = 16777215;
                                        break;
                                    case 4:
                                        j2 = ((long) b10) << 32;
                                        j3 = 4294967295L;
                                        break;
                                    case 5:
                                        j2 = ((long) b10) << 40;
                                        j3 = 1099511627775L;
                                        break;
                                    case 6:
                                        j2 = ((long) b10) << 48;
                                        j3 = 281474976710655L;
                                        break;
                                    case 7:
                                        j2 = ((long) b10) << 56;
                                        j3 = 72057594037927935L;
                                        break;
                                    default:
                                        continue;
                                        this.c = i16 + 1;
                                        break;
                                }
                                j = (j & j3) + j2;
                                this.c = i16 + 1;
                            }
                        }
                    } else {
                        j = 0;
                    }
                    if (j == 0) {
                        while (i13 < this.A) {
                            int i17 = this.c;
                            this.c = i17 + 1;
                            j9 = (j9 ^ ((long) bArr[i17])) * 1099511628211L;
                            i13++;
                        }
                    }
                    int i18 = this.c;
                    b = bArr[i18];
                    this.z = b;
                    if (b >= -16 || b > 47) {
                        iT1 = T1();
                    } else {
                        this.c = i18 + 1;
                        iT1 = b;
                    }
                    if (iT1 == 0) {
                        this.G = this.C;
                        this.H = this.A;
                        this.I = this.B;
                        this.F = j;
                        return j;
                    }
                    i2 = iT1 * 2;
                    i3 = i2 + 2;
                    jArrCopyOf = this.J;
                    if (jArrCopyOf == null) {
                        jArrCopyOf = new long[Math.max(i3, 32)];
                        this.J = jArrCopyOf;
                    } else if (jArrCopyOf.length < i3) {
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2 + 18);
                        this.J = jArrCopyOf;
                    }
                    jArrCopyOf[i2 + 1] = (((long) this.C) << 32) + (((long) this.A) << 8) + ((long) this.B);
                    return j;
                }
                while (i13 < this.A) {
                    int i19 = this.c;
                    byte b11 = bArr[i19 + i13];
                    j9 = (j9 ^ ((long) ((char) (((bArr[(i19 + i13) + 1] & Command.INFO_MAX_PACKET_SIZE) << 8) | (b11 & Command.INFO_MAX_PACKET_SIZE))))) * 1099511628211L;
                    i13 += 2;
                }
            }
        }
        j = j9;
        int i110 = this.c;
        b = bArr[i110];
        this.z = b;
        if (b >= -16) {
            iT1 = T1();
        } else {
            iT1 = T1();
        }
        if (iT1 == 0) {
            this.G = this.C;
            this.H = this.A;
            this.I = this.B;
            this.F = j;
            return j;
        }
        i2 = iT1 * 2;
        i3 = i2 + 2;
        jArrCopyOf = this.J;
        if (jArrCopyOf == null) {
            jArrCopyOf = new long[Math.max(i3, 32)];
            this.J = jArrCopyOf;
        } else if (jArrCopyOf.length < i3) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2 + 18);
            this.J = jArrCopyOf;
        }
        jArrCopyOf[i2 + 1] = (((long) this.C) << 32) + (((long) this.A) << 8) + ((long) this.B);
        return j;
    }

    @Override // defpackage.xf2
    public UUID H2() {
        byte[] bArr = this.w;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        byte b = bArr[i];
        int i3 = 16;
        if (b == -111) {
            int iQ3 = q3();
            if (iQ3 != 16) {
                cg2.a("uuid not support ", iQ3);
                return null;
            }
            Unsafe unsafe = md2.a;
            byte[] bArr2 = this.w;
            long j = md2.b;
            long jReverseBytes = unsafe.getLong(bArr2, ((long) this.c) + j);
            long jReverseBytes2 = unsafe.getLong(this.w, j + ((long) this.c) + 8);
            this.c += 16;
            boolean z = md2.t;
            if (!z) {
                jReverseBytes = Long.reverseBytes(jReverseBytes);
            }
            if (!z) {
                jReverseBytes2 = Long.reverseBytes(jReverseBytes2);
            }
            return new UUID(jReverseBytes, jReverseBytes2);
        }
        if (b == -81) {
            return null;
        }
        if (b == 105) {
            long j2 = 0;
            for (int i4 = 0; i4 < 16; i4++) {
                j2 = (j2 << 4) + ((long) ce2.M[this.w[this.c + i4] - 48]);
            }
            long j3 = 0;
            while (i3 < 32) {
                j3 = ((long) ce2.M[this.w[this.c + i3] - 48]) + (j3 << 4);
                i3++;
            }
            this.c += 32;
            return new UUID(j2, j3);
        }
        int i5 = 14;
        if (b == 109) {
            byte b2 = bArr[i + 9];
            byte b3 = bArr[i + 14];
            byte b4 = bArr[i + 19];
            byte b5 = bArr[i + 24];
            if (b2 != 45 || b3 != 45 || b4 != 45 || b5 != 45) {
                he2.a("Invalid UUID string:  ".concat(new String(bArr, i2, 36, StandardCharsets.ISO_8859_1)));
                return null;
            }
            long j4 = 0;
            for (int i6 = 0; i6 < 8; i6++) {
                j4 = (j4 << 4) + ((long) ce2.M[this.w[this.c + i6] - 48]);
            }
            for (int i7 = 9; i7 < 13; i7++) {
                j4 = (j4 << 4) + ((long) ce2.M[this.w[this.c + i7] - 48]);
            }
            while (i5 < 18) {
                j4 = (j4 << 4) + ((long) ce2.M[this.w[this.c + i5] - 48]);
                i5++;
            }
            long j5 = 0;
            for (int i8 = 19; i8 < 23; i8++) {
                j5 = (j5 << 4) + ((long) ce2.M[this.w[this.c + i8] - 48]);
            }
            for (int i9 = 24; i9 < 36; i9++) {
                j5 = (j5 << 4) + ((long) ce2.M[this.w[this.c + i9] - 48]);
            }
            this.c += 36;
            return new UUID(j4, j5);
        }
        if (b != 121 && b != 122) {
            le2.a("type not support : ", wd2.a(b));
            return null;
        }
        int iQ4 = q3();
        if (iQ4 == 32) {
            long j6 = 0;
            for (int i10 = 0; i10 < 16; i10++) {
                j6 = (j6 << 4) + ((long) ce2.M[this.w[this.c + i10] - 48]);
            }
            long j7 = 0;
            while (i3 < 32) {
                j7 = ((long) ce2.M[this.w[this.c + i3] - 48]) + (j7 << 4);
                i3++;
            }
            this.c += 32;
            return new UUID(j6, j7);
        }
        if (iQ4 == 36) {
            byte[] bArr3 = this.w;
            int i11 = this.c;
            byte b6 = bArr3[i11 + 8];
            byte b7 = bArr3[i11 + 13];
            byte b8 = bArr3[i11 + 18];
            byte b9 = bArr3[i11 + 23];
            if (b6 == 45 && b7 == 45 && b8 == 45 && b9 == 45) {
                long j8 = 0;
                for (int i12 = 0; i12 < 8; i12++) {
                    j8 = (j8 << 4) + ((long) ce2.M[this.w[this.c + i12] - 48]);
                }
                for (int i13 = 9; i13 < 13; i13++) {
                    j8 = (j8 << 4) + ((long) ce2.M[this.w[this.c + i13] - 48]);
                }
                while (i5 < 18) {
                    j8 = (j8 << 4) + ((long) ce2.M[this.w[this.c + i5] - 48]);
                    i5++;
                }
                long j9 = 0;
                for (int i14 = 19; i14 < 23; i14++) {
                    j9 = (j9 << 4) + ((long) ce2.M[this.w[this.c + i14] - 48]);
                }
                for (int i15 = 24; i15 < 36; i15++) {
                    j9 = (j9 << 4) + ((long) ce2.M[this.w[this.c + i15] - 48]);
                }
                this.c += 36;
                return new UUID(j8, j9);
            }
        }
        String str = new String(this.w, this.c, iQ4, StandardCharsets.UTF_8);
        this.c += iQ4;
        he2.a("Invalid UUID string:  ".concat(str));
        return null;
    }

    @Override // defpackage.xf2
    public double I1() {
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != -75) {
            return j3();
        }
        long j = (((long) bArr[i + 8]) & 255) + ((((long) bArr[i + 7]) & 255) << 8) + ((((long) bArr[i + 6]) & 255) << 16) + ((((long) bArr[i + 5]) & 255) << 24) + ((((long) bArr[i + 4]) & 255) << 32) + ((((long) bArr[i + 3]) & 255) << 40) + ((255 & ((long) bArr[i + 2])) << 48) + (((long) bArr[i + 1]) << 56);
        this.c = i + 9;
        return Double.longBitsToDouble(j);
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0268 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:159:0x02f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:190:0x0371 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x0183 A[RETURN] */
    @Override // defpackage.xf2
    public long I2() {
        int iQ3;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        byte[] bArr = this.w;
        int i = this.c;
        byte b = bArr[i];
        this.B = b;
        int i2 = i + 1;
        this.c = i2;
        this.C = i2;
        if (b >= 73 && b <= 120) {
            iQ3 = b - 73;
            this.A = iQ3;
        } else if (b == 121 || b == 122 || b == 123 || b == 124 || b == 125) {
            iQ3 = q3();
            this.A = iQ3;
            i2 = this.c;
            this.C = i2;
        } else {
            if (b != 127) {
                zf2.a("string value not support input ", wd2.a(this.z), " offset ", this.c, this.w.length);
                return 0L;
            }
            iQ3 = q3();
            this.A = iQ3;
            i2 = this.c;
            this.C = i2;
        }
        if (iQ3 < 0) {
            throw null;
        }
        byte b2 = this.B;
        if (b2 != 122) {
            if (b2 == 123) {
                byte[] bArr2 = this.w;
                byte b3 = bArr2[i2];
                if (b3 != -2 || bArr2[i2 + 1] != -1) {
                    if (b3 == -1 && bArr2[i2 + 1] == -2) {
                        long j9 = -3750763034362895579L;
                        for (int i3 = 2; i3 < this.A; i3 += 2) {
                            byte[] bArr3 = this.w;
                            int i4 = this.c;
                            byte b4 = bArr3[i4 + i3];
                            j9 = (j9 ^ ((long) ((char) (((bArr3[(i4 + i3) + 1] & Command.INFO_MAX_PACKET_SIZE) << 8) | (b4 & Command.INFO_MAX_PACKET_SIZE))))) * 1099511628211L;
                        }
                        return j9;
                    }
                    long j10 = -3750763034362895579L;
                    for (int i5 = 0; i5 < this.A; i5 += 2) {
                        byte[] bArr4 = this.w;
                        int i6 = this.c;
                        byte b5 = bArr4[i6 + i5];
                        j10 = (j10 ^ ((long) ((char) (((bArr4[(i6 + i5) + 1] & Command.INFO_MAX_PACKET_SIZE) << 8) | (b5 & Command.INFO_MAX_PACKET_SIZE))))) * 1099511628211L;
                    }
                    return j10;
                }
                if (iQ3 <= 16) {
                    long j11 = 0;
                    for (int i7 = 2; i7 < this.A; i7 += 2) {
                        byte[] bArr5 = this.w;
                        int i8 = this.c;
                        char c = (char) ((bArr5[i8 + i7 + 1] & Command.INFO_MAX_PACKET_SIZE) | ((bArr5[i8 + i7] & Command.INFO_MAX_PACKET_SIZE) << 8));
                        if (c > 127 || (i7 == 0 && c == 0)) {
                            j11 = 0;
                            if (j11 != 0) {
                                return j11;
                            }
                        } else {
                            byte b6 = (byte) c;
                            switch ((i7 - 2) >> 1) {
                                case 0:
                                    j11 = b6;
                                    continue;
                                    break;
                                case 1:
                                    j7 = b6 << 8;
                                    j8 = j11 & 255;
                                    break;
                                case 2:
                                    j7 = b6 << Command.INFO_FW_CHECKSUM;
                                    j8 = j11 & 65535;
                                    break;
                                case 3:
                                    j7 = b6 << 24;
                                    j8 = j11 & 16777215;
                                    break;
                                case 4:
                                    j7 = ((long) b6) << 32;
                                    j8 = j11 & 4294967295L;
                                    break;
                                case 5:
                                    j7 = ((long) b6) << 40;
                                    j8 = j11 & 1099511627775L;
                                    break;
                                case 6:
                                    j7 = ((long) b6) << 48;
                                    j8 = j11 & 281474976710655L;
                                    break;
                                case 7:
                                    j7 = ((long) b6) << 56;
                                    j8 = j11 & 72057594037927935L;
                                    break;
                                default:
                                    continue;
                                    break;
                            }
                            j11 = j8 + j7;
                        }
                    }
                    if (j11 != 0) {
                        return j11;
                    }
                }
                long j12 = -3750763034362895579L;
                for (int i9 = 2; i9 < this.A; i9 += 2) {
                    byte[] bArr6 = this.w;
                    int i10 = this.c;
                    j12 = (j12 ^ ((long) ((char) ((bArr6[(i10 + i9) + 1] & Command.INFO_MAX_PACKET_SIZE) | ((bArr6[i10 + i9] & Command.INFO_MAX_PACKET_SIZE) << 8))))) * 1099511628211L;
                }
                return j12;
            }
            if (b2 == 125) {
                if (iQ3 <= 16) {
                    long j13 = 0;
                    for (int i11 = 0; i11 < this.A; i11 += 2) {
                        byte[] bArr7 = this.w;
                        int i12 = this.c;
                        char c2 = (char) ((bArr7[i12 + i11 + 1] & Command.INFO_MAX_PACKET_SIZE) | ((bArr7[i12 + i11] & Command.INFO_MAX_PACKET_SIZE) << 8));
                        if (c2 > 127 || (i11 == 0 && c2 == 0)) {
                            j13 = 0;
                            if (j13 != 0) {
                                return j13;
                            }
                        } else {
                            byte b7 = (byte) c2;
                            switch (i11 >> 1) {
                                case 0:
                                    j13 = b7;
                                    continue;
                                    break;
                                case 1:
                                    j5 = b7 << 8;
                                    j6 = j13 & 255;
                                    break;
                                case 2:
                                    j5 = b7 << Command.INFO_FW_CHECKSUM;
                                    j6 = j13 & 65535;
                                    break;
                                case 3:
                                    j5 = b7 << 24;
                                    j6 = j13 & 16777215;
                                    break;
                                case 4:
                                    j5 = ((long) b7) << 32;
                                    j6 = j13 & 4294967295L;
                                    break;
                                case 5:
                                    j5 = ((long) b7) << 40;
                                    j6 = j13 & 1099511627775L;
                                    break;
                                case 6:
                                    j5 = ((long) b7) << 48;
                                    j6 = j13 & 281474976710655L;
                                    break;
                                case 7:
                                    j5 = ((long) b7) << 56;
                                    j6 = j13 & 72057594037927935L;
                                    break;
                                default:
                                    continue;
                                    break;
                            }
                            j13 = j6 + j5;
                        }
                    }
                    if (j13 != 0) {
                        return j13;
                    }
                }
                long j14 = -3750763034362895579L;
                for (int i13 = 0; i13 < this.A; i13 += 2) {
                    byte[] bArr8 = this.w;
                    int i14 = this.c;
                    j14 = (j14 ^ ((long) ((char) ((bArr8[(i14 + i13) + 1] & Command.INFO_MAX_PACKET_SIZE) | ((bArr8[i14 + i13] & Command.INFO_MAX_PACKET_SIZE) << 8))))) * 1099511628211L;
                }
                return j14;
            }
            if (b2 != 124) {
                if (iQ3 <= 8) {
                    long j15 = 0;
                    for (int i15 = 0; i15 < this.A; i15++) {
                        byte[] bArr9 = this.w;
                        int i16 = this.c;
                        byte b8 = bArr9[i16];
                        if (b8 < 0 || (b8 == 0 && bArr9[i2] == 0)) {
                            this.c = i2;
                            j15 = 0;
                            if (j15 != 0) {
                                return j15;
                            }
                        } else {
                            switch (i15) {
                                case 0:
                                    j15 = b8;
                                    continue;
                                    this.c = i16 + 1;
                                    break;
                                case 1:
                                    j = b8 << 8;
                                    j2 = j15 & 255;
                                    break;
                                case 2:
                                    j = b8 << Command.INFO_FW_CHECKSUM;
                                    j2 = j15 & 65535;
                                    break;
                                case 3:
                                    j = b8 << 24;
                                    j2 = j15 & 16777215;
                                    break;
                                case 4:
                                    j = ((long) b8) << 32;
                                    j2 = j15 & 4294967295L;
                                    break;
                                case 5:
                                    j = ((long) b8) << 40;
                                    j2 = j15 & 1099511627775L;
                                    break;
                                case 6:
                                    j = ((long) b8) << 48;
                                    j2 = j15 & 281474976710655L;
                                    break;
                                case 7:
                                    j = ((long) b8) << 56;
                                    j2 = j15 & 72057594037927935L;
                                    break;
                                default:
                                    continue;
                                    this.c = i16 + 1;
                                    break;
                            }
                            j15 = j2 + j;
                            this.c = i16 + 1;
                        }
                    }
                    if (j15 != 0) {
                        return j15;
                    }
                }
                long j16 = -3750763034362895579L;
                for (int i17 = 0; i17 < this.A; i17++) {
                    byte[] bArr10 = this.w;
                    int i18 = this.c;
                    this.c = i18 + 1;
                    j16 = (((long) bArr10[i18]) ^ j16) * 1099511628211L;
                }
                return j16;
            }
            if (iQ3 <= 16) {
                long j17 = 0;
                for (int i19 = 0; i19 < this.A; i19 += 2) {
                    byte[] bArr11 = this.w;
                    int i20 = this.c;
                    byte b9 = bArr11[i20 + i19];
                    char c3 = (char) (((bArr11[(i20 + i19) + 1] & Command.INFO_MAX_PACKET_SIZE) << 8) | (b9 & Command.INFO_MAX_PACKET_SIZE));
                    if (c3 > 127 || (i19 == 0 && c3 == 0)) {
                        j17 = 0;
                        if (j17 != 0) {
                            return j17;
                        }
                    } else {
                        byte b10 = (byte) c3;
                        switch (i19 >> 1) {
                            case 0:
                                j17 = b10;
                                continue;
                                break;
                            case 1:
                                j3 = b10 << 8;
                                j4 = j17 & 255;
                                break;
                            case 2:
                                j3 = b10 << Command.INFO_FW_CHECKSUM;
                                j4 = j17 & 65535;
                                break;
                            case 3:
                                j3 = b10 << 24;
                                j4 = j17 & 16777215;
                                break;
                            case 4:
                                j3 = ((long) b10) << 32;
                                j4 = j17 & 4294967295L;
                                break;
                            case 5:
                                j3 = ((long) b10) << 40;
                                j4 = j17 & 1099511627775L;
                                break;
                            case 6:
                                j3 = ((long) b10) << 48;
                                j4 = j17 & 281474976710655L;
                                break;
                            case 7:
                                j3 = ((long) b10) << 56;
                                j4 = j17 & 72057594037927935L;
                                break;
                            default:
                                continue;
                                break;
                        }
                        j17 = j4 + j3;
                    }
                }
                if (j17 != 0) {
                    return j17;
                }
            }
            long j18 = -3750763034362895579L;
            for (int i21 = 0; i21 < this.A; i21 += 2) {
                byte[] bArr12 = this.w;
                int i22 = this.c;
                byte b11 = bArr12[i22 + i21];
                j18 = (j18 ^ ((long) ((char) (((bArr12[(i22 + i21) + 1] & Command.INFO_MAX_PACKET_SIZE) << 8) | (b11 & Command.INFO_MAX_PACKET_SIZE))))) * 1099511628211L;
            }
            return j18;
        }
        int i23 = i2 + iQ3;
        long j19 = -3750763034362895579L;
        while (true) {
            int i24 = this.c;
            if (i24 >= i23) {
                return j19;
            }
            byte[] bArr13 = this.w;
            byte b12 = bArr13[i24];
            if (b12 >= 0) {
                this.c = i24 + 1;
            } else {
                switch ((b12 & Command.INFO_MAX_PACKET_SIZE) >> 4) {
                    case 12:
                    case 13:
                        byte b13 = bArr13[i24 + 1];
                        if ((b13 & 192) != 128) {
                            tf2.a("malformed input around byte ", this.c);
                            return 0L;
                        }
                        b12 = (char) ((b13 & Command.COMMAND_GESTURE_DISABLED) | ((b12 & Command.INFO_BASS_ENGINE_VALUE) << 6));
                        this.c = i24 + 2;
                        break;
                        break;
                    case 14:
                        byte b14 = bArr13[i24 + 1];
                        byte b15 = bArr13[i24 + 2];
                        if ((b14 & 192) != 128 || (b15 & 192) != 128) {
                            tf2.a("malformed input around byte ", this.c);
                            return 0L;
                        }
                        b12 = (char) ((b15 & Command.COMMAND_GESTURE_DISABLED) | ((b12 & 15) << 12) | ((b14 & Command.COMMAND_GESTURE_DISABLED) << 6));
                        this.c = i24 + 3;
                        break;
                        break;
                    default:
                        tf2.a("malformed input around byte ", this.c);
                        return 0L;
                }
            }
            j19 = (((long) b12) ^ j19) * 1099511628211L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:102:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:110:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:112:0x03eb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:115:0x0407  */
    /* JADX WARN: Code duplicated, block: B:136:0x0474  */
    /* JADX WARN: Code duplicated, block: B:168:0x050c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x050e  */
    /* JADX WARN: Code duplicated, block: B:171:0x0520  */
    /* JADX WARN: Code duplicated, block: B:173:0x0526  */
    /* JADX WARN: Code duplicated, block: B:175:0x0533  */
    /* JADX WARN: Code duplicated, block: B:177:0x053a  */
    /* JADX WARN: Code duplicated, block: B:178:0x0543  */
    /* JADX WARN: Code duplicated, block: B:180:0x0546  */
    /* JADX WARN: Code duplicated, block: B:183:0x0562  */
    /* JADX WARN: Failed to find 'out' block for switch in B:41:0x00ca. Please report as an issue. */
    @Override // defpackage.xf2
    public String J1() {
        String strH0;
        Charset charset;
        Charset charsetForName;
        long j;
        long j2;
        long j3;
        long j4;
        int i;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        byte[] bArr;
        int i2;
        int i3;
        String str;
        Charset charset2;
        BiFunction biFunction;
        String str2;
        int i4;
        int iT1;
        int i5;
        long[] jArrCopyOf;
        byte[] bArr2 = this.w;
        int i6 = this.c;
        byte b = bArr2[i6];
        this.B = b;
        if (b == -81) {
            this.c = i6 + 1;
            return null;
        }
        int i7 = i6 + 1;
        this.c = i7;
        int i8 = 0;
        boolean z = b == 127;
        char c = '\b';
        int i9 = 2;
        if (z) {
            b = bArr2[i7];
            this.B = b;
            if (b >= -16 && b <= 72) {
                int iT2 = T1();
                if (iT2 < 0) {
                    throw null;
                }
                if (iT2 == 0) {
                    this.B = this.I;
                    this.A = this.H;
                    this.C = this.G;
                    return c0();
                }
                long j10 = this.J[(iT2 * 2) + 1];
                int i10 = (int) j10;
                this.B = (byte) i10;
                this.A = i10 >> 8;
                this.C = (int) (j10 >> 32);
                return m0();
            }
            i7 = i6 + 2;
            this.c = i7;
        }
        this.C = i7;
        if (b != 74) {
            if (b == 75) {
                strH0 = c55.h0((char) (bArr2[i7] & Command.INFO_MAX_PACKET_SIZE), (char) (bArr2[i7 + 1] & Command.INFO_MAX_PACKET_SIZE));
                this.A = 2;
                this.c += 2;
            } else if (b < 73 || b > 121) {
                z = z;
                c = '\b';
                i9 = 2;
                if (b == 122) {
                    this.A = q3();
                    this.C = this.c;
                    BiFunction biFunction2 = md2.x;
                    if (biFunction2 == null || md2.t) {
                        strH0 = null;
                    } else {
                        byte[] bArr3 = this.D;
                        if (bArr3 == null) {
                            bArr3 = (byte[]) ce2.A.getAndSet(this.E, null);
                            this.D = bArr3;
                            if (bArr3 == null) {
                                bArr3 = new byte[8192];
                                this.D = bArr3;
                            }
                        }
                        int i11 = this.A;
                        int i12 = i11 << 1;
                        if (i12 > bArr3.length) {
                            bArr3 = new byte[i12];
                            this.D = bArr3;
                        }
                        int iB = h52.b(this.w, this.c, i11, bArr3);
                        if (iB != -1) {
                            byte[] bArr4 = new byte[iB];
                            System.arraycopy(this.D, 0, bArr4, 0, iB);
                            strH0 = (String) biFunction2.apply(bArr4, md2.e);
                            this.c += this.A;
                        } else {
                            strH0 = null;
                        }
                    }
                    charset = StandardCharsets.UTF_8;
                } else {
                    if (b == 123) {
                        this.A = q3();
                        this.C = this.c;
                        charsetForName = StandardCharsets.UTF_16;
                    } else if (b == 124) {
                        int iQ3 = q3();
                        this.A = iQ3;
                        int i13 = this.c;
                        this.C = i13;
                        BiFunction biFunction3 = md2.x;
                        if (biFunction3 == null || md2.t) {
                            strH0 = null;
                        } else {
                            byte[] bArr5 = new byte[iQ3];
                            System.arraycopy(this.w, i13, bArr5, 0, iQ3);
                            strH0 = (String) biFunction3.apply(bArr5, md2.e);
                            this.c += this.A;
                        }
                        charset = StandardCharsets.UTF_16LE;
                    } else if (b == 125) {
                        int iQ4 = q3();
                        this.A = iQ4;
                        int i14 = this.c;
                        this.C = i14;
                        BiFunction biFunction4 = md2.x;
                        if (biFunction4 == null || !md2.t) {
                            strH0 = null;
                        } else {
                            byte[] bArr6 = new byte[iQ4];
                            System.arraycopy(this.w, i14, bArr6, 0, iQ4);
                            strH0 = (String) biFunction4.apply(bArr6, md2.e);
                            this.c += this.A;
                        }
                        charset = StandardCharsets.UTF_16BE;
                    } else if (b == 126) {
                        this.A = q3();
                        charsetForName = M;
                        if (charsetForName == null) {
                            charsetForName = Charset.forName("GB18030");
                            M = charsetForName;
                        }
                    } else {
                        strH0 = null;
                        charset = null;
                    }
                    charset = charsetForName;
                    strH0 = null;
                }
            } else {
                if (b == 121) {
                    this.A = q3();
                    this.C = this.c;
                } else {
                    int i15 = b - 73;
                    this.A = i15;
                    if (i7 + i15 > bArr2.length) {
                        he2.a("illegal jsonb data");
                        return null;
                    }
                    switch (i15) {
                        case 3:
                            z = z;
                            c = '\b';
                            i9 = 2;
                            j = -1;
                            j2 = ((long) (bArr2[i7 + 2] << Command.INFO_FW_CHECKSUM)) + ((((long) bArr2[i7 + 1]) & 255) << 8);
                            j3 = ((long) bArr2[i7]) & 255;
                            j4 = j2 + j3;
                            j5 = j4;
                            j6 = j;
                            break;
                        case 4:
                            z = z;
                            c = '\b';
                            i9 = 2;
                            j = -1;
                            j4 = md2.a.getInt(bArr2, K + ((long) i7));
                            j5 = j4;
                            j6 = j;
                            break;
                        case 5:
                            j = -1;
                            j2 = ((long) bArr2[i7 + 4]) << 32;
                            i = md2.a.getInt(bArr2, K + ((long) i7));
                            j3 = ((long) i) & 4294967295L;
                            j4 = j2 + j3;
                            j5 = j4;
                            j6 = j;
                            break;
                        case 6:
                            j = -1;
                            j2 = (((long) bArr2[i7 + 5]) << 40) + ((((long) bArr2[i7 + 4]) & 255) << 32);
                            i = md2.a.getInt(bArr2, K + ((long) i7));
                            j3 = ((long) i) & 4294967295L;
                            j4 = j2 + j3;
                            j5 = j4;
                            j6 = j;
                            break;
                        case 7:
                            j = -1;
                            j2 = (((long) bArr2[i7 + 6]) << 48) + ((((long) bArr2[i7 + 5]) & 255) << 40) + ((((long) bArr2[i7 + 4]) & 255) << 32);
                            i = md2.a.getInt(bArr2, K + ((long) i7));
                            j3 = ((long) i) & 4294967295L;
                            j4 = j2 + j3;
                            j5 = j4;
                            j6 = j;
                            break;
                        case 8:
                            z = z;
                            c = '\b';
                            i9 = 2;
                            j = -1;
                            j4 = md2.a.getLong(bArr2, K + ((long) i7));
                            j5 = j4;
                            j6 = j;
                            break;
                        case 9:
                            c = '\b';
                            j = -1;
                            j7 = bArr2[i7];
                            j8 = md2.a.getLong(bArr2, K + ((long) i7) + 1);
                            j5 = j7;
                            j6 = j8;
                            break;
                        case 10:
                            j = -1;
                            Unsafe unsafe = md2.a;
                            long j11 = K;
                            j9 = unsafe.getShort(bArr2, ((long) i7) + j11);
                            j6 = unsafe.getLong(this.w, j11 + ((long) this.c) + 2);
                            j5 = j9;
                            break;
                        case 11:
                            c = '\b';
                            j = -1;
                            j7 = ((long) (bArr2[i7] << Command.INFO_FW_CHECKSUM)) + ((((long) bArr2[i7 + 1]) & 255) << 8) + (((long) bArr2[i7 + 2]) & 255);
                            j8 = md2.a.getLong(bArr2, K + ((long) i7) + 3);
                            j5 = j7;
                            j6 = j8;
                            break;
                        case 12:
                            j = -1;
                            Unsafe unsafe2 = md2.a;
                            long j12 = K;
                            j9 = unsafe2.getInt(bArr2, ((long) i7) + j12);
                            j6 = unsafe2.getLong(this.w, j12 + ((long) this.c) + 4);
                            j5 = j9;
                            break;
                        case 13:
                            j = -1;
                            long j13 = ((long) bArr2[i7 + 4]) << 32;
                            Unsafe unsafe3 = md2.a;
                            long j14 = K;
                            j9 = j13 + (((long) unsafe3.getInt(bArr2, ((long) i7) + j14)) & 4294967295L);
                            j6 = unsafe3.getLong(this.w, j14 + ((long) this.c) + 5);
                            j5 = j9;
                            break;
                        case 14:
                            long j15 = (((long) bArr2[i7 + 5]) << 40) + ((((long) bArr2[i7 + 4]) & 255) << 32);
                            Unsafe unsafe4 = md2.a;
                            long j16 = K;
                            j = -1;
                            j9 = j15 + (((long) unsafe4.getInt(bArr2, ((long) i7) + j16)) & 4294967295L);
                            j6 = unsafe4.getLong(this.w, j16 + ((long) this.c) + 6);
                            j5 = j9;
                            break;
                        case 15:
                            long j17 = (((long) bArr2[i7 + 6]) << 48) + ((((long) bArr2[i7 + 5]) & 255) << 40) + ((((long) bArr2[i7 + 4]) & 255) << 32);
                            Unsafe unsafe5 = md2.a;
                            long j18 = K;
                            long j19 = j17 + (((long) unsafe5.getInt(bArr2, j18 + ((long) i7))) & 4294967295L);
                            j6 = unsafe5.getLong(this.w, j18 + ((long) this.c) + 7);
                            j5 = j19;
                            j = -1;
                            break;
                        case 16:
                            Unsafe unsafe6 = md2.a;
                            long j20 = K;
                            long j21 = unsafe6.getLong(bArr2, ((long) i7) + j20);
                            j6 = unsafe6.getLong(this.w, 8 + j20 + ((long) this.c));
                            j5 = j21;
                            j = -1;
                            break;
                    }
                    bArr = this.w;
                    i2 = this.c;
                    i3 = this.A;
                    if (bArr[(i2 + i3) - 1] > 0 || j5 == j) {
                        str = null;
                    } else if (j6 != j) {
                        ce2$c[] ce2_cArr = ce2.m;
                        int length = ((int) j6) & (ce2_cArr.length - 1);
                        ce2$c ce2_c = ce2_cArr[length];
                        if (ce2_c == null) {
                            if (md2.w != null) {
                                char[] cArr = new char[i3];
                                for (int i16 = 0; i16 < this.A; i16++) {
                                    cArr[i16] = (char) (this.w[this.c + i16] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                str = (String) md2.w.apply(cArr, Boolean.TRUE);
                            } else {
                                str = new String(bArr, i2, i3, StandardCharsets.ISO_8859_1);
                            }
                            ce2.m[length] = new ce2$c(str, j5, j6);
                            int i17 = this.c;
                            i3 = this.A;
                            i2 = i17 + i3;
                            this.c = i2;
                        } else {
                            long j22 = j6;
                            if (ce2_c.b == j5 && ce2_c.c == j22) {
                                i2 += i3;
                                this.c = i2;
                                str = ce2_c.a;
                            } else {
                                str = null;
                            }
                        }
                    } else {
                        ce2$d[] ce2_dArr = ce2.l;
                        int length2 = ((int) j5) & (ce2_dArr.length - 1);
                        ce2$d ce2_d = ce2_dArr[length2];
                        if (ce2_d == null) {
                            if (md2.w != null) {
                                char[] cArr2 = new char[i3];
                                for (int i18 = 0; i18 < this.A; i18++) {
                                    cArr2[i18] = (char) (this.w[this.c + i18] & Command.INFO_MAX_PACKET_SIZE);
                                }
                                str2 = (String) md2.w.apply(cArr2, Boolean.TRUE);
                            } else {
                                str2 = new String(bArr, i2, i3, StandardCharsets.ISO_8859_1);
                            }
                            str = str2;
                            ce2.l[length2] = new ce2$d(str, j5);
                            int i19 = this.c;
                            i3 = this.A;
                            i2 = i19 + i3;
                            this.c = i2;
                        } else if (ce2_d.b == j5) {
                            i2 += i3;
                            this.c = i2;
                            str = ce2_d.a;
                        } else {
                            str = null;
                        }
                    }
                    if (str == null) {
                        if (md2.w != null || i3 < 0) {
                            biFunction = md2.x;
                            if (biFunction != null && i3 >= 0) {
                                byte[] bArr7 = new byte[i3];
                                System.arraycopy(this.w, i2, bArr7, 0, i3);
                                str = (String) biFunction.apply(bArr7, md2.d);
                                this.c += this.A;
                            }
                        } else {
                            char[] cArr3 = new char[i3];
                            while (true) {
                                int i20 = this.A;
                                if (i8 < i20) {
                                    cArr3[i8] = (char) (this.w[this.c + i8] & Command.INFO_MAX_PACKET_SIZE);
                                    i8++;
                                } else {
                                    this.c += i20;
                                    str = (String) md2.w.apply(cArr3, Boolean.TRUE);
                                }
                            }
                        }
                        charset2 = StandardCharsets.ISO_8859_1;
                    } else {
                        charset2 = null;
                    }
                    charset = charset2;
                    strH0 = str;
                }
                j6 = -1;
                j5 = -1;
                j = -1;
                bArr = this.w;
                i2 = this.c;
                i3 = this.A;
                if (bArr[(i2 + i3) - 1] > 0) {
                    str = null;
                } else {
                    str = null;
                }
                if (str == null) {
                    if (md2.w != null) {
                        biFunction = md2.x;
                        if (biFunction != null) {
                            byte[] bArr8 = new byte[i3];
                            System.arraycopy(this.w, i2, bArr8, 0, i3);
                            str = (String) biFunction.apply(bArr8, md2.d);
                            this.c += this.A;
                        }
                    } else {
                        biFunction = md2.x;
                        if (biFunction != null) {
                            byte[] bArr9 = new byte[i3];
                            System.arraycopy(this.w, i2, bArr9, 0, i3);
                            str = (String) biFunction.apply(bArr9, md2.d);
                            this.c += this.A;
                        }
                    }
                    charset2 = StandardCharsets.ISO_8859_1;
                } else {
                    charset2 = null;
                }
                charset = charset2;
                strH0 = str;
            }
            i4 = this.A;
            if (i4 >= 0) {
                throw null;
            }
            if (strH0 == null) {
                strH0 = new String(this.w, this.c, i4, charset);
                this.c += this.A;
            }
            if (z) {
                iT1 = T1();
                if (iT1 == 0) {
                    this.G = this.C;
                    this.H = this.A;
                    this.I = this.B;
                    return strH0;
                }
                int i21 = iT1 * i9;
                i5 = i21 + 2;
                jArrCopyOf = this.J;
                if (jArrCopyOf == null) {
                    jArrCopyOf = new long[Math.max(i5, 32)];
                    this.J = jArrCopyOf;
                } else if (jArrCopyOf.length < i5) {
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, jArrCopyOf.length + 16);
                    this.J = jArrCopyOf;
                }
                jArrCopyOf[i21 + 1] = (((long) this.C) << 32) + (((long) this.A) << c) + ((long) this.B);
            }
            return strH0;
        }
        strH0 = c55.g0((char) (bArr2[i7] & Command.INFO_MAX_PACKET_SIZE));
        this.A = 1;
        this.c++;
        charset = null;
        z = z;
        c = '\b';
        i9 = 2;
        i4 = this.A;
        if (i4 >= 0) {
            throw null;
        }
        if (strH0 == null) {
            strH0 = new String(this.w, this.c, i4, charset);
            this.c += this.A;
        }
        if (z) {
            iT1 = T1();
            if (iT1 == 0) {
                this.G = this.C;
                this.H = this.A;
                this.I = this.B;
                return strH0;
            }
            int i22 = iT1 * i9;
            i5 = i22 + 2;
            jArrCopyOf = this.J;
            if (jArrCopyOf == null) {
                jArrCopyOf = new long[Math.max(i5, 32)];
                this.J = jArrCopyOf;
            } else if (jArrCopyOf.length < i5) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, jArrCopyOf.length + 16);
                this.J = jArrCopyOf;
            }
            jArrCopyOf[i22 + 1] = (((long) this.C) << 32) + (((long) this.A) << c) + ((long) this.B);
        }
        return strH0;
    }

    @Override // defpackage.xf2
    public ZonedDateTime J2() {
        ZoneId zoneIdQ;
        byte[] bArr = this.w;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        byte b = bArr[i];
        if (b != -66) {
            switch (b) {
                case -88:
                    int i3 = i + 2;
                    this.c = i3;
                    int i4 = bArr[i2] << 8;
                    int i5 = i + 3;
                    this.c = i5;
                    int i6 = i4 + (bArr[i3] & Command.INFO_MAX_PACKET_SIZE);
                    int i7 = i + 4;
                    this.c = i7;
                    byte b2 = bArr[i5];
                    int i8 = i + 5;
                    this.c = i8;
                    byte b3 = bArr[i7];
                    int i9 = i + 6;
                    this.c = i9;
                    byte b4 = bArr[i8];
                    int i10 = i + 7;
                    this.c = i10;
                    byte b5 = bArr[i9];
                    this.c = i + 8;
                    return ZonedDateTime.of(LocalDateTime.of(i6, b2, b3, b4, b5, bArr[i10], T1()), bo0.a);
                case -87:
                    int i11 = i + 2;
                    this.c = i11;
                    int i12 = bArr[i2] << 8;
                    int i13 = i + 3;
                    this.c = i13;
                    int i14 = i12 + (bArr[i11] & Command.INFO_MAX_PACKET_SIZE);
                    int i15 = i + 4;
                    this.c = i15;
                    byte b6 = bArr[i13];
                    this.c = i + 5;
                    return ZonedDateTime.of(LocalDate.of(i14, b6, bArr[i15]), LocalTime.MIN, bo0.a);
                case -86:
                    int i16 = i + 2;
                    this.c = i16;
                    int i17 = bArr[i2] << 8;
                    int i18 = i + 3;
                    this.c = i18;
                    int i19 = i17 + (bArr[i16] & Command.INFO_MAX_PACKET_SIZE);
                    int i20 = i + 4;
                    this.c = i20;
                    byte b7 = bArr[i18];
                    int i21 = i + 5;
                    this.c = i21;
                    byte b8 = bArr[i20];
                    int i22 = i + 6;
                    this.c = i22;
                    byte b9 = bArr[i21];
                    int i23 = i + 7;
                    this.c = i23;
                    byte b10 = bArr[i22];
                    this.c = i + 8;
                    LocalDateTime localDateTimeOf = LocalDateTime.of(i19, b7, b8, b9, b10, bArr[i23], T1());
                    if (I2() == -4800907791268808639L) {
                        zoneIdQ = bo0.b;
                    } else {
                        String strM0 = m0();
                        zoneIdQ = this.a.q();
                        if (!zoneIdQ.getId().equals(strM0)) {
                            zoneIdQ = bo0.k(strM0, bo0.b);
                        }
                    }
                    return ZonedDateTime.ofLocal(localDateTimeOf, zoneIdQ, null);
                case -85:
                    break;
                case -84:
                    long jC3 = c3(bArr, i2);
                    this.c += 4;
                    return ZonedDateTime.ofInstant(Instant.ofEpochSecond(jC3), bo0.a);
                case -83:
                    long jC4 = c3(bArr, i2);
                    this.c += 4;
                    return ZonedDateTime.ofInstant(Instant.ofEpochSecond(jC4 * 60), bo0.a);
                case -82:
                    return ZonedDateTime.ofInstant(Instant.ofEpochSecond(V1(), T1()), bo0.a);
                default:
                    if (b < 73 || b > 120) {
                        le2.a("type not support : ", wd2.a(b));
                        return null;
                    }
                    this.c = i;
                    return K2(b - 73);
            }
        }
        long jReverseBytes = md2.a.getLong(bArr, md2.b + ((long) i2));
        this.c += 8;
        if (!md2.t) {
            jReverseBytes = Long.reverseBytes(jReverseBytes);
        }
        return ZonedDateTime.ofInstant(Instant.ofEpochMilli(jReverseBytes), bo0.a);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b7  */
    @Override // defpackage.xf2
    public long K1() {
        int iQ3;
        long j;
        int iT1;
        int i;
        long j2;
        long j3;
        int iT2;
        byte[] bArr = this.w;
        int i2 = this.c;
        int i3 = i2 + 1;
        this.c = i3;
        byte b = bArr[i2];
        this.B = b;
        boolean z = b == 127;
        char c = '\b';
        long j4 = 0;
        byte b2 = b;
        if (z) {
            byte b3 = bArr[i3];
            this.B = b3;
            if (b3 >= -16 && b3 <= 72) {
                if (b3 <= 47) {
                    this.c = i2 + 2;
                    iT2 = b3;
                } else {
                    iT2 = T1();
                }
                if (iT2 < 0) {
                    throw null;
                }
                if (iT2 == 0) {
                    this.B = this.I;
                    this.A = this.H;
                    this.C = this.G;
                    long j5 = this.F;
                    if (j5 != 0) {
                        return j5;
                    }
                    long jE3 = e3();
                    this.F = jE3;
                    return jE3;
                }
                int i4 = iT2 * 2;
                long[] jArr = this.J;
                long j6 = jArr[i4 + 1];
                int i5 = (int) j6;
                this.B = (byte) i5;
                this.A = i5 >> 8;
                this.C = (int) (j6 >> 32);
                long j7 = jArr[i4];
                if (j7 != 0) {
                    return j7;
                }
                long jE4 = e3();
                this.J[i4] = jE4;
                return jE4;
            }
            i3 = i2 + 2;
            this.c = i3;
            b2 = b3;
        }
        this.C = i3;
        if (b2 >= 73 && b2 <= 120) {
            iQ3 = b2 - 73;
            this.A = iQ3;
        } else {
            if (b2 != 121 && b2 != 122) {
                throw k3();
            }
            iQ3 = q3();
            this.A = iQ3;
            i3 = this.c;
            this.C = i3;
        }
        if (iQ3 < 0) {
            throw null;
        }
        if (iQ3 <= 8) {
            int i6 = i3 + iQ3;
            byte[] bArr2 = this.w;
            if (i6 <= bArr2.length) {
                switch (iQ3) {
                    case 1:
                        i = bArr2[i3];
                        j = i;
                        break;
                    case 2:
                        z = z;
                        c = '\b';
                        j4 = 0;
                        j = ((long) md2.a.getShort(bArr2, K + ((long) i3))) & 65535;
                        break;
                    case 3:
                        j2 = bArr2[i3 + 2] << 16;
                        j3 = ((long) md2.a.getShort(bArr2, K + ((long) i3))) & 65535;
                        j = j3 + j2;
                        break;
                    case 4:
                        i = md2.a.getInt(bArr2, K + ((long) i3));
                        j = i;
                        break;
                    case 5:
                        j2 = ((long) bArr2[i3 + 4]) << 32;
                        j3 = ((long) md2.a.getInt(bArr2, K + ((long) i3))) & 4294967295L;
                        j = j3 + j2;
                        break;
                    case 6:
                        z = z;
                        c = '\b';
                        j4 = 0;
                        Unsafe unsafe = md2.a;
                        long j8 = K;
                        j = (((long) unsafe.getShort(bArr2, (((long) i3) + j8) + 4)) << 32) + (((long) unsafe.getInt(this.w, j8 + ((long) this.c))) & 4294967295L);
                        break;
                    case 7:
                        z = z;
                        c = '\b';
                        j4 = 0;
                        j = (((long) md2.a.getInt(bArr2, K + ((long) i3))) & 4294967295L) + (((long) bArr2[i3 + 6]) << 48) + ((((long) bArr2[i3 + 5]) & 255) << 40) + ((((long) bArr2[i3 + 4]) & 255) << 32);
                        break;
                    case 8:
                        j = md2.a.getLong(bArr2, ((long) i3) + K);
                        z = z;
                        c = '\b';
                        j4 = 0;
                        break;
                    default:
                        z = z;
                        c = '\b';
                        j4 = 0;
                        j = 0;
                        break;
                }
            } else {
                z = z;
                c = '\b';
                j4 = 0;
                j = 0;
            }
        } else {
            z = z;
            c = '\b';
            j4 = 0;
            j = 0;
        }
        if (j != j4) {
            this.c += this.A;
        } else {
            j = -3750763034362895579L;
            for (int i7 = 0; i7 < this.A; i7++) {
                byte[] bArr3 = this.w;
                int i8 = this.c;
                this.c = i8 + 1;
                j = (j ^ ((long) bArr3[i8])) * 1099511628211L;
            }
        }
        if (z) {
            byte[] bArr4 = this.w;
            int i9 = this.c;
            byte b4 = bArr4[i9];
            this.z = b4;
            if (b4 < -16 || b4 > 47) {
                iT1 = T1();
            } else {
                this.c = i9 + 1;
                iT1 = b4;
            }
            int i10 = this.C;
            if (iT1 == 0) {
                this.G = i10;
                this.H = this.A;
                this.I = this.B;
                this.F = j;
                return j;
            }
            long j9 = (((long) i10) << 32) + (((long) this.A) << c) + ((long) this.B);
            int i11 = iT1 << 1;
            int i12 = i11 + 2;
            long[] jArrCopyOf = this.J;
            if (jArrCopyOf == null) {
                jArrCopyOf = new long[Math.max(i12, 32)];
                this.J = jArrCopyOf;
            } else if (jArrCopyOf.length < i12) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11 + 18);
                this.J = jArrCopyOf;
            }
            jArrCopyOf[i11] = j;
            jArrCopyOf[i11 + 1] = j9;
        }
        return j;
    }

    @Override // defpackage.xf2
    public ZonedDateTime K2(int i) {
        ZonedDateTime zonedDateTimeG0;
        byte[] bArr = this.w;
        int i2 = this.c;
        byte b = bArr[i2];
        this.z = b;
        if (b < 73 || b > 120) {
            he2.a("date only support string input");
            return null;
        }
        if (i < 19 || (zonedDateTimeG0 = bo0.G0(bArr, i2 + 1, i, this.a.o)) == null) {
            le2.a("illegal LocalDateTime string : ", E2());
            return null;
        }
        this.c += i + 1;
        return zonedDateTimeG0;
    }

    @Override // defpackage.xf2
    public long L1() {
        return K1();
    }

    @Override // defpackage.xf2
    public void L2(xf2$f xf2_f) {
        this.c = xf2_f.a;
        this.z = (byte) xf2_f.b;
    }

    @Override // defpackage.xf2
    public xf2$f M0() {
        return new xf2$f(this.c, this.z);
    }

    @Override // defpackage.xf2
    public void N0() {
        this.c++;
    }

    @Override // defpackage.xf2
    public Float N1() {
        byte[] bArr = this.w;
        int i = this.c;
        byte b = bArr[i];
        if (b == -73) {
            int i2 = (bArr[i + 4] & Command.INFO_MAX_PACKET_SIZE) + ((bArr[i + 3] & Command.INFO_MAX_PACKET_SIZE) << 8) + ((bArr[i + 2] & Command.INFO_MAX_PACKET_SIZE) << 16) + (bArr[i + 1] << 24);
            this.c = i + 5;
            return Float.valueOf(Float.intBitsToFloat(i2));
        }
        if (b != -81) {
            return Float.valueOf(m3());
        }
        this.c = i + 1;
        return null;
    }

    @Override // defpackage.xf2
    public void N2() {
        throw new ae2("UnsupportedOperation");
    }

    @Override // defpackage.xf2
    public boolean O0() {
        throw new ae2("UnsupportedOperation");
    }

    @Override // defpackage.xf2
    public float O1() {
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != -73) {
            return m3();
        }
        int iReverseBytes = md2.a.getInt(bArr, md2.b + ((long) i) + 1);
        this.c = i + 5;
        if (!md2.t) {
            iReverseBytes = Integer.reverseBytes(iReverseBytes);
        }
        return Float.intBitsToFloat(iReverseBytes);
    }

    @Override // defpackage.xf2
    public boolean O2() {
        byte[] bArr = this.w;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        byte b = bArr[i];
        this.B = b;
        if (b >= 73 && b <= 120) {
            this.c = i2 + (b - 73);
            return true;
        }
        if (b == 121 || b == 122 || b == 123 || b == 124 || b == 125) {
            int iQ3 = q3();
            this.A = iQ3;
            this.c += iQ3;
            return true;
        }
        if (b != 127) {
            le2.a("name not support input : ", wd2.a(this.B));
            return false;
        }
        byte b2 = bArr[i2];
        if (b2 >= -16 && b2 <= 72) {
            T1();
            return true;
        }
        E2();
        T1();
        return true;
    }

    @Override // defpackage.xf2
    public boolean P0() {
        throw new ae2("UnsupportedOperation");
    }

    @Override // defpackage.xf2
    public byte[] P1() {
        String strE2 = E2();
        int length = strE2.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            char cCharAt = strE2.charAt(i2);
            char cCharAt2 = strE2.charAt(i2 + 1);
            char c = '7';
            int i3 = cCharAt - (cCharAt <= '9' ? '0' : '7');
            if (cCharAt2 <= '9') {
                c = '0';
            }
            bArr[i] = (byte) ((cCharAt2 - c) | (i3 << 4));
        }
        return bArr;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:65:0x00a6  */
    /* JADX WARN: Switch 'out' block B:65:0x00a6 for B:11:0x0020 already processed. Defaulting to fallback option. */
    @Override // defpackage.xf2
    public void P2() {
        byte[] bArr = this.w;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        byte b = bArr[i];
        if (b != 72) {
            if (b != 73) {
                switch (b) {
                    case -111:
                        this.c += T1();
                        return;
                    case wt3.ERROR_CODE_CONTENT_ALREADY_PLAYING /* -110 */:
                        G2();
                        P2();
                        return;
                    case wt3.ERROR_CODE_END_OF_PLAYLIST /* -109 */:
                        if (F0()) {
                            O2();
                            return;
                        } else {
                            le2.a("skip not support type ", wd2.a(b));
                            return;
                        }
                    case wt3.ERROR_CODE_SETUP_REQUIRED /* -108 */:
                        return;
                    default:
                        switch (b) {
                            case -90:
                                while (true) {
                                    byte[] bArr2 = this.w;
                                    int i3 = this.c;
                                    if (bArr2[i3] == -91) {
                                        this.c = i3 + 1;
                                    } else {
                                        O2();
                                        P2();
                                    }
                                    break;
                                }
                                break;
                            case -89:
                                this.c = i + 4;
                                T1();
                                break;
                            case -88:
                                this.c = i + 8;
                                T1();
                                break;
                            default:
                                switch (b) {
                                    case -86:
                                        this.c = i + 8;
                                        T1();
                                        E2();
                                        break;
                                    case -85:
                                        this.c = i + 9;
                                        break;
                                    case -84:
                                    case -83:
                                        break;
                                    default:
                                        switch (b) {
                                            case -81:
                                            case -80:
                                            case -79:
                                                break;
                                            default:
                                                switch (b) {
                                                    case -76:
                                                    case -72:
                                                        V1();
                                                        break;
                                                    case -75:
                                                        this.c = i + 9;
                                                        break;
                                                    case -74:
                                                        T1();
                                                        break;
                                                    case -73:
                                                        break;
                                                    case -71:
                                                        T1();
                                                        C1();
                                                        break;
                                                    default:
                                                        switch (b) {
                                                            case -68:
                                                                this.c = i + 3;
                                                                break;
                                                            case -67:
                                                                this.c = i + 2;
                                                                break;
                                                            case -66:
                                                                this.c = i + 9;
                                                                break;
                                                            default:
                                                                switch (b) {
                                                                    case 121:
                                                                    case 122:
                                                                    case 123:
                                                                    case 124:
                                                                    case 125:
                                                                        this.c += T1();
                                                                        break;
                                                                    default:
                                                                        if (b < -16 || b > 47) {
                                                                            if (b < -40 || b > -17) {
                                                                                if (b >= 48 && b <= 63) {
                                                                                    this.c = i + 2;
                                                                                } else if (b >= 73 && b <= 120) {
                                                                                    this.c = i2 + (b - 73);
                                                                                } else if (b >= -56 && b <= -41) {
                                                                                    this.c = i + 2;
                                                                                } else if (b < -108 || b > -92) {
                                                                                    le2.a("skip not support type ", wd2.a(b));
                                                                                } else {
                                                                                    int iT1 = b == -92 ? T1() : b - wt3.ERROR_CODE_SETUP_REQUIRED;
                                                                                    for (int i4 = 0; i4 < iT1; i4++) {
                                                                                        P2();
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        return;
                }
            }
            return;
        }
        this.c = i + 5;
    }

    @Override // defpackage.xf2
    public boolean Q0() {
        throw new ae2("UnsupportedOperation");
    }

    @Override // defpackage.xf2
    public boolean Q1() {
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != -81) {
            return false;
        }
        this.c = i + 1;
        return true;
    }

    @Override // defpackage.xf2
    public int Q2() {
        byte[] bArr = this.w;
        int i = this.c;
        this.c = i + 1;
        byte b = bArr[i];
        this.z = b;
        if (b == -81) {
            return -1;
        }
        if (b >= -108 && b <= -93) {
            this.d = (char) (-b);
            return b - wt3.ERROR_CODE_SETUP_REQUIRED;
        }
        if (b == -111) {
            return T1();
        }
        if (b == -92) {
            return T1();
        }
        le2.a("array not support input ", b3(b));
        return 0;
    }

    @Override // defpackage.xf2
    public boolean R0() {
        return false;
    }

    @Override // defpackage.xf2
    public Instant R1() {
        byte[] bArr = this.w;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        byte b = bArr[i];
        if (b != -66) {
            switch (b) {
                case -85:
                    break;
                case -84:
                    long jC3 = c3(bArr, i2);
                    this.c += 4;
                    return Instant.ofEpochSecond(jC3, 0L);
                case -83:
                    long jC4 = c3(bArr, i2);
                    this.c += 4;
                    return Instant.ofEpochSecond(jC4 * 60, 0L);
                case -82:
                    return Instant.ofEpochSecond(V1(), T1());
                default:
                    p71.a();
                    return null;
            }
        }
        long jReverseBytes = md2.a.getLong(bArr, md2.b + ((long) i2));
        this.c += 8;
        if (!md2.t) {
            jReverseBytes = Long.reverseBytes(jReverseBytes);
        }
        return Instant.ofEpochMilli(jReverseBytes);
    }

    @Override // defpackage.xf2
    public boolean S0(byte b) {
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != b) {
            return false;
        }
        this.c = i + 1;
        return true;
    }

    @Override // defpackage.xf2
    public Integer S1() {
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] == -81) {
            this.c = i + 1;
            this.h = true;
            return null;
        }
        this.h = false;
        int iT1 = T1();
        if (this.h) {
            return null;
        }
        return Integer.valueOf(iT1);
    }

    @Override // defpackage.xf2
    public w63 T(Class cls, long j, long j2) {
        Class objectClass;
        ClassLoader classLoader;
        ClassLoader contextClassLoader;
        w63 w63VarA3;
        w63 w63VarJ;
        Class objectClass2;
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != -110) {
            return null;
        }
        this.c = i + 1;
        xf2$c xf2_c = this.a;
        long jG2 = G2();
        if (j == jG2 && (objectClass2 = (w63VarJ = xf2_c.j(cls)).getObjectClass()) != null && objectClass2 == cls) {
            xf2_c.w.y(jG2, w63VarJ);
            return w63VarJ;
        }
        xf2$a xf2_a = xf2_c.u;
        if (xf2_a != null && (w63VarA3 = a3(cls, j2, xf2_a, jG2)) != null) {
            return w63VarA3;
        }
        long j3 = xf2_c.p | j2;
        if ((xf2$d.SupportAutoType.mask & j3) == 0) {
            if ((xf2$d.ErrorOnNotSupportAutoType.mask & j3) == 0) {
                return null;
            }
            Z2();
        }
        w63 w63VarN = xf2_c.w.n(jG2);
        if (w63VarN != null && (objectClass = w63VarN.getObjectClass()) != null && (classLoader = objectClass.getClassLoader()) != null && classLoader != (contextClassLoader = Thread.currentThread().getContextClassLoader())) {
            w63VarN = f3(w63VarN, objectClass, contextClassLoader);
        }
        if (w63VarN == null && (w63VarN = xf2_c.w.o(m0(), cls, j3)) == null) {
            if ((j3 & xf2$d.ErrorOnNotSupportAutoType.mask) == 0) {
                return null;
            }
            Z2();
        }
        this.z = this.w[this.c];
        return w63VarN;
    }

    @Override // defpackage.xf2
    public boolean T0(char c) {
        throw new ae2("UnsupportedOperation");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    /* JADX WARN: Code duplicated, block: B:14:0x0029  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0011  */
    @Override // defpackage.xf2
    public int T1() {
        int iReverseBytes;
        int i;
        byte[] bArr = this.w;
        int i2 = this.c;
        int i3 = i2 + 1;
        byte b = bArr[i2];
        if (b >= -16) {
            i = b;
            if (b > 47) {
                if (b < 48 && b <= 63) {
                    int i4 = ((b - 56) << 8) + (bArr[i3] & Command.INFO_MAX_PACKET_SIZE);
                    i3 = i2 + 2;
                    i = i4;
                } else if (b < 64 && b <= 71) {
                    int i5 = ((b - 68) << 16) + ((bArr[i3] & Command.INFO_MAX_PACKET_SIZE) << 8) + (bArr[i2 + 2] & Command.INFO_MAX_PACKET_SIZE);
                    i3 = i2 + 3;
                    i = i5;
                } else {
                    if (b != 72) {
                        this.c = i3;
                        return o3(bArr, b);
                    }
                    iReverseBytes = md2.a.getInt(bArr, md2.b + ((long) i3));
                    if (!md2.t) {
                        iReverseBytes = Integer.reverseBytes(iReverseBytes);
                    }
                    i = iReverseBytes;
                    i3 = i2 + 5;
                }
            }
        } else if (b < 48) {
            if (b < 64) {
                if (b != 72) {
                    this.c = i3;
                    return o3(bArr, b);
                }
                iReverseBytes = md2.a.getInt(bArr, md2.b + ((long) i3));
                if (!md2.t) {
                    iReverseBytes = Integer.reverseBytes(iReverseBytes);
                }
                i = iReverseBytes;
                i3 = i2 + 5;
            } else {
                if (b != 72) {
                    this.c = i3;
                    return o3(bArr, b);
                }
                iReverseBytes = md2.a.getInt(bArr, md2.b + ((long) i3));
                if (!md2.t) {
                    iReverseBytes = Integer.reverseBytes(iReverseBytes);
                }
                i = iReverseBytes;
                i3 = i2 + 5;
            }
        } else if (b < 64) {
            if (b != 72) {
                this.c = i3;
                return o3(bArr, b);
            }
            iReverseBytes = md2.a.getInt(bArr, md2.b + ((long) i3));
            if (!md2.t) {
                iReverseBytes = Integer.reverseBytes(iReverseBytes);
            }
            i = iReverseBytes;
            i3 = i2 + 5;
        } else {
            if (b != 72) {
                this.c = i3;
                return o3(bArr, b);
            }
            iReverseBytes = md2.a.getInt(bArr, md2.b + ((long) i3));
            if (!md2.t) {
                iReverseBytes = Integer.reverseBytes(iReverseBytes);
            }
            i = iReverseBytes;
            i3 = i2 + 5;
        }
        this.c = i3;
        return i;
    }

    @Override // defpackage.xf2
    public boolean U0(char c, char c2, char c3) {
        throw new ae2("UnsupportedOperation");
    }

    @Override // defpackage.xf2
    public Long U1() {
        long jReverseBytes;
        int i;
        long j;
        byte[] bArr = this.w;
        int i2 = this.c;
        int i3 = i2 + 1;
        byte b = bArr[i2];
        if (b == -81) {
            this.c = i3;
            return null;
        }
        if (b < -40 || b > -17) {
            if (b >= -56 && b <= -41) {
                jReverseBytes = ((b + Command.COMMAND_ANC_GAIN) << 8) + (bArr[i3] & Command.INFO_MAX_PACKET_SIZE);
                i = i2 + 2;
            } else if (b >= -64 && b <= -57) {
                jReverseBytes = ((b + Command.COMMAND_RECORD_STATE) << 16) + ((bArr[i3] & Command.INFO_MAX_PACKET_SIZE) << 8) + (bArr[i2 + 2] & Command.INFO_MAX_PACKET_SIZE);
                i = i2 + 3;
            } else if (b == -65) {
                int iReverseBytes = md2.a.getInt(bArr, md2.b + ((long) i3));
                if (!md2.t) {
                    iReverseBytes = Integer.reverseBytes(iReverseBytes);
                }
                jReverseBytes = iReverseBytes;
                i = i2 + 5;
            } else {
                if (b != -66) {
                    this.c = i3;
                    return Long.valueOf(p3(bArr, b));
                }
                jReverseBytes = md2.a.getLong(bArr, md2.b + ((long) i3));
                if (!md2.t) {
                    jReverseBytes = Long.reverseBytes(jReverseBytes);
                }
                i = i2 + 9;
            }
            long j2 = jReverseBytes;
            i3 = i;
            j = j2;
        } else {
            j = b + 32;
        }
        this.c = i3;
        return Long.valueOf(j);
    }

    @Override // defpackage.xf2
    public boolean V0(char c, char c2, char c3, char c4) {
        throw new ae2("UnsupportedOperation");
    }

    @Override // defpackage.xf2
    public long V1() {
        long jReverseBytes;
        int i;
        long j;
        this.h = false;
        byte[] bArr = this.w;
        int i2 = this.c;
        int i3 = i2 + 1;
        byte b = bArr[i2];
        if (b < -40 || b > -17) {
            if (b >= -56 && b <= -41) {
                jReverseBytes = ((b + Command.COMMAND_ANC_GAIN) << 8) + (bArr[i3] & Command.INFO_MAX_PACKET_SIZE);
                i = i2 + 2;
            } else if (b >= -64 && b <= -57) {
                jReverseBytes = ((b + Command.COMMAND_RECORD_STATE) << 16) + ((bArr[i3] & Command.INFO_MAX_PACKET_SIZE) << 8) + (bArr[i2 + 2] & Command.INFO_MAX_PACKET_SIZE);
                i = i2 + 3;
            } else if (b == -65) {
                int iReverseBytes = md2.a.getInt(bArr, md2.b + ((long) i3));
                if (!md2.t) {
                    iReverseBytes = Integer.reverseBytes(iReverseBytes);
                }
                jReverseBytes = iReverseBytes;
                i = i2 + 5;
            } else {
                if (b != -66) {
                    this.c = i3;
                    return p3(bArr, b);
                }
                jReverseBytes = md2.a.getLong(bArr, md2.b + ((long) i3));
                if (!md2.t) {
                    jReverseBytes = Long.reverseBytes(jReverseBytes);
                }
                i = i2 + 9;
            }
            long j2 = jReverseBytes;
            i3 = i;
            j = j2;
        } else {
            j = b + 32;
        }
        this.c = i3;
        return j;
    }

    @Override // defpackage.xf2
    public boolean W0(char c, char c2, char c3, char c4, char c5) {
        throw new ae2("UnsupportedOperation");
    }

    @Override // defpackage.xf2
    public long[] W1() {
        if (S0((byte) -110)) {
            long jG2 = G2();
            if (jG2 != oa3.e && jG2 != na3.d && jG2 != ka3.d && jG2 != la3.e) {
                he2.a(s0("not support " + m0()));
                return null;
            }
        }
        int iQ2 = Q2();
        if (iQ2 == -1) {
            return null;
        }
        long[] jArr = new long[iQ2];
        for (int i = 0; i < iQ2; i++) {
            jArr[i] = V1();
        }
        return jArr;
    }

    @Override // defpackage.xf2
    public boolean X0(char c, char c2, char c3, char c4, char c5, char c6) {
        throw new ae2("UnsupportedOperation");
    }

    @Override // defpackage.xf2
    public LocalDate X1() {
        byte[] bArr = this.w;
        int i = this.c;
        byte b = bArr[i];
        if (b != -87) {
            return r3(b);
        }
        int i2 = i + 2;
        this.c = i2;
        int i3 = bArr[i + 1] << 8;
        int i4 = i + 3;
        this.c = i4;
        int i5 = i3 + (bArr[i2] & Command.INFO_MAX_PACKET_SIZE);
        int i6 = i + 4;
        this.c = i6;
        byte b2 = bArr[i4];
        this.c = i + 5;
        return LocalDate.of(i5, b2, bArr[i6]);
    }

    @Override // defpackage.xf2
    public boolean Y0() {
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != -110) {
            return false;
        }
        this.c = i + 1;
        return true;
    }

    @Override // defpackage.xf2
    public LocalDate Y1() {
        LocalDate localDateZ;
        byte b = this.B;
        if ((b == 121 || b == 122) && this.A == 10) {
            localDateZ = bo0.z(this.w, this.c);
        } else {
            byte[] bArr = this.w;
            int i = this.c;
            if (bArr[i] != 83 || (localDateZ = bo0.z(bArr, i + 1)) == null) {
                he2.a("date only support string input");
                return null;
            }
        }
        this.c += 11;
        return localDateZ;
    }

    @Override // defpackage.xf2
    public boolean Z0() {
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != -81) {
            return false;
        }
        this.c = i + 1;
        return true;
    }

    @Override // defpackage.xf2
    public LocalDate Z1() {
        LocalDate localDateB;
        byte b = this.B;
        if ((b == 121 || b == 122) && this.A == 11) {
            localDateB = bo0.B(this.w, this.c);
        } else {
            byte[] bArr = this.w;
            int i = this.c;
            if (bArr[i] != 84 || (localDateB = bo0.B(bArr, i + 1)) == null) {
                he2.a("date only support string input");
                return null;
            }
        }
        this.c += 12;
        return localDateB;
    }

    public void Z2() {
        throw new ae2("auotype not support : " + m0());
    }

    @Override // defpackage.xf2
    public boolean a1() {
        byte[] bArr = this.w;
        int i = this.c;
        byte b = bArr[i];
        if (b == -81) {
            this.c = i + 1;
            return true;
        }
        if (b != 73) {
            return false;
        }
        this.c = i + 1;
        return true;
    }

    @Override // defpackage.xf2
    public LocalDate a2() {
        LocalDate localDateD;
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != 81 || (localDateD = bo0.D(bArr, i + 1)) == null) {
            he2.a("date only support string input");
            return null;
        }
        this.c += 9;
        return localDateD;
    }

    public w63 a3(Class cls, long j, xf2$a xf2_a, long j2) {
        w63 w63VarJ;
        Class clsApply = xf2_a.apply(j2, cls, j);
        if (clsApply == null) {
            clsApply = xf2_a.apply(m0(), cls, j);
        }
        if (clsApply == null || (w63VarJ = this.a.j(clsApply)) == null) {
            return null;
        }
        return w63VarJ;
    }

    @Override // defpackage.xf2
    public boolean b1() {
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != -91) {
            return false;
        }
        this.c = i + 1;
        return true;
    }

    @Override // defpackage.xf2
    public LocalDate b2() {
        LocalDate localDateF;
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != 82 || (localDateF = bo0.F(bArr, i + 1)) == null) {
            he2.a("date only support string input");
            return null;
        }
        this.c += 10;
        return localDateF;
    }

    public String b3(byte b) {
        String strE2;
        StringBuilder sb = new StringBuilder();
        sb.append(wd2.a(b));
        if (F0()) {
            int i = this.c;
            this.c = i - 1;
            try {
                strE2 = E2();
            } catch (Throwable unused) {
                strE2 = null;
            }
            if (strE2 != null) {
                sb.append(' ');
                sb.append(strE2);
            }
            this.c = i;
        }
        sb.append(", offset ");
        sb.append(this.c);
        sb.append('/');
        sb.append(this.w.length);
        return sb.toString();
    }

    @Override // defpackage.xf2
    public String c0() {
        return m0();
    }

    @Override // defpackage.xf2
    public boolean c1() {
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != -90) {
            return false;
        }
        this.c = i + 1;
        return true;
    }

    @Override // defpackage.xf2
    public LocalDateTime c2() {
        byte[] bArr = this.w;
        int i = this.c;
        byte b = bArr[i];
        if (b != -88) {
            return s3(b);
        }
        int i2 = i + 2;
        this.c = i2;
        int i3 = bArr[i + 1] << 8;
        int i4 = i + 3;
        this.c = i4;
        int i5 = i3 + (bArr[i2] & Command.INFO_MAX_PACKET_SIZE);
        int i6 = i + 4;
        this.c = i6;
        byte b2 = bArr[i4];
        int i7 = i + 5;
        this.c = i7;
        byte b3 = bArr[i6];
        int i8 = i + 6;
        this.c = i8;
        byte b4 = bArr[i7];
        int i9 = i + 7;
        this.c = i9;
        byte b5 = bArr[i8];
        this.c = i + 8;
        return LocalDateTime.of(i5, b2, b3, b4, b5, bArr[i9], T1());
    }

    @Override // defpackage.xf2, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        byte[] bArr = this.D;
        if (bArr == null || bArr.length >= 1048576) {
            return;
        }
        ce2.A.lazySet(this.E, bArr);
    }

    @Override // defpackage.xf2
    public boolean d1() {
        return false;
    }

    @Override // defpackage.xf2
    public LocalDateTime d2() {
        LocalDateTime localDateTimeK;
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != 85 || (localDateTimeK = bo0.K(bArr, i + 1)) == null) {
            he2.a("date only support string input");
            return null;
        }
        this.c += 13;
        return localDateTimeK;
    }

    @Override // defpackage.xf2
    public LocalDateTime e2() {
        LocalDateTime localDateTimeM;
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != 87 || (localDateTimeM = bo0.M(bArr, i + 1)) == null) {
            he2.a("date only support string input");
            return null;
        }
        this.c += 15;
        return localDateTimeM;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x006e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0077 A[LOOP:1: B:30:0x0073->B:32:0x0077, LOOP_END] */
    public long e3() {
        long j;
        long j2;
        long j3;
        int i = this.C;
        int i2 = 0;
        long j4 = 0;
        int i3 = 0;
        while (i3 < this.A) {
            byte[] bArr = this.w;
            byte b = bArr[i];
            if (b < 0 || i3 >= 8 || (i3 == 0 && bArr[this.C] == 0)) {
                i = this.C;
                j4 = 0;
                if (j4 != 0) {
                    return j4;
                }
                j = -3750763034362895579L;
                while (i2 < this.A) {
                    j = (j ^ ((long) this.w[i])) * 1099511628211L;
                    i2++;
                    i++;
                }
                return j;
            }
            switch (i3) {
                case 0:
                    j4 = b;
                    continue;
                    i3++;
                    i++;
                    break;
                case 1:
                    j2 = b << 8;
                    j3 = 255;
                    break;
                case 2:
                    j2 = b << Command.INFO_FW_CHECKSUM;
                    j3 = 65535;
                    break;
                case 3:
                    j2 = b << 24;
                    j3 = 16777215;
                    break;
                case 4:
                    j2 = ((long) b) << 32;
                    j3 = 4294967295L;
                    break;
                case 5:
                    j2 = ((long) b) << 40;
                    j3 = 1099511627775L;
                    break;
                case 6:
                    j2 = ((long) b) << 48;
                    j3 = 281474976710655L;
                    break;
                case 7:
                    j2 = ((long) b) << 56;
                    j3 = 72057594037927935L;
                    break;
                default:
                    continue;
                    i3++;
                    i++;
                    break;
            }
            j4 = (j4 & j3) + j2;
            i3++;
            i++;
        }
        if (j4 != 0) {
            return j4;
        }
        j = -3750763034362895579L;
        while (i2 < this.A) {
            j = (j ^ ((long) this.w[i])) * 1099511628211L;
            i2++;
            i++;
        }
        return j;
    }

    @Override // defpackage.xf2
    public LocalDateTime f2() {
        LocalDateTime localDateTimeO;
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != 89 || (localDateTimeO = bo0.O(bArr, i + 1)) == null) {
            he2.a("date only support string input");
            return null;
        }
        this.c += 17;
        return localDateTimeO;
    }

    public final w63 f3(w63 w63Var, Class cls, ClassLoader classLoader) {
        String strM0 = m0();
        Class<?> clsM = c55.m(strM0);
        if (clsM == null) {
            if (classLoader == null) {
                try {
                    classLoader = td2.class.getClassLoader();
                } catch (ClassNotFoundException unused) {
                }
            }
            clsM = classLoader.loadClass(strM0);
        }
        return (clsM == null || cls.equals(clsM)) ? w63Var : j0(clsM);
    }

    @Override // defpackage.xf2
    public LocalDateTime g2() {
        LocalDateTime localDateTimeQ;
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != 90 || (localDateTimeQ = bo0.Q(bArr, i + 1)) == null) {
            he2.a("date only support string input");
            return null;
        }
        this.c += 18;
        return localDateTimeQ;
    }

    public final BigInteger g3(byte b) {
        if (b == -111) {
            int iT1 = T1();
            byte[] bArr = new byte[iT1];
            System.arraycopy(this.w, this.c, bArr, 0, iT1);
            this.c += iT1;
            return new BigInteger(bArr);
        }
        if (b == -71) {
            int iT2 = T1();
            BigInteger bigIntegerC1 = C1();
            return (iT2 == 0 ? new BigDecimal(bigIntegerC1) : new BigDecimal(bigIntegerC1, iT2)).toBigInteger();
        }
        if (b != 72) {
            if (b == 124) {
                int iT3 = T1();
                String str = new String(this.w, this.c, iT3, StandardCharsets.UTF_16LE);
                this.c += iT3;
                return str.indexOf(46) == -1 ? new BigInteger(str) : c55.M(str).toBigInteger();
            }
            if (b == 121) {
                int iT4 = T1();
                String str2 = new String(this.w, this.c, iT4, StandardCharsets.ISO_8859_1);
                this.c += iT4;
                return str2.indexOf(46) == -1 ? new BigInteger(str2) : c55.M(str2).toBigInteger();
            }
            if (b == 122) {
                int iT5 = T1();
                String str3 = new String(this.w, this.c, iT5, StandardCharsets.UTF_8);
                this.c += iT5;
                return str3.indexOf(46) == -1 ? new BigInteger(str3) : c55.M(str3).toBigInteger();
            }
            switch (b) {
                case -81:
                    return null;
                case -80:
                case -78:
                    return BigInteger.ZERO;
                case -79:
                case -77:
                    return BigInteger.ONE;
                case -76:
                    return BigInteger.valueOf(V1());
                case -75:
                    long jReverseBytes = md2.a.getLong(this.w, md2.b + ((long) this.c));
                    this.c += 8;
                    if (!md2.t) {
                        jReverseBytes = Long.reverseBytes(jReverseBytes);
                    }
                    return BigInteger.valueOf((long) Double.longBitsToDouble(jReverseBytes));
                case -74:
                    return BigInteger.valueOf(T1());
                case -73:
                    int iC3 = c3(this.w, this.c);
                    this.c += 4;
                    return BigInteger.valueOf((long) Float.intBitsToFloat(iC3));
                default:
                    switch (b) {
                        case -68:
                            byte[] bArr2 = this.w;
                            int i = this.c;
                            int i2 = (bArr2[i + 1] & Command.INFO_MAX_PACKET_SIZE) + (bArr2[i] << 8);
                            this.c = i + 2;
                            return BigInteger.valueOf(i2);
                        case -67:
                            byte[] bArr3 = this.w;
                            int i3 = this.c;
                            this.c = i3 + 1;
                            return BigInteger.valueOf(bArr3[i3]);
                        case -66:
                            long jReverseBytes2 = md2.a.getLong(this.w, md2.b + ((long) this.c));
                            this.c += 8;
                            if (!md2.t) {
                                jReverseBytes2 = Long.reverseBytes(jReverseBytes2);
                            }
                            return BigInteger.valueOf(jReverseBytes2);
                        case -65:
                            break;
                        default:
                            if (b >= -16 && b <= 47) {
                                return BigInteger.valueOf(b);
                            }
                            if (b >= 48 && b <= 63) {
                                byte[] bArr4 = this.w;
                                int i4 = this.c;
                                this.c = i4 + 1;
                                return BigInteger.valueOf(((b - 56) << 8) + (bArr4[i4] & Command.INFO_MAX_PACKET_SIZE));
                            }
                            if (b >= 64 && b <= 71) {
                                int iD3 = d3(this.w, this.c, b);
                                this.c += 2;
                                return BigInteger.valueOf(iD3);
                            }
                            if (b >= -40 && b <= -17) {
                                return BigInteger.valueOf(b + 32);
                            }
                            if (b >= -56 && b <= -41) {
                                int i5 = (b + Command.COMMAND_ANC_GAIN) << 8;
                                byte[] bArr5 = this.w;
                                int i6 = this.c;
                                this.c = i6 + 1;
                                return BigInteger.valueOf(i5 + (bArr5[i6] & Command.INFO_MAX_PACKET_SIZE));
                            }
                            if (b < -64 || b > -57) {
                                if (b < 73 || b > 120) {
                                    le2.a("not support type :", wd2.a(b));
                                    return null;
                                }
                                int i7 = b - 73;
                                String strL3 = l3(i7);
                                this.c += i7;
                                return new BigInteger(strL3);
                            }
                            int i8 = (b + Command.COMMAND_RECORD_STATE) << 16;
                            byte[] bArr6 = this.w;
                            int i9 = this.c;
                            int i10 = i9 + 1;
                            this.c = i10;
                            int i11 = i8 + ((bArr6[i9] & Command.INFO_MAX_PACKET_SIZE) << 8);
                            this.c = i9 + 2;
                            return BigInteger.valueOf(i11 + (bArr6[i10] & Command.INFO_MAX_PACKET_SIZE));
                    }
                    break;
            }
        }
        int iC4 = c3(this.w, this.c);
        this.c += 4;
        return BigInteger.valueOf(iC4);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x008a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    @Override // defpackage.xf2
    public long h0() {
        byte b;
        long j;
        long j2;
        int i = this.C;
        int i2 = 0;
        long j3 = 0;
        int i3 = 0;
        while (i3 < this.A) {
            byte[] bArr = this.w;
            byte b2 = bArr[i];
            if (b2 < 0 || i3 >= 8 || (i3 == 0 && bArr[this.C] == 0)) {
                i = this.C;
                j3 = 0;
                if (j3 != 0) {
                    return j3;
                }
                long j4 = -3750763034362895579L;
                while (i2 < this.A) {
                    int i4 = i + 1;
                    b = this.w[i];
                    if (b >= 65 && b <= 90) {
                        b = (byte) (b + 32);
                    }
                    if (b == 95 && b != 45 && b != 32) {
                        j4 = (j4 ^ ((long) b)) * 1099511628211L;
                    }
                    i2++;
                    i = i4;
                }
                return j4;
            }
            if ((b2 != 95 && b2 != 45 && b2 != 32) || bArr[i + 1] == b2) {
                if (b2 >= 65 && b2 <= 90) {
                    b2 = (byte) (b2 + 32);
                }
                switch (i3) {
                    case 0:
                        j3 = b2;
                        break;
                    case 1:
                        j = b2 << 8;
                        j2 = 255;
                        j3 = (j3 & j2) + j;
                        break;
                    case 2:
                        j = b2 << Command.INFO_FW_CHECKSUM;
                        j2 = 65535;
                        j3 = (j3 & j2) + j;
                        break;
                    case 3:
                        j = b2 << 24;
                        j2 = 16777215;
                        j3 = (j3 & j2) + j;
                        break;
                    case 4:
                        j = ((long) b2) << 32;
                        j2 = 4294967295L;
                        j3 = (j3 & j2) + j;
                        break;
                    case 5:
                        j = ((long) b2) << 40;
                        j2 = 1099511627775L;
                        j3 = (j3 & j2) + j;
                        break;
                    case 6:
                        j = ((long) b2) << 48;
                        j2 = 281474976710655L;
                        j3 = (j3 & j2) + j;
                        break;
                    case 7:
                        j = ((long) b2) << 56;
                        j2 = 72057594037927935L;
                        j3 = (j3 & j2) + j;
                        break;
                }
                i3++;
            }
            i++;
        }
        if (j3 != 0) {
            return j3;
        }
        long j5 = -3750763034362895579L;
        while (i2 < this.A) {
            int i5 = i + 1;
            b = this.w[i];
            if (b >= 65) {
                b = (byte) (b + 32);
            }
            if (b == 95) {
            }
            i2++;
            i = i5;
        }
        return j5;
    }

    @Override // defpackage.xf2
    public LocalDateTime h2() {
        LocalDateTime localDateTimeS;
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != 91 || (localDateTimeS = bo0.S(bArr, i + 1)) == null) {
            he2.a("date only support string input");
            return null;
        }
        this.c += 19;
        return localDateTimeS;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0187  */
    /* JADX WARN: Code duplicated, block: B:121:0x018d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0191 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0193  */
    /* JADX WARN: Code duplicated, block: B:126:0x0197 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x0199  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b9  */
    public final boolean h3(byte b) {
        boolean z;
        int i;
        byte b2;
        int iQ3;
        int i2;
        byte b3;
        int i3;
        int i4;
        byte b4;
        Charset charset;
        byte[] bArr = this.w;
        if (b == -81) {
            if ((this.a.p & xf2$d.ErrorOnNullForPrimitives.mask) == 0) {
                this.h = true;
                return false;
            }
            he2.a(s0("long value not support input null"));
            return false;
        }
        if (b != 74) {
            if (b == 0) {
                return false;
            }
            if (b == 1) {
                return true;
            }
            if (b == 77) {
                z = false;
            } else if (b != 78) {
                switch (b) {
                    case 121:
                    case 122:
                        z = false;
                        break;
                    case 123:
                    case 124:
                    case 125:
                        int iQ4 = q3();
                        this.A = iQ4;
                        byte[] bArr2 = new byte[iQ4];
                        System.arraycopy(bArr, this.c, bArr2, 0, iQ4);
                        if (b == 125) {
                            charset = StandardCharsets.UTF_16BE;
                        } else {
                            charset = b == 124 ? StandardCharsets.UTF_16LE : StandardCharsets.UTF_16;
                        }
                        String str = new String(bArr2, charset);
                        this.c += this.A;
                        switch (str) {
                            case "0":
                            case "N":
                            case "FALSE":
                            case "false":
                                return false;
                            case "1":
                            case "Y":
                            case "TRUE":
                            case "true":
                                return true;
                            default:
                                he2.a("not support input ".concat(str));
                                return false;
                        }
                    default:
                        le2.a("not support type : ", wd2.a(b));
                        return false;
                }
            } else {
                z = false;
                i = this.c;
                b2 = bArr[i];
                if (b2 != 102 && bArr[i + 1] == 97 && bArr[i + 2] == 108 && bArr[i + 3] == 115 && bArr[i + 4] == 101) {
                    this.c = i + 5;
                    return z;
                }
                if (b2 == 70 && bArr[i + 1] == 65 && bArr[i + 2] == 76 && bArr[i + 3] == 83 && bArr[i + 4] == 69) {
                    this.c = i + 5;
                    return z;
                }
            }
            iQ3 = q3();
            this.A = iQ3;
            if (iQ3 == 1) {
                i4 = this.c;
                b4 = bArr[i4];
                if (b4 == 89) {
                    this.c = i4 + 1;
                    return true;
                }
                if (b4 == 78) {
                    this.c = i4 + 1;
                    return true;
                }
            } else {
                if (iQ3 == 4) {
                    i3 = this.c;
                    if (bArr[i3] == 116 && bArr[i3 + 1] == 114 && bArr[i3 + 2] == 117 && bArr[i3 + 3] == 101) {
                        this.c = i3 + 4;
                        return true;
                    }
                }
                if (iQ3 == 5) {
                    i2 = this.c;
                    b3 = bArr[i2];
                    if (b3 != 102 && bArr[i2 + 1] == 97 && bArr[i2 + 2] == 108 && bArr[i2 + 3] == 115 && bArr[i2 + 4] == 101) {
                        this.c = i2 + 5;
                        return z;
                    }
                    if (b3 == 70 && bArr[i2 + 1] == 65 && bArr[i2 + 2] == 76 && bArr[i2 + 3] == 83 && bArr[i2 + 4] == 69) {
                        this.c = i2 + 5;
                        return z;
                    }
                }
            }
            String str2 = new String(bArr, this.c, iQ3, StandardCharsets.ISO_8859_1);
            this.c += this.A;
            he2.a("not support input ".concat(str2));
            return z;
        }
        int i5 = this.c;
        byte b5 = bArr[i5];
        z = false;
        if (b5 == 49 || b5 == 89) {
            this.c = i5 + 1;
            return true;
        }
        if (b5 == 48 || b5 == 78) {
            this.c = i5 + 1;
            return false;
        }
        int i6 = this.c;
        byte b6 = bArr[i6];
        if (b6 == 116 && bArr[i6 + 1] == 114 && bArr[i6 + 2] == 117 && bArr[i6 + 3] == 101) {
            this.c = i6 + 4;
            return true;
        }
        if (b6 == 84 && bArr[i6 + 1] == 82 && bArr[i6 + 2] == 85 && bArr[i6 + 3] == 69) {
            this.c = i6 + 4;
            return true;
        }
        i = this.c;
        b2 = bArr[i];
        if (b2 != 102) {
        }
        if (b2 == 70) {
            this.c = i + 5;
            return z;
        }
        iQ3 = q3();
        this.A = iQ3;
        if (iQ3 == 1) {
            i4 = this.c;
            b4 = bArr[i4];
            if (b4 == 89) {
                this.c = i4 + 1;
                return true;
            }
            if (b4 == 78) {
                this.c = i4 + 1;
                return true;
            }
        } else {
            if (iQ3 == 4) {
                i3 = this.c;
                if (bArr[i3] == 116) {
                    this.c = i3 + 4;
                    return true;
                }
            }
            if (iQ3 == 5) {
                i2 = this.c;
                b3 = bArr[i2];
                if (b3 != 102) {
                }
                if (b3 == 70) {
                    this.c = i2 + 5;
                    return z;
                }
            }
        }
        String str3 = new String(bArr, this.c, iQ3, StandardCharsets.ISO_8859_1);
        this.c += this.A;
        he2.a("not support input ".concat(str3));
        return z;
    }

    @Override // defpackage.xf2
    public LocalDateTime i2() {
        byte[] bArr = this.w;
        int i = this.c;
        byte b = bArr[i];
        this.z = b;
        if (b != 92) {
            he2.a("date only support string input");
            return null;
        }
        LocalDateTime localDateTimeU = bo0.U(bArr, i + 1);
        if (localDateTimeU != null) {
            this.c += 20;
            return localDateTimeU;
        }
        he2.a("date only support string input");
        return null;
    }

    public final BigDecimal i3(byte b) {
        if (b != 72) {
            if (b == 124) {
                int iT1 = T1();
                String str = new String(this.w, this.c, iT1, StandardCharsets.UTF_16LE);
                this.c += iT1;
                return c55.M(str);
            }
            if (b == 121) {
                int iT2 = T1();
                String str2 = new String(this.w, this.c, iT2, StandardCharsets.ISO_8859_1);
                this.c += iT2;
                return c55.M(str2);
            }
            if (b == 122) {
                int iT3 = T1();
                String str3 = new String(this.w, this.c, iT3, StandardCharsets.UTF_8);
                this.c += iT3;
                return c55.M(str3);
            }
            switch (b) {
                case -81:
                    return null;
                case -80:
                case -78:
                    return BigDecimal.ZERO;
                case -79:
                case -77:
                    return BigDecimal.ONE;
                case -76:
                    return BigDecimal.valueOf(V1());
                case -75:
                    long jReverseBytes = md2.a.getLong(this.w, md2.b + ((long) this.c));
                    this.c += 8;
                    if (!md2.t) {
                        jReverseBytes = Long.reverseBytes(jReverseBytes);
                    }
                    return BigDecimal.valueOf((long) Double.longBitsToDouble(jReverseBytes));
                case -74:
                    return BigDecimal.valueOf(T1());
                case -73:
                    int iC3 = c3(this.w, this.c);
                    this.c += 4;
                    return BigDecimal.valueOf((long) Float.intBitsToFloat(iC3));
                default:
                    switch (b) {
                        case -69:
                            return new BigDecimal(C1());
                        case -68:
                            byte[] bArr = this.w;
                            int i = this.c;
                            int i2 = (bArr[i + 1] & Command.INFO_MAX_PACKET_SIZE) + (bArr[i] << 8);
                            this.c = i + 2;
                            return BigDecimal.valueOf(i2);
                        case -67:
                            byte[] bArr2 = this.w;
                            int i3 = this.c;
                            this.c = i3 + 1;
                            return BigDecimal.valueOf(bArr2[i3]);
                        case -66:
                            long jReverseBytes2 = md2.a.getLong(this.w, md2.b + ((long) this.c));
                            this.c += 8;
                            if (!md2.t) {
                                jReverseBytes2 = Long.reverseBytes(jReverseBytes2);
                            }
                            return BigDecimal.valueOf(jReverseBytes2);
                        case -65:
                            break;
                        default:
                            if (b >= -16 && b <= 47) {
                                return BigDecimal.valueOf(b);
                            }
                            if (b >= 48 && b <= 63) {
                                byte[] bArr3 = this.w;
                                int i4 = this.c;
                                this.c = i4 + 1;
                                return BigDecimal.valueOf(((b - 56) << 8) + (bArr3[i4] & Command.INFO_MAX_PACKET_SIZE));
                            }
                            if (b >= 64 && b <= 71) {
                                int iD3 = d3(this.w, this.c, b);
                                this.c += 2;
                                return BigDecimal.valueOf(iD3);
                            }
                            if (b >= -40 && b <= -17) {
                                return BigDecimal.valueOf(b + 32);
                            }
                            if (b >= -56 && b <= -41) {
                                int i5 = (b + Command.COMMAND_ANC_GAIN) << 8;
                                byte[] bArr4 = this.w;
                                int i6 = this.c;
                                this.c = i6 + 1;
                                return BigDecimal.valueOf(i5 + (bArr4[i6] & Command.INFO_MAX_PACKET_SIZE));
                            }
                            if (b < -64 || b > -57) {
                                if (b < 73 || b > 120) {
                                    le2.a("not support type :", wd2.a(b));
                                    return null;
                                }
                                int i7 = b - 73;
                                String strL3 = l3(i7);
                                this.c += i7;
                                return c55.M(strL3);
                            }
                            int i8 = (b + Command.COMMAND_RECORD_STATE) << 16;
                            byte[] bArr5 = this.w;
                            int i9 = this.c;
                            int i10 = i9 + 1;
                            this.c = i10;
                            int i11 = i8 + ((bArr5[i9] & Command.INFO_MAX_PACKET_SIZE) << 8);
                            this.c = i9 + 2;
                            return BigDecimal.valueOf(i11 + (bArr5[i10] & Command.INFO_MAX_PACKET_SIZE));
                    }
                    break;
            }
        }
        int iC4 = c3(this.w, this.c);
        this.c += 4;
        return BigDecimal.valueOf(iC4);
    }

    @Override // defpackage.xf2
    public LocalDateTime j2() {
        LocalDateTime localDateTimeW;
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != 93 || (localDateTimeW = bo0.W(bArr, i + 1)) == null) {
            he2.a("date only support string input");
            return null;
        }
        this.c += 21;
        return localDateTimeW;
    }

    public final double j3() {
        byte[] bArr = this.w;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        byte b = bArr[i];
        if (b == -74) {
            return T1();
        }
        if (b == -73) {
            int iReverseBytes = md2.a.getInt(bArr, md2.b + ((long) i2));
            this.c += 4;
            if (!md2.t) {
                iReverseBytes = Integer.reverseBytes(iReverseBytes);
            }
            return Float.intBitsToFloat(iReverseBytes);
        }
        if (b == -71) {
            int iT1 = T1();
            BigInteger bigIntegerC1 = C1();
            return (iT1 == 0 ? new BigDecimal(bigIntegerC1) : new BigDecimal(bigIntegerC1, iT1)).intValue();
        }
        if (b != 72) {
            if (b == 124) {
                int iT2 = T1();
                String str = new String(this.w, this.c, iT2, StandardCharsets.UTF_16LE);
                this.c += iT2;
                return str.indexOf(46) == -1 ? new BigInteger(str).intValue() : c55.M(str).intValue();
            }
            if (b == 121) {
                int iT3 = T1();
                String str2 = new String(this.w, this.c, iT3, StandardCharsets.ISO_8859_1);
                this.c += iT3;
                return str2.indexOf(46) == -1 ? new BigInteger(str2).intValue() : c55.M(str2).intValue();
            }
            if (b == 122) {
                int iT4 = T1();
                String str3 = new String(this.w, this.c, iT4, StandardCharsets.UTF_8);
                this.c += iT4;
                return str3.indexOf(46) == -1 ? new BigInteger(str3).intValue() : c55.M(str3).intValue();
            }
            switch (b) {
                case -81:
                    if ((this.a.p & xf2$d.ErrorOnNullForPrimitives.mask) == 0) {
                        this.h = true;
                        return 0.0d;
                    }
                    he2.a(s0("long value not support input null"));
                    return 0.0d;
                case -80:
                case -78:
                    return 0.0d;
                case -79:
                case -77:
                    return 1.0d;
                case -76:
                    return V1();
                default:
                    switch (b) {
                        case -68:
                            int i3 = (bArr[i + 2] & Command.INFO_MAX_PACKET_SIZE) + (bArr[i2] << 8);
                            this.c = i + 3;
                            return i3;
                        case -67:
                            this.c = i + 2;
                            return bArr[i2];
                        case -66:
                            long jReverseBytes = md2.a.getLong(bArr, md2.b + ((long) i2));
                            this.c += 8;
                            if (!md2.t) {
                                jReverseBytes = Long.reverseBytes(jReverseBytes);
                            }
                            return jReverseBytes;
                        case -65:
                            break;
                        default:
                            if (b >= -16 && b <= 47) {
                                return b;
                            }
                            if (b >= 48 && b <= 63) {
                                this.c = i + 2;
                                return ((b - 56) << 8) + (bArr[i2] & Command.INFO_MAX_PACKET_SIZE);
                            }
                            if (b >= 64 && b <= 71) {
                                int iD3 = d3(bArr, i2, b);
                                this.c += 2;
                                return iD3;
                            }
                            if (b >= -40 && b <= -17) {
                                return ((long) (b - (-40))) - 8;
                            }
                            if (b >= -56 && b <= -41) {
                                int i4 = (b + Command.COMMAND_ANC_GAIN) << 8;
                                this.c = i + 2;
                                return i4 + (bArr[i2] & Command.INFO_MAX_PACKET_SIZE);
                            }
                            if (b >= -64 && b <= -57) {
                                int i5 = (b + Command.COMMAND_RECORD_STATE) << 16;
                                int i6 = i + 2;
                                this.c = i6;
                                int i7 = i5 + ((bArr[i2] & Command.INFO_MAX_PACKET_SIZE) << 8);
                                this.c = i + 3;
                                return i7 + (bArr[i6] & Command.INFO_MAX_PACKET_SIZE);
                            }
                            if (b < 73 || b > 120) {
                                le2.a("TODO : ", wd2.a(b));
                                return 0.0d;
                            }
                            int i8 = b - 73;
                            String strL3 = l3(i8);
                            this.c += i8;
                            return strL3.indexOf(46) == -1 ? new BigInteger(strL3).intValue() : c55.M(strL3).intValue();
                    }
                    break;
            }
        }
        int i9 = md2.a.getInt(bArr, md2.b + ((long) i2));
        this.c += 4;
        return md2.t ? i9 : Integer.reverseBytes(i9);
    }

    @Override // defpackage.xf2
    public LocalDateTime k2(int i) {
        LocalDateTime localDateTimeG0;
        byte[] bArr = this.w;
        int i2 = this.c;
        byte b = bArr[i2];
        this.z = b;
        if (b < 73 || b > 120) {
            he2.a("date only support string input");
            return null;
        }
        if (i < 21 || i > 29 || (localDateTimeG0 = bo0.g0(bArr, i2 + 1, i)) == null) {
            le2.a("illegal LocalDateTime string : ", E2());
            return null;
        }
        this.c += i + 1;
        return localDateTimeG0;
    }

    public ae2 k3() {
        StringBuilder sb = new StringBuilder("fieldName not support input type ");
        sb.append(wd2.a(this.B));
        if (this.B == -109) {
            sb.append(" ");
            sb.append(E2());
        }
        sb.append(", offset ");
        sb.append(this.c);
        return new ae2(sb.toString());
    }

    @Override // defpackage.xf2
    public LocalTime l2() {
        byte[] bArr = this.w;
        int i = this.c;
        byte b = bArr[i];
        if (b == -89) {
            int i2 = i + 2;
            this.c = i2;
            byte b2 = bArr[i + 1];
            int i3 = i + 3;
            this.c = i3;
            byte b3 = bArr[i2];
            this.c = i + 4;
            return LocalTime.of(b2, b3, bArr[i3], T1());
        }
        if (b < 73 || b > 120) {
            p71.a();
            return null;
        }
        int iN0 = n0();
        if (iN0 == 5) {
            return q2();
        }
        if (iN0 == 8) {
            return r2();
        }
        if (iN0 == 18) {
            return p2();
        }
        switch (iN0) {
            case 10:
                return m2();
            case 11:
                return n2();
            case 12:
                return o2();
            default:
                cg2.a("not support len : ", iN0);
                return null;
        }
    }

    public String l3(int i) {
        if (i == 1) {
            return c55.g0((char) (this.w[this.c] & Command.INFO_MAX_PACKET_SIZE));
        }
        if (i == 2) {
            byte[] bArr = this.w;
            int i2 = this.c;
            return c55.h0((char) (bArr[i2] & Command.INFO_MAX_PACKET_SIZE), (char) (bArr[i2 + 1] & Command.INFO_MAX_PACKET_SIZE));
        }
        if (md2.w == null) {
            return new String(this.w, this.c, i, StandardCharsets.ISO_8859_1);
        }
        char[] cArr = new char[i];
        for (int i3 = 0; i3 < i; i3++) {
            cArr[i3] = (char) (this.w[this.c + i3] & Command.INFO_MAX_PACKET_SIZE);
        }
        return (String) md2.w.apply(cArr, Boolean.TRUE);
    }

    @Override // defpackage.xf2
    public String m0() {
        Charset charset;
        byte b = this.B;
        if (b == -81) {
            return null;
        }
        int i = this.A;
        if (i < 0) {
            throw null;
        }
        if (b == 121) {
            charset = StandardCharsets.ISO_8859_1;
        } else if (b >= 73 && b <= 120) {
            if (md2.w != null) {
                char[] cArr = new char[i];
                for (int i2 = 0; i2 < this.A; i2++) {
                    cArr[i2] = (char) (this.w[this.C + i2] & Command.INFO_MAX_PACKET_SIZE);
                }
                return (String) md2.w.apply(cArr, Boolean.TRUE);
            }
            BiFunction biFunction = md2.x;
            if (biFunction != null) {
                byte[] bArr = new byte[i];
                System.arraycopy(this.w, this.C, bArr, 0, i);
                return (String) biFunction.apply(bArr, md2.d);
            }
            charset = StandardCharsets.ISO_8859_1;
        } else if (b == 122) {
            charset = StandardCharsets.UTF_8;
        } else if (b == 123) {
            charset = StandardCharsets.UTF_16;
        } else if (b == 124) {
            charset = StandardCharsets.UTF_16LE;
        } else {
            if (b != 125) {
                byte b2 = this.B;
                if (b == 127) {
                    le2.a("TODO : ", wd2.a(b2));
                    return null;
                }
                le2.a("TODO : ", wd2.a(b2));
                return null;
            }
            charset = StandardCharsets.UTF_16BE;
        }
        return new String(this.w, this.C, i, charset);
    }

    @Override // defpackage.xf2
    public LocalTime m2() {
        LocalTime localTimeI0;
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != 83 || (localTimeI0 = bo0.i0(bArr, i + 1)) == null) {
            he2.a("date only support string input");
            return null;
        }
        this.c += 11;
        return localTimeI0;
    }

    public final float m3() {
        byte[] bArr = this.w;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        byte b = bArr[i];
        if (b == -71) {
            int iT1 = T1();
            BigInteger bigIntegerC1 = C1();
            return (iT1 == 0 ? new BigDecimal(bigIntegerC1) : new BigDecimal(bigIntegerC1, iT1)).intValue();
        }
        if (b != 72) {
            if (b == 124) {
                int iT2 = T1();
                String str = new String(this.w, this.c, iT2, StandardCharsets.UTF_16LE);
                this.c += iT2;
                return str.indexOf(46) == -1 ? new BigInteger(str).intValue() : c55.M(str).intValue();
            }
            if (b == 121) {
                int iT3 = T1();
                String str2 = new String(this.w, this.c, iT3, StandardCharsets.ISO_8859_1);
                this.c += iT3;
                return str2.indexOf(46) == -1 ? new BigInteger(str2).intValue() : c55.M(str2).intValue();
            }
            if (b == 122) {
                int iT4 = T1();
                String str3 = new String(this.w, this.c, iT4, StandardCharsets.UTF_8);
                this.c += iT4;
                return str3.indexOf(46) == -1 ? new BigInteger(str3).intValue() : c55.M(str3).intValue();
            }
            switch (b) {
                case -81:
                    if ((this.a.p & xf2$d.ErrorOnNullForPrimitives.mask) == 0) {
                        this.h = true;
                        return BitmapDescriptorFactory.HUE_RED;
                    }
                    he2.a(s0("long value not support input null"));
                    return BitmapDescriptorFactory.HUE_RED;
                case -80:
                case -78:
                    return BitmapDescriptorFactory.HUE_RED;
                case -79:
                case -77:
                    return 1.0f;
                case -76:
                    return V1();
                case -75:
                    long jReverseBytes = md2.a.getLong(bArr, md2.b + ((long) i2));
                    this.c += 8;
                    if (!md2.t) {
                        jReverseBytes = Long.reverseBytes(jReverseBytes);
                    }
                    return (float) Double.longBitsToDouble(jReverseBytes);
                case -74:
                    return T1();
                default:
                    switch (b) {
                        case -68:
                            int i3 = (bArr[i + 2] & Command.INFO_MAX_PACKET_SIZE) + (bArr[i2] << 8);
                            this.c = i + 3;
                            return i3;
                        case -67:
                            this.c = i + 2;
                            return bArr[i2];
                        case -66:
                            long jReverseBytes2 = md2.a.getLong(bArr, md2.b + ((long) i2));
                            this.c += 8;
                            if (!md2.t) {
                                jReverseBytes2 = Long.reverseBytes(jReverseBytes2);
                            }
                            return jReverseBytes2;
                        case -65:
                            break;
                        default:
                            if (b >= -16 && b <= 47) {
                                return b;
                            }
                            if (b >= 48 && b <= 63) {
                                this.c = i + 2;
                                return ((b - 56) << 8) + (bArr[i2] & Command.INFO_MAX_PACKET_SIZE);
                            }
                            if (b >= 64 && b <= 71) {
                                int iD3 = d3(bArr, i2, b);
                                this.c += 2;
                                return iD3;
                            }
                            if (b >= -40 && b <= -17) {
                                return b + 32;
                            }
                            if (b >= -56 && b <= -41) {
                                int i4 = (b + Command.COMMAND_ANC_GAIN) << 8;
                                this.c = i + 2;
                                return i4 + (bArr[i2] & Command.INFO_MAX_PACKET_SIZE);
                            }
                            if (b >= -64 && b <= -57) {
                                int i5 = (b + Command.COMMAND_RECORD_STATE) << 16;
                                int i6 = i + 2;
                                this.c = i6;
                                int i7 = i5 + ((bArr[i2] & Command.INFO_MAX_PACKET_SIZE) << 8);
                                this.c = i + 3;
                                return i7 + (bArr[i6] & Command.INFO_MAX_PACKET_SIZE);
                            }
                            if (b < 73 || b > 120) {
                                le2.a("TODO : ", wd2.a(b));
                                return BitmapDescriptorFactory.HUE_RED;
                            }
                            int i8 = b - 73;
                            String strL3 = l3(i8);
                            this.c += i8;
                            return strL3.indexOf(46) == -1 ? new BigInteger(strL3).intValue() : c55.M(strL3).intValue();
                    }
                    break;
            }
        }
        int iC3 = c3(bArr, i2);
        this.c += 4;
        return iC3;
    }

    @Override // defpackage.xf2
    public int n0() {
        byte b = this.w[this.c];
        this.z = b;
        if (b >= 73 && b < 120) {
            return b - 73;
        }
        p71.a();
        return 0;
    }

    @Override // defpackage.xf2
    public LocalTime n2() {
        LocalTime localTimeK0;
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != 84 || (localTimeK0 = bo0.k0(bArr, i + 1)) == null) {
            he2.a("date only support string input");
            return null;
        }
        this.c += 12;
        return localTimeK0;
    }

    public final void n3() {
        this.A = q3();
        this.C = this.c;
        if (M == null) {
            M = Charset.forName("GB18030");
        }
    }

    @Override // defpackage.xf2
    public byte o0() {
        return this.w[this.c];
    }

    @Override // defpackage.xf2
    public LocalTime o2() {
        LocalTime localTimeM0;
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != 85 || (localTimeM0 = bo0.m0(bArr, i + 1)) == null) {
            he2.a("date only support string input");
            return null;
        }
        this.c += 13;
        return localTimeM0;
    }

    public final int o3(byte[] bArr, byte b) {
        if (b >= -40 && b <= -17) {
            return b + 32;
        }
        if (b >= -56 && b <= -41) {
            int i = (b + Command.COMMAND_ANC_GAIN) << 8;
            int i2 = this.c;
            this.c = i2 + 1;
            return i + (bArr[i2] & Command.INFO_MAX_PACKET_SIZE);
        }
        if (b >= -64 && b <= -57) {
            int i3 = (b + Command.COMMAND_RECORD_STATE) << 16;
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            int i6 = i3 + ((bArr[i4] & Command.INFO_MAX_PACKET_SIZE) << 8);
            this.c = i4 + 2;
            return i6 + (bArr[i5] & Command.INFO_MAX_PACKET_SIZE);
        }
        if (b != -84 && b != -83) {
            if (b == -71) {
                int iT1 = T1();
                BigInteger bigIntegerC1 = C1();
                return (iT1 == 0 ? new BigDecimal(bigIntegerC1) : new BigDecimal(bigIntegerC1, iT1)).intValue();
            }
            if (b == 124) {
                int iT2 = T1();
                String str = new String(bArr, this.c, iT2, StandardCharsets.UTF_16LE);
                this.c += iT2;
                return str.indexOf(46) == -1 ? new BigInteger(str).intValue() : c55.M(str).intValue();
            }
            if (b == 121) {
                int iT3 = T1();
                String str2 = new String(bArr, this.c, iT3, StandardCharsets.ISO_8859_1);
                this.c += iT3;
                return str2.indexOf(46) == -1 ? new BigInteger(str2).intValue() : c55.M(str2).intValue();
            }
            if (b == 122) {
                int iT4 = T1();
                String str3 = new String(bArr, this.c, iT4, StandardCharsets.UTF_8);
                this.c += iT4;
                return str3.indexOf(46) == -1 ? new BigInteger(str3).intValue() : c55.M(str3).intValue();
            }
            switch (b) {
                case -81:
                    if ((this.a.p & xf2$d.ErrorOnNullForPrimitives.mask) == 0) {
                        this.h = true;
                        return 0;
                    }
                    he2.a(s0("int value not support input null"));
                    return 0;
                case -80:
                case -78:
                    return 0;
                case -79:
                case -77:
                    return 1;
                case -76:
                    return (int) V1();
                case -75:
                    this.c--;
                    return (int) I1();
                case -74:
                    return T1();
                case -73:
                    int iC3 = c3(bArr, this.c);
                    this.c += 4;
                    return (int) Float.intBitsToFloat(iC3);
                default:
                    switch (b) {
                        case -68:
                            int i7 = this.c;
                            int i8 = (bArr[i7 + 1] & Command.INFO_MAX_PACKET_SIZE) + (bArr[i7] << 8);
                            this.c = i7 + 2;
                            return i8;
                        case -67:
                            int i9 = this.c;
                            this.c = i9 + 1;
                            return bArr[i9];
                        case -66:
                            long jReverseBytes = md2.a.getLong(bArr, md2.b + ((long) this.c));
                            this.c += 8;
                            if (!md2.t) {
                                jReverseBytes = Long.reverseBytes(jReverseBytes);
                            }
                            return (int) jReverseBytes;
                        case -65:
                            break;
                        default:
                            if (b < 73 || b > 120) {
                                zf2.a("readInt32Value not support ", wd2.a(b), ", offset ", this.c, bArr.length);
                                return 0;
                            }
                            int i10 = b - 73;
                            String strL3 = l3(i10);
                            this.c += i10;
                            return strL3.indexOf(46) == -1 ? new BigInteger(strL3).intValue() : c55.M(strL3).intValue();
                    }
                    break;
            }
        }
        int iC4 = c3(bArr, this.c);
        this.c += 4;
        return iC4;
    }

    @Override // defpackage.xf2
    public LocalTime p2() {
        LocalTime localTimeO0;
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != 91 || (localTimeO0 = bo0.o0(bArr, i + 1)) == null) {
            he2.a("date only support string input");
            return null;
        }
        this.c += 19;
        return localTimeO0;
    }

    public final long p3(byte[] bArr, byte b) {
        long jC3;
        long j;
        if (b >= 48 && b <= 63) {
            int i = this.c;
            this.c = i + 1;
            return ((b - 56) << 8) + (bArr[i] & Command.INFO_MAX_PACKET_SIZE);
        }
        if (b >= -16 && b <= 47) {
            return b;
        }
        if (b >= 64 && b <= 71) {
            int iD3 = d3(bArr, this.c, b);
            this.c += 2;
            return iD3;
        }
        if (b == -71) {
            int iT1 = T1();
            BigInteger bigIntegerC1 = C1();
            return (iT1 == 0 ? new BigDecimal(bigIntegerC1) : new BigDecimal(bigIntegerC1, iT1)).longValue();
        }
        if (b == 72) {
            int i2 = md2.a.getInt(bArr, md2.b + ((long) this.c));
            this.c += 4;
            return md2.t ? i2 : Integer.reverseBytes(i2);
        }
        if (b == 124) {
            int iT2 = T1();
            String str = new String(bArr, this.c, iT2, StandardCharsets.UTF_16LE);
            this.c += iT2;
            return str.indexOf(46) == -1 ? new BigInteger(str).intValue() : c55.M(str).intValue();
        }
        if (b == -68) {
            int i3 = this.c;
            int i4 = (bArr[i3 + 1] & Command.INFO_MAX_PACKET_SIZE) + (bArr[i3] << 8);
            this.c = i3 + 2;
            return i4;
        }
        if (b == -67) {
            int i5 = this.c;
            this.c = i5 + 1;
            return bArr[i5];
        }
        if (b == 121) {
            int iT3 = T1();
            String str2 = new String(bArr, this.c, iT3, StandardCharsets.ISO_8859_1);
            this.c += iT3;
            return str2.indexOf(46) == -1 ? new BigInteger(str2).intValue() : c55.M(str2).intValue();
        }
        if (b == 122) {
            int iT4 = T1();
            String str3 = new String(bArr, this.c, iT4, StandardCharsets.UTF_8);
            this.c += iT4;
            return str3.indexOf(46) == -1 ? new BigInteger(str3).intValue() : c55.M(str3).intValue();
        }
        switch (b) {
            case -85:
                long j2 = md2.a.getLong(bArr, md2.b + ((long) this.c));
                this.c += 8;
                return md2.t ? j2 : Long.reverseBytes(j2);
            case -84:
                jC3 = c3(bArr, this.c);
                this.c += 4;
                j = 1000;
                break;
            case -83:
                jC3 = c3(bArr, this.c);
                this.c += 4;
                j = JConstants.MIN;
                break;
            default:
                switch (b) {
                    case -81:
                        if ((this.a.p & xf2$d.ErrorOnNullForPrimitives.mask) == 0) {
                            this.h = true;
                            return 0L;
                        }
                        he2.a(s0("long value not support input null"));
                        return 0L;
                    case -80:
                    case -78:
                        return 0L;
                    case -79:
                    case -77:
                        return 1L;
                    case -76:
                        return V1();
                    case -75:
                        this.c--;
                        return (long) I1();
                    case -74:
                        return T1();
                    case -73:
                        int iReverseBytes = md2.a.getInt(bArr, md2.b + ((long) this.c));
                        this.c += 4;
                        if (!md2.t) {
                            iReverseBytes = Integer.reverseBytes(iReverseBytes);
                        }
                        return (long) Float.intBitsToFloat(iReverseBytes);
                    default:
                        if (b < 73 || b > 120) {
                            zf2.a("readInt64Value not support ", wd2.a(b), ", offset ", this.c, bArr.length);
                            return 0L;
                        }
                        int i6 = b - 73;
                        String strL3 = l3(i6);
                        this.c += i6;
                        return strL3.indexOf(46) == -1 ? new BigInteger(strL3).longValue() : c55.M(strL3).longValue();
                }
        }
        return jC3 * j;
    }

    @Override // defpackage.xf2
    public Object q1(Class cls) {
        xf2$c xf2_c = this.a;
        return xf2_c.w.q(cls, (xf2_c.p & xf2$d.FieldBased.mask) != 0).readJSONBObject(this, null, null, 0L);
    }

    @Override // defpackage.xf2
    public LocalTime q2() {
        LocalTime localTimeQ0;
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != 78 || (localTimeQ0 = bo0.q0(bArr, i + 1)) == null) {
            he2.a("date only support string input");
            return null;
        }
        this.c += 6;
        return localTimeQ0;
    }

    public int q3() {
        byte[] bArr = this.w;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        byte b = bArr[i];
        if (b >= -16 && b <= 47) {
            return b;
        }
        if (b >= 48 && b <= 63) {
            this.c = i + 2;
            return ((b - 56) << 8) + (bArr[i2] & Command.INFO_MAX_PACKET_SIZE);
        }
        if (b >= 64 && b <= 71) {
            int iD3 = d3(bArr, i2, b);
            this.c += 2;
            return iD3;
        }
        if (b != 72) {
            le2.a("not support length type : ", wd2.a(b));
            return 0;
        }
        int iC3 = c3(bArr, i2);
        this.c += 4;
        if (iC3 <= 268435456) {
            return iC3;
        }
        he2.a("input length overflow");
        return 0;
    }

    @Override // defpackage.xf2
    public Object r1(Type type) {
        xf2$c xf2_c = this.a;
        return xf2_c.w.q(type, (xf2_c.p & xf2$d.FieldBased.mask) != 0).readJSONBObject(this, null, null, 0L);
    }

    @Override // defpackage.xf2
    public LocalTime r2() {
        LocalTime localTimeS0;
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != 81 || (localTimeS0 = bo0.s0(bArr, i + 1)) == null) {
            he2.a("date only support string input");
            return null;
        }
        this.c += 9;
        return localTimeS0;
    }

    public final LocalDate r3(int i) {
        if (i == -88) {
            return c2().toLocalDate();
        }
        if (i == -86) {
            return J2().toLocalDate();
        }
        if (i < 73 || i > 120) {
            if (i == 122 || i == 121) {
                this.B = (byte) i;
                this.c++;
                int iQ3 = q3();
                this.A = iQ3;
                switch (iQ3) {
                    case 8:
                        return a2();
                    case 9:
                        return b2();
                    case 10:
                        return Y1();
                    case 11:
                        return Z1();
                }
            }
            le2.a("not support type : ", wd2.a((byte) i));
            return null;
        }
        int iN0 = n0();
        switch (iN0) {
            case 8:
                return a2();
            case 9:
                return b2();
            case 10:
                return Y1();
            case 11:
                return Z1();
            default:
                if (this.w[this.c + iN0] == 90) {
                    return J2().toLocalDate();
                }
                throw new ae2("TODO : " + iN0 + ", " + E2());
        }
    }

    public final String readString(Charset charset) {
        String str;
        int i = this.A;
        char[] cArr = null;
        if (i < 0) {
            throw null;
        }
        if (md2.c == 8 && this.B == 122 && i < 8192) {
            int iIdentityHashCode = System.identityHashCode(Thread.currentThread());
            ce2$a[] ce2_aArr = ce2.y;
            cArr = (char[]) ce2.z.getAndSet(ce2_aArr[iIdentityHashCode & (ce2_aArr.length - 1)], null);
            if (cArr == null) {
                cArr = new char[8192];
            }
        }
        byte[] bArr = this.w;
        if (cArr != null) {
            str = new String(cArr, 0, h52.c(bArr, this.c, this.A, cArr));
            if (cArr.length < 1048576) {
                ce2.z.lazySet(this.E, cArr);
            }
        } else {
            str = new String(bArr, this.c, this.A, charset);
        }
        this.c += this.A;
        return (this.a.p & xf2$d.TrimString.mask) != 0 ? str.trim() : str;
    }

    @Override // defpackage.xf2
    public long s2() {
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != 92) {
            he2.a("date only support string input");
            return 0L;
        }
        long jB0 = bo0.B0(bArr, i + 1, this.a.o);
        this.c += 20;
        return jB0;
    }

    /* JADX WARN: Type inference failed for: r3v18, types: [java.time.LocalDateTime] */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.time.LocalDateTime] */
    public final LocalDateTime s3(int i) {
        if (i == -86) {
            return J2().toLocalDateTime();
        }
        if (i < 73 || i > 120) {
            le2.a("not support type : ", wd2.a((byte) i));
            return null;
        }
        int iN0 = n0();
        switch (iN0) {
            case 8:
                LocalDate localDateA2 = a2();
                if (localDateA2 == null) {
                    return null;
                }
                return LocalDateTime.of(localDateA2, LocalTime.MIN);
            case 9:
                LocalDate localDateB2 = b2();
                if (localDateB2 == null) {
                    return null;
                }
                return LocalDateTime.of(localDateB2, LocalTime.MIN);
            case 10:
                LocalDate localDateY1 = Y1();
                if (localDateY1 == null) {
                    return null;
                }
                return LocalDateTime.of(localDateY1, LocalTime.MIN);
            case 11:
                LocalDate localDateZ1 = Z1();
                if (localDateZ1 == null) {
                    return null;
                }
                return LocalDateTime.of(localDateZ1, LocalTime.MIN);
            case 16:
                return f2();
            case 17:
                return g2();
            case 18:
                return h2();
            case 19:
                return i2();
            case 20:
                return j2();
            case JSONToken.SET /* 21 */:
            case JSONToken.TREE_SET /* 22 */:
            case JSONToken.UNDEFINED /* 23 */:
            case JSONToken.SEMI /* 24 */:
            case JSONToken.DOT /* 25 */:
            case JSONToken.HEX /* 26 */:
            case 27:
            case 28:
            case 29:
                LocalDateTime localDateTimeK2 = k2(iN0);
                if (localDateTimeK2 != null) {
                    return localDateTimeK2;
                }
                ZonedDateTime zonedDateTimeK2 = K2(iN0);
                if (zonedDateTimeK2 != null) {
                    return zonedDateTimeK2.toLocalDateTime();
                }
                break;
        }
        throw new ae2("TODO : " + iN0 + ", " + E2());
    }

    @Override // defpackage.xf2
    public boolean t0() {
        byte b;
        int i = this.c;
        byte[] bArr = this.w;
        return i < bArr.length && (b = bArr[i]) >= -108 && b <= -92;
    }

    public final String t3(String str, boolean z) {
        Charset charset;
        if (z) {
            charset = StandardCharsets.ISO_8859_1;
        } else {
            byte b = this.B;
            if (b == 122) {
                str = v3();
                charset = StandardCharsets.UTF_8;
            } else if (b == 123) {
                this.A = q3();
                this.C = this.c;
                charset = StandardCharsets.UTF_16;
            } else if (b == 124) {
                str = x3();
                charset = StandardCharsets.UTF_16LE;
            } else if (b == 125) {
                str = w3();
                if (str != null) {
                    return str;
                }
                charset = StandardCharsets.UTF_16BE;
            } else {
                if (b != 126) {
                    return u3();
                }
                n3();
                charset = M;
            }
        }
        if (str != null) {
            return (this.a.p & xf2$d.TrimString.mask) != 0 ? str.trim() : str;
        }
        return readString(charset);
    }

    @Override // defpackage.xf2
    public boolean u0() {
        return this.w[this.c] == -111;
    }

    @Override // defpackage.xf2
    public void u1(Map map, long j) {
        Object objY2;
        byte[] bArr = this.w;
        int i = this.c;
        if (bArr[i] != -90) {
            le2.a("object not support input ", b3(this.z));
            return;
        }
        this.c = i + 1;
        while (true) {
            byte[] bArr2 = this.w;
            int i2 = this.c;
            byte b = bArr2[i2];
            if (b == -91) {
                this.c = i2 + 1;
                return;
            }
            Object objJ1 = b >= 73 ? J1() : w1();
            if (E0()) {
                String strD2 = D2();
                if ("..".equals(strD2)) {
                    map.put(objJ1, map);
                } else {
                    e(map, objJ1, oe2.j(strD2));
                    map.put(objJ1, null);
                }
            } else {
                byte[] bArr3 = this.w;
                int i3 = this.c;
                byte b2 = bArr3[i3];
                if (b2 >= 73 && b2 <= 126) {
                    objY2 = E2();
                } else if (b2 >= -16 && b2 <= 47) {
                    this.c = i3 + 1;
                    objY2 = Integer.valueOf(b2);
                } else if (b2 == -79) {
                    this.c = i3 + 1;
                    objY2 = Boolean.TRUE;
                } else if (b2 == -80) {
                    this.c = i3 + 1;
                    objY2 = Boolean.FALSE;
                } else {
                    objY2 = b2 == -90 ? y2() : w1();
                }
                map.put(objJ1, objY2);
            }
        }
    }

    @Override // defpackage.xf2
    public void u2() {
        byte[] bArr = this.w;
        int i = this.c;
        this.c = i + 1;
        byte b = bArr[i];
        this.z = b;
        if (b == -81) {
            return;
        }
        tf2.a("null not match, ", this.z);
    }

    public final String u3() {
        byte b = this.B;
        if (b >= -16 && b <= 47) {
            return Byte.toString(b);
        }
        if (b >= 48 && b <= 63) {
            byte[] bArr = this.w;
            int i = this.c;
            this.c = i + 1;
            return Integer.toString(((b - 56) << 8) + (bArr[i] & Command.INFO_MAX_PACKET_SIZE));
        }
        if (b >= 64 && b <= 71) {
            int iD3 = d3(this.w, this.c, b);
            this.c += 2;
            return Integer.toString(iD3);
        }
        if (b >= -40 && b <= -17) {
            return Integer.toString(b + 32);
        }
        if (b >= -56 && b <= -41) {
            int i2 = (b + Command.COMMAND_ANC_GAIN) << 8;
            byte[] bArr2 = this.w;
            int i3 = this.c;
            this.c = i3 + 1;
            return Integer.toString(i2 + (bArr2[i3] & Command.INFO_MAX_PACKET_SIZE));
        }
        if (b >= -64 && b <= -57) {
            int i4 = (b + Command.COMMAND_RECORD_STATE) << 16;
            byte[] bArr3 = this.w;
            int i5 = this.c;
            int i6 = i5 + 1;
            this.c = i6;
            int i7 = i4 + ((bArr3[i5] & Command.INFO_MAX_PACKET_SIZE) << 8);
            this.c = i5 + 2;
            return Integer.toString(i7 + (bArr3[i6] & Command.INFO_MAX_PACKET_SIZE));
        }
        if (b == -110) {
            this.c--;
            Object objW1 = w1();
            if (objW1 == null) {
                return null;
            }
            return td2.u(objW1, ig2$b.WriteThrowableClassName);
        }
        if (b == -81) {
            return null;
        }
        if (b != 72) {
            if (b == -66) {
                long jReverseBytes = md2.a.getLong(this.w, md2.b + ((long) this.c));
                this.c += 8;
                if (!md2.t) {
                    jReverseBytes = Long.reverseBytes(jReverseBytes);
                }
                return Long.toString(jReverseBytes);
            }
            if (b != -65) {
                switch (b) {
                    case -85:
                        long jReverseBytes2 = md2.a.getLong(this.w, md2.b + ((long) this.c));
                        this.c += 8;
                        if (!md2.t) {
                            jReverseBytes2 = Long.reverseBytes(jReverseBytes2);
                        }
                        return bo0.P0(new Date(jReverseBytes2));
                    case -84:
                        int iReverseBytes = md2.a.getInt(this.w, md2.b + ((long) this.c));
                        this.c += 4;
                        if (!md2.t) {
                            iReverseBytes = Integer.reverseBytes(iReverseBytes);
                        }
                        return bo0.P0(new Date(((long) iReverseBytes) * 1000));
                    case -83:
                        int iReverseBytes2 = md2.a.getInt(this.w, md2.b + ((long) this.c));
                        this.c += 4;
                        if (!md2.t) {
                            iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
                        }
                        return bo0.P0(new Date(((long) iReverseBytes2) * JConstants.MIN));
                    default:
                        switch (b) {
                            case -78:
                                return "0.0";
                            case -77:
                                return BuildConfig.f;
                            case -76:
                                return Double.toString(V1());
                            case -75:
                                long jReverseBytes3 = md2.a.getLong(this.w, md2.b + ((long) this.c));
                                this.c += 8;
                                if (!md2.t) {
                                    jReverseBytes3 = Long.reverseBytes(jReverseBytes3);
                                }
                                return Double.toString(Double.longBitsToDouble(jReverseBytes3));
                            case -74:
                                return Float.toString(T1());
                            case -73:
                                int iReverseBytes3 = md2.a.getInt(this.w, md2.b + ((long) this.c));
                                this.c += 4;
                                if (!md2.t) {
                                    iReverseBytes3 = Integer.reverseBytes(iReverseBytes3);
                                }
                                return Float.toString(Float.intBitsToFloat(iReverseBytes3));
                            case -72:
                            case -70:
                                return Long.toString(V1());
                            case -71:
                                int iT1 = T1();
                                BigInteger bigIntegerC1 = C1();
                                return (iT1 == 0 ? new BigDecimal(bigIntegerC1) : new BigDecimal(bigIntegerC1, iT1)).toString();
                            case -69:
                                int iT2 = T1();
                                byte[] bArr4 = new byte[iT2];
                                System.arraycopy(this.w, this.c, bArr4, 0, iT2);
                                this.c += iT2;
                                return new BigInteger(bArr4).toString();
                            default:
                                zf2.a("readString not support type ", wd2.a(this.B), ", offset ", this.c, this.w.length);
                                return null;
                        }
                }
            }
        }
        int i8 = md2.a.getInt(this.w, md2.b + ((long) this.c));
        this.c += 4;
        return Long.toString(md2.t ? i8 : Integer.reverseBytes(i8));
    }

    @Override // defpackage.xf2
    public Date v2() {
        throw new ae2("UnsupportedOperation");
    }

    public final String v3() {
        byte[] bArr = this.w;
        int i = this.c;
        byte b = bArr[i];
        if (b >= -16 && b <= 47) {
            this.c = i + 1;
            this.A = b;
        } else if (b < 48 || b > 63) {
            this.A = q3();
        } else {
            this.c = i + 2;
            this.A = ((b - 56) << 8) + (bArr[i + 1] & Command.INFO_MAX_PACKET_SIZE);
        }
        this.C = this.c;
        BiFunction biFunction = md2.x;
        if (biFunction != null && !md2.t) {
            byte[] bArr2 = this.D;
            if (bArr2 == null) {
                bArr2 = (byte[]) ce2.A.getAndSet(this.E, null);
                this.D = bArr2;
                if (bArr2 == null) {
                    bArr2 = new byte[8192];
                    this.D = bArr2;
                }
            }
            int i2 = this.A;
            int i3 = i2 << 1;
            if (i3 > bArr2.length) {
                bArr2 = new byte[i3];
                this.D = bArr2;
            }
            int iB = h52.b(this.w, this.c, i2, bArr2);
            if (iB != -1) {
                byte[] bArr3 = new byte[iB];
                System.arraycopy(this.D, 0, bArr3, 0, iB);
                String str = (String) biFunction.apply(bArr3, md2.e);
                this.c += this.A;
                return (this.a.p & xf2$d.TrimString.mask) != 0 ? str.trim() : str;
            }
        }
        return null;
    }

    @Override // defpackage.xf2
    public boolean w0() {
        return this.c >= this.y;
    }

    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v33 */
    @Override // defpackage.xf2
    public Object w1() {
        Object objJ1;
        Object objY2;
        ZoneId zoneIdK;
        String str;
        String str2;
        int i = this.c;
        byte[] bArr = this.w;
        if (i >= bArr.length) {
            throw new ae2("readAny overflow : " + this.c + "/" + this.w.length);
        }
        int i2 = i + 1;
        this.c = i2;
        byte b = bArr[i];
        this.z = b;
        if (b == 72) {
            int iC3 = c3(bArr, i2);
            this.c += 4;
            return Integer.valueOf(iC3);
        }
        switch (b) {
            case -112:
                return Character.valueOf((char) T1());
            case -111:
                int iQ3 = q3();
                byte[] bArr2 = this.w;
                int i3 = this.c;
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, i3, i3 + iQ3);
                this.c += iQ3;
                return bArrCopyOfRange;
            case wt3.ERROR_CODE_CONTENT_ALREADY_PLAYING /* -110 */:
                long jG2 = G2();
                xf2$c xf2_c = this.a;
                xf2$a xf2_a = xf2_c.u;
                if (xf2_a != null) {
                    Class clsApply = xf2_a.apply(jG2, (Class) null, xf2_c.p);
                    if (clsApply == null) {
                        String strM0 = m0();
                        xf2$c xf2_c2 = this.a;
                        clsApply = xf2_c2.u.apply(strM0, (Class) null, xf2_c2.p);
                    }
                    if (clsApply != null) {
                        return this.a.j(clsApply).readJSONBObject(this, null, null, 0L);
                    }
                }
                xf2$c xf2_c3 = this.a;
                if ((xf2_c3.p & xf2$d.SupportAutoType.mask) != 0) {
                    w63 w63VarK = xf2_c3.k(jG2);
                    if (w63VarK == null) {
                        String strM1 = m0();
                        w63 w63VarL = this.a.l(strM1, null);
                        if (w63VarL == null) {
                            zf2.a("auoType not support : ", strM1, ", offset ", this.c, this.w.length);
                            return null;
                        }
                        w63VarK = w63VarL;
                    }
                    return w63VarK.readJSONBObject(this, null, null, 0L);
                }
                if (D0()) {
                    return y2();
                }
                if (t0()) {
                    return x1();
                }
                throw new ae2("auoType not support , offset " + this.c + "/" + this.w.length);
            default:
                int i4 = 0;
                switch (b) {
                    case -90:
                        ?? r2 = 1;
                        boolean z = (this.a.p & xf2$d.SupportAutoType.mask) != 0;
                        Map map = null;
                        while (true) {
                            byte[] bArr3 = this.w;
                            int i5 = this.c;
                            byte b2 = bArr3[i5];
                            if (b2 == -91) {
                                this.c = i5 + r2;
                                if (map == null) {
                                    return (this.a.p & xf2$d.UseNativeObject.mask) != 0 ? new HashMap() : new ie2();
                                }
                                return map;
                            }
                            if (!z || i4 != 0 || b2 < 73) {
                                objJ1 = b2 >= 73 ? J1() : w1();
                            } else {
                                if (K1() == w63.a) {
                                    w63 w63VarK2 = this.a.k(I2());
                                    if (w63VarK2 == null) {
                                        String strM2 = m0();
                                        w63 w63VarL2 = this.a.l(strM2, null);
                                        if (w63VarL2 == null) {
                                            zf2.a("auotype not support : ", strM2, ", offset ", this.c, this.w.length);
                                            return null;
                                        }
                                        w63VarK2 = w63VarL2;
                                    }
                                    this.u = r2;
                                    return w63VarK2.readJSONBObject(this, null, null, 0L);
                                }
                                objJ1 = c0();
                            }
                            if (map == null) {
                                map = (xf2$d.UseNativeObject.mask & this.a.p) != 0 ? new HashMap() : new ie2();
                            }
                            if (E0()) {
                                String strD2 = D2();
                                if ("..".equals(strD2)) {
                                    map.put(objJ1, map);
                                } else {
                                    e(map, objJ1, oe2.j(strD2));
                                    map.put(objJ1, null);
                                }
                            } else {
                                byte[] bArr4 = this.w;
                                int i6 = this.c;
                                byte b3 = bArr4[i6];
                                if (b3 >= 73 && b3 <= 126) {
                                    objY2 = E2();
                                } else if (b3 >= -16 && b3 <= 47) {
                                    this.c = i6 + 1;
                                    objY2 = Integer.valueOf(b3);
                                } else if (b3 == -79) {
                                    this.c = i6 + 1;
                                    objY2 = Boolean.TRUE;
                                } else if (b3 == -80) {
                                    this.c = i6 + 1;
                                    objY2 = Boolean.FALSE;
                                } else {
                                    objY2 = b3 == -90 ? y2() : w1();
                                }
                                map.put(objJ1, objY2);
                            }
                            i4++;
                            r2 = 1;
                        }
                        break;
                    case -89:
                        int i7 = i + 2;
                        this.c = i7;
                        byte b4 = bArr[i2];
                        int i8 = i + 3;
                        this.c = i8;
                        byte b5 = bArr[i7];
                        this.c = i + 4;
                        return LocalTime.of(b4, b5, bArr[i8], T1());
                    case -88:
                        int i9 = i + 2;
                        this.c = i9;
                        int i10 = bArr[i2] << 8;
                        int i11 = i + 3;
                        this.c = i11;
                        int i12 = i10 + (bArr[i9] & Command.INFO_MAX_PACKET_SIZE);
                        int i13 = i + 4;
                        this.c = i13;
                        byte b6 = bArr[i11];
                        int i14 = i + 5;
                        this.c = i14;
                        byte b7 = bArr[i13];
                        int i15 = i + 6;
                        this.c = i15;
                        byte b8 = bArr[i14];
                        int i16 = i + 7;
                        this.c = i16;
                        byte b9 = bArr[i15];
                        this.c = i + 8;
                        return LocalDateTime.of(i12, b6, b7, b8, b9, bArr[i16], T1());
                    case -87:
                        int i17 = i + 2;
                        this.c = i17;
                        int i18 = bArr[i2] << 8;
                        int i19 = i + 3;
                        this.c = i19;
                        int i20 = i18 + (bArr[i17] & Command.INFO_MAX_PACKET_SIZE);
                        int i21 = i + 4;
                        this.c = i21;
                        byte b10 = bArr[i19];
                        this.c = i + 5;
                        return LocalDate.of(i20, b10, bArr[i21]);
                    case -86:
                        int i22 = i + 2;
                        this.c = i22;
                        int i23 = bArr[i2] << 8;
                        int i24 = i + 3;
                        this.c = i24;
                        int i25 = i23 + (bArr[i22] & Command.INFO_MAX_PACKET_SIZE);
                        int i26 = i + 4;
                        this.c = i26;
                        byte b11 = bArr[i24];
                        int i27 = i + 5;
                        this.c = i27;
                        byte b12 = bArr[i26];
                        int i28 = i + 6;
                        this.c = i28;
                        byte b13 = bArr[i27];
                        int i29 = i + 7;
                        this.c = i29;
                        byte b14 = bArr[i28];
                        this.c = i + 8;
                        byte b15 = bArr[i29];
                        int iT1 = T1();
                        byte[] bArr5 = L;
                        if (this.c + bArr5.length < this.w.length) {
                            while (true) {
                                if (i4 >= bArr5.length) {
                                    this.c += bArr5.length;
                                    zoneIdK = bo0.b;
                                } else if (this.w[this.c + i4] != bArr5[i4]) {
                                    zoneIdK = bo0.k(E2(), bo0.b);
                                } else {
                                    i4++;
                                }
                            }
                        } else {
                            zoneIdK = bo0.k(E2(), bo0.b);
                        }
                        return ZonedDateTime.of(LocalDateTime.of(i25, b11, b12, b13, b14, b15, iT1), zoneIdK);
                    case -85:
                        long jReverseBytes = md2.a.getLong(bArr, md2.b + ((long) i2));
                        this.c += 8;
                        if (!md2.t) {
                            jReverseBytes = Long.reverseBytes(jReverseBytes);
                        }
                        return new Date(jReverseBytes);
                    case -84:
                        long jC3 = c3(bArr, i2);
                        this.c += 4;
                        return new Date(jC3 * 1000);
                    case -83:
                        long jC4 = c3(bArr, i2);
                        this.c += 4;
                        return new Date(jC4 * JConstants.MIN);
                    case -82:
                        return Instant.ofEpochSecond(V1(), T1());
                    case -81:
                        return null;
                    case -80:
                        return Boolean.FALSE;
                    case -79:
                        return Boolean.TRUE;
                    case -78:
                        return Double.valueOf(0.0d);
                    case -77:
                        return Double.valueOf(1.0d);
                    case -76:
                        return Double.valueOf(V1());
                    case -75:
                        long jReverseBytes2 = md2.a.getLong(bArr, md2.b + ((long) i2));
                        this.c += 8;
                        if (!md2.t) {
                            jReverseBytes2 = Long.reverseBytes(jReverseBytes2);
                        }
                        return Double.valueOf(Double.longBitsToDouble(jReverseBytes2));
                    case -74:
                        return Float.valueOf(T1());
                    case -73:
                        int iC4 = c3(bArr, i2);
                        this.c += 4;
                        return Float.valueOf(Float.intBitsToFloat(iC4));
                    case -72:
                        return BigDecimal.valueOf(V1());
                    case -71:
                        int iT2 = T1();
                        BigInteger bigIntegerC1 = C1();
                        return iT2 == 0 ? new BigDecimal(bigIntegerC1) : new BigDecimal(bigIntegerC1, iT2);
                    case -70:
                        return BigInteger.valueOf(V1());
                    case -69:
                        int iT3 = T1();
                        byte[] bArr6 = new byte[iT3];
                        System.arraycopy(this.w, this.c, bArr6, 0, iT3);
                        this.c += iT3;
                        return new BigInteger(bArr6);
                    case -68:
                        int i30 = i + 2;
                        this.c = i30;
                        int i31 = bArr[i2] << 8;
                        this.c = i + 3;
                        return Short.valueOf((short) (i31 + (bArr[i30] & Command.INFO_MAX_PACKET_SIZE)));
                    case -67:
                        this.c = i + 2;
                        return Byte.valueOf(bArr[i2]);
                    case -66:
                        long jReverseBytes3 = md2.a.getLong(bArr, md2.b + ((long) i2));
                        this.c += 8;
                        if (!md2.t) {
                            jReverseBytes3 = Long.reverseBytes(jReverseBytes3);
                        }
                        return Long.valueOf(jReverseBytes3);
                    case -65:
                        int iC5 = c3(bArr, i2);
                        this.c += 4;
                        return Long.valueOf(iC5);
                    default:
                        switch (b) {
                            case 122:
                                int iQ4 = q3();
                                BiFunction biFunction = md2.x;
                                if (biFunction != null && !md2.t) {
                                    byte[] bArr7 = this.D;
                                    if (bArr7 == null) {
                                        bArr7 = (byte[]) ce2.A.getAndSet(this.E, null);
                                        this.D = bArr7;
                                        if (bArr7 == null) {
                                            bArr7 = new byte[8192];
                                            this.D = bArr7;
                                        }
                                    }
                                    int i32 = iQ4 << 1;
                                    if (i32 > bArr7.length) {
                                        bArr7 = new byte[i32];
                                        this.D = bArr7;
                                    }
                                    int iB = h52.b(this.w, this.c, iQ4, bArr7);
                                    if (iB != -1) {
                                        byte[] bArr8 = new byte[iB];
                                        System.arraycopy(this.D, 0, bArr8, 0, iB);
                                        String str3 = (String) biFunction.apply(bArr8, md2.e);
                                        this.c += iQ4;
                                        return str3;
                                    }
                                }
                                String str4 = new String(this.w, this.c, iQ4, StandardCharsets.UTF_8);
                                this.c += iQ4;
                                return str4;
                            case 123:
                                int iQ5 = q3();
                                String str5 = new String(this.w, this.c, iQ5, StandardCharsets.UTF_16);
                                this.c += iQ5;
                                return str5;
                            case 124:
                                int iQ6 = q3();
                                BiFunction biFunction2 = md2.x;
                                if (biFunction2 == null || md2.t) {
                                    str = new String(this.w, this.c, iQ6, StandardCharsets.UTF_16LE);
                                } else {
                                    byte[] bArr9 = new byte[iQ6];
                                    System.arraycopy(this.w, this.c, bArr9, 0, iQ6);
                                    str = (String) biFunction2.apply(bArr9, iQ6 == 0 ? md2.d : md2.e);
                                }
                                this.c += iQ6;
                                return str;
                            case 125:
                                int iQ7 = q3();
                                BiFunction biFunction3 = md2.x;
                                if (biFunction3 == null || !md2.t) {
                                    str2 = new String(this.w, this.c, iQ7, StandardCharsets.UTF_16BE);
                                } else {
                                    byte[] bArr10 = new byte[iQ7];
                                    System.arraycopy(this.w, this.c, bArr10, 0, iQ7);
                                    str2 = (String) biFunction3.apply(bArr10, iQ7 == 0 ? md2.d : md2.e);
                                }
                                this.c += iQ7;
                                return str2;
                            case 126:
                                if (M == null) {
                                    M = Charset.forName("GB18030");
                                }
                                int iQ8 = q3();
                                String str6 = new String(this.w, this.c, iQ8, M);
                                this.c += iQ8;
                                return str6;
                            default:
                                if (b >= -16 && b <= 47) {
                                    return Integer.valueOf(b);
                                }
                                if (b >= 48 && b <= 63) {
                                    this.c = i + 2;
                                    return Integer.valueOf(((b - 56) << 8) + (bArr[i2] & Command.INFO_MAX_PACKET_SIZE));
                                }
                                if (b >= 64 && b <= 71) {
                                    int iD3 = d3(bArr, i2, b);
                                    this.c += 2;
                                    return Integer.valueOf(iD3);
                                }
                                if (b >= -40 && b <= -17) {
                                    return Long.valueOf(((long) (b - (-40))) - 8);
                                }
                                if (b >= -56 && b <= -41) {
                                    long j = (b + Command.COMMAND_ANC_GAIN) << 8;
                                    this.c = i + 2;
                                    return Long.valueOf(j + ((long) (bArr[i2] & Command.INFO_MAX_PACKET_SIZE)));
                                }
                                if (b >= -64 && b <= -57) {
                                    int i33 = (b + Command.COMMAND_RECORD_STATE) << 16;
                                    int i34 = i + 2;
                                    this.c = i34;
                                    int i35 = i33 + ((bArr[i2] & Command.INFO_MAX_PACKET_SIZE) << 8);
                                    this.c = i + 3;
                                    return Long.valueOf(i35 + (bArr[i34] & Command.INFO_MAX_PACKET_SIZE));
                                }
                                if (b >= -108 && b <= -92) {
                                    int iQ9 = b == -92 ? q3() : b + 108;
                                    xf2$c xf2_c4 = this.a;
                                    if (iQ9 == 0) {
                                        if ((xf2_c4.p & xf2$d.UseNativeObject.mask) != 0) {
                                            return new ArrayList();
                                        }
                                        Supplier supplier = xf2_c4.t;
                                        return supplier != null ? supplier.get() : new vd2();
                                    }
                                    List arrayList = (xf2_c4.p & xf2$d.UseNativeObject.mask) != 0 ? new ArrayList(iQ9) : new vd2(iQ9);
                                    while (i4 < iQ9) {
                                        if (E0()) {
                                            String strD3 = D2();
                                            if ("..".equals(strD3)) {
                                                arrayList.add(arrayList);
                                            } else {
                                                arrayList.add(null);
                                                b(arrayList, i4, oe2.j(strD3));
                                            }
                                        } else {
                                            arrayList.add(w1());
                                        }
                                        i4++;
                                    }
                                    return arrayList;
                                }
                                if (b < 73 || b > 121) {
                                    if (b != 127) {
                                        le2.a("not support type : ", b3(this.z));
                                        return null;
                                    }
                                    int iQ10 = q3();
                                    this.A = iQ10;
                                    if (iQ10 < 0) {
                                        throw null;
                                    }
                                    tf2.a("not support symbol : ", this.A);
                                    return null;
                                }
                                int iQ11 = b == 121 ? q3() : b - 73;
                                this.A = iQ11;
                                if (iQ11 < 0) {
                                    throw null;
                                }
                                if (md2.w == null) {
                                    BiFunction biFunction4 = md2.x;
                                    if (biFunction4 == null) {
                                        String str7 = new String(this.w, this.c, iQ11, StandardCharsets.ISO_8859_1);
                                        this.c += this.A;
                                        return (this.a.p & xf2$d.TrimString.mask) != 0 ? str7.trim() : str7;
                                    }
                                    byte[] bArr11 = new byte[iQ11];
                                    System.arraycopy(this.w, this.c, bArr11, 0, iQ11);
                                    this.c += this.A;
                                    String str8 = (String) biFunction4.apply(bArr11, md2.d);
                                    return (this.a.p & xf2$d.TrimString.mask) != 0 ? str8.trim() : str8;
                                }
                                char[] cArr = new char[iQ11];
                                while (true) {
                                    int i36 = this.A;
                                    if (i4 >= i36) {
                                        this.c += i36;
                                        String str9 = (String) md2.w.apply(cArr, Boolean.TRUE);
                                        return (this.a.p & xf2$d.TrimString.mask) != 0 ? str9.trim() : str9;
                                    }
                                    cArr[i4] = (char) (this.w[this.c + i4] & Command.INFO_MAX_PACKET_SIZE);
                                    i4++;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    @Override // defpackage.xf2
    public Number w2() {
        byte[] bArr = this.w;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        byte b = bArr[i];
        if (b >= -16 && b <= 47) {
            return Integer.valueOf(b);
        }
        if (b >= 48 && b <= 63) {
            this.c = i + 2;
            return Integer.valueOf(((b - 56) << 8) + (bArr[i2] & Command.INFO_MAX_PACKET_SIZE));
        }
        if (b >= 64 && b <= 71) {
            int iD3 = d3(bArr, i2, b);
            this.c += 2;
            return Integer.valueOf(iD3);
        }
        if (b >= -40 && b <= -17) {
            return Long.valueOf(((long) (b - (-40))) - 8);
        }
        if (b >= -56 && b <= -41) {
            int i3 = (b + Command.COMMAND_ANC_GAIN) << 8;
            this.c = i + 2;
            return Integer.valueOf(i3 + (bArr[i2] & Command.INFO_MAX_PACKET_SIZE));
        }
        if (b >= -64 && b <= -57) {
            int i4 = (b + Command.COMMAND_RECORD_STATE) << 16;
            int i5 = i + 2;
            this.c = i5;
            int i6 = i4 + ((bArr[i2] & Command.INFO_MAX_PACKET_SIZE) << 8);
            this.c = i + 3;
            return Integer.valueOf(i6 + (bArr[i5] & Command.INFO_MAX_PACKET_SIZE));
        }
        if (b == -110) {
            me2.a("not support input type : ", E2());
            return null;
        }
        if (b == 72) {
            int iC3 = c3(bArr, i2);
            this.c += 4;
            return Integer.valueOf(iC3);
        }
        if (b == 121) {
            int iT1 = T1();
            String str = new String(this.w, this.c, iT1, StandardCharsets.ISO_8859_1);
            this.c += iT1;
            return c55.M(str);
        }
        if (b == 122) {
            int iT2 = T1();
            String str2 = new String(this.w, this.c, iT2, StandardCharsets.UTF_8);
            this.c += iT2;
            return c55.M(str2);
        }
        switch (b) {
            case -81:
                return null;
            case -80:
            case -78:
                return Double.valueOf(0.0d);
            case -79:
            case -77:
                return Double.valueOf(1.0d);
            case -76:
                return Double.valueOf(V1());
            case -75:
                long jReverseBytes = md2.a.getLong(bArr, md2.b + ((long) i2));
                this.c += 8;
                if (!md2.t) {
                    jReverseBytes = Long.reverseBytes(jReverseBytes);
                }
                return Double.valueOf(Double.longBitsToDouble(jReverseBytes));
            case -74:
                return Float.valueOf(T1());
            case -73:
                int iC4 = c3(bArr, i2);
                this.c += 4;
                return Float.valueOf(Float.intBitsToFloat(iC4));
            case -72:
                return BigDecimal.valueOf(V1());
            case -71:
                int iT3 = T1();
                BigInteger bigIntegerC1 = C1();
                return iT3 == 0 ? new BigDecimal(bigIntegerC1) : new BigDecimal(bigIntegerC1, iT3);
            case -70:
                return BigInteger.valueOf(V1());
            case -69:
                int iT4 = T1();
                byte[] bArr2 = new byte[iT4];
                System.arraycopy(this.w, this.c, bArr2, 0, iT4);
                this.c += iT4;
                return new BigInteger(bArr2);
            case -68:
                int i7 = (bArr[i + 2] & Command.INFO_MAX_PACKET_SIZE) + (bArr[i2] << 8);
                this.c = i + 3;
                return Short.valueOf((short) i7);
            case -67:
                this.c = i + 2;
                return Byte.valueOf(bArr[i2]);
            case -66:
                long jReverseBytes2 = md2.a.getLong(bArr, md2.b + ((long) i2));
                this.c += 8;
                if (!md2.t) {
                    jReverseBytes2 = Long.reverseBytes(jReverseBytes2);
                }
                return Long.valueOf(jReverseBytes2);
            case -65:
                int iC5 = c3(bArr, i2);
                this.c += 4;
                return Long.valueOf(iC5);
            default:
                if (b < 73 || b > 120) {
                    le2.a("not support type :", wd2.a(b));
                    return null;
                }
                int i8 = b - 73;
                String strL3 = l3(i8);
                this.c += i8;
                return c55.M(strL3);
        }
    }

    public final String w3() {
        int iQ3 = q3();
        this.A = iQ3;
        int i = this.c;
        this.C = i;
        BiFunction biFunction = md2.x;
        if (biFunction == null || !md2.t) {
            return null;
        }
        byte[] bArr = new byte[iQ3];
        System.arraycopy(this.w, i, bArr, 0, iQ3);
        String str = (String) biFunction.apply(bArr, md2.e);
        this.c += this.A;
        return (this.a.p & xf2$d.TrimString.mask) != 0 ? str.trim() : str;
    }

    @Override // defpackage.xf2
    public List x1() {
        Object objW1;
        int iQ2 = Q2();
        vd2 vd2Var = new vd2(iQ2);
        for (int i = 0; i < iQ2; i++) {
            byte[] bArr = this.w;
            int i2 = this.c;
            int i3 = bArr[i2];
            if (i3 >= 73 && i3 <= 126) {
                objW1 = E2();
            } else if (i3 >= -16 && i3 <= 47) {
                this.c = i2 + 1;
                objW1 = Integer.valueOf(i3);
            } else if (i3 == -79) {
                this.c = i2 + 1;
                objW1 = Boolean.TRUE;
            } else if (i3 == -80) {
                this.c = i2 + 1;
                objW1 = Boolean.FALSE;
            } else if (i3 == -90) {
                objW1 = y2();
            } else if (i3 == -66) {
                int i4 = i2 + 1;
                this.c = i4;
                long jReverseBytes = md2.a.getLong(bArr, md2.b + ((long) i4));
                this.c += 8;
                if (!md2.t) {
                    jReverseBytes = Long.reverseBytes(jReverseBytes);
                }
                objW1 = Long.valueOf(jReverseBytes);
            } else if (i3 >= -108 && i3 <= -92) {
                this.c = i2 + 1;
                int iQ3 = i3 == -92 ? q3() : i3 + 108;
                xf2$c xf2_c = this.a;
                if (iQ3 != 0) {
                    List arrayList = (xf2_c.p & xf2$d.UseNativeObject.mask) != 0 ? new ArrayList(iQ3) : new vd2(iQ3);
                    for (int i5 = 0; i5 < iQ3; i5++) {
                        if (E0()) {
                            String strD2 = D2();
                            if ("..".equals(strD2)) {
                                arrayList.add(arrayList);
                            } else {
                                arrayList.add(null);
                                b(arrayList, i5, oe2.j(strD2));
                            }
                        } else {
                            byte b = this.w[this.c];
                            arrayList.add((b < 73 || b > 126) ? b == -90 ? y2() : w1() : E2());
                        }
                    }
                    objW1 = arrayList;
                } else if ((xf2_c.p & xf2$d.UseNativeObject.mask) != 0) {
                    objW1 = new ArrayList();
                } else {
                    Supplier supplier = xf2_c.t;
                    objW1 = supplier != null ? supplier.get() : new vd2();
                }
            } else if (i3 >= 48 && i3 <= 63) {
                objW1 = Integer.valueOf(((i3 - 56) << 8) + (bArr[i2 + 1] & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA));
                this.c += 2;
            } else if (i3 >= 64 && i3 <= 71) {
                int iD3 = d3(bArr, i2 + 1, i3);
                this.c += 3;
                objW1 = Integer.valueOf(iD3);
            } else if (i3 == 72) {
                int iReverseBytes = md2.a.getInt(bArr, md2.b + ((long) i2));
                this.c += 5;
                if (!md2.t) {
                    iReverseBytes = Integer.reverseBytes(iReverseBytes);
                }
                objW1 = Integer.valueOf(iReverseBytes);
            } else if (i3 == -109) {
                String strD3 = D2();
                if ("..".equals(strD3)) {
                    objW1 = vd2Var;
                } else {
                    b(vd2Var, i, oe2.j(strD3));
                }
            } else {
                objW1 = w1();
            }
            vd2Var.add(objW1);
        }
        return vd2Var;
    }

    @Override // defpackage.xf2
    public void x2() {
        throw new ae2("UnsupportedOperation");
    }

    public final String x3() {
        byte[] bArr = this.w;
        int i = this.c;
        int iQ3 = bArr[i];
        if (iQ3 >= -16 && iQ3 <= 47) {
            this.c = i + 1;
            this.A = iQ3;
        } else if (iQ3 < 48 || iQ3 > 63) {
            iQ3 = q3();
            this.A = iQ3;
        } else {
            this.c = i + 2;
            iQ3 = ((iQ3 - 56) << 8) + (bArr[i + 1] & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            this.A = iQ3;
        }
        int i2 = this.c;
        this.C = i2;
        if (iQ3 == 0) {
            return "";
        }
        BiFunction biFunction = md2.x;
        if (biFunction == null || md2.t) {
            return null;
        }
        byte[] bArr2 = new byte[iQ3];
        System.arraycopy(this.w, i2, bArr2, 0, iQ3);
        String str = (String) biFunction.apply(bArr2, md2.e);
        this.c += this.A;
        return (this.a.p & xf2$d.TrimString.mask) != 0 ? str.trim() : str;
    }

    @Override // defpackage.xf2
    public List y1(Type type) {
        if (Z0()) {
            return null;
        }
        if (this.w[this.c] == -110) {
            Object objW1 = w1();
            if (objW1 instanceof List) {
                return (List) objW1;
            }
            if (objW1 instanceof Collection) {
                return new vd2((Collection<?>) objW1);
            }
            le2.a("not support class ", objW1.getClass());
            return null;
        }
        int iQ2 = Q2();
        vd2 vd2Var = new vd2(iQ2);
        for (int i = 0; i < iQ2; i++) {
            vd2Var.add(r1(type));
        }
        return vd2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0, types: [ag2, xf2] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v38, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Integer] */
    @Override // defpackage.xf2
    public Map y2() {
        long j;
        char c;
        ?? W1;
        int iQ3;
        Object objValueOf;
        byte[] bArr = this.w;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        byte b = bArr[i];
        this.z = b;
        if (b == -81) {
            return null;
        }
        if (b < -90) {
            if (b == -110) {
                return (Map) T(Map.class, 0L, 0L).readObject(this, null, null, 0L);
            }
            le2.a("object not support input ", b3(this.z));
            return null;
        }
        long j2 = 0;
        byte b2 = -91;
        char c2 = '\b';
        Map map = (this.a.p & xf2$d.UseNativeObject.mask) != 0 ? (md2.c != 8 || bArr[i2] == -91) ? new HashMap() : new HashMap(10) : (md2.c != 8 || bArr[i2] == -91) ? new ie2() : new ie2(10);
        while (true) {
            byte[] bArr2 = this.w;
            int i3 = this.c;
            byte b3 = bArr2[i3];
            this.z = b3;
            if (b3 == b2) {
                this.c = i3 + 1;
                return map;
            }
            Object objJ1 = F0() ? J1() : w1();
            int i4 = this.c;
            byte[] bArr3 = this.w;
            if (i4 >= bArr3.length || bArr3[i4] != -109) {
                int i5 = bArr3[i4];
                if (i5 < 73 || i5 > 126) {
                    if (i5 < -16 || i5 > 47) {
                        j = j2;
                        if (i5 == -79) {
                            this.c = i4 + 1;
                            W1 = Boolean.TRUE;
                        } else if (i5 == -80) {
                            this.c = i4 + 1;
                            W1 = Boolean.FALSE;
                        } else if (i5 == -90) {
                            W1 = y2();
                        } else if (i5 == -66) {
                            long jReverseBytes = md2.a.getLong(bArr3, md2.b + ((long) i4) + 1);
                            this.c += 9;
                            if (!md2.t) {
                                jReverseBytes = Long.reverseBytes(jReverseBytes);
                            }
                            W1 = Long.valueOf(jReverseBytes);
                        } else if (i5 < -108 || i5 > -92) {
                            c = c2;
                            if (i5 >= 48 && i5 <= 63) {
                                W1 = Integer.valueOf(((i5 - 56) << 8) + (bArr3[i4 + 1] & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA));
                                this.c += 2;
                            } else if (i5 >= 64 && i5 <= 71) {
                                int iD3 = d3(bArr3, i4 + 1, i5);
                                this.c += 3;
                                W1 = Integer.valueOf(iD3);
                            } else if (i5 == 72) {
                                int iC3 = c3(bArr3, i4 + 1);
                                this.c += 5;
                                W1 = Integer.valueOf(iC3);
                            } else {
                                W1 = w1();
                            }
                        } else {
                            int i6 = i4 + 1;
                            this.c = i6;
                            if (i5 == -92) {
                                iQ3 = bArr3[i6];
                                if (iQ3 < -16 || iQ3 > 47) {
                                    iQ3 = q3();
                                } else {
                                    this.c = i4 + 2;
                                }
                            } else {
                                iQ3 = i5 + 108;
                            }
                            xf2$c xf2_c = this.a;
                            if (iQ3 != 0) {
                                c = c2;
                                W1 = (xf2_c.p & xf2$d.UseNativeObject.mask) != j ? new ArrayList(iQ3) : new vd2(iQ3);
                                for (int i7 = 0; i7 < iQ3; i7++) {
                                    if (E0()) {
                                        String strD2 = D2();
                                        if ("..".equals(strD2)) {
                                            W1.add(W1);
                                        } else {
                                            W1.add(null);
                                            b(W1, i7, oe2.j(strD2));
                                        }
                                    } else {
                                        byte b4 = this.w[this.c];
                                        W1.add((b4 < 73 || b4 > 126) ? b4 == -90 ? y2() : w1() : E2());
                                    }
                                }
                            } else if ((xf2_c.p & xf2$d.UseNativeObject.mask) != j) {
                                W1 = new ArrayList();
                            } else {
                                Supplier supplier = xf2_c.t;
                                W1 = supplier != null ? supplier.get() : new vd2();
                            }
                        }
                        c = c2;
                    } else {
                        this.c = i4 + 1;
                        objValueOf = Integer.valueOf(i5);
                    }
                    map.put(objJ1, W1);
                } else {
                    objValueOf = E2();
                }
                j = j2;
                W1 = objValueOf;
                c = c2;
                map.put(objJ1, W1);
            } else {
                String strD3 = D2();
                if ("..".equals(strD3)) {
                    map.put(objJ1, map);
                } else {
                    e(map, objJ1, oe2.j(strD3));
                }
                j = j2;
                c = c2;
            }
            c2 = c;
            j2 = j;
            b2 = -91;
        }
    }

    @Override // defpackage.xf2
    public boolean z0() {
        byte b = this.w[this.c];
        return (b >= -70 && b <= 72) || b == -84 || b == -83 || b == -85;
    }
}
