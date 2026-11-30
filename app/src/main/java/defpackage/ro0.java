package defpackage;

import com.umeng.analytics.pro.bc;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class ro0 {
    public static final char[] b;
    public static final char[] d;
    public static final char[] a = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
    public static final char[] c = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
    public static final char[] e = {'`', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '{', '|', '}', '~', 127};

    static {
        char[] cArr = {'!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/', ':', ';', '<', '=', '>', '?', '@', '[', '\\', ']', '^', '_'};
        b = cArr;
        d = cArr;
    }

    public static kp0 a(byte[] bArr) throws as1 {
        qq qqVar = new qq(bArr);
        StringBuilder sb = new StringBuilder(100);
        StringBuilder sb2 = new StringBuilder(0);
        ArrayList arrayList = new ArrayList(1);
        ro0$b ro0_bC = ro0$b.ASCII_ENCODE;
        do {
            ro0$b ro0_b = ro0$b.ASCII_ENCODE;
            if (ro0_bC == ro0_b) {
                ro0_bC = c(qqVar, sb, sb2);
            } else {
                int i = ro0$a.a[ro0_bC.ordinal()];
                if (i == 1) {
                    e(qqVar, sb);
                } else if (i == 2) {
                    g(qqVar, sb);
                } else if (i == 3) {
                    b(qqVar, sb);
                } else if (i == 4) {
                    f(qqVar, sb);
                } else {
                    if (i != 5) {
                        throw as1.getFormatInstance();
                    }
                    d(qqVar, sb, arrayList);
                }
                ro0_bC = ro0_b;
            }
            if (ro0_bC == ro0$b.PAD_ENCODE) {
                break;
            }
        } while (qqVar.a() > 0);
        if (sb2.length() > 0) {
            sb.append((CharSequence) sb2);
        }
        String string = sb.toString();
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        return new kp0(bArr, string, arrayList, null);
    }

    public static void b(qq qqVar, StringBuilder sb) throws as1 {
        int iD;
        int[] iArr = new int[3];
        while (qqVar.a() != 8 && (iD = qqVar.d(8)) != 254) {
            h(iD, qqVar.d(8), iArr);
            for (int i = 0; i < 3; i++) {
                int i2 = iArr[i];
                if (i2 == 0) {
                    sb.append('\r');
                } else if (i2 == 1) {
                    sb.append('*');
                } else if (i2 == 2) {
                    sb.append('>');
                } else if (i2 == 3) {
                    sb.append(' ');
                } else if (i2 < 14) {
                    sb.append((char) (i2 + 44));
                } else {
                    if (i2 >= 40) {
                        throw as1.getFormatInstance();
                    }
                    sb.append((char) (i2 + 51));
                }
            }
            if (qqVar.a() <= 0) {
                return;
            }
        }
    }

    public static ro0$b c(qq qqVar, StringBuilder sb, StringBuilder sb2) throws as1 {
        boolean z = false;
        do {
            int iD = qqVar.d(8);
            if (iD == 0) {
                throw as1.getFormatInstance();
            }
            if (iD > 128) {
                if (iD != 129) {
                    if (iD > 229) {
                        switch (iD) {
                            case 230:
                                return ro0$b.C40_ENCODE;
                            case 231:
                                return ro0$b.BASE256_ENCODE;
                            case 232:
                                sb.append((char) 29);
                                break;
                            case 233:
                            case 234:
                            case 241:
                                break;
                            case 235:
                                z = true;
                                break;
                            case 236:
                                sb.append("[)>\u001e05\u001d");
                                sb2.insert(0, "\u001e\u0004");
                                break;
                            case 237:
                                sb.append("[)>\u001e06\u001d");
                                sb2.insert(0, "\u001e\u0004");
                                break;
                            case 238:
                                return ro0$b.ANSIX12_ENCODE;
                            case 239:
                                return ro0$b.TEXT_ENCODE;
                            case 240:
                                return ro0$b.EDIFACT_ENCODE;
                            default:
                                if (iD != 254 || qqVar.a() != 0) {
                                    throw as1.getFormatInstance();
                                }
                                break;
                        }
                    } else {
                        int i = iD - 130;
                        if (i < 10) {
                            sb.append('0');
                        }
                        sb.append(i);
                    }
                } else {
                    return ro0$b.PAD_ENCODE;
                }
            } else {
                if (z) {
                    iD += bc.d;
                }
                sb.append((char) (iD - 1));
                return ro0$b.ASCII_ENCODE;
            }
        } while (qqVar.a() > 0);
        return ro0$b.ASCII_ENCODE;
    }

    public static void d(qq qqVar, StringBuilder sb, Collection collection) throws as1 {
        int iC = qqVar.c();
        int i = iC + 2;
        int i2 = i(qqVar.d(8), iC + 1);
        if (i2 == 0) {
            i2 = qqVar.a() / 8;
        } else if (i2 >= 250) {
            i2 = ((i2 - 249) * 250) + i(qqVar.d(8), i);
            i = iC + 3;
        }
        if (i2 < 0) {
            throw as1.getFormatInstance();
        }
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            if (qqVar.a() < 8) {
                throw as1.getFormatInstance();
            }
            bArr[i3] = (byte) i(qqVar.d(8), i);
            i3++;
            i++;
        }
        collection.add(bArr);
        try {
            sb.append(new String(bArr, "ISO8859_1"));
        } catch (UnsupportedEncodingException e2) {
            uk5.a("Platform does not support required encoding: ".concat(String.valueOf(e2)));
        }
    }

    public static void e(qq qqVar, StringBuilder sb) throws as1 {
        int iD;
        int[] iArr = new int[3];
        boolean z = false;
        int i = 0;
        while (qqVar.a() != 8 && (iD = qqVar.d(8)) != 254) {
            h(iD, qqVar.d(8), iArr);
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = iArr[i2];
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            char[] cArr = b;
                            if (i3 < cArr.length) {
                                char c2 = cArr[i3];
                                if (z) {
                                    sb.append((char) (c2 + 128));
                                    z = false;
                                } else {
                                    sb.append(c2);
                                }
                            } else if (i3 == 27) {
                                sb.append((char) 29);
                            } else {
                                if (i3 != 30) {
                                    throw as1.getFormatInstance();
                                }
                                z = true;
                            }
                        } else {
                            if (i != 3) {
                                throw as1.getFormatInstance();
                            }
                            if (z) {
                                sb.append((char) (i3 + 224));
                                z = false;
                            } else {
                                sb.append((char) (i3 + 96));
                            }
                        }
                    } else if (z) {
                        sb.append((char) (i3 + bc.d));
                        z = false;
                    } else {
                        sb.append((char) i3);
                    }
                    i = 0;
                } else if (i3 < 3) {
                    i = i3 + 1;
                } else {
                    char[] cArr2 = a;
                    if (i3 >= cArr2.length) {
                        throw as1.getFormatInstance();
                    }
                    char c3 = cArr2[i3];
                    if (z) {
                        sb.append((char) (c3 + 128));
                        z = false;
                    } else {
                        sb.append(c3);
                    }
                }
            }
            if (qqVar.a() <= 0) {
                return;
            }
        }
    }

    public static void f(qq qqVar, StringBuilder sb) {
        while (qqVar.a() > 16) {
            for (int i = 0; i < 4; i++) {
                int iD = qqVar.d(6);
                if (iD == 31) {
                    int iB = 8 - qqVar.b();
                    if (iB != 8) {
                        qqVar.d(iB);
                        return;
                    }
                    return;
                }
                if ((iD & 32) == 0) {
                    iD |= 64;
                }
                sb.append((char) iD);
            }
            if (qqVar.a() <= 0) {
                return;
            }
        }
    }

    public static void g(qq qqVar, StringBuilder sb) throws as1 {
        int iD;
        int[] iArr = new int[3];
        boolean z = false;
        int i = 0;
        while (qqVar.a() != 8 && (iD = qqVar.d(8)) != 254) {
            h(iD, qqVar.d(8), iArr);
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = iArr[i2];
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            char[] cArr = d;
                            if (i3 < cArr.length) {
                                char c2 = cArr[i3];
                                if (z) {
                                    sb.append((char) (c2 + 128));
                                    z = false;
                                } else {
                                    sb.append(c2);
                                }
                            } else if (i3 == 27) {
                                sb.append((char) 29);
                            } else {
                                if (i3 != 30) {
                                    throw as1.getFormatInstance();
                                }
                                z = true;
                            }
                        } else {
                            if (i != 3) {
                                throw as1.getFormatInstance();
                            }
                            char[] cArr2 = e;
                            if (i3 >= cArr2.length) {
                                throw as1.getFormatInstance();
                            }
                            char c3 = cArr2[i3];
                            if (z) {
                                sb.append((char) (c3 + 128));
                                z = false;
                            } else {
                                sb.append(c3);
                            }
                        }
                    } else if (z) {
                        sb.append((char) (i3 + bc.d));
                        z = false;
                    } else {
                        sb.append((char) i3);
                    }
                    i = 0;
                } else if (i3 < 3) {
                    i = i3 + 1;
                } else {
                    char[] cArr3 = c;
                    if (i3 >= cArr3.length) {
                        throw as1.getFormatInstance();
                    }
                    char c4 = cArr3[i3];
                    if (z) {
                        sb.append((char) (c4 + 128));
                        z = false;
                    } else {
                        sb.append(c4);
                    }
                }
            }
            if (qqVar.a() <= 0) {
                return;
            }
        }
    }

    public static void h(int i, int i2, int[] iArr) {
        int i3 = ((i << 8) + i2) - 1;
        int i4 = i3 / 1600;
        iArr[0] = i4;
        int i5 = i3 - (i4 * 1600);
        int i6 = i5 / 40;
        iArr[1] = i6;
        iArr[2] = i5 - (i6 * 40);
    }

    public static int i(int i, int i2) {
        int i3 = i - (((i2 * 149) % 255) + 1);
        return i3 >= 0 ? i3 : i3 + bc.e;
    }
}
