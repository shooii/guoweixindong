package defpackage;

import com.amap.api.location.AMapLocation;
import com.bluetrum.devicemanager.cmd.Command;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ig2$c {
    public static final ig2$c g = new ig2$c((ig2$c) null, "$");
    public final ig2$c a;
    public final String b;
    public final int c;
    public String d;
    public ig2$c e;
    public ig2$c f;

    public ig2$c(ig2$c ig2_c, String str) {
        this.a = ig2_c;
        this.b = str;
        this.c = -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ig2$c.class == obj.getClass()) {
            ig2$c ig2_c = (ig2$c) obj;
            if (this.c == ig2_c.c && Objects.equals(this.a, ig2_c.a) && Objects.equals(this.b, ig2_c.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c));
    }

    /* JADX WARN: Code duplicated, block: B:141:0x02cf A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:143:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:144:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:82:0x0191 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:84:0x0198  */
    public String toString() {
        char c;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        String str = this.d;
        if (str != null) {
            return str;
        }
        byte[] bArrCopyOf = new byte[16];
        ig2$c[] ig2_cArr = new ig2$c[4];
        int i8 = 0;
        for (ig2$c ig2_c = this; ig2_c != null; ig2_c = ig2_c.a) {
            if (ig2_cArr.length == i8) {
                ig2_cArr = (ig2$c[]) Arrays.copyOf(ig2_cArr, ig2_cArr.length + 4);
            }
            ig2_cArr[i8] = ig2_c;
            i8++;
        }
        char c2 = 1;
        int i9 = i8 - 1;
        boolean z = true;
        int i10 = i9;
        int i11 = 0;
        while (i10 >= 0) {
            ig2$c ig2_c2 = ig2_cArr[i10];
            String str2 = ig2_c2.b;
            if (str2 == null) {
                int i12 = ig2_c2.c;
                int iL = h52.l(i12);
                while (i11 + iL + 2 >= bArrCopyOf.length) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> c2));
                }
                bArrCopyOf[i11] = 91;
                int i13 = i11 + 1 + iL;
                h52.f(i12, i13, bArrCopyOf);
                i11 = i13 + 1;
                bArrCopyOf[i13] = 93;
            } else {
                int i14 = i11 + 1;
                if (i14 >= bArrCopyOf.length) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> c2));
                }
                if (i10 != i9) {
                    bArrCopyOf[i11] = Command.COMMAND_LED_MODE;
                    i11 = i14;
                }
                char c3 = 55296;
                char c4 = 127;
                char c5 = '~';
                if (md2.c == 8) {
                    char[] cArrB = md2.b(str2);
                    int i15 = 0;
                    while (i15 < cArrB.length) {
                        char c6 = cArrB[i15];
                        if (c6 != '`' && c6 != '~') {
                            switch (c6) {
                                default:
                                    switch (c6) {
                                        default:
                                            switch (c6) {
                                                default:
                                                    switch (c6) {
                                                        default:
                                                            switch (c6) {
                                                                case '[':
                                                                case '\\':
                                                                case ']':
                                                                case '^':
                                                                    break;
                                                                default:
                                                                    if (c6 < c2 || c6 > c4) {
                                                                        c2 = c2;
                                                                        if (c6 >= c3 && c6 < 57344) {
                                                                            if (c6 < 56320) {
                                                                                if (str2.length() - i10 < 2) {
                                                                                    i7 = -1;
                                                                                } else {
                                                                                    char cCharAt = str2.charAt(i10 + 1);
                                                                                    if (cCharAt < 56320 || cCharAt >= 57344) {
                                                                                        i6 = i11 + 1;
                                                                                        bArrCopyOf[i11] = Command.COMMAND_GESTURE_DISABLED;
                                                                                    } else {
                                                                                        i7 = ((c6 << '\n') + cCharAt) - 56613888;
                                                                                    }
                                                                                }
                                                                                if (i7 < 0) {
                                                                                    if (i11 == bArrCopyOf.length) {
                                                                                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                                    }
                                                                                    i6 = i11 + 1;
                                                                                    bArrCopyOf[i11] = Command.COMMAND_GESTURE_DISABLED;
                                                                                } else {
                                                                                    int i16 = i11 + 3;
                                                                                    if (i16 >= bArrCopyOf.length) {
                                                                                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                                    }
                                                                                    bArrCopyOf[i11] = (byte) ((i7 >> 18) | 240);
                                                                                    bArrCopyOf[i11 + 1] = (byte) (((i7 >> 12) & 63) | 128);
                                                                                    bArrCopyOf[i11 + 2] = (byte) (((i7 >> 6) & 63) | 128);
                                                                                    bArrCopyOf[i16] = (byte) ((i7 & 63) | 128);
                                                                                    i6 = i11 + 4;
                                                                                    i15++;
                                                                                }
                                                                            } else {
                                                                                i6 = i11 + 1;
                                                                                bArrCopyOf[i11] = Command.COMMAND_GESTURE_DISABLED;
                                                                            }
                                                                            i11 = i6;
                                                                        } else if (c6 > 2047) {
                                                                            int i17 = i11 + 2;
                                                                            if (i17 >= bArrCopyOf.length) {
                                                                                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                            }
                                                                            bArrCopyOf[i11] = (byte) (((c6 >> '\f') & 15) | 224);
                                                                            bArrCopyOf[i11 + 1] = (byte) (((c6 >> 6) & 63) | 128);
                                                                            bArrCopyOf[i17] = (byte) ((c6 & '?') | 128);
                                                                            i11 += 3;
                                                                        } else {
                                                                            int i18 = i11 + 1;
                                                                            if (i18 >= bArrCopyOf.length) {
                                                                                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                            }
                                                                            bArrCopyOf[i11] = (byte) (((c6 >> 6) & 31) | 192);
                                                                            bArrCopyOf[i18] = (byte) ((c6 & '?') | 128);
                                                                            i11 += 2;
                                                                        }
                                                                        z = false;
                                                                    } else {
                                                                        if (i11 == bArrCopyOf.length) {
                                                                            bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                        }
                                                                        bArrCopyOf[i11] = (byte) c6;
                                                                        i11++;
                                                                    }
                                                                    break;
                                                            }
                                                        case ':':
                                                        case ';':
                                                        case '<':
                                                        case '=':
                                                        case '>':
                                                        case '?':
                                                        case '@':
                                                            c2 = c2;
                                                            i5 = i11 + 1;
                                                            if (i5 >= bArrCopyOf.length) {
                                                                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                            }
                                                            bArrCopyOf[i11] = 92;
                                                            bArrCopyOf[i5] = (byte) c6;
                                                            i11 += 2;
                                                            break;
                                                    }
                                                case '-':
                                                case '.':
                                                case '/':
                                                    c2 = c2;
                                                    i5 = i11 + 1;
                                                    if (i5 >= bArrCopyOf.length) {
                                                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                    }
                                                    bArrCopyOf[i11] = 92;
                                                    bArrCopyOf[i5] = (byte) c6;
                                                    i11 += 2;
                                                    break;
                                            }
                                        case '%':
                                        case '&':
                                        case '\'':
                                        case '(':
                                        case ')':
                                        case '*':
                                        case '+':
                                            c2 = c2;
                                            i5 = i11 + 1;
                                            if (i5 >= bArrCopyOf.length) {
                                                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                            }
                                            bArrCopyOf[i11] = 92;
                                            bArrCopyOf[i5] = (byte) c6;
                                            i11 += 2;
                                            break;
                                    }
                                case AMapLocation.ERROR_CODE_NO_COMPENSATION_CACHE /* 33 */:
                                case '\"':
                                case '#':
                                    c2 = c2;
                                    i5 = i11 + 1;
                                    if (i5 >= bArrCopyOf.length) {
                                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                    }
                                    bArrCopyOf[i11] = 92;
                                    bArrCopyOf[i5] = (byte) c6;
                                    i11 += 2;
                                    break;
                            }
                        } else {
                            c2 = c2;
                            i5 = i11 + 1;
                            if (i5 >= bArrCopyOf.length) {
                                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                            }
                            bArrCopyOf[i11] = 92;
                            bArrCopyOf[i5] = (byte) c6;
                            i11 += 2;
                        }
                        i15++;
                        c2 = c2;
                        c3 = 55296;
                        c4 = 127;
                    }
                } else {
                    c = c2;
                    int i19 = 0;
                    while (i19 < str2.length()) {
                        char cCharAt2 = str2.charAt(i19);
                        if (cCharAt2 != '`' && cCharAt2 != c5) {
                            switch (cCharAt2) {
                                default:
                                    switch (cCharAt2) {
                                        default:
                                            switch (cCharAt2) {
                                                default:
                                                    switch (cCharAt2) {
                                                        default:
                                                            switch (cCharAt2) {
                                                                case '[':
                                                                case '\\':
                                                                case ']':
                                                                case '^':
                                                                    break;
                                                                default:
                                                                    char c7 = c;
                                                                    if (cCharAt2 < c7 || cCharAt2 > 127) {
                                                                        if (cCharAt2 >= 55296 && cCharAt2 < 57344) {
                                                                            if (cCharAt2 < 56320) {
                                                                                if (str2.length() - i10 < 2) {
                                                                                    i3 = -1;
                                                                                } else {
                                                                                    char cCharAt3 = str2.charAt(i10 + 1);
                                                                                    if (cCharAt3 < 56320 || cCharAt3 >= 57344) {
                                                                                        i2 = i11 + 1;
                                                                                        bArrCopyOf[i11] = Command.COMMAND_GESTURE_DISABLED;
                                                                                    } else {
                                                                                        i3 = ((cCharAt2 << '\n') + cCharAt3) - 56613888;
                                                                                    }
                                                                                }
                                                                                if (i3 < 0) {
                                                                                    if (i11 == bArrCopyOf.length) {
                                                                                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                                    }
                                                                                    i4 = i11 + 1;
                                                                                    bArrCopyOf[i11] = Command.COMMAND_GESTURE_DISABLED;
                                                                                } else {
                                                                                    i4 = i11 + 4;
                                                                                    if (i4 >= bArrCopyOf.length) {
                                                                                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                                    }
                                                                                    bArrCopyOf[i11] = (byte) ((i3 >> 18) | 240);
                                                                                    bArrCopyOf[i11 + 1] = (byte) (((i3 >> 12) & 63) | 128);
                                                                                    bArrCopyOf[i11 + 2] = (byte) (((i3 >> 6) & 63) | 128);
                                                                                    bArrCopyOf[i11 + 3] = (byte) ((i3 & 63) | 128);
                                                                                    i19++;
                                                                                }
                                                                                i11 = i4;
                                                                            } else {
                                                                                i2 = i11 + 1;
                                                                                bArrCopyOf[i11] = Command.COMMAND_GESTURE_DISABLED;
                                                                            }
                                                                            i11 = i2;
                                                                        } else if (cCharAt2 > 2047) {
                                                                            int i20 = i11 + 2;
                                                                            if (i20 >= bArrCopyOf.length) {
                                                                                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                            }
                                                                            bArrCopyOf[i11] = (byte) (((cCharAt2 >> '\f') & 15) | 224);
                                                                            bArrCopyOf[i11 + 1] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                                                                            bArrCopyOf[i20] = (byte) ((cCharAt2 & '?') | 128);
                                                                            i11 += 3;
                                                                        } else {
                                                                            int i21 = i11 + 1;
                                                                            if (i21 >= bArrCopyOf.length) {
                                                                                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                            }
                                                                            bArrCopyOf[i11] = (byte) (((cCharAt2 >> 6) & 31) | 192);
                                                                            bArrCopyOf[i21] = (byte) ((cCharAt2 & '?') | 128);
                                                                            i11 += 2;
                                                                        }
                                                                        z = false;
                                                                    } else {
                                                                        if (i11 == bArrCopyOf.length) {
                                                                            bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> c7));
                                                                        }
                                                                        bArrCopyOf[i11] = (byte) cCharAt2;
                                                                        i11++;
                                                                    }
                                                                    c = 1;
                                                                    break;
                                                            }
                                                        case ':':
                                                        case ';':
                                                        case '<':
                                                        case '=':
                                                        case '>':
                                                        case '?':
                                                        case '@':
                                                            i = i11 + 1;
                                                            if (i >= bArrCopyOf.length) {
                                                                c = 1;
                                                                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                            } else {
                                                                c = 1;
                                                            }
                                                            bArrCopyOf[i11] = 92;
                                                            bArrCopyOf[i] = (byte) cCharAt2;
                                                            i11 += 2;
                                                            break;
                                                    }
                                                case '-':
                                                case '.':
                                                case '/':
                                                    i = i11 + 1;
                                                    if (i >= bArrCopyOf.length) {
                                                        c = 1;
                                                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                    } else {
                                                        c = 1;
                                                    }
                                                    bArrCopyOf[i11] = 92;
                                                    bArrCopyOf[i] = (byte) cCharAt2;
                                                    i11 += 2;
                                                    break;
                                            }
                                        case '%':
                                        case '&':
                                        case '\'':
                                        case '(':
                                        case ')':
                                        case '*':
                                        case '+':
                                            i = i11 + 1;
                                            if (i >= bArrCopyOf.length) {
                                                c = 1;
                                                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                            } else {
                                                c = 1;
                                            }
                                            bArrCopyOf[i11] = 92;
                                            bArrCopyOf[i] = (byte) cCharAt2;
                                            i11 += 2;
                                            break;
                                    }
                                case AMapLocation.ERROR_CODE_NO_COMPENSATION_CACHE /* 33 */:
                                case '\"':
                                case '#':
                                    i = i11 + 1;
                                    if (i >= bArrCopyOf.length) {
                                        c = 1;
                                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                    } else {
                                        c = 1;
                                    }
                                    bArrCopyOf[i11] = 92;
                                    bArrCopyOf[i] = (byte) cCharAt2;
                                    i11 += 2;
                                    break;
                            }
                        } else {
                            i = i11 + 1;
                            if (i >= bArrCopyOf.length) {
                                c = 1;
                                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                            } else {
                                c = 1;
                            }
                            bArrCopyOf[i11] = 92;
                            bArrCopyOf[i] = (byte) cCharAt2;
                            i11 += 2;
                        }
                        i19++;
                        c5 = '~';
                    }
                }
                i10--;
                c2 = c;
            }
            c = c2;
            i10--;
            c2 = c;
        }
        if (z) {
            BiFunction biFunction = md2.x;
            if (biFunction != null) {
                if (i11 != bArrCopyOf.length) {
                    byte[] bArr = new byte[i11];
                    System.arraycopy(bArrCopyOf, 0, bArr, 0, i11);
                    bArrCopyOf = bArr;
                }
                String str3 = (String) biFunction.apply(bArrCopyOf, md2.d);
                this.d = str3;
                return str3;
            }
            if (md2.w != null) {
                char[] cArr = new char[i11];
                for (int i22 = 0; i22 < i11; i22++) {
                    cArr[i22] = (char) bArrCopyOf[i22];
                }
                String str4 = (String) md2.w.apply(cArr, Boolean.TRUE);
                this.d = str4;
                return str4;
            }
        }
        String str5 = new String(bArrCopyOf, 0, i11, z ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8);
        this.d = str5;
        return str5;
    }

    public ig2$c(ig2$c ig2_c, int i) {
        this.a = ig2_c;
        this.b = null;
        this.c = i;
    }
}
