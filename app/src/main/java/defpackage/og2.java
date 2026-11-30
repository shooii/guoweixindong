package defpackage;

import com.alibaba.fastjson.parser.JSONToken;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map$Entry;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class og2 extends ig2 {
    public static final byte[] v = "{\"$ref\":".getBytes(StandardCharsets.ISO_8859_1);
    public final ce2$a t;
    public byte[] u;

    public og2(ig2$a ig2_a) {
        super(ig2_a, null, false, StandardCharsets.UTF_8);
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread());
        ce2$a[] ce2_aArr = ce2.y;
        ce2$a ce2_a = ce2_aArr[iIdentityHashCode & (ce2_aArr.length - 1)];
        this.t = ce2_a;
        byte[] bArr = (byte[]) ce2.A.getAndSet(ce2_a, null);
        this.u = bArr == null ? new byte[8192] : bArr;
    }

    @Override // defpackage.ig2
    public final void C0() {
        int i = this.j;
        if (i >= this.a.m) {
            tf2.a("level too large : ", this.j);
            return;
        }
        this.j = i + 1;
        int i2 = this.k;
        int i3 = (this.p ? this.q + 3 : 1) + i2;
        if (i3 >= this.u.length) {
            e2(i3);
        }
        byte[] bArr = this.u;
        int i4 = i2 + 1;
        bArr[i2] = 91;
        if (this.p) {
            this.q++;
            int i5 = i2 + 2;
            bArr[i4] = 10;
            int i6 = 0;
            while (true) {
                i4 = i5;
                if (i6 >= this.q) {
                    break;
                }
                i5 = i4 + 1;
                bArr[i4] = 9;
                i6++;
            }
        }
        this.k = i4;
    }

    @Override // defpackage.ig2
    public final void D1(byte[] bArr) {
        int i = this.k;
        int length = bArr.length + i + 2 + this.q;
        if (length >= this.u.length) {
            e2(length);
        }
        if (this.i) {
            this.i = false;
        } else {
            byte[] bArr2 = this.u;
            int i2 = i + 1;
            bArr2[i] = Command.COMMAND_ANC_MODE;
            if (this.p) {
                i += 2;
                bArr2[i2] = 10;
                int i3 = 0;
                while (i3 < this.q) {
                    bArr2[i] = 9;
                    i3++;
                    i++;
                }
            } else {
                i = i2;
            }
        }
        System.arraycopy(bArr, 0, this.u, i, bArr.length);
        this.k = i + bArr.length;
    }

    @Override // defpackage.ig2
    public final void E0() {
        int i = this.j;
        if (i >= this.a.m) {
            tf2.a("level too large : ", this.j);
            return;
        }
        this.j = i + 1;
        this.i = true;
        int i2 = this.k;
        int i3 = (this.p ? this.q + 3 : 1) + i2;
        if (i3 >= this.u.length) {
            e2(i3);
        }
        byte[] bArr = this.u;
        int i4 = i2 + 1;
        bArr[i2] = 123;
        if (this.p) {
            this.q++;
            int i5 = i2 + 2;
            bArr[i4] = 10;
            int i6 = 0;
            while (true) {
                i4 = i5;
                if (i6 >= this.q) {
                    break;
                }
                i5 = i4 + 1;
                bArr[i4] = 9;
                i6++;
            }
        }
        this.k = i4;
    }

    @Override // defpackage.ig2
    public final void F0(ie2 ie2Var) {
        if (ie2Var == null) {
            G1();
            return;
        }
        long j = ig2$b.ReferenceDetection.mask | ig2$b.PrettyFormat.mask | ig2$b.NotWriteEmptyArray.mask | ig2$b.NotWriteDefaultValue.mask;
        ig2$a ig2_a = this.a;
        if ((j & ig2_a.k) != 0) {
            ig2_a.l(ie2Var.getClass()).write(this, ie2Var, null, null, 0L);
            return;
        }
        int i = this.k;
        if (i == this.u.length) {
            e2(i + 1);
        }
        byte[] bArr = this.u;
        int i2 = this.k;
        this.k = i2 + 1;
        bArr[i2] = 123;
        Iterator it = ie2Var.entrySet().iterator();
        boolean z = true;
        while (it.hasNext()) {
            Map$Entry map$Entry = (Map$Entry) it.next();
            Object value = map$Entry.getValue();
            if (!z) {
                int i3 = this.k;
                if (i3 == this.u.length) {
                    e2(i3 + 1);
                }
                if (value != null && (this.a.k & ig2$b.WriteMapNullValue.mask) == 0) {
                    byte[] bArr2 = this.u;
                    int i4 = this.k;
                    this.k = i4 + 1;
                    bArr2[i4] = Command.COMMAND_ANC_MODE;
                }
            }
            if (value != null || (this.a.k & ig2$b.WriteMapNullValue.mask) != 0) {
                Object key = map$Entry.getKey();
                if (key instanceof String) {
                    S1((String) key);
                } else {
                    J0(key);
                }
                int i5 = this.k;
                if (i5 == this.u.length) {
                    e2(i5 + 1);
                }
                byte[] bArr3 = this.u;
                int i6 = this.k;
                this.k = i6 + 1;
                bArr3[i6] = 58;
                if (value == null) {
                    G1();
                } else {
                    Class<?> cls = value.getClass();
                    if (cls == String.class) {
                        S1((String) value);
                    } else if (cls == Integer.class) {
                        o1((Integer) value);
                    } else if (cls == Long.class) {
                        r1((Long) value);
                    } else if (cls == Boolean.class) {
                        O0(((Boolean) value).booleanValue());
                    } else if (cls == BigDecimal.class) {
                        Z0((BigDecimal) value, 0L, null);
                    } else if (cls == vd2.class) {
                        G0((vd2) value);
                    } else if (cls == ie2.class) {
                        F0((ie2) value);
                    } else {
                        this.a.m(cls, cls).write(this, value, null, null, 0L);
                    }
                }
                z = false;
            }
        }
        int i7 = this.k;
        if (i7 == this.u.length) {
            e2(i7 + 1);
        }
        byte[] bArr4 = this.u;
        int i8 = this.k;
        this.k = i8 + 1;
        bArr4[i8] = 125;
    }

    @Override // defpackage.ig2
    public final void F1(char[] cArr) {
        throw new ae2("UnsupportedOperation");
    }

    @Override // defpackage.ig2
    public final void G0(List list) {
        if (list == null) {
            K0();
            return;
        }
        long j = ig2$b.ReferenceDetection.mask | ig2$b.PrettyFormat.mask | ig2$b.NotWriteEmptyArray.mask | ig2$b.NotWriteDefaultValue.mask;
        ig2$a ig2_a = this.a;
        if ((j & ig2_a.k) != 0) {
            ig2_a.l(list.getClass()).write(this, list, null, null, 0L);
            return;
        }
        int i = this.k;
        if (i == this.u.length) {
            e2(i + 1);
        }
        byte[] bArr = this.u;
        int i2 = this.k;
        this.k = i2 + 1;
        bArr[i2] = 91;
        boolean z = true;
        int i3 = 0;
        while (i3 < list.size()) {
            Object obj = list.get(i3);
            if (!z) {
                int i4 = this.k;
                if (i4 == this.u.length) {
                    e2(i4 + 1);
                }
                byte[] bArr2 = this.u;
                int i5 = this.k;
                this.k = i5 + 1;
                bArr2[i5] = Command.COMMAND_ANC_MODE;
            }
            if (obj == null) {
                G1();
            } else {
                Class<?> cls = obj.getClass();
                if (cls == String.class) {
                    S1((String) obj);
                } else if (cls == Integer.class) {
                    o1((Integer) obj);
                } else if (cls == Long.class) {
                    r1((Long) obj);
                } else if (cls == Boolean.class) {
                    O0(((Boolean) obj).booleanValue());
                } else if (cls == BigDecimal.class) {
                    Z0((BigDecimal) obj, 0L, null);
                } else if (cls == vd2.class) {
                    G0((vd2) obj);
                } else if (cls == ie2.class) {
                    F0((ie2) obj);
                } else {
                    this.a.m(cls, cls).write(this, obj, null, null, 0L);
                }
            }
            i3++;
            z = false;
        }
        int i6 = this.k;
        if (i6 == this.u.length) {
            e2(i6 + 1);
        }
        byte[] bArr3 = this.u;
        int i7 = this.k;
        this.k = i7 + 1;
        bArr3[i7] = 93;
    }

    @Override // defpackage.ig2
    public final void I0(char c) {
        int i = this.k;
        if (i == this.u.length) {
            e2(i + 1);
        }
        this.u[i] = (byte) c;
        this.k = i + 1;
    }

    @Override // defpackage.ig2
    public final void I1(OffsetDateTime offsetDateTime) {
        int length;
        int i;
        if (offsetDateTime == null) {
            G1();
            return;
        }
        ZoneOffset offset = offsetDateTime.getOffset();
        String id = offset.getId();
        boolean z = ZoneOffset.UTC == offset || "UTC".equals(id) || "Z".equals(id);
        if (z) {
            id = "Z";
            length = 1;
        } else {
            length = id.length();
        }
        int i2 = this.k + length + 40;
        if (i2 >= this.u.length) {
            e2(i2);
        }
        byte[] bArr = this.u;
        int i3 = this.k;
        int i4 = i3 + 1;
        bArr[i3] = (byte) this.g;
        LocalDateTime localDateTime = offsetDateTime.toLocalDateTime();
        LocalDate localDate = localDateTime.toLocalDate();
        int iT = h52.t(bArr, i4, localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth());
        bArr[iT] = 84;
        int iV = h52.v(bArr, iT + 1, localDateTime.toLocalTime());
        if (z) {
            i = iV + 1;
            bArr[iV] = 90;
        } else {
            id.getBytes(0, length, bArr, iV);
            i = iV + length;
        }
        bArr[i] = (byte) this.g;
        this.k = i + 1;
    }

    @Override // defpackage.ig2
    public final void K1(char c) {
        if (c > 128) {
            gf2.a("not support ", c);
            return;
        }
        int i = this.k;
        if (i == this.u.length) {
            e2(i + 1);
        }
        byte[] bArr = this.u;
        int i2 = this.k;
        this.k = i2 + 1;
        bArr[i2] = (byte) c;
    }

    @Override // defpackage.ig2
    public final void L0(byte[] bArr) {
        int length = (((bArr.length - 1) / 3) + 1) << 2;
        int i = this.k;
        e2(length + i + 2);
        byte[] bArr2 = this.u;
        int i2 = i + 1;
        bArr2[i] = (byte) this.g;
        int length2 = (bArr.length / 3) * 3;
        int i3 = 0;
        while (i3 < length2) {
            int i4 = i3 + 2;
            int i5 = ((bArr[i3 + 1] & Command.INFO_MAX_PACKET_SIZE) << 8) | ((bArr[i3] & Command.INFO_MAX_PACKET_SIZE) << 16);
            i3 += 3;
            int i6 = i5 | (bArr[i4] & Command.INFO_MAX_PACKET_SIZE);
            char[] cArr = ce2.t;
            bArr2[i2] = (byte) cArr[(i6 >>> 18) & 63];
            bArr2[i2 + 1] = (byte) cArr[(i6 >>> 12) & 63];
            bArr2[i2 + 2] = (byte) cArr[(i6 >>> 6) & 63];
            bArr2[i2 + 3] = (byte) cArr[i6 & 63];
            i2 += 4;
        }
        int length3 = bArr.length - length2;
        if (length3 > 0) {
            int i7 = ((bArr[length2] & Command.INFO_MAX_PACKET_SIZE) << 10) | (length3 == 2 ? (bArr[bArr.length - 1] & Command.INFO_MAX_PACKET_SIZE) << 2 : 0);
            char[] cArr2 = ce2.t;
            bArr2[i2] = (byte) cArr2[i7 >> 12];
            bArr2[i2 + 1] = (byte) cArr2[(i7 >>> 6) & 63];
            bArr2[i2 + 2] = length3 == 2 ? (byte) cArr2[i7 & 63] : (byte) 61;
            bArr2[i2 + 3] = 61;
            i2 += 4;
        }
        bArr2[i2] = (byte) this.g;
        this.k = i2 + 1;
    }

    @Override // defpackage.ig2
    public final void L1(String str) {
        char[] cArrB = md2.b(str);
        int i = this.k;
        int length = (cArrB.length * 3) + i;
        if (length >= this.u.length) {
            e2(length);
        }
        byte[] bArr = this.u;
        for (char c : cArrB) {
            if (c >= 1 && c <= 127) {
                bArr[i] = (byte) c;
                i++;
            } else if (c > 2047) {
                bArr[i] = (byte) (((c >> '\f') & 15) | 224);
                bArr[i + 1] = (byte) (((c >> 6) & 63) | 128);
                bArr[i + 2] = (byte) ((c & '?') | 128);
                i += 3;
            } else {
                bArr[i] = (byte) (((c >> 6) & 31) | 192);
                bArr[i + 1] = (byte) ((c & '?') | 128);
                i += 2;
            }
        }
        this.k = i;
    }

    @Override // defpackage.ig2
    public final void M0(BigInteger bigInteger, long j) {
        if (bigInteger == null) {
            H1();
            return;
        }
        String string = bigInteger.toString(10);
        if (((j | this.a.k) & ig2$b.BrowserCompatible.mask) != 0 && (bigInteger.compareTo(ce2.r) < 0 || bigInteger.compareTo(ce2.s) > 0)) {
            S1(string);
            return;
        }
        int length = string.length();
        int i = this.k + length;
        if (i >= this.u.length) {
            e2(i);
        }
        string.getBytes(0, length, this.u, this.k);
        this.k += length;
    }

    @Override // defpackage.ig2
    public final void M1(byte[] bArr) {
        int length = this.k + bArr.length;
        if (length >= this.u.length) {
            e2(length);
        }
        System.arraycopy(bArr, 0, this.u, this.k, bArr.length);
        this.k += bArr.length;
    }

    @Override // defpackage.ig2
    public final void P1(String str) {
        this.o = str;
        M1(v);
        S1(str);
        int i = this.k;
        if (i == this.u.length) {
            e2(i + 1);
        }
        this.u[i] = 125;
        this.k = i + 1;
    }

    @Override // defpackage.ig2
    public final byte[] R(Charset charset) {
        return charset == StandardCharsets.UTF_8 ? Arrays.copyOf(this.u, this.k) : toString().getBytes(charset);
    }

    @Override // defpackage.ig2
    public final void R0(char c) {
        int i;
        int i2 = this.k;
        int i3 = i2 + 8;
        if (i3 >= this.u.length) {
            e2(i3);
        }
        byte[] bArr = this.u;
        int i4 = i2 + 1;
        char c2 = this.g;
        bArr[i2] = (byte) c2;
        if (c <= 127) {
            if (c != '\\') {
                switch (c) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        bArr[i4] = 92;
                        bArr[i2 + 2] = 117;
                        bArr[i2 + 3] = Command.COMMAND_ANC_GAIN;
                        bArr[i2 + 4] = Command.COMMAND_ANC_GAIN;
                        bArr[i2 + 5] = Command.COMMAND_ANC_GAIN;
                        bArr[i2 + 6] = (byte) (c + '0');
                        i = i2 + 7;
                        break;
                    case '\b':
                        bArr[i4] = 92;
                        bArr[i2 + 2] = 98;
                        break;
                    case '\t':
                        bArr[i4] = 92;
                        bArr[i2 + 2] = 116;
                        break;
                    case '\n':
                        bArr[i4] = 92;
                        bArr[i2 + 2] = 110;
                        break;
                    case 11:
                    case 14:
                    case 15:
                        bArr[i4] = 92;
                        bArr[i2 + 2] = 117;
                        bArr[i2 + 3] = Command.COMMAND_ANC_GAIN;
                        bArr[i2 + 4] = Command.COMMAND_ANC_GAIN;
                        bArr[i2 + 5] = Command.COMMAND_ANC_GAIN;
                        bArr[i2 + 6] = (byte) (c + 'W');
                        i = i2 + 7;
                        break;
                    case '\f':
                        bArr[i4] = 92;
                        bArr[i2 + 2] = 102;
                        break;
                    case '\r':
                        bArr[i4] = 92;
                        bArr[i2 + 2] = 114;
                        break;
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case JSONToken.SET /* 21 */:
                    case JSONToken.TREE_SET /* 22 */:
                    case JSONToken.UNDEFINED /* 23 */:
                    case JSONToken.SEMI /* 24 */:
                    case JSONToken.DOT /* 25 */:
                        bArr[i4] = 92;
                        bArr[i2 + 2] = 117;
                        bArr[i2 + 3] = Command.COMMAND_ANC_GAIN;
                        bArr[i2 + 4] = Command.COMMAND_ANC_GAIN;
                        bArr[i2 + 5] = Command.COMMAND_TRANSPARENCY_GAIN;
                        bArr[i2 + 6] = (byte) (c + ' ');
                        i = i2 + 7;
                        break;
                    case JSONToken.HEX /* 26 */:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                        bArr[i4] = 92;
                        bArr[i2 + 2] = 117;
                        bArr[i2 + 3] = Command.COMMAND_ANC_GAIN;
                        bArr[i2 + 4] = Command.COMMAND_ANC_GAIN;
                        bArr[i2 + 5] = Command.COMMAND_TRANSPARENCY_GAIN;
                        bArr[i2 + 6] = (byte) (c + 'G');
                        i = i2 + 7;
                        break;
                    default:
                        if (c != c2) {
                            i = i2 + 2;
                            bArr[i4] = (byte) c;
                        } else {
                            bArr[i4] = 92;
                            bArr[i2 + 2] = (byte) c2;
                        }
                        break;
                }
            } else {
                bArr[i4] = 92;
                bArr[i2 + 2] = 92;
            }
            i = i2 + 3;
        } else {
            if (c >= 55296 && c < 57344) {
                gf2.a("illegal char ", c);
                return;
            }
            if (c > 2047) {
                bArr[i4] = (byte) (((c >> '\f') & 15) | 224);
                bArr[i2 + 2] = (byte) (((c >> 6) & 63) | 128);
                bArr[i2 + 3] = (byte) ((c & '?') | 128);
                i = i2 + 4;
            } else {
                bArr[i4] = (byte) (((c >> 6) & 31) | 192);
                bArr[i2 + 2] = (byte) ((c & '?') | 128);
                i = i2 + 3;
            }
        }
        bArr[i] = (byte) c2;
        this.k = i + 1;
    }

    @Override // defpackage.ig2
    public final void S0() {
        int i = this.k;
        if (i == this.u.length) {
            e2(i + 1);
        }
        this.u[i] = 58;
        this.k = i + 1;
    }

    @Override // defpackage.ig2
    public void S1(String str) {
        og2 og2Var;
        char c;
        if (str == null) {
            X1();
            return;
        }
        char[] cArrB = md2.b(str);
        long j = this.a.k;
        int i = 0;
        boolean z = true;
        boolean z2 = (ig2$b.BrowserSecure.mask & j) != 0;
        if ((j & ig2$b.EscapeNoneAscii.mask) == 0) {
            z = false;
        }
        int i2 = this.k;
        int length = (cArrB.length * 3) + i2 + 2;
        if (z || z2) {
            length += cArrB.length * 3;
        }
        if (length >= this.u.length) {
            e2(length);
        }
        byte[] bArr = this.u;
        int i3 = i2 + 1;
        bArr[i2] = (byte) this.g;
        while (i < cArrB.length && (c = cArrB[i]) != this.g && c != '\\' && c >= ' ' && c <= 127 && (!z2 || (c != '<' && c != '>' && c != '(' && c != ')'))) {
            bArr[i3] = (byte) c;
            i++;
            i3++;
        }
        if (i == cArrB.length) {
            bArr[i3] = (byte) this.g;
            this.k = i3 + 1;
            return;
        }
        this.k = i3;
        if (i < cArrB.length) {
            int i4 = i;
            og2Var = this;
            og2Var.g2(cArrB, cArrB.length, z2, z, i4);
        } else {
            og2Var = this;
        }
        byte[] bArr2 = og2Var.u;
        int i5 = og2Var.k;
        og2Var.k = i5 + 1;
        bArr2[i5] = (byte) og2Var.g;
    }

    @Override // defpackage.ig2
    public final void T0() {
        int i = 0;
        this.i = false;
        int i2 = this.k;
        int i3 = (this.p ? this.q + 2 : 1) + i2;
        if (i3 >= this.u.length) {
            e2(i3);
        }
        byte[] bArr = this.u;
        int i4 = i2 + 1;
        bArr[i2] = Command.COMMAND_ANC_MODE;
        if (this.p) {
            int i5 = i2 + 2;
            bArr[i4] = 10;
            while (true) {
                i4 = i5;
                if (i >= this.q) {
                    break;
                }
                i5 = i4 + 1;
                bArr[i4] = 9;
                i++;
            }
        }
        this.k = i4;
    }

    @Override // defpackage.ig2
    public final void U0(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = this.k;
        int i8 = i7 + 16;
        if (i8 >= this.u.length) {
            e2(i8);
        }
        byte[] bArr = this.u;
        char c = this.g;
        bArr[i7] = (byte) c;
        if (i < 0 || i > 9999) {
            a.a("Only 4 digits numbers are supported. Provided: ", i);
            return;
        }
        int i9 = i / 1000;
        int[] iArr = h52.e;
        int i10 = iArr[i - (i9 * 1000)];
        bArr[i7 + 1] = (byte) (i9 + 48);
        bArr[i7 + 2] = (byte) (i10 >> 16);
        bArr[i7 + 3] = (byte) (i10 >> 8);
        bArr[i7 + 4] = (byte) i10;
        int i11 = iArr[i2];
        bArr[i7 + 5] = (byte) (i11 >> 8);
        bArr[i7 + 6] = (byte) i11;
        int i12 = iArr[i3];
        bArr[i7 + 7] = (byte) (i12 >> 8);
        bArr[i7 + 8] = (byte) i12;
        int i13 = iArr[i4];
        bArr[i7 + 9] = (byte) (i13 >> 8);
        bArr[i7 + 10] = (byte) i13;
        int i14 = iArr[i5];
        bArr[i7 + 11] = (byte) (i14 >> 8);
        bArr[i7 + 12] = (byte) i14;
        int i15 = iArr[i6];
        bArr[i7 + 13] = (byte) (i15 >> 8);
        bArr[i7 + 14] = (byte) i15;
        bArr[i7 + 15] = (byte) c;
        this.k = i8;
    }

    @Override // defpackage.ig2
    public final void U1(char[] cArr, int i, int i2) {
        if (cArr == null) {
            if (a0(ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullStringAsEmpty.mask)) {
                S1("");
                return;
            } else {
                G1();
                return;
            }
        }
        int i3 = i + i2;
        long j = this.a.k;
        boolean z = (ig2$b.BrowserSecure.mask & j) != 0;
        boolean z2 = (j & ig2$b.EscapeNoneAscii.mask) != 0;
        int i4 = this.k;
        int i5 = i2 * 3;
        int i6 = i4 + i5 + 2;
        if (z2 || z) {
            i6 += i5;
        }
        if (i6 >= this.u.length) {
            e2(i6);
        }
        byte[] bArr = this.u;
        int i7 = i4 + 1;
        bArr[i4] = (byte) this.g;
        int i8 = i;
        while (i8 < i3) {
            char c = cArr[i8];
            if (c == this.g || c == '\\' || c < ' ' || c > 127 || (z && (c == '<' || c == '>' || c == '(' || c == ')'))) {
                break;
            }
            bArr[i7] = (byte) c;
            i8++;
            i7++;
        }
        this.k = i7;
        int i9 = i7 + ((i3 - i8) * 6) + 2;
        if (i9 >= this.u.length) {
            e2(i9);
        }
        if (i8 < i3) {
            g2(cArr, i3, z, z2, i8);
        }
        byte[] bArr2 = this.u;
        int i10 = this.k;
        this.k = i10 + 1;
        bArr2[i10] = (byte) this.g;
    }

    @Override // defpackage.ig2
    public final void V0(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = this.k;
        int i8 = i7 + 21;
        if (i8 >= this.u.length) {
            e2(i8);
        }
        byte[] bArr = this.u;
        char c = this.g;
        bArr[i7] = (byte) c;
        if (i < 0 || i > 9999) {
            a.a("Only 4 digits numbers are supported. Provided: ", i);
            return;
        }
        int i9 = i / 1000;
        int[] iArr = h52.e;
        int i10 = iArr[i - (i9 * 1000)];
        bArr[i7 + 1] = (byte) (i9 + 48);
        bArr[i7 + 2] = (byte) (i10 >> 16);
        bArr[i7 + 3] = (byte) (i10 >> 8);
        bArr[i7 + 4] = (byte) i10;
        bArr[i7 + 5] = Command.COMMAND_BLUETOOTH_NAME;
        int i11 = iArr[i2];
        bArr[i7 + 6] = (byte) (i11 >> 8);
        bArr[i7 + 7] = (byte) i11;
        bArr[i7 + 8] = Command.COMMAND_BLUETOOTH_NAME;
        int i12 = iArr[i3];
        bArr[i7 + 9] = (byte) (i12 >> 8);
        bArr[i7 + 10] = (byte) i12;
        bArr[i7 + 11] = 32;
        int i13 = iArr[i4];
        bArr[i7 + 12] = (byte) (i13 >> 8);
        bArr[i7 + 13] = (byte) i13;
        bArr[i7 + 14] = 58;
        int i14 = iArr[i5];
        bArr[i7 + 15] = (byte) (i14 >> 8);
        bArr[i7 + 16] = (byte) i14;
        bArr[i7 + 17] = 58;
        int i15 = iArr[i6];
        bArr[i7 + 18] = (byte) (i15 >> 8);
        bArr[i7 + 19] = (byte) i15;
        bArr[i7 + 20] = (byte) c;
        this.k = i8;
    }

    @Override // defpackage.ig2
    public final void V1(char[] cArr, int i, int i2, boolean z) {
        int i3;
        int i4;
        char c;
        boolean z2 = (this.a.k & ig2$b.EscapeNoneAscii.mask) != 0;
        int length = this.k + (cArr.length * 3) + 2;
        if (z2) {
            length += i2 * 3;
        }
        if (length >= this.u.length) {
            e2(length);
        }
        byte[] bArr = this.u;
        int i5 = this.k;
        if (z) {
            bArr[i5] = (byte) this.g;
            i5++;
        }
        int i6 = i + i2;
        int i7 = i5;
        int i8 = i;
        while (i8 < i6 && (c = cArr[i8]) != this.g && c != '\\' && c >= ' ' && c <= 127) {
            bArr[i7] = (byte) c;
            i8++;
            i7++;
        }
        if (i8 == i6) {
            if (z) {
                bArr[i7] = (byte) this.g;
                i7++;
            }
            this.k = i7;
            return;
        }
        while (i8 < i2) {
            char c2 = cArr[i8];
            if (c2 <= 127) {
                if (c2 != '\\') {
                    switch (c2) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            bArr[i7] = 92;
                            bArr[i7 + 1] = 117;
                            bArr[i7 + 2] = Command.COMMAND_ANC_GAIN;
                            bArr[i7 + 3] = Command.COMMAND_ANC_GAIN;
                            bArr[i7 + 4] = Command.COMMAND_ANC_GAIN;
                            bArr[i7 + 5] = (byte) (c2 + '0');
                            i7 += 6;
                            break;
                        case '\b':
                            bArr[i7] = 92;
                            bArr[i7 + 1] = 98;
                            break;
                        case '\t':
                            bArr[i7] = 92;
                            bArr[i7 + 1] = 116;
                            break;
                        case '\n':
                            bArr[i7] = 92;
                            bArr[i7 + 1] = 110;
                            break;
                        case 11:
                        case 14:
                        case 15:
                            bArr[i7] = 92;
                            bArr[i7 + 1] = 117;
                            bArr[i7 + 2] = Command.COMMAND_ANC_GAIN;
                            bArr[i7 + 3] = Command.COMMAND_ANC_GAIN;
                            bArr[i7 + 4] = Command.COMMAND_ANC_GAIN;
                            bArr[i7 + 5] = (byte) (c2 + 'W');
                            i7 += 6;
                            break;
                        case '\f':
                            bArr[i7] = 92;
                            bArr[i7 + 1] = 102;
                            break;
                        case '\r':
                            bArr[i7] = 92;
                            bArr[i7 + 1] = 114;
                            break;
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case JSONToken.SET /* 21 */:
                        case JSONToken.TREE_SET /* 22 */:
                        case JSONToken.UNDEFINED /* 23 */:
                        case JSONToken.SEMI /* 24 */:
                        case JSONToken.DOT /* 25 */:
                            bArr[i7] = 92;
                            bArr[i7 + 1] = 117;
                            bArr[i7 + 2] = Command.COMMAND_ANC_GAIN;
                            bArr[i7 + 3] = Command.COMMAND_ANC_GAIN;
                            bArr[i7 + 4] = Command.COMMAND_TRANSPARENCY_GAIN;
                            bArr[i7 + 5] = (byte) (c2 + ' ');
                            i7 += 6;
                            break;
                        case JSONToken.HEX /* 26 */:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                            bArr[i7] = 92;
                            bArr[i7 + 1] = 117;
                            bArr[i7 + 2] = Command.COMMAND_ANC_GAIN;
                            bArr[i7 + 3] = Command.COMMAND_ANC_GAIN;
                            bArr[i7 + 4] = Command.COMMAND_TRANSPARENCY_GAIN;
                            bArr[i7 + 5] = (byte) (c2 + 'G');
                            i7 += 6;
                            break;
                        default:
                            char c3 = this.g;
                            if (c2 != c3) {
                                bArr[i7] = (byte) c2;
                                i7++;
                            } else {
                                bArr[i7] = 92;
                                bArr[i7 + 1] = (byte) c3;
                            }
                            break;
                    }
                } else {
                    bArr[i7] = 92;
                    bArr[i7 + 1] = 92;
                }
                i7 += 2;
            } else if (z2) {
                bArr[i7] = 92;
                bArr[i7 + 1] = 117;
                char[] cArr2 = ig2.s;
                bArr[i7 + 2] = (byte) cArr2[(c2 >>> '\f') & 15];
                bArr[i7 + 3] = (byte) cArr2[(c2 >>> '\b') & 15];
                bArr[i7 + 4] = (byte) cArr2[(c2 >>> 4) & 15];
                bArr[i7 + 5] = (byte) cArr2[c2 & 15];
                i7 += 6;
            } else if (c2 >= 55296 && c2 < 57344) {
                if (c2 < 56320) {
                    if (cArr.length - i8 < 2) {
                        i4 = -1;
                    } else {
                        char c4 = cArr[i8 + 1];
                        if (c4 < 56320 || c4 >= 57344) {
                            i3 = i7 + 1;
                            bArr[i7] = Command.COMMAND_GESTURE_DISABLED;
                        } else {
                            i4 = ((c2 << '\n') + c4) - 56613888;
                        }
                    }
                    if (i4 < 0) {
                        i3 = i7 + 1;
                        bArr[i7] = Command.COMMAND_GESTURE_DISABLED;
                    } else {
                        bArr[i7] = (byte) ((i4 >> 18) | 240);
                        bArr[i7 + 1] = (byte) (((i4 >> 12) & 63) | 128);
                        bArr[i7 + 2] = (byte) ((63 & (i4 >> 6)) | 128);
                        bArr[i7 + 3] = (byte) ((i4 & 63) | 128);
                        i3 = i7 + 4;
                        i8++;
                    }
                } else {
                    i3 = i7 + 1;
                    bArr[i7] = Command.COMMAND_GESTURE_DISABLED;
                }
                i7 = i3;
            } else if (c2 > 2047) {
                bArr[i7] = (byte) (((c2 >> '\f') & 15) | 224);
                bArr[i7 + 1] = (byte) ((63 & (c2 >> 6)) | 128);
                bArr[i7 + 2] = (byte) ((c2 & '?') | 128);
                i7 += 3;
            } else {
                bArr[i7] = (byte) (((c2 >> 6) & 31) | 192);
                bArr[i7 + 1] = (byte) ((c2 & '?') | 128);
                i7 += 2;
            }
            i8++;
        }
        if (z) {
            bArr[i7] = (byte) this.g;
            i7++;
        }
        this.k = i7;
    }

    @Override // defpackage.ig2
    public final void W0(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        int i9;
        if (z) {
            i9 = i8 == 0 ? 1 : 6;
        } else {
            i9 = 0;
        }
        int i10 = this.k + 25 + i9;
        if (i10 >= this.u.length) {
            e2(i10);
        }
        byte[] bArr = this.u;
        int i11 = this.k;
        bArr[i11] = (byte) this.g;
        int iP = h52.p(bArr, i11 + 1, i);
        byte b = Command.COMMAND_BLUETOOTH_NAME;
        bArr[iP] = Command.COMMAND_BLUETOOTH_NAME;
        int[] iArr = h52.e;
        int i12 = iArr[i2];
        bArr[iP + 1] = (byte) (i12 >> 8);
        bArr[iP + 2] = (byte) i12;
        bArr[iP + 3] = Command.COMMAND_BLUETOOTH_NAME;
        int i13 = iArr[i3];
        bArr[iP + 4] = (byte) (i13 >> 8);
        bArr[iP + 5] = (byte) i13;
        bArr[iP + 6] = (byte) (z ? 84 : 32);
        int i14 = iArr[i4];
        bArr[iP + 7] = (byte) (i14 >> 8);
        bArr[iP + 8] = (byte) i14;
        bArr[iP + 9] = 58;
        int i15 = iArr[i5];
        bArr[iP + 10] = (byte) (i15 >> 8);
        bArr[iP + 11] = (byte) i15;
        bArr[iP + 12] = 58;
        int i16 = iArr[i6];
        bArr[iP + 13] = (byte) (i16 >> 8);
        bArr[iP + 14] = (byte) i16;
        int i17 = iP + 15;
        if (i7 > 0) {
            int i18 = iP + 16;
            bArr[i17] = Command.COMMAND_LED_MODE;
            int i19 = i7 / 10;
            int i20 = i19 / 10;
            if (i7 - (i19 * 10) != 0) {
                int i21 = iArr[i7];
                bArr[i18] = (byte) (i21 >> 16);
                bArr[iP + 17] = (byte) (i21 >> 8);
                bArr[iP + 18] = (byte) i21;
                i17 = iP + 19;
            } else if (i19 - (i20 * 10) != 0) {
                int i22 = iArr[i19];
                bArr[i18] = (byte) (i22 >> 8);
                bArr[iP + 17] = (byte) i22;
                i17 = iP + 18;
            } else {
                i17 = iP + 17;
                bArr[i18] = (byte) (i20 + 48);
            }
        }
        if (z) {
            int i23 = i8 / 3600;
            if (i8 == 0) {
                bArr[i17] = 90;
                i17++;
            } else {
                int iAbs = Math.abs(i23);
                if (i23 >= 0) {
                    b = Command.COMMAND_AUTO_ANSWER;
                }
                bArr[i17] = b;
                int i24 = iArr[iAbs];
                bArr[i17 + 1] = (byte) (i24 >> 8);
                bArr[i17 + 2] = (byte) i24;
                bArr[i17 + 3] = 58;
                int i25 = (i8 - (i23 * 3600)) / 60;
                if (i25 < 0) {
                    i25 = -i25;
                }
                int i26 = iArr[i25];
                bArr[i17 + 4] = (byte) (i26 >> 8);
                bArr[i17 + 5] = (byte) i26;
                i17 += 6;
            }
        }
        bArr[i17] = (byte) this.g;
        this.k = i17 + 1;
    }

    @Override // defpackage.ig2
    public final void W1(String[] strArr) {
        if (strArr == null) {
            K0();
            return;
        }
        C0();
        for (int i = 0; i < strArr.length; i++) {
            if (i != 0) {
                T0();
            }
            String str = strArr[i];
            if (str != null) {
                S1(str);
            } else if (a0(ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullStringAsEmpty.mask)) {
                S1("");
            } else {
                G1();
            }
        }
        e();
    }

    @Override // defpackage.ig2
    public final void X0(int i, int i2, int i3) {
        int i4 = this.k;
        int i5 = i4 + 13;
        if (i5 >= this.u.length) {
            e2(i5);
        }
        byte[] bArr = this.u;
        bArr[i4] = (byte) this.g;
        int iT = h52.t(bArr, i4 + 1, i, i2, i3);
        bArr[iT] = (byte) this.g;
        this.k = iT + 1;
    }

    @Override // defpackage.ig2
    public final void Y0(int i, int i2, int i3) {
        int i4 = this.k;
        int i5 = i4 + 10;
        if (i5 >= this.u.length) {
            e2(i5);
        }
        byte[] bArr = this.u;
        char c = this.g;
        bArr[i4] = (byte) c;
        if (i < 0 || i > 9999) {
            a.a("Only 4 digits numbers are supported. Provided: ", i);
            return;
        }
        int i6 = i / 1000;
        int[] iArr = h52.e;
        int i7 = iArr[i - (i6 * 1000)];
        bArr[i4 + 1] = (byte) (i6 + 48);
        bArr[i4 + 2] = (byte) (i7 >> 16);
        bArr[i4 + 3] = (byte) (i7 >> 8);
        bArr[i4 + 4] = (byte) i7;
        int i8 = iArr[i2];
        bArr[i4 + 5] = (byte) (i8 >> 8);
        bArr[i4 + 6] = (byte) i8;
        int i9 = iArr[i3];
        bArr[i4 + 7] = (byte) (i9 >> 8);
        bArr[i4 + 8] = (byte) i9;
        bArr[i4 + 9] = (byte) c;
        this.k = i5;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0092  */
    /* JADX WARN: Code duplicated, block: B:43:0x0097  */
    @Override // defpackage.ig2
    public final void Z0(BigDecimal bigDecimal, long j, DecimalFormat decimalFormat) {
        String string;
        int length;
        int iScale;
        if (bigDecimal == null) {
            H1();
            return;
        }
        if (decimalFormat != null) {
            L1(decimalFormat.format(bigDecimal));
            return;
        }
        long j2 = j | this.a.k;
        int iPrecision = bigDecimal.precision();
        boolean z = (ig2$b.WriteNonStringValueAsString.mask & j2) != 0 || ((ig2$b.BrowserCompatible.mask & j2) != 0 && iPrecision >= 16 && (bigDecimal.compareTo(ce2.p) < 0 || bigDecimal.compareTo(ce2.q) > 0));
        int i = this.k;
        int i2 = i + iPrecision + 7;
        if (i2 >= this.u.length) {
            e2(i2);
        }
        byte[] bArr = this.u;
        if (z) {
            bArr[i] = 34;
            i++;
        }
        boolean z2 = (j2 & ig2$b.WriteBigDecimalAsPlain.mask) != 0;
        if (iPrecision >= 19 || (iScale = bigDecimal.scale()) < 0) {
            if (z2) {
                string = bigDecimal.toPlainString();
            } else {
                string = bigDecimal.toString();
            }
            string.getBytes(0, string.length(), bArr, i);
            length = string.length() + i;
        } else {
            long j3 = md2.i;
            if (j3 != -1) {
                long j4 = md2.a.getLong(bigDecimal, j3);
                if (j4 == Long.MIN_VALUE || z2) {
                    if (z2) {
                        string = bigDecimal.toPlainString();
                    } else {
                        string = bigDecimal.toString();
                    }
                    string.getBytes(0, string.length(), bArr, i);
                    length = string.length() + i;
                } else {
                    length = h52.n(bArr, i, j4, iScale);
                }
            } else {
                if (z2) {
                    string = bigDecimal.toPlainString();
                } else {
                    string = bigDecimal.toString();
                }
                string.getBytes(0, string.length(), bArr, i);
                length = string.length() + i;
            }
        }
        if (z) {
            bArr[length] = 34;
            length++;
        }
        this.k = length;
    }

    @Override // defpackage.ig2
    public final void Z1(int i, int i2, int i3) {
        int i4 = this.k;
        int i5 = i4 + 10;
        if (i5 >= this.u.length) {
            e2(i5);
        }
        byte[] bArr = this.u;
        char c = this.g;
        bArr[i4] = (byte) c;
        int[] iArr = h52.e;
        int i6 = iArr[i];
        bArr[i4 + 1] = (byte) (i6 >> 8);
        bArr[i4 + 2] = (byte) i6;
        bArr[i4 + 3] = 58;
        int i7 = iArr[i2];
        bArr[i4 + 4] = (byte) (i7 >> 8);
        bArr[i4 + 5] = (byte) i7;
        bArr[i4 + 6] = 58;
        int i8 = iArr[i3];
        bArr[i4 + 7] = (byte) (i8 >> 8);
        bArr[i4 + 8] = (byte) i8;
        bArr[i4 + 9] = (byte) c;
        this.k = i5;
    }

    @Override // defpackage.ig2
    public final void a1(double d) {
        boolean z = (this.a.k & ig2$b.WriteNonStringValueAsString.mask) != 0;
        int i = this.k;
        int i2 = i + 26;
        if (i2 >= this.u.length) {
            e2(i2);
        }
        byte[] bArr = this.u;
        if (z) {
            bArr[i] = 34;
            i++;
        }
        int iB = i + d31.b(d, bArr, i, true);
        if (z) {
            bArr[iB] = 34;
            iB++;
        }
        this.k = iB;
    }

    @Override // defpackage.ig2
    public final void c1(double[] dArr) {
        if (dArr == null) {
            G1();
            return;
        }
        boolean z = (this.a.k & ig2$b.WriteNonStringValueAsString.mask) != 0;
        int i = this.k;
        int length = (dArr.length * 27) + i + 1;
        if (length >= this.u.length) {
            e2(length);
        }
        byte[] bArr = this.u;
        int iB = i + 1;
        bArr[i] = 91;
        for (int i2 = 0; i2 < dArr.length; i2++) {
            if (i2 != 0) {
                bArr[iB] = Command.COMMAND_ANC_MODE;
                iB++;
            }
            if (z) {
                bArr[iB] = 34;
                iB++;
            }
            iB += d31.b(dArr[i2], bArr, iB, true);
            if (z) {
                bArr[iB] = 34;
                iB++;
            }
        }
        bArr[iB] = 93;
        this.k = iB + 1;
    }

    @Override // defpackage.ig2
    public final void c2(UUID uuid) {
        if (uuid == null) {
            G1();
            return;
        }
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        int i = this.k + 38;
        if (i >= this.u.length) {
            e2(i);
        }
        char[] cArr = ce2.L;
        byte[] bArr = this.u;
        int i2 = this.k;
        bArr[i2] = 34;
        char c = cArr[((int) (mostSignificantBits >> 56)) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA];
        char c2 = cArr[((int) (mostSignificantBits >> 48)) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA];
        char c3 = cArr[((int) (mostSignificantBits >> 40)) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA];
        char c4 = cArr[((int) (mostSignificantBits >> 32)) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA];
        int i3 = (int) mostSignificantBits;
        char c5 = cArr[(i3 >> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA];
        char c6 = cArr[(i3 >> 16) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA];
        char c7 = cArr[(i3 >> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA];
        char c8 = cArr[i3 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA];
        char c9 = cArr[((int) (leastSignificantBits >> 56)) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA];
        char c10 = cArr[((int) (leastSignificantBits >> 48)) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA];
        char c11 = cArr[((int) (leastSignificantBits >> 40)) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA];
        char c12 = cArr[((int) (leastSignificantBits >> 32)) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA];
        int i4 = (int) leastSignificantBits;
        char c13 = cArr[(i4 >> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA];
        char c14 = cArr[(i4 >> 16) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA];
        char c15 = cArr[(i4 >> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA];
        char c16 = cArr[i4 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA];
        bArr[i2 + 1] = (byte) (c >> '\b');
        bArr[i2 + 2] = (byte) c;
        bArr[i2 + 3] = (byte) (c2 >> '\b');
        bArr[i2 + 4] = (byte) c2;
        bArr[i2 + 5] = (byte) (c3 >> '\b');
        bArr[i2 + 6] = (byte) c3;
        bArr[i2 + 7] = (byte) (c4 >> '\b');
        bArr[i2 + 8] = (byte) c4;
        bArr[i2 + 9] = Command.COMMAND_BLUETOOTH_NAME;
        bArr[i2 + 10] = (byte) (c5 >> '\b');
        bArr[i2 + 11] = (byte) c5;
        bArr[i2 + 12] = (byte) (c6 >> '\b');
        bArr[i2 + 13] = (byte) c6;
        bArr[i2 + 14] = Command.COMMAND_BLUETOOTH_NAME;
        bArr[i2 + 15] = (byte) (c7 >> '\b');
        bArr[i2 + 16] = (byte) c7;
        bArr[i2 + 17] = (byte) (c8 >> '\b');
        bArr[i2 + 18] = (byte) c8;
        bArr[i2 + 19] = Command.COMMAND_BLUETOOTH_NAME;
        bArr[i2 + 20] = (byte) (c9 >> '\b');
        bArr[i2 + 21] = (byte) c9;
        bArr[i2 + 22] = (byte) (c10 >> '\b');
        bArr[i2 + 23] = (byte) c10;
        bArr[i2 + 24] = Command.COMMAND_BLUETOOTH_NAME;
        bArr[i2 + 25] = (byte) (c11 >> '\b');
        bArr[i2 + 26] = (byte) c11;
        bArr[i2 + 27] = (byte) (c12 >> '\b');
        bArr[i2 + 28] = (byte) c12;
        bArr[i2 + 29] = (byte) (c13 >> '\b');
        bArr[i2 + 30] = (byte) c13;
        bArr[i2 + 31] = (byte) (c14 >> '\b');
        bArr[i2 + 32] = (byte) c14;
        bArr[i2 + 33] = (byte) (c15 >> '\b');
        bArr[i2 + 34] = (byte) c15;
        bArr[i2 + 35] = (byte) (c16 >> '\b');
        bArr[i2 + 36] = (byte) c16;
        bArr[i2 + 37] = 34;
        this.k = i2 + 38;
    }

    @Override // defpackage.ig2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        byte[] bArr = this.u;
        if (bArr.length > 1048576) {
            return;
        }
        ce2.A.lazySet(this.t, bArr);
    }

    @Override // defpackage.ig2
    public final void d2(ZonedDateTime zonedDateTime) {
        char cCharAt;
        int i;
        int i2;
        if (zonedDateTime == null) {
            G1();
            return;
        }
        ZoneId zone = zonedDateTime.getZone();
        String id = zone.getId();
        int length = id.length();
        if (ZoneOffset.UTC == zone || (length <= 3 && ("UTC".equals(id) || "Z".equals(id)))) {
            id = "Z";
            cCharAt = 0;
            i = 1;
        } else {
            if (length != 0) {
                cCharAt = id.charAt(0);
                if (cCharAt == '+' || cCharAt == '-') {
                    i = length;
                }
            } else {
                cCharAt = 0;
            }
            i = length + 2;
        }
        int i3 = this.k;
        int i4 = i3 + i + 38;
        if (i4 >= this.u.length) {
            e2(i4);
        }
        byte[] bArr = this.u;
        int i5 = i3 + 1;
        bArr[i3] = (byte) this.g;
        LocalDate localDate = zonedDateTime.toLocalDate();
        int iT = h52.t(bArr, i5, localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth());
        bArr[iT] = 84;
        int iV = h52.v(bArr, iT + 1, zonedDateTime.toLocalTime());
        if (i == 1) {
            i2 = iV + 1;
            bArr[iV] = 90;
        } else if (cCharAt == '+' || cCharAt == '-') {
            id.getBytes(0, length, bArr, iV);
            i2 = iV + length;
        } else {
            int i6 = iV + 1;
            bArr[iV] = 91;
            id.getBytes(0, length, bArr, i6);
            int i7 = i6 + length;
            bArr[i7] = 93;
            i2 = i7 + 1;
        }
        bArr[i2] = (byte) this.g;
        this.k = i2 + 1;
    }

    @Override // defpackage.ig2
    public final void e() {
        this.j--;
        int i = this.k;
        int i2 = (this.p ? this.q + 2 : 1) + i;
        if (i2 >= this.u.length) {
            e2(i2);
        }
        byte[] bArr = this.u;
        if (this.p) {
            this.q--;
            bArr[i] = 10;
            i++;
            int i3 = 0;
            while (i3 < this.q) {
                bArr[i] = 9;
                i3++;
                i++;
            }
        }
        bArr[i] = 93;
        this.k = i + 1;
        this.i = false;
    }

    public final void e2(int i) {
        byte[] bArr = this.u;
        if (i >= bArr.length) {
            int length = bArr.length;
            int i2 = length + (length >> 1);
            if (i2 - i >= 0) {
                i = i2;
            }
            if (i - this.h > 0) {
                throw new OutOfMemoryError();
            }
            this.u = Arrays.copyOf(bArr, i);
        }
    }

    @Override // defpackage.ig2
    public final void f1(float f) {
        boolean z = (this.a.k & ig2$b.WriteNonStringValueAsString.mask) != 0;
        int i = this.k;
        int i2 = i + 17;
        if (i2 >= this.u.length) {
            e2(i2);
        }
        if (z) {
            this.u[i] = 34;
            i++;
        }
        int iD = i + d31.d(f, this.u, i, true);
        if (z) {
            this.u[iD] = 34;
            iD++;
        }
        this.k = iD;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x004e. Please report as an issue. */
    public final void f2(byte[] bArr) {
        int i;
        int length = this.k + (bArr.length * 4) + 2;
        if (length >= this.u.length) {
            e2(length);
        }
        boolean z = (this.a.k & ig2$b.BrowserSecure.mask) != 0;
        byte[] bArr2 = this.u;
        int i2 = this.k;
        int i3 = i2 + 1;
        bArr2[i2] = (byte) this.g;
        for (byte b : bArr) {
            if (b != 40 && b != 41 && b != 60 && b != 62) {
                if (b != 92) {
                    switch (b) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            bArr2[i3] = 92;
                            bArr2[i3 + 1] = 117;
                            bArr2[i3 + 2] = Command.COMMAND_ANC_GAIN;
                            bArr2[i3 + 3] = Command.COMMAND_ANC_GAIN;
                            bArr2[i3 + 4] = Command.COMMAND_ANC_GAIN;
                            bArr2[i3 + 5] = (byte) (b + Command.COMMAND_ANC_GAIN);
                            i3 += 6;
                            break;
                        case 8:
                            bArr2[i3] = 92;
                            bArr2[i3 + 1] = 98;
                            break;
                        case 9:
                            bArr2[i3] = 92;
                            bArr2[i3 + 1] = 116;
                            break;
                        case 10:
                            bArr2[i3] = 92;
                            bArr2[i3 + 1] = 110;
                            break;
                        case 11:
                        case 14:
                        case 15:
                            bArr2[i3] = 92;
                            bArr2[i3 + 1] = 117;
                            bArr2[i3 + 2] = Command.COMMAND_ANC_GAIN;
                            bArr2[i3 + 3] = Command.COMMAND_ANC_GAIN;
                            bArr2[i3 + 4] = Command.COMMAND_ANC_GAIN;
                            bArr2[i3 + 5] = (byte) (b + 87);
                            i3 += 6;
                            break;
                        case 12:
                            bArr2[i3] = 92;
                            bArr2[i3 + 1] = 102;
                            break;
                        case 13:
                            bArr2[i3] = 92;
                            bArr2[i3 + 1] = 114;
                            break;
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case JSONToken.SET /* 21 */:
                        case JSONToken.TREE_SET /* 22 */:
                        case JSONToken.UNDEFINED /* 23 */:
                        case JSONToken.SEMI /* 24 */:
                        case JSONToken.DOT /* 25 */:
                            bArr2[i3] = 92;
                            bArr2[i3 + 1] = 117;
                            bArr2[i3 + 2] = Command.COMMAND_ANC_GAIN;
                            bArr2[i3 + 3] = Command.COMMAND_ANC_GAIN;
                            bArr2[i3 + 4] = Command.COMMAND_TRANSPARENCY_GAIN;
                            bArr2[i3 + 5] = (byte) (b + 32);
                            i3 += 6;
                            break;
                        case JSONToken.HEX /* 26 */:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                            bArr2[i3] = 92;
                            bArr2[i3 + 1] = 117;
                            bArr2[i3 + 2] = Command.COMMAND_ANC_GAIN;
                            bArr2[i3 + 3] = Command.COMMAND_ANC_GAIN;
                            bArr2[i3 + 4] = Command.COMMAND_TRANSPARENCY_GAIN;
                            bArr2[i3 + 5] = (byte) (b + 71);
                            i3 += 6;
                            break;
                        default:
                            byte b2 = this.g;
                            if (b == b2) {
                                bArr2[i3] = 92;
                                bArr2[i3 + 1] = b2;
                            } else if (b < 0) {
                                bArr2[i3] = (byte) (((b & Command.INFO_MAX_PACKET_SIZE) >> 6) | 192);
                                bArr2[i3 + 1] = (byte) ((b & Command.COMMAND_GESTURE_DISABLED) | 128);
                            } else {
                                i = i3 + 1;
                                bArr2[i3] = b;
                                i3 = i;
                            }
                            break;
                    }
                } else {
                    bArr2[i3] = 92;
                    bArr2[i3 + 1] = 92;
                }
                i3 += 2;
            } else if (z) {
                bArr2[i3] = 92;
                bArr2[i3 + 1] = 117;
                bArr2[i3 + 2] = Command.COMMAND_ANC_GAIN;
                bArr2[i3 + 3] = Command.COMMAND_ANC_GAIN;
                char[] cArr = ig2.s;
                bArr2[i3 + 4] = (byte) cArr[(b >>> 4) & 15];
                bArr2[i3 + 5] = (byte) cArr[b & 15];
                i3 += 6;
            } else {
                i = i3 + 1;
                bArr2[i3] = b;
                i3 = i;
            }
        }
        bArr2[i3] = (byte) this.g;
        this.k = i3 + 1;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:19:0x0037. Please report as an issue. */
    public final void g2(char[] cArr, int i, boolean z, boolean z2, int i2) {
        int i3;
        int i4;
        int i5;
        int length = this.k + ((cArr.length - i2) * 6) + 2;
        if (length >= this.u.length) {
            e2(length);
        }
        byte[] bArr = this.u;
        int i6 = this.k;
        while (i2 < i) {
            char c = cArr[i2];
            if (c <= 127) {
                if (c != '(' && c != ')' && c != '<' && c != '>') {
                    if (c != '\\') {
                        switch (c) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                                bArr[i6] = 92;
                                bArr[i6 + 1] = 117;
                                bArr[i6 + 2] = Command.COMMAND_ANC_GAIN;
                                bArr[i6 + 3] = Command.COMMAND_ANC_GAIN;
                                bArr[i6 + 4] = Command.COMMAND_ANC_GAIN;
                                bArr[i6 + 5] = (byte) (c + '0');
                                i6 += 6;
                                break;
                            case '\b':
                                bArr[i6] = 92;
                                bArr[i6 + 1] = 98;
                                break;
                            case '\t':
                                bArr[i6] = 92;
                                bArr[i6 + 1] = 116;
                                break;
                            case '\n':
                                bArr[i6] = 92;
                                bArr[i6 + 1] = 110;
                                break;
                            case 11:
                            case 14:
                            case 15:
                                bArr[i6] = 92;
                                bArr[i6 + 1] = 117;
                                bArr[i6 + 2] = Command.COMMAND_ANC_GAIN;
                                bArr[i6 + 3] = Command.COMMAND_ANC_GAIN;
                                bArr[i6 + 4] = Command.COMMAND_ANC_GAIN;
                                bArr[i6 + 5] = (byte) (c + 'W');
                                i6 += 6;
                                break;
                            case '\f':
                                bArr[i6] = 92;
                                bArr[i6 + 1] = 102;
                                break;
                            case '\r':
                                bArr[i6] = 92;
                                bArr[i6 + 1] = 114;
                                break;
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case JSONToken.SET /* 21 */:
                            case JSONToken.TREE_SET /* 22 */:
                            case JSONToken.UNDEFINED /* 23 */:
                            case JSONToken.SEMI /* 24 */:
                            case JSONToken.DOT /* 25 */:
                                bArr[i6] = 92;
                                bArr[i6 + 1] = 117;
                                bArr[i6 + 2] = Command.COMMAND_ANC_GAIN;
                                bArr[i6 + 3] = Command.COMMAND_ANC_GAIN;
                                bArr[i6 + 4] = Command.COMMAND_TRANSPARENCY_GAIN;
                                bArr[i6 + 5] = (byte) (c + ' ');
                                i6 += 6;
                                break;
                            case JSONToken.HEX /* 26 */:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                                bArr[i6] = 92;
                                bArr[i6 + 1] = 117;
                                bArr[i6 + 2] = Command.COMMAND_ANC_GAIN;
                                bArr[i6 + 3] = Command.COMMAND_ANC_GAIN;
                                bArr[i6 + 4] = Command.COMMAND_TRANSPARENCY_GAIN;
                                bArr[i6 + 5] = (byte) (c + 'G');
                                i6 += 6;
                                break;
                            default:
                                char c2 = this.g;
                                if (c != c2) {
                                    i5 = i6 + 1;
                                    bArr[i6] = (byte) c;
                                    i6 = i5;
                                } else {
                                    bArr[i6] = 92;
                                    bArr[i6 + 1] = (byte) c2;
                                }
                                break;
                        }
                    } else {
                        bArr[i6] = 92;
                        bArr[i6 + 1] = 92;
                    }
                    i6 += 2;
                } else if (z) {
                    bArr[i6] = 92;
                    bArr[i6 + 1] = 117;
                    bArr[i6 + 2] = Command.COMMAND_ANC_GAIN;
                    bArr[i6 + 3] = Command.COMMAND_ANC_GAIN;
                    char[] cArr2 = ig2.s;
                    bArr[i6 + 4] = (byte) cArr2[(c >>> 4) & 15];
                    bArr[i6 + 5] = (byte) cArr2[c & 15];
                    i6 += 6;
                } else {
                    i5 = i6 + 1;
                    bArr[i6] = (byte) c;
                    i6 = i5;
                }
            } else if (z2) {
                bArr[i6] = 92;
                bArr[i6 + 1] = 117;
                char[] cArr3 = ig2.s;
                bArr[i6 + 2] = (byte) cArr3[(c >>> '\f') & 15];
                bArr[i6 + 3] = (byte) cArr3[(c >>> '\b') & 15];
                bArr[i6 + 4] = (byte) cArr3[(c >>> 4) & 15];
                bArr[i6 + 5] = (byte) cArr3[c & 15];
                i6 += 6;
            } else if (c >= 55296 && c < 57344) {
                if (c < 56320) {
                    if (cArr.length - i2 < 2) {
                        i4 = -1;
                    } else {
                        char c3 = cArr[i2 + 1];
                        if (c3 < 56320 || c3 >= 57344) {
                            i3 = i6 + 1;
                            bArr[i6] = Command.COMMAND_GESTURE_DISABLED;
                        } else {
                            i4 = ((c << '\n') + c3) - 56613888;
                        }
                    }
                    if (i4 < 0) {
                        i3 = i6 + 1;
                        bArr[i6] = Command.COMMAND_GESTURE_DISABLED;
                    } else {
                        bArr[i6] = (byte) ((i4 >> 18) | 240);
                        bArr[i6 + 1] = (byte) (((i4 >> 12) & 63) | 128);
                        bArr[i6 + 2] = (byte) ((63 & (i4 >> 6)) | 128);
                        bArr[i6 + 3] = (byte) ((i4 & 63) | 128);
                        i3 = i6 + 4;
                        i2++;
                    }
                } else {
                    i3 = i6 + 1;
                    bArr[i6] = Command.COMMAND_GESTURE_DISABLED;
                }
                i6 = i3;
            } else if (c > 2047) {
                bArr[i6] = (byte) (((c >> '\f') & 15) | 224);
                bArr[i6 + 1] = (byte) ((63 & (c >> 6)) | 128);
                bArr[i6 + 2] = (byte) ((c & '?') | 128);
                i6 += 3;
            } else {
                bArr[i6] = (byte) (((c >> 6) & 31) | 192);
                bArr[i6 + 1] = (byte) ((c & '?') | 128);
                i6 += 2;
            }
            i2++;
        }
        this.k = i6;
    }

    @Override // defpackage.ig2
    public final void h1(float[] fArr) {
        if (fArr == null) {
            K0();
            return;
        }
        boolean z = (this.a.k & ig2$b.WriteNonStringValueAsString.mask) != 0;
        int i = this.k;
        int length = (fArr.length * (z ? 16 : 18)) + i + 1;
        if (length >= this.u.length) {
            e2(length);
        }
        byte[] bArr = this.u;
        int iD = i + 1;
        bArr[i] = 91;
        for (int i2 = 0; i2 < fArr.length; i2++) {
            if (i2 != 0) {
                bArr[iD] = Command.COMMAND_ANC_MODE;
                iD++;
            }
            if (z) {
                bArr[iD] = 34;
                iD++;
            }
            iD += d31.d(fArr[i2], bArr, iD, true);
            if (z) {
                bArr[iD] = 34;
                iD++;
            }
        }
        bArr[iD] = 93;
        this.k = iD + 1;
    }

    public void h2(byte[] bArr) {
        boolean z;
        if (bArr == null) {
            X1();
            return;
        }
        boolean z2 = (this.a.k & ig2$b.BrowserSecure.mask) != 0;
        byte b = (byte) this.g;
        int i = 0;
        while (true) {
            if (i >= bArr.length) {
                z = false;
                break;
            }
            byte b2 = bArr[i];
            if (b2 == b || b2 == 92 || b2 < 32 || (z2 && (b2 == 60 || b2 == 62 || b2 == 40 || b2 == 41))) {
                z = true;
                break;
            }
            i++;
        }
        int i2 = this.k;
        if (z) {
            f2(bArr);
            return;
        }
        int length = bArr.length + i2 + 2;
        if (length >= this.u.length) {
            e2(length);
        }
        byte[] bArr2 = this.u;
        bArr2[i2] = b;
        System.arraycopy(bArr, 0, bArr2, i2 + 1, bArr.length);
        int length2 = i2 + bArr.length + 1;
        bArr2[length2] = b;
        this.k = length2 + 1;
    }

    @Override // defpackage.ig2
    public final void i() {
        this.j--;
        int i = this.k;
        int i2 = (this.p ? this.q + 2 : 1) + i;
        if (i2 >= this.u.length) {
            e2(i2);
        }
        byte[] bArr = this.u;
        if (this.p) {
            this.q--;
            bArr[i] = 10;
            i++;
            int i3 = 0;
            while (i3 < this.q) {
                bArr[i] = 9;
                i3++;
                i++;
            }
        }
        bArr[i] = 125;
        this.k = i + 1;
        this.i = false;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x0051. Please report as an issue. */
    public final void i2(byte[] bArr) {
        int i;
        int i2;
        if (bArr == null) {
            X1();
            return;
        }
        int i3 = 0;
        boolean z = (this.a.k & ig2$b.EscapeNoneAscii.mask) != 0;
        int i4 = this.k;
        int length = (bArr.length * 4) + i4 + 2;
        if (z) {
            length += bArr.length * 2;
        }
        if (length >= this.u.length) {
            e2(length);
        }
        byte[] bArr2 = this.u;
        int i5 = i4 + 1;
        bArr2[i4] = (byte) this.g;
        while (i3 < bArr.length) {
            byte b = bArr[i3];
            byte b2 = bArr[i3 + 1];
            int i6 = i3 + 2;
            if (b2 != 0 || b < 0) {
                char c = (char) ((b & Command.INFO_MAX_PACKET_SIZE) | ((b2 & Command.INFO_MAX_PACKET_SIZE) << 8));
                if (c < 2048) {
                    bArr2[i5] = (byte) ((c >> 6) | 192);
                    bArr2[i5 + 1] = (byte) ((c & '?') | 128);
                    i5 += 2;
                } else if (z) {
                    bArr2[i5] = 92;
                    bArr2[i5 + 1] = 117;
                    char[] cArr = ig2.s;
                    bArr2[i5 + 2] = (byte) cArr[(c >>> '\f') & 15];
                    bArr2[i5 + 3] = (byte) cArr[(c >>> '\b') & 15];
                    bArr2[i5 + 4] = (byte) cArr[(c >>> 4) & 15];
                    bArr2[i5 + 5] = (byte) cArr[c & 15];
                    i5 += 6;
                } else if (c < 55296 || c >= 57344) {
                    bArr2[i5] = (byte) ((c >> '\f') | 224);
                    bArr2[i5 + 1] = (byte) (((c >> 6) & 63) | 128);
                    bArr2[i5 + 2] = (byte) ((c & '?') | 128);
                    i5 += 3;
                } else {
                    int i7 = i3 + 1;
                    if (c < 56320) {
                        if (bArr.length - i7 < 2) {
                            i2 = -1;
                        } else {
                            char c2 = (char) ((bArr[i3 + 2] & Command.INFO_MAX_PACKET_SIZE) | ((bArr[i3 + 3] & Command.INFO_MAX_PACKET_SIZE) << 8));
                            if (c2 < 56320 || c2 >= 57344) {
                                i = i5 + 1;
                                bArr2[i5] = Command.COMMAND_GESTURE_DISABLED;
                            } else {
                                i6 = i3 + 4;
                                i2 = ((c << '\n') + c2) - 56613888;
                            }
                        }
                        if (i2 < 0) {
                            i = i5 + 1;
                            bArr2[i5] = Command.COMMAND_GESTURE_DISABLED;
                        } else {
                            bArr2[i5] = (byte) ((i2 >> 18) | 240);
                            bArr2[i5 + 1] = (byte) (((i2 >> 12) & 63) | 128);
                            bArr2[i5 + 2] = (byte) (((i2 >> 6) & 63) | 128);
                            bArr2[i5 + 3] = (byte) ((i2 & 63) | 128);
                            i = i5 + 4;
                        }
                    } else {
                        i = i5 + 1;
                        bArr2[i5] = Command.COMMAND_GESTURE_DISABLED;
                    }
                    i5 = i;
                }
            } else {
                if (b != 92) {
                    switch (b) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            bArr2[i5] = 92;
                            bArr2[i5 + 1] = 117;
                            bArr2[i5 + 2] = Command.COMMAND_ANC_GAIN;
                            bArr2[i5 + 3] = Command.COMMAND_ANC_GAIN;
                            bArr2[i5 + 4] = Command.COMMAND_ANC_GAIN;
                            bArr2[i5 + 5] = (byte) (b + Command.COMMAND_ANC_GAIN);
                            i5 += 6;
                            break;
                        case 8:
                            bArr2[i5] = 92;
                            bArr2[i5 + 1] = 98;
                            break;
                        case 9:
                            bArr2[i5] = 92;
                            bArr2[i5 + 1] = 116;
                            break;
                        case 10:
                            bArr2[i5] = 92;
                            bArr2[i5 + 1] = 110;
                            break;
                        case 11:
                        case 14:
                        case 15:
                            bArr2[i5] = 92;
                            bArr2[i5 + 1] = 117;
                            bArr2[i5 + 2] = Command.COMMAND_ANC_GAIN;
                            bArr2[i5 + 3] = Command.COMMAND_ANC_GAIN;
                            bArr2[i5 + 4] = Command.COMMAND_ANC_GAIN;
                            bArr2[i5 + 5] = (byte) (b + 87);
                            i5 += 6;
                            break;
                        case 12:
                            bArr2[i5] = 92;
                            bArr2[i5 + 1] = 102;
                            break;
                        case 13:
                            bArr2[i5] = 92;
                            bArr2[i5 + 1] = 114;
                            break;
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case JSONToken.SET /* 21 */:
                        case JSONToken.TREE_SET /* 22 */:
                        case JSONToken.UNDEFINED /* 23 */:
                        case JSONToken.SEMI /* 24 */:
                        case JSONToken.DOT /* 25 */:
                            bArr2[i5] = 92;
                            bArr2[i5 + 1] = 117;
                            bArr2[i5 + 2] = Command.COMMAND_ANC_GAIN;
                            bArr2[i5 + 3] = Command.COMMAND_ANC_GAIN;
                            bArr2[i5 + 4] = Command.COMMAND_TRANSPARENCY_GAIN;
                            bArr2[i5 + 5] = (byte) (b + 32);
                            i5 += 6;
                            break;
                        case JSONToken.HEX /* 26 */:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                            bArr2[i5] = 92;
                            bArr2[i5 + 1] = 117;
                            bArr2[i5 + 2] = Command.COMMAND_ANC_GAIN;
                            bArr2[i5 + 3] = Command.COMMAND_ANC_GAIN;
                            bArr2[i5 + 4] = Command.COMMAND_TRANSPARENCY_GAIN;
                            bArr2[i5 + 5] = (byte) (b + 71);
                            i5 += 6;
                            break;
                        default:
                            byte b3 = this.g;
                            if (b != b3) {
                                i = i5 + 1;
                                bArr2[i5] = b;
                                i5 = i;
                            } else {
                                bArr2[i5] = 92;
                                bArr2[i5 + 1] = b3;
                            }
                            break;
                    }
                } else {
                    bArr2[i5] = 92;
                    bArr2[i5 + 1] = 92;
                }
                i5 += 2;
            }
            i3 = i6;
        }
        bArr2[i5] = (byte) this.g;
        this.k = i5 + 1;
    }

    @Override // defpackage.ig2
    public final int j(OutputStream outputStream, Charset charset) throws IOException {
        if (charset != null && charset != StandardCharsets.UTF_8) {
            he2.a("UnsupportedOperation");
            return 0;
        }
        int i = this.k;
        if (i == 0) {
            return 0;
        }
        outputStream.write(this.u, 0, i);
        this.k = 0;
        return i;
    }

    @Override // defpackage.ig2
    public final void j1(byte[] bArr) {
        if (bArr == null) {
            G1();
            return;
        }
        int length = (bArr.length * 2) + 3;
        int i = this.k;
        e2(length + i + 2);
        byte[] bArr2 = this.u;
        bArr2[i] = 120;
        bArr2[i + 1] = Command.COMMAND_DEVICE_INFO;
        int i2 = i + 2;
        for (byte b : bArr) {
            int i3 = (b & Command.INFO_MAX_PACKET_SIZE) >> 4;
            int i4 = b & 15;
            int i5 = 55;
            bArr2[i2] = (byte) (i3 + (i3 < 10 ? 48 : 55));
            int i6 = i2 + 1;
            if (i4 < 10) {
                i5 = 48;
            }
            bArr2[i6] = (byte) (i4 + i5);
            i2 += 2;
        }
        bArr2[i2] = Command.COMMAND_DEVICE_INFO;
        this.k = i2 + 1;
    }

    @Override // defpackage.ig2
    public final byte[] l() {
        return Arrays.copyOf(this.u, this.k);
    }

    @Override // defpackage.ig2
    public final void l1(short s) {
        boolean z = (this.a.k & ig2$b.WriteNonStringValueAsString.mask) != 0;
        int i = this.k;
        int i2 = i + 7;
        if (i2 >= this.u.length) {
            e2(i2);
        }
        byte[] bArr = this.u;
        if (z) {
            bArr[i] = (byte) this.g;
            i++;
        }
        int iP = h52.p(bArr, i, s);
        if (z) {
            bArr[iP] = (byte) this.g;
            iP++;
        }
        this.k = iP;
    }

    @Override // defpackage.ig2
    public final void m1(int i) {
        boolean z = (this.a.k & ig2$b.WriteNonStringValueAsString.mask) != 0;
        int i2 = this.k;
        int i3 = i2 + 13;
        if (i3 >= this.u.length) {
            e2(i3);
        }
        byte[] bArr = this.u;
        if (z) {
            bArr[i2] = (byte) this.g;
            i2++;
        }
        int iP = h52.p(bArr, i2, i);
        if (z) {
            bArr[iP] = (byte) this.g;
            iP++;
        }
        this.k = iP;
    }

    @Override // defpackage.ig2
    public final void o1(Integer num) {
        if (num == null) {
            H1();
        } else {
            m1(num.intValue());
        }
    }

    @Override // defpackage.ig2
    public final void p1(int[] iArr) {
        if (iArr == null) {
            G1();
            return;
        }
        boolean z = (this.a.k & ig2$b.WriteNonStringValueAsString.mask) != 0;
        int i = this.k;
        int length = (iArr.length * 13) + i + 2;
        if (length >= this.u.length) {
            e2(length);
        }
        byte[] bArr = this.u;
        int i2 = i + 1;
        bArr[i] = 91;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            if (i3 != 0) {
                bArr[i2] = Command.COMMAND_ANC_MODE;
                i2++;
            }
            if (z) {
                bArr[i2] = (byte) this.g;
                i2++;
            }
            int iP = h52.p(bArr, i2, iArr[i3]);
            if (z) {
                i2 = iP + 1;
                bArr[iP] = (byte) this.g;
            } else {
                i2 = iP;
            }
        }
        bArr[i2] = 93;
        this.k = i2 + 1;
    }

    @Override // defpackage.ig2
    public final void q1(long j) {
        int i;
        long j2 = this.a.k;
        boolean z = ((ig2$b.WriteNonStringValueAsString.mask | ig2$b.WriteLongAsString.mask) & j2) != 0 || ((ig2$b.BrowserCompatible.mask & j2) != 0 && (j > 9007199254740991L || j < -9007199254740991L));
        int i2 = this.k;
        int i3 = i2 + 23;
        if (i3 >= this.u.length) {
            e2(i3);
        }
        byte[] bArr = this.u;
        if (z) {
            bArr[i2] = (byte) this.g;
            i2++;
        }
        int iR = h52.r(bArr, i2, j);
        if (!z) {
            if ((ig2$b.WriteClassName.mask & j2) != 0 && (j2 & ig2$b.NotWriteNumberClassName.mask) == 0 && j >= -2147483648L && j <= 2147483647L) {
                i = iR + 1;
                bArr[iR] = 76;
            }
            this.k = iR;
        }
        i = iR + 1;
        bArr[iR] = (byte) this.g;
        iR = i;
        this.k = iR;
    }

    @Override // defpackage.ig2
    public final void r1(Long l) {
        if (l == null) {
            H1();
        } else {
            q1(l.longValue());
        }
    }

    @Override // defpackage.ig2
    public final void s1(long[] jArr) {
        if (jArr == null) {
            G1();
            return;
        }
        long j = this.a.k;
        boolean z = (ig2$b.BrowserCompatible.mask & j) != 0;
        boolean z2 = (j & (ig2$b.WriteNonStringValueAsString.mask | ig2$b.WriteLongAsString.mask)) != 0;
        int i = this.k;
        int length = i + 2 + (jArr.length * 23);
        if (length >= this.u.length) {
            e2(length);
        }
        byte[] bArr = this.u;
        int iR = i + 1;
        bArr[i] = 91;
        for (int i2 = 0; i2 < jArr.length; i2++) {
            if (i2 != 0) {
                bArr[iR] = Command.COMMAND_ANC_MODE;
                iR++;
            }
            long j2 = jArr[i2];
            boolean z3 = z2 || (z && j2 <= 9007199254740991L && j2 >= -9007199254740991L);
            if (z3) {
                bArr[iR] = (byte) this.g;
                iR++;
            }
            iR = h52.r(bArr, iR, j2);
            if (z3) {
                bArr[iR] = (byte) this.g;
                iR++;
            }
        }
        bArr[iR] = 93;
        this.k = iR + 1;
    }

    @Override // defpackage.ig2
    public final void t1(byte b) {
        boolean z = (this.a.k & ig2$b.WriteNonStringValueAsString.mask) != 0;
        int i = this.k;
        int i2 = i + 5;
        if (i2 >= this.u.length) {
            e2(i2);
        }
        byte[] bArr = this.u;
        if (z) {
            bArr[i] = (byte) this.g;
            i++;
        }
        int iP = h52.p(bArr, i, b);
        if (z) {
            bArr[iP] = (byte) this.g;
            iP++;
        }
        this.k = iP;
    }

    public final String toString() {
        return new String(this.u, 0, this.k, StandardCharsets.UTF_8);
    }

    @Override // defpackage.ig2
    public final void u1(LocalDate localDate) {
        if (localDate == null) {
            G1();
            return;
        }
        ig2$a ig2_a = this.a;
        if (ig2_a.c == null || !w1(localDate, ig2_a)) {
            int i = this.k;
            int i2 = i + 18;
            if (i2 >= this.u.length) {
                e2(i2);
            }
            byte[] bArr = this.u;
            bArr[i] = (byte) this.g;
            int iT = h52.t(bArr, i + 1, localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth());
            bArr[iT] = (byte) this.g;
            this.k = iT + 1;
        }
    }

    @Override // defpackage.ig2
    public final void v1(LocalDateTime localDateTime) {
        int i = this.k;
        int i2 = i + 38;
        if (i2 >= this.u.length) {
            e2(i2);
        }
        byte[] bArr = this.u;
        int i3 = i + 1;
        bArr[i] = (byte) this.g;
        LocalDate localDate = localDateTime.toLocalDate();
        int iT = h52.t(bArr, i3, localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth());
        bArr[iT] = 32;
        int iV = h52.v(bArr, iT + 1, localDateTime.toLocalTime());
        bArr[iV] = (byte) this.g;
        this.k = iV + 1;
    }

    @Override // defpackage.ig2
    public final void x1(LocalTime localTime) {
        int i = this.k;
        int i2 = i + 20;
        if (i2 >= this.u.length) {
            e2(i2);
        }
        byte[] bArr = this.u;
        bArr[i] = (byte) this.g;
        int iV = h52.v(bArr, i + 1, localTime);
        bArr[iV] = (byte) this.g;
        this.k = iV + 1;
    }
}
