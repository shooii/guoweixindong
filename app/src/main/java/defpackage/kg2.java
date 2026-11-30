package defpackage;

import com.alibaba.fastjson.parser.JSONToken;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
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
public class kg2 extends ig2 {
    public static final char[] v = {'{', '\"', '$', 'r', 'e', 'f', '\"', ':'};
    public char[] t;
    public final ce2$a u;

    public kg2(ig2$a ig2_a) {
        super(ig2_a, null, false, StandardCharsets.UTF_16);
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread());
        ce2$a[] ce2_aArr = ce2.y;
        ce2$a ce2_a = ce2_aArr[iIdentityHashCode & (ce2_aArr.length - 1)];
        this.u = ce2_a;
        char[] cArr = (char[]) ce2.z.getAndSet(ce2_a, null);
        this.t = cArr == null ? new char[8192] : cArr;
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
        if (i3 >= this.t.length) {
            e2(i3);
        }
        char[] cArr = this.t;
        int i4 = i2 + 1;
        cArr[i2] = '[';
        if (this.p) {
            this.q++;
            int i5 = i2 + 2;
            cArr[i4] = '\n';
            int i6 = 0;
            while (true) {
                i4 = i5;
                if (i6 >= this.q) {
                    break;
                }
                i5 = i4 + 1;
                cArr[i4] = '\t';
                i6++;
            }
        }
        this.k = i4;
    }

    @Override // defpackage.ig2
    public final void D1(byte[] bArr) {
        throw new ae2("UnsupportedOperation");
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
        if (i3 >= this.t.length) {
            e2(i3);
        }
        char[] cArr = this.t;
        int i4 = i2 + 1;
        cArr[i2] = '{';
        if (this.p) {
            this.q++;
            int i5 = i2 + 2;
            cArr[i4] = '\n';
            int i6 = 0;
            while (true) {
                i4 = i5;
                if (i6 >= this.q) {
                    break;
                }
                i5 = i4 + 1;
                cArr[i4] = '\t';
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
        if (i == this.t.length) {
            e2(i + 1);
        }
        char[] cArr = this.t;
        int i2 = this.k;
        this.k = i2 + 1;
        cArr[i2] = '{';
        Iterator it = ie2Var.entrySet().iterator();
        boolean z = true;
        while (it.hasNext()) {
            Map$Entry map$Entry = (Map$Entry) it.next();
            Object value = map$Entry.getValue();
            if (value != null || (this.a.k & ig2$b.WriteMapNullValue.mask) != 0) {
                if (!z) {
                    int i3 = this.k;
                    if (i3 == this.t.length) {
                        e2(i3 + 1);
                    }
                    char[] cArr2 = this.t;
                    int i4 = this.k;
                    this.k = i4 + 1;
                    cArr2[i4] = ',';
                }
                Object key = map$Entry.getKey();
                if (key instanceof String) {
                    S1((String) key);
                } else {
                    J0(key);
                }
                int i5 = this.k;
                if (i5 == this.t.length) {
                    e2(i5 + 1);
                }
                char[] cArr3 = this.t;
                int i6 = this.k;
                this.k = i6 + 1;
                cArr3[i6] = ':';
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
        if (i7 == this.t.length) {
            e2(i7 + 1);
        }
        char[] cArr4 = this.t;
        int i8 = this.k;
        this.k = i8 + 1;
        cArr4[i8] = '}';
    }

    @Override // defpackage.ig2
    public final void F1(char[] cArr) {
        int i = this.k;
        int length = cArr.length + i + 2 + this.q;
        if (length >= this.t.length) {
            e2(length);
        }
        if (this.i) {
            this.i = false;
        } else {
            char[] cArr2 = this.t;
            int i2 = i + 1;
            cArr2[i] = ',';
            if (this.p) {
                i += 2;
                cArr2[i2] = '\n';
                int i3 = 0;
                while (i3 < this.q) {
                    cArr2[i] = '\t';
                    i3++;
                    i++;
                }
            } else {
                i = i2;
            }
        }
        System.arraycopy(cArr, 0, this.t, i, cArr.length);
        this.k = i + cArr.length;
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
        if (i == this.t.length) {
            e2(i + 1);
        }
        char[] cArr = this.t;
        int i2 = this.k;
        this.k = i2 + 1;
        cArr[i2] = '[';
        boolean z = true;
        int i3 = 0;
        while (i3 < list.size()) {
            Object obj = list.get(i3);
            if (!z) {
                int i4 = this.k;
                if (i4 == this.t.length) {
                    e2(i4 + 1);
                }
                char[] cArr2 = this.t;
                int i5 = this.k;
                this.k = i5 + 1;
                cArr2[i5] = ',';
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
        if (i6 == this.t.length) {
            e2(i6 + 1);
        }
        char[] cArr3 = this.t;
        int i7 = this.k;
        this.k = i7 + 1;
        cArr3[i7] = ']';
    }

    @Override // defpackage.ig2
    public final void I0(char c) {
        int i = this.k;
        if (i == this.t.length) {
            e2(i + 1);
        }
        this.t[i] = c;
        this.k = i + 1;
    }

    @Override // defpackage.ig2
    public final void I1(OffsetDateTime offsetDateTime) {
        int i;
        if (offsetDateTime == null) {
            G1();
            return;
        }
        ZoneOffset offset = offsetDateTime.getOffset();
        String id = offset.getId();
        int length = id.length();
        boolean z = ZoneOffset.UTC == offset || (length <= 3 && ("UTC".equals(id) || "Z".equals(id)));
        if (z) {
            id = "Z";
        }
        int i2 = this.k;
        int i3 = i2 + length + 40;
        if (i3 >= this.t.length) {
            e2(i3);
        }
        char[] cArr = this.t;
        int i4 = i2 + 1;
        cArr[i2] = this.g;
        LocalDateTime localDateTime = offsetDateTime.toLocalDateTime();
        LocalDate localDate = localDateTime.toLocalDate();
        int iU = h52.u(cArr, i4, localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth());
        cArr[iU] = 'T';
        int iW = h52.w(cArr, iU + 1, localDateTime.toLocalTime());
        if (z) {
            i = iW + 1;
            cArr[iW] = 'Z';
        } else {
            id.getChars(0, length, cArr, iW);
            i = iW + length;
        }
        cArr[i] = this.g;
        this.k = i + 1;
    }

    @Override // defpackage.ig2
    public final void K1(char c) {
        int i = this.k;
        if (i == this.t.length) {
            e2(i + 1);
        }
        char[] cArr = this.t;
        int i2 = this.k;
        this.k = i2 + 1;
        cArr[i2] = c;
    }

    @Override // defpackage.ig2
    public final void L0(byte[] bArr) {
        if (bArr == null) {
            K0();
            return;
        }
        int length = (((bArr.length - 1) / 3) + 1) << 2;
        int i = this.k;
        e2(length + i + 2);
        char[] cArr = this.t;
        int i2 = i + 1;
        cArr[i] = this.g;
        int length2 = (bArr.length / 3) * 3;
        int i3 = 0;
        while (i3 < length2) {
            int i4 = i3 + 2;
            int i5 = ((bArr[i3 + 1] & Command.INFO_MAX_PACKET_SIZE) << 8) | ((bArr[i3] & Command.INFO_MAX_PACKET_SIZE) << 16);
            i3 += 3;
            int i6 = i5 | (bArr[i4] & Command.INFO_MAX_PACKET_SIZE);
            char[] cArr2 = ce2.t;
            cArr[i2] = cArr2[(i6 >>> 18) & 63];
            cArr[i2 + 1] = cArr2[(i6 >>> 12) & 63];
            cArr[i2 + 2] = cArr2[(i6 >>> 6) & 63];
            cArr[i2 + 3] = cArr2[i6 & 63];
            i2 += 4;
        }
        int length3 = bArr.length - length2;
        if (length3 > 0) {
            int i7 = ((bArr[length2] & Command.INFO_MAX_PACKET_SIZE) << 10) | (length3 == 2 ? (bArr[bArr.length - 1] & Command.INFO_MAX_PACKET_SIZE) << 2 : 0);
            char[] cArr3 = ce2.t;
            cArr[i2] = cArr3[i7 >> 12];
            cArr[i2 + 1] = cArr3[(i7 >>> 6) & 63];
            cArr[i2 + 2] = length3 == 2 ? cArr3[i7 & 63] : '=';
            cArr[i2 + 3] = '=';
            i2 += 4;
        }
        cArr[i2] = this.g;
        this.k = i2 + 1;
    }

    @Override // defpackage.ig2
    public final void L1(String str) {
        e2(this.k + str.length());
        str.getChars(0, str.length(), this.t, this.k);
        this.k += str.length();
    }

    @Override // defpackage.ig2
    public final void M0(BigInteger bigInteger, long j) {
        int i;
        if (bigInteger == null) {
            H1();
            return;
        }
        String string = bigInteger.toString(10);
        long j2 = j | this.a.k;
        boolean z = true;
        boolean z2 = (ig2$b.BrowserCompatible.mask & j2) != 0 && (bigInteger.compareTo(ce2.r) < 0 || bigInteger.compareTo(ce2.s) > 0);
        boolean z3 = (j2 & (ig2$b.WriteNonStringValueAsString.mask | ig2$b.WriteLongAsString.mask)) != 0;
        if (!z2 && !z3) {
            z = false;
        }
        int length = string.length();
        e2(this.k + length + 2);
        char[] cArr = this.t;
        int i2 = this.k;
        if (z) {
            int i3 = i2 + 1;
            cArr[i2] = '\"';
            string.getChars(0, length, cArr, i3);
            int i4 = i3 + length;
            i = i4 + 1;
            cArr[i4] = '\"';
        } else {
            string.getChars(0, length, cArr, i2);
            i = length + i2;
        }
        this.k = i;
    }

    @Override // defpackage.ig2
    public final void M1(byte[] bArr) {
        throw new ae2("UnsupportedOperation");
    }

    @Override // defpackage.ig2
    public final void O1(char[] cArr, int i, int i2) {
        int i3 = this.k + i2;
        if (i3 >= this.t.length) {
            e2(i3);
        }
        System.arraycopy(cArr, i, this.t, this.k, i2);
        this.k += i2;
    }

    @Override // defpackage.ig2
    public final void P1(String str) {
        this.o = str;
        char[] cArr = v;
        O1(cArr, 0, cArr.length);
        S1(str);
        int i = this.k;
        if (i == this.t.length) {
            e2(i + 1);
        }
        this.t[i] = '}';
        this.k = i + 1;
    }

    @Override // defpackage.ig2
    public final byte[] R(Charset charset) {
        int i;
        int i2 = 0;
        while (true) {
            i = this.k;
            if (i2 >= i) {
                if (charset != StandardCharsets.UTF_8 && charset != StandardCharsets.ISO_8859_1 && charset != StandardCharsets.US_ASCII) {
                    break;
                }
                byte[] bArr = new byte[i];
                for (int i3 = 0; i3 < this.k; i3++) {
                    bArr[i3] = (byte) this.t[i3];
                }
                return bArr;
            }
            if (this.t[i2] >= 128) {
                break;
            }
            i2++;
        }
        String str = new String(this.t, 0, i);
        if (charset == null) {
            charset = StandardCharsets.UTF_8;
        }
        return str.getBytes(charset);
    }

    @Override // defpackage.ig2
    public final void R0(char c) {
        int i;
        int i2 = this.k;
        int i3 = i2 + 8;
        if (i3 >= this.t.length) {
            e2(i3);
        }
        char[] cArr = this.t;
        int i4 = i2 + 1;
        char c2 = this.g;
        cArr[i2] = c2;
        if (c == '\"' || c == '\'') {
            if (c == c2) {
                cArr[i4] = '\\';
                i4 = i2 + 2;
            }
            i = i4 + 1;
            cArr[i4] = c;
        } else {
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
                        cArr[i4] = '\\';
                        cArr[i2 + 2] = 'u';
                        cArr[i2 + 3] = '0';
                        cArr[i2 + 4] = '0';
                        cArr[i2 + 5] = '0';
                        cArr[i2 + 6] = (char) (c + '0');
                        i = i2 + 7;
                        break;
                    case '\b':
                        cArr[i4] = '\\';
                        cArr[i2 + 2] = 'b';
                        break;
                    case '\t':
                        cArr[i4] = '\\';
                        cArr[i2 + 2] = 't';
                        break;
                    case '\n':
                        cArr[i4] = '\\';
                        cArr[i2 + 2] = 'n';
                        break;
                    case 11:
                    case 14:
                    case 15:
                        cArr[i4] = '\\';
                        cArr[i2 + 2] = 'u';
                        cArr[i2 + 3] = '0';
                        cArr[i2 + 4] = '0';
                        cArr[i2 + 5] = '0';
                        cArr[i2 + 6] = (char) (c + 'W');
                        i = i2 + 7;
                        break;
                    case '\f':
                        cArr[i4] = '\\';
                        cArr[i2 + 2] = 'f';
                        break;
                    case '\r':
                        cArr[i4] = '\\';
                        cArr[i2 + 2] = 'r';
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
                        cArr[i4] = '\\';
                        cArr[i2 + 2] = 'u';
                        cArr[i2 + 3] = '0';
                        cArr[i2 + 4] = '0';
                        cArr[i2 + 5] = '1';
                        cArr[i2 + 6] = (char) (c + ' ');
                        i = i2 + 7;
                        break;
                    case JSONToken.HEX /* 26 */:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                        cArr[i4] = '\\';
                        cArr[i2 + 2] = 'u';
                        cArr[i2 + 3] = '0';
                        cArr[i2 + 4] = '0';
                        cArr[i2 + 5] = '1';
                        cArr[i2 + 6] = (char) (c + 'G');
                        i = i2 + 7;
                        break;
                    default:
                        i = i2 + 2;
                        cArr[i4] = c;
                        break;
                }
            } else {
                cArr[i4] = '\\';
                cArr[i2 + 2] = c;
            }
            i = i2 + 3;
        }
        cArr[i] = c2;
        this.k = i + 1;
    }

    @Override // defpackage.ig2
    public final void S0() {
        int i = this.k;
        if (i == this.t.length) {
            e2(i + 1);
        }
        this.t[i] = ':';
        this.k = i + 1;
    }

    @Override // defpackage.ig2
    public void S1(String str) {
        if (str == null) {
            X1();
            return;
        }
        long j = this.a.k;
        boolean z = (ig2$b.EscapeNoneAscii.mask & j) != 0;
        boolean z2 = (j & ig2$b.BrowserSecure.mask) != 0;
        char c = this.g;
        int length = str.length();
        int i = this.k + length + 2;
        if (i >= this.t.length) {
            e2(i);
        }
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\\' || cCharAt == c || cCharAt < ' ' || ((z2 && (cCharAt == '<' || cCharAt == '>' || cCharAt == '(' || cCharAt == ')')) || (z && cCharAt > 127))) {
                f2(str);
                return;
            }
        }
        int i3 = this.k;
        char[] cArr = this.t;
        int i4 = i3 + 1;
        cArr[i3] = c;
        str.getChars(0, length, cArr, i4);
        int i5 = i4 + length;
        cArr[i5] = c;
        this.k = i5 + 1;
    }

    @Override // defpackage.ig2
    public final void T0() {
        int i = 0;
        this.i = false;
        int i2 = this.k;
        int i3 = (this.p ? this.q + 2 : 1) + i2;
        if (i3 >= this.t.length) {
            e2(i3);
        }
        char[] cArr = this.t;
        int i4 = i2 + 1;
        cArr[i2] = ',';
        if (this.p) {
            int i5 = i2 + 2;
            cArr[i4] = '\n';
            while (true) {
                i4 = i5;
                if (i >= this.q) {
                    break;
                }
                i5 = i4 + 1;
                cArr[i4] = '\t';
                i++;
            }
        }
        this.k = i4;
    }

    @Override // defpackage.ig2
    public final void T1(List list) {
        int i = this.k;
        if (i == this.t.length) {
            e2(i + 1);
        }
        char[] cArr = this.t;
        int i2 = this.k;
        this.k = i2 + 1;
        cArr[i2] = '[';
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 != 0) {
                int i4 = this.k;
                if (i4 == this.t.length) {
                    e2(i4 + 1);
                }
                char[] cArr2 = this.t;
                int i5 = this.k;
                this.k = i5 + 1;
                cArr2[i5] = ',';
            }
            S1((String) list.get(i3));
        }
        int i6 = this.k;
        if (i6 == this.t.length) {
            e2(i6 + 1);
        }
        char[] cArr3 = this.t;
        int i7 = this.k;
        this.k = i7 + 1;
        cArr3[i7] = ']';
    }

    @Override // defpackage.ig2
    public final void U0(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = this.k;
        int i8 = i7 + 16;
        if (i8 >= this.t.length) {
            e2(i8);
        }
        char[] cArr = this.t;
        char c = this.g;
        cArr[i7] = c;
        if (i < 0 || i > 9999) {
            a.a("Only 4 digits numbers are supported. Provided: ", i);
            return;
        }
        int i9 = i / 1000;
        int[] iArr = h52.e;
        int i10 = iArr[i - (i9 * 1000)];
        cArr[i7 + 1] = (char) ((byte) (i9 + 48));
        cArr[i7 + 2] = (char) ((byte) (i10 >> 16));
        cArr[i7 + 3] = (char) ((byte) (i10 >> 8));
        cArr[i7 + 4] = (char) ((byte) i10);
        int i11 = iArr[i2];
        cArr[i7 + 5] = (char) ((byte) (i11 >> 8));
        cArr[i7 + 6] = (char) ((byte) i11);
        int i12 = iArr[i3];
        cArr[i7 + 7] = (char) ((byte) (i12 >> 8));
        cArr[i7 + 8] = (char) ((byte) i12);
        int i13 = iArr[i4];
        cArr[i7 + 9] = (char) ((byte) (i13 >> 8));
        cArr[i7 + 10] = (char) ((byte) i13);
        int i14 = iArr[i5];
        cArr[i7 + 11] = (char) ((byte) (i14 >> 8));
        cArr[i7 + 12] = (char) ((byte) i14);
        int i15 = iArr[i6];
        cArr[i7 + 13] = (char) ((byte) (i15 >> 8));
        cArr[i7 + 14] = (char) ((byte) i15);
        cArr[i7 + 15] = c;
        this.k = i8;
    }

    @Override // defpackage.ig2
    public final void U1(char[] cArr, int i, int i2) {
        if (cArr == null) {
            X1();
            return;
        }
        for (int i3 = i; i3 < i2; i3++) {
            char c = cArr[i3];
            if (c == '\\' || c == '\"') {
                f2(new String(cArr, i, i2));
                return;
            }
        }
        int i4 = this.k + i2 + 2;
        if (i4 >= this.t.length) {
            e2(i4);
        }
        char[] cArr2 = this.t;
        int i5 = this.k;
        int i6 = i5 + 1;
        this.k = i6;
        cArr2[i5] = this.g;
        System.arraycopy(cArr, i, cArr2, i6, i2);
        int i7 = this.k + i2;
        char[] cArr3 = this.t;
        this.k = i7 + 1;
        cArr3[i7] = this.g;
    }

    @Override // defpackage.ig2
    public final void V0(int i, int i2, int i3, int i4, int i5, int i6) {
        e2(this.k + 21);
        char[] cArr = this.t;
        int i7 = this.k;
        char c = this.g;
        cArr[i7] = c;
        if (i < 0 || i > 9999) {
            a.a("Only 4 digits numbers are supported. Provided: ", i);
            return;
        }
        int i8 = i / 1000;
        int[] iArr = h52.e;
        int i9 = iArr[i - (i8 * 1000)];
        cArr[i7 + 1] = (char) ((byte) (i8 + 48));
        cArr[i7 + 2] = (char) ((byte) (i9 >> 16));
        cArr[i7 + 3] = (char) ((byte) (i9 >> 8));
        cArr[i7 + 4] = (char) ((byte) i9);
        cArr[i7 + 5] = '-';
        int i10 = iArr[i2];
        cArr[i7 + 6] = (char) ((byte) (i10 >> 8));
        cArr[i7 + 7] = (char) ((byte) i10);
        cArr[i7 + 8] = '-';
        int i11 = iArr[i3];
        cArr[i7 + 9] = (char) ((byte) (i11 >> 8));
        cArr[i7 + 10] = (char) ((byte) i11);
        cArr[i7 + 11] = ' ';
        int i12 = iArr[i4];
        cArr[i7 + 12] = (char) ((byte) (i12 >> 8));
        cArr[i7 + 13] = (char) ((byte) i12);
        cArr[i7 + 14] = ':';
        int i13 = iArr[i5];
        cArr[i7 + 15] = (char) ((byte) (i13 >> 8));
        cArr[i7 + 16] = (char) ((byte) i13);
        cArr[i7 + 17] = ':';
        int i14 = iArr[i6];
        cArr[i7 + 18] = (char) ((byte) (i14 >> 8));
        cArr[i7 + 19] = (char) ((byte) i14);
        cArr[i7 + 20] = (char) ((byte) c);
        this.k = i7 + 21;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x004e. Please report as an issue. */
    @Override // defpackage.ig2
    public final void V1(char[] cArr, int i, int i2, boolean z) {
        int i3;
        boolean z2 = (this.a.k & ig2$b.EscapeNoneAscii.mask) != 0;
        char c = this.g;
        int i4 = this.k;
        int i5 = (z ? i4 + 2 : i4) + (z2 ? i2 * 6 : i2 * 2);
        if (i5 - this.t.length > 0) {
            e2(i5);
        }
        char[] cArr2 = this.t;
        if (z) {
            cArr2[i4] = c;
            i4++;
        }
        while (i < i2) {
            char c2 = cArr[i];
            if (c2 == '\"' || c2 == '\'') {
                if (c2 == c) {
                    cArr2[i4] = '\\';
                    i4++;
                }
                i3 = i4 + 1;
                cArr2[i4] = c2;
            } else {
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
                            cArr2[i4] = '\\';
                            cArr2[i4 + 1] = 'u';
                            cArr2[i4 + 2] = '0';
                            cArr2[i4 + 3] = '0';
                            cArr2[i4 + 4] = '0';
                            cArr2[i4 + 5] = (char) (c2 + '0');
                            i4 += 6;
                            break;
                        case '\b':
                            cArr2[i4] = '\\';
                            cArr2[i4 + 1] = 'b';
                            break;
                        case '\t':
                            cArr2[i4] = '\\';
                            cArr2[i4 + 1] = 't';
                            break;
                        case '\n':
                            cArr2[i4] = '\\';
                            cArr2[i4 + 1] = 'n';
                            break;
                        case 11:
                        case 14:
                        case 15:
                            cArr2[i4] = '\\';
                            cArr2[i4 + 1] = 'u';
                            cArr2[i4 + 2] = '0';
                            cArr2[i4 + 3] = '0';
                            cArr2[i4 + 4] = '0';
                            cArr2[i4 + 5] = (char) (c2 + 'W');
                            i4 += 6;
                            break;
                        case '\f':
                            cArr2[i4] = '\\';
                            cArr2[i4 + 1] = 'f';
                            break;
                        case '\r':
                            cArr2[i4] = '\\';
                            cArr2[i4 + 1] = 'r';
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
                            cArr2[i4] = '\\';
                            cArr2[i4 + 1] = 'u';
                            cArr2[i4 + 2] = '0';
                            cArr2[i4 + 3] = '0';
                            cArr2[i4 + 4] = '1';
                            cArr2[i4 + 5] = (char) (c2 + ' ');
                            i4 += 6;
                            break;
                        case JSONToken.HEX /* 26 */:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                            cArr2[i4] = '\\';
                            cArr2[i4 + 1] = 'u';
                            cArr2[i4 + 2] = '0';
                            cArr2[i4 + 3] = '0';
                            cArr2[i4 + 4] = '1';
                            cArr2[i4 + 5] = (char) (c2 + 'G');
                            i4 += 6;
                            break;
                        default:
                            if (z2 && c2 > 127) {
                                cArr2[i4] = '\\';
                                cArr2[i4 + 1] = 'u';
                                char[] cArr3 = ig2.s;
                                cArr2[i4 + 2] = cArr3[(c2 >>> '\f') & 15];
                                cArr2[i4 + 3] = cArr3[(c2 >>> '\b') & 15];
                                cArr2[i4 + 4] = cArr3[(c2 >>> 4) & 15];
                                cArr2[i4 + 5] = cArr3[c2 & 15];
                                i4 += 6;
                            } else {
                                i3 = i4 + 1;
                                cArr2[i4] = c2;
                            }
                            break;
                    }
                    i++;
                } else {
                    cArr2[i4] = '\\';
                    cArr2[i4 + 1] = c2;
                }
                i4 += 2;
                i++;
            }
            i4 = i3;
            i++;
        }
        if (z) {
            cArr2[i4] = c;
            i4++;
        }
        this.k = i4;
    }

    @Override // defpackage.ig2
    public final void W0(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        int i9;
        if (z) {
            i9 = i8 == 0 ? 1 : 6;
        } else {
            i9 = 0;
        }
        int i10 = this.k;
        int i11 = i10 + 25 + i9;
        if (i10 + i11 >= this.t.length) {
            e2(i11);
        }
        char[] cArr = this.t;
        cArr[i10] = this.g;
        int iQ = h52.q(cArr, i10 + 1, i);
        cArr[iQ] = '-';
        int[] iArr = h52.e;
        int i12 = iArr[i2];
        cArr[iQ + 1] = (char) ((byte) (i12 >> 8));
        cArr[iQ + 2] = (char) ((byte) i12);
        cArr[iQ + 3] = '-';
        int i13 = iArr[i3];
        cArr[iQ + 4] = (char) ((byte) (i13 >> 8));
        cArr[iQ + 5] = (char) ((byte) i13);
        cArr[iQ + 6] = (char) ((byte) (z ? 84 : 32));
        int i14 = iArr[i4];
        cArr[iQ + 7] = (char) ((byte) (i14 >> 8));
        cArr[iQ + 8] = (char) ((byte) i14);
        cArr[iQ + 9] = ':';
        int i15 = iArr[i5];
        cArr[iQ + 10] = (char) ((byte) (i15 >> 8));
        cArr[iQ + 11] = (char) ((byte) i15);
        cArr[iQ + 12] = ':';
        int i16 = iArr[i6];
        cArr[iQ + 13] = (char) ((byte) (i16 >> 8));
        cArr[iQ + 14] = (char) ((byte) i16);
        int i17 = iQ + 15;
        if (i7 > 0) {
            int i18 = iQ + 16;
            cArr[i17] = '.';
            int i19 = i7 / 10;
            int i20 = i19 / 10;
            if (i7 - (i19 * 10) != 0) {
                int i21 = iArr[i7];
                cArr[i18] = (char) ((byte) (i21 >> 16));
                cArr[iQ + 17] = (char) ((byte) (i21 >> 8));
                cArr[iQ + 18] = (char) ((byte) i21);
                i17 = iQ + 19;
            } else if (i19 - (i20 * 10) != 0) {
                int i22 = iArr[i19];
                cArr[i18] = (char) ((byte) (i22 >> 8));
                cArr[iQ + 17] = (char) ((byte) i22);
                i17 = iQ + 18;
            } else {
                i17 = iQ + 17;
                cArr[i18] = (char) ((byte) (i20 + 48));
            }
        }
        if (z) {
            int i23 = i8 / 3600;
            if (i8 == 0) {
                cArr[i17] = 'Z';
                i17++;
            } else {
                int iAbs = Math.abs(i23);
                cArr[i17] = i23 >= 0 ? '+' : '-';
                int i24 = iArr[iAbs];
                cArr[i17 + 1] = (char) ((byte) (i24 >> 8));
                cArr[i17 + 2] = (char) ((byte) i24);
                cArr[i17 + 3] = ':';
                int i25 = (i8 - (i23 * 3600)) / 60;
                if (i25 < 0) {
                    i25 = -i25;
                }
                int i26 = iArr[i25];
                cArr[i17 + 4] = (char) ((byte) (i26 >> 8));
                cArr[i17 + 5] = (char) ((byte) i26);
                i17 += 6;
            }
        }
        cArr[i17] = this.g;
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
        if (i5 >= this.t.length) {
            e2(i5);
        }
        char[] cArr = this.t;
        cArr[i4] = this.g;
        int iU = h52.u(cArr, i4 + 1, i, i2, i3);
        cArr[iU] = this.g;
        this.k = iU + 1;
    }

    @Override // defpackage.ig2
    public final void Y0(int i, int i2, int i3) {
        int i4 = this.k;
        int i5 = i4 + 10;
        if (i5 >= this.t.length) {
            e2(i5);
        }
        char[] cArr = this.t;
        char c = this.g;
        cArr[i4] = c;
        if (i < 0 || i > 9999) {
            a.a("Only 4 digits numbers are supported. Provided: ", i);
            return;
        }
        int i6 = i / 1000;
        int[] iArr = h52.e;
        int i7 = iArr[i - (i6 * 1000)];
        cArr[i4 + 1] = (char) ((byte) (i6 + 48));
        cArr[i4 + 2] = (char) ((byte) (i7 >> 16));
        cArr[i4 + 3] = (char) ((byte) (i7 >> 8));
        cArr[i4 + 4] = (char) ((byte) i7);
        int i8 = iArr[i2];
        cArr[i4 + 5] = (char) ((byte) (i8 >> 8));
        cArr[i4 + 6] = (char) ((byte) i8);
        int i9 = iArr[i3];
        cArr[i4 + 7] = (char) ((byte) (i9 >> 8));
        cArr[i4 + 8] = (char) ((byte) i9);
        cArr[i4 + 9] = c;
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
        if (i2 >= this.t.length) {
            e2(i2);
        }
        char[] cArr = this.t;
        if (z) {
            cArr[i] = '\"';
            i++;
        }
        boolean z2 = (j2 & ig2$b.WriteBigDecimalAsPlain.mask) != 0;
        if (iPrecision >= 19 || (iScale = bigDecimal.scale()) < 0) {
            if (z2) {
                string = bigDecimal.toPlainString();
            } else {
                string = bigDecimal.toString();
            }
            string.getChars(0, string.length(), cArr, i);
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
                    string.getChars(0, string.length(), cArr, i);
                    length = string.length() + i;
                } else {
                    length = h52.o(cArr, i, j4, iScale);
                }
            } else {
                if (z2) {
                    string = bigDecimal.toPlainString();
                } else {
                    string = bigDecimal.toString();
                }
                string.getChars(0, string.length(), cArr, i);
                length = string.length() + i;
            }
        }
        if (z) {
            cArr[length] = '\"';
            length++;
        }
        this.k = length;
    }

    @Override // defpackage.ig2
    public final void Z1(int i, int i2, int i3) {
        int i4 = this.k;
        int i5 = i4 + 10;
        if (i5 >= this.t.length) {
            e2(i5);
        }
        char[] cArr = this.t;
        char c = this.g;
        cArr[i4] = (char) ((byte) c);
        int[] iArr = h52.e;
        int i6 = iArr[i];
        cArr[i4 + 1] = (char) ((byte) (i6 >> 8));
        cArr[i4 + 2] = (char) ((byte) i6);
        cArr[i4 + 3] = ':';
        int i7 = iArr[i2];
        cArr[i4 + 4] = (char) ((byte) (i7 >> 8));
        cArr[i4 + 5] = (char) ((byte) i7);
        cArr[i4 + 6] = ':';
        int i8 = iArr[i3];
        cArr[i4 + 7] = (char) ((byte) (i8 >> 8));
        cArr[i4 + 8] = (char) ((byte) i8);
        cArr[i4 + 9] = (char) ((byte) c);
        this.k = i5;
    }

    @Override // defpackage.ig2
    public final void a1(double d) {
        boolean z = (this.a.k & ig2$b.WriteNonStringValueAsString.mask) != 0;
        int i = this.k;
        int i2 = i + 24;
        if (z) {
            i2 = i + 26;
        }
        if (i2 >= this.t.length) {
            e2(i2);
        }
        char[] cArr = this.t;
        if (z) {
            cArr[i] = '\"';
            i++;
        }
        int iC = i + d31.c(d, cArr, i, true);
        if (z) {
            cArr[iC] = '\"';
            iC++;
        }
        this.k = iC;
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
        if (length >= this.t.length) {
            e2(length);
        }
        char[] cArr = this.t;
        int iC = i + 1;
        cArr[i] = '[';
        for (int i2 = 0; i2 < dArr.length; i2++) {
            if (i2 != 0) {
                cArr[iC] = ',';
                iC++;
            }
            if (z) {
                cArr[iC] = '\"';
                iC++;
            }
            iC += d31.c(dArr[i2], cArr, iC, true);
            if (z) {
                cArr[iC] = '\"';
                iC++;
            }
        }
        cArr[iC] = ']';
        this.k = iC + 1;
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
        if (i >= this.t.length) {
            e2(i);
        }
        char[] cArr = ce2.L;
        char[] cArr2 = this.t;
        int i2 = this.k;
        cArr2[i2] = '\"';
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
        cArr2[i2 + 1] = (char) ((byte) (c >> '\b'));
        cArr2[i2 + 2] = (char) ((byte) c);
        cArr2[i2 + 3] = (char) ((byte) (c2 >> '\b'));
        cArr2[i2 + 4] = (char) ((byte) c2);
        cArr2[i2 + 5] = (char) ((byte) (c3 >> '\b'));
        cArr2[i2 + 6] = (char) ((byte) c3);
        cArr2[i2 + 7] = (char) ((byte) (c4 >> '\b'));
        cArr2[i2 + 8] = (char) ((byte) c4);
        cArr2[i2 + 9] = '-';
        cArr2[i2 + 10] = (char) ((byte) (c5 >> '\b'));
        cArr2[i2 + 11] = (char) ((byte) c5);
        cArr2[i2 + 12] = (char) ((byte) (c6 >> '\b'));
        cArr2[i2 + 13] = (char) ((byte) c6);
        cArr2[i2 + 14] = '-';
        cArr2[i2 + 15] = (char) ((byte) (c7 >> '\b'));
        cArr2[i2 + 16] = (char) ((byte) c7);
        cArr2[i2 + 17] = (char) ((byte) (c8 >> '\b'));
        cArr2[i2 + 18] = (char) ((byte) c8);
        cArr2[i2 + 19] = '-';
        cArr2[i2 + 20] = (char) ((byte) (c9 >> '\b'));
        cArr2[i2 + 21] = (char) ((byte) c9);
        cArr2[i2 + 22] = (char) ((byte) (c10 >> '\b'));
        cArr2[i2 + 23] = (char) ((byte) c10);
        cArr2[i2 + 24] = '-';
        cArr2[i2 + 25] = (char) ((byte) (c11 >> '\b'));
        cArr2[i2 + 26] = (char) ((byte) c11);
        cArr2[i2 + 27] = (char) ((byte) (c12 >> '\b'));
        cArr2[i2 + 28] = (char) ((byte) c12);
        cArr2[i2 + 29] = (char) ((byte) (c13 >> '\b'));
        cArr2[i2 + 30] = (char) ((byte) c13);
        cArr2[i2 + 31] = (char) ((byte) (c14 >> '\b'));
        cArr2[i2 + 32] = (char) ((byte) c14);
        cArr2[i2 + 33] = (char) ((byte) (c15 >> '\b'));
        cArr2[i2 + 34] = (char) ((byte) c15);
        cArr2[i2 + 35] = (char) ((byte) (c16 >> '\b'));
        cArr2[i2 + 36] = (char) ((byte) c16);
        cArr2[i2 + 37] = '\"';
        this.k = i2 + 38;
    }

    @Override // defpackage.ig2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        char[] cArr = this.t;
        if (cArr.length > 1048576) {
            return;
        }
        ce2.z.lazySet(this.u, cArr);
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
        if (i4 >= this.t.length) {
            e2(i4);
        }
        char[] cArr = this.t;
        int i5 = i3 + 1;
        cArr[i3] = this.g;
        LocalDate localDate = zonedDateTime.toLocalDate();
        int iU = h52.u(cArr, i5, localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth());
        cArr[iU] = 'T';
        int iW = h52.w(cArr, iU + 1, zonedDateTime.toLocalTime());
        if (i == 1) {
            i2 = iW + 1;
            cArr[iW] = 'Z';
        } else if (cCharAt == '+' || cCharAt == '-') {
            id.getChars(0, length, cArr, iW);
            i2 = iW + length;
        } else {
            int i6 = iW + 1;
            cArr[iW] = '[';
            id.getChars(0, length, cArr, i6);
            int i7 = i6 + length;
            cArr[i7] = ']';
            i2 = i7 + 1;
        }
        cArr[i2] = this.g;
        this.k = i2 + 1;
    }

    @Override // defpackage.ig2
    public final void e() {
        this.j--;
        int i = this.k;
        int i2 = (this.p ? this.q + 2 : 1) + i;
        if (i2 >= this.t.length) {
            e2(i2);
        }
        char[] cArr = this.t;
        if (this.p) {
            this.q--;
            cArr[i] = '\n';
            i++;
            int i3 = 0;
            while (i3 < this.q) {
                cArr[i] = '\t';
                i3++;
                i++;
            }
        }
        cArr[i] = ']';
        this.k = i + 1;
        this.i = false;
    }

    public final void e2(int i) {
        char[] cArr = this.t;
        if (i - cArr.length > 0) {
            int length = cArr.length;
            int i2 = length + (length >> 1);
            if (i2 - i >= 0) {
                i = i2;
            }
            if (i - this.h > 0) {
                throw new OutOfMemoryError();
            }
            this.t = Arrays.copyOf(cArr, i);
        }
    }

    @Override // defpackage.ig2
    public final void f1(float f) {
        boolean z = (this.a.k & ig2$b.WriteNonStringValueAsString.mask) != 0;
        int i = this.k;
        int i2 = i + 15;
        if (z) {
            i2 = i + 17;
        }
        e2(i2);
        char[] cArr = this.t;
        if (z) {
            cArr[i] = '\"';
            i++;
        }
        int iE = i + d31.e(f, cArr, i, true);
        if (z) {
            cArr[iE] = '\"';
            iE++;
        }
        this.k = iE;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0139  */
    /* JADX WARN: Code duplicated, block: B:42:0x015d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0163 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0165  */
    /* JADX WARN: Failed to find 'out' block for switch in B:20:0x0052. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x0055. Please report as an issue. */
    public final void f2(String str) {
        int i;
        int length = str.length();
        char c = this.g;
        long j = this.a.k;
        boolean z = (ig2$b.EscapeNoneAscii.mask & j) != 0;
        boolean z2 = (j & ig2$b.BrowserSecure.mask) != 0;
        int i2 = this.k;
        e2((length * 6) + i2 + 2);
        char[] cArr = this.t;
        int i3 = i2 + 1;
        cArr[i2] = c;
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == '\"') {
                if (cCharAt == c) {
                    cArr[i3] = '\\';
                    i3++;
                }
                i = i3 + 1;
                cArr[i3] = cCharAt;
                i3 = i;
            } else if (cCharAt != '<' && cCharAt != '>') {
                if (cCharAt != '\\') {
                    switch (cCharAt) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            cArr[i3] = '\\';
                            cArr[i3 + 1] = 'u';
                            cArr[i3 + 2] = '0';
                            cArr[i3 + 3] = '0';
                            cArr[i3 + 4] = '0';
                            cArr[i3 + 5] = (char) (cCharAt + '0');
                            i3 += 6;
                            break;
                        case '\b':
                            cArr[i3] = '\\';
                            cArr[i3 + 1] = 'b';
                            break;
                        case '\t':
                            cArr[i3] = '\\';
                            cArr[i3 + 1] = 't';
                            break;
                        case '\n':
                            cArr[i3] = '\\';
                            cArr[i3 + 1] = 'n';
                            break;
                        case 11:
                        case 14:
                        case 15:
                            cArr[i3] = '\\';
                            cArr[i3 + 1] = 'u';
                            cArr[i3 + 2] = '0';
                            cArr[i3 + 3] = '0';
                            cArr[i3 + 4] = '0';
                            cArr[i3 + 5] = (char) (cCharAt + 'W');
                            i3 += 6;
                            break;
                        case '\f':
                            cArr[i3] = '\\';
                            cArr[i3 + 1] = 'f';
                            break;
                        case '\r':
                            cArr[i3] = '\\';
                            cArr[i3 + 1] = 'r';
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
                            cArr[i3] = '\\';
                            cArr[i3 + 1] = 'u';
                            cArr[i3 + 2] = '0';
                            cArr[i3 + 3] = '0';
                            cArr[i3 + 4] = '1';
                            cArr[i3 + 5] = (char) (cCharAt + ' ');
                            i3 += 6;
                            break;
                        case JSONToken.HEX /* 26 */:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                            cArr[i3] = '\\';
                            cArr[i3 + 1] = 'u';
                            cArr[i3 + 2] = '0';
                            cArr[i3 + 3] = '0';
                            cArr[i3 + 4] = '1';
                            cArr[i3 + 5] = (char) (cCharAt + 'G');
                            i3 += 6;
                            break;
                        default:
                            switch (cCharAt) {
                                case '\'':
                                    if (cCharAt == c) {
                                        cArr[i3] = '\\';
                                        i3++;
                                    }
                                    i = i3 + 1;
                                    cArr[i3] = cCharAt;
                                    i3 = i;
                                    break;
                                case '(':
                                case ')':
                                    if (z2) {
                                        cArr[i3] = '\\';
                                        cArr[i3 + 1] = 'u';
                                        cArr[i3 + 2] = '0';
                                        cArr[i3 + 3] = '0';
                                        char[] cArr2 = ig2.s;
                                        cArr[i3 + 4] = cArr2[(cCharAt >>> 4) & 15];
                                        cArr[i3 + 5] = cArr2[cCharAt & 15];
                                        i3 += 6;
                                    } else {
                                        i = i3 + 1;
                                        cArr[i3] = cCharAt;
                                        i3 = i;
                                    }
                                    break;
                                default:
                                    if (!z || cCharAt <= 127) {
                                        i = i3 + 1;
                                        cArr[i3] = cCharAt;
                                        i3 = i;
                                    } else {
                                        cArr[i3] = '\\';
                                        cArr[i3 + 1] = 'u';
                                        char[] cArr3 = ig2.s;
                                        cArr[i3 + 2] = cArr3[(cCharAt >>> '\f') & 15];
                                        cArr[i3 + 3] = cArr3[(cCharAt >>> '\b') & 15];
                                        cArr[i3 + 4] = cArr3[(cCharAt >>> 4) & 15];
                                        cArr[i3 + 5] = cArr3[cCharAt & 15];
                                        i3 += 6;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    cArr[i3] = '\\';
                    cArr[i3 + 1] = cCharAt;
                }
                i3 += 2;
            } else if (z2) {
                cArr[i3] = '\\';
                cArr[i3 + 1] = 'u';
                cArr[i3 + 2] = '0';
                cArr[i3 + 3] = '0';
                char[] cArr4 = ig2.s;
                cArr[i3 + 4] = cArr4[(cCharAt >>> 4) & 15];
                cArr[i3 + 5] = cArr4[cCharAt & 15];
                i3 += 6;
            } else {
                i = i3 + 1;
                cArr[i3] = cCharAt;
                i3 = i;
            }
        }
        cArr[i3] = c;
        this.k = i3 + 1;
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
        if (length >= this.t.length) {
            e2(length);
        }
        char[] cArr = this.t;
        int iE = i + 1;
        cArr[i] = '[';
        for (int i2 = 0; i2 < fArr.length; i2++) {
            if (i2 != 0) {
                cArr[iE] = ',';
                iE++;
            }
            if (z) {
                cArr[iE] = '\"';
                iE++;
            }
            iE += d31.e(fArr[i2], cArr, iE, true);
            if (z) {
                cArr[iE] = '\"';
                iE++;
            }
        }
        cArr[iE] = ']';
        this.k = iE + 1;
    }

    @Override // defpackage.ig2
    public final void i() {
        this.j--;
        int i = this.k;
        int i2 = (this.p ? this.q + 2 : 1) + i;
        if (i2 >= this.t.length) {
            e2(i2);
        }
        char[] cArr = this.t;
        if (this.p) {
            this.q--;
            cArr[i] = '\n';
            i++;
            int i3 = 0;
            while (i3 < this.q) {
                cArr[i] = '\t';
                i3++;
                i++;
            }
        }
        cArr[i] = '}';
        this.k = i + 1;
        this.i = false;
    }

    @Override // defpackage.ig2
    public final int j(OutputStream outputStream, Charset charset) throws IOException {
        if (this.k == 0) {
            return 0;
        }
        if (outputStream == null) {
            he2.a("out is null");
            return 0;
        }
        byte[] bArrR = R(charset);
        outputStream.write(bArrR);
        this.k = 0;
        return bArrR.length;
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
        char[] cArr = this.t;
        cArr[i] = 'x';
        cArr[i + 1] = '\'';
        int i2 = i + 2;
        for (byte b : bArr) {
            int i3 = (b & Command.INFO_MAX_PACKET_SIZE) >> 4;
            int i4 = b & 15;
            int i5 = 55;
            cArr[i2] = (char) (i3 + (i3 < 10 ? 48 : 55));
            int i6 = i2 + 1;
            if (i4 < 10) {
                i5 = 48;
            }
            cArr[i6] = (char) (i4 + i5);
            i2 += 2;
        }
        cArr[i2] = '\'';
        this.k = i2 + 1;
    }

    @Override // defpackage.ig2
    public final void k(Writer writer) {
        try {
            int i = this.k;
            if (i > 0) {
                writer.write(this.t, 0, i);
                this.k = 0;
            }
        } catch (IOException e) {
            od2.a("flushTo error", e);
        }
    }

    @Override // defpackage.ig2
    public final byte[] l() {
        int i = 0;
        while (true) {
            int i2 = this.k;
            if (i >= i2) {
                byte[] bArr = new byte[i2];
                for (int i3 = 0; i3 < this.k; i3++) {
                    bArr[i3] = (byte) this.t[i3];
                }
                return bArr;
            }
            char[] cArr = this.t;
            if (cArr[i] >= 128) {
                byte[] bArr2 = new byte[i2 * 3];
                return Arrays.copyOf(bArr2, h52.e(cArr, 0, i2, bArr2, 0));
            }
            i++;
        }
    }

    @Override // defpackage.ig2
    public final void l1(short s) {
        boolean z = (this.a.k & ig2$b.WriteNonStringValueAsString.mask) != 0;
        int i = this.k;
        int i2 = i + 7;
        if (i2 >= this.t.length) {
            e2(i2);
        }
        char[] cArr = this.t;
        if (z) {
            cArr[i] = this.g;
            i++;
        }
        int iQ = h52.q(cArr, i, s);
        if (z) {
            cArr[iQ] = this.g;
            iQ++;
        }
        this.k = iQ;
    }

    @Override // defpackage.ig2
    public final void m1(int i) {
        boolean z = (this.a.k & ig2$b.WriteNonStringValueAsString.mask) != 0;
        int i2 = this.k;
        int i3 = i2 + 13;
        if (i3 >= this.t.length) {
            e2(i3);
        }
        char[] cArr = this.t;
        if (z) {
            cArr[i2] = this.g;
            i2++;
        }
        int iQ = h52.q(cArr, i2, i);
        if (z) {
            cArr[iQ] = this.g;
            iQ++;
        }
        this.k = iQ;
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
        if (length >= this.t.length) {
            e2(length);
        }
        char[] cArr = this.t;
        int i2 = i + 1;
        cArr[i] = '[';
        for (int i3 = 0; i3 < iArr.length; i3++) {
            if (i3 != 0) {
                cArr[i2] = ',';
                i2++;
            }
            if (z) {
                cArr[i2] = this.g;
                i2++;
            }
            int iQ = h52.q(cArr, i2, iArr[i3]);
            if (z) {
                i2 = iQ + 1;
                cArr[iQ] = this.g;
            } else {
                i2 = iQ;
            }
        }
        cArr[i2] = ']';
        this.k = i2 + 1;
    }

    @Override // defpackage.ig2
    public final void q1(long j) {
        int i;
        long j2 = this.a.k;
        boolean z = ((ig2$b.WriteNonStringValueAsString.mask | ig2$b.WriteLongAsString.mask) & j2) != 0 || ((ig2$b.BrowserCompatible.mask & j2) != 0 && (j > 9007199254740991L || j < -9007199254740991L));
        int i2 = this.k;
        int i3 = i2 + 23;
        if (i3 >= this.t.length) {
            e2(i3);
        }
        char[] cArr = this.t;
        if (z) {
            cArr[i2] = this.g;
            i2++;
        }
        int iS = h52.s(cArr, i2, j);
        if (!z) {
            if ((ig2$b.WriteClassName.mask & j2) != 0 && (j2 & ig2$b.NotWriteNumberClassName.mask) == 0 && j >= -2147483648L && j <= 2147483647L) {
                i = iS + 1;
                cArr[iS] = 'L';
            }
            this.k = iS;
        }
        i = iS + 1;
        cArr[iS] = this.g;
        iS = i;
        this.k = iS;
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
        if (length >= this.t.length) {
            e2(length);
        }
        char[] cArr = this.t;
        int iS = i + 1;
        cArr[i] = '[';
        for (int i2 = 0; i2 < jArr.length; i2++) {
            if (i2 != 0) {
                cArr[iS] = ',';
                iS++;
            }
            long j2 = jArr[i2];
            boolean z3 = z2 || (z && j2 <= 9007199254740991L && j2 >= -9007199254740991L);
            if (z3) {
                cArr[iS] = this.g;
                iS++;
            }
            iS = h52.s(cArr, iS, j2);
            if (z3) {
                cArr[iS] = this.g;
                iS++;
            }
        }
        cArr[iS] = ']';
        this.k = iS + 1;
    }

    @Override // defpackage.ig2
    public final void t1(byte b) {
        boolean z = (this.a.k & ig2$b.WriteNonStringValueAsString.mask) != 0;
        int i = this.k;
        int i2 = i + 7;
        if (i2 >= this.t.length) {
            e2(i2);
        }
        char[] cArr = this.t;
        if (z) {
            cArr[i] = this.g;
            i++;
        }
        int iQ = h52.q(cArr, i, b);
        if (z) {
            cArr[iQ] = this.g;
            iQ++;
        }
        this.k = iQ;
    }

    public final String toString() {
        return new String(this.t, 0, this.k);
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
            if (i2 >= this.t.length) {
                e2(i2);
            }
            char[] cArr = this.t;
            cArr[i] = this.g;
            int iU = h52.u(cArr, i + 1, localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth());
            cArr[iU] = this.g;
            this.k = iU + 1;
        }
    }

    @Override // defpackage.ig2
    public final void v1(LocalDateTime localDateTime) {
        int i = this.k;
        int i2 = i + 38;
        if (i2 >= this.t.length) {
            e2(i2);
        }
        char[] cArr = this.t;
        int i3 = i + 1;
        cArr[i] = this.g;
        LocalDate localDate = localDateTime.toLocalDate();
        int iU = h52.u(cArr, i3, localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth());
        cArr[iU] = ' ';
        int iW = h52.w(cArr, iU + 1, localDateTime.toLocalTime());
        cArr[iW] = this.g;
        this.k = iW + 1;
    }

    @Override // defpackage.ig2
    public final void x1(LocalTime localTime) {
        int i = this.k;
        int i2 = i + 20;
        if (i2 >= this.t.length) {
            e2(i2);
        }
        char[] cArr = this.t;
        cArr[i] = this.g;
        int iW = h52.w(cArr, i + 1, localTime);
        cArr[iW] = this.g;
        this.k = iW + 1;
    }
}
