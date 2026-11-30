package defpackage;

import com.umeng.analytics.pro.bc;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class uo0 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', ' ', '$', '%', '*', '+', '-', '.', '/', ':'};

    public static kp0 a(byte[] bArr, v85 v85Var, b91 b91Var, Map map) throws as1 {
        byte[] bArr2 = bArr;
        qq qqVar = new qq(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(1);
        int iD = -1;
        int iD2 = -1;
        boolean z = false;
        z90 characterSetECIByValue = null;
        while (true) {
            try {
                e03 e03VarForBits = qqVar.a() < 4 ? e03.TERMINATOR : e03.forBits(qqVar.d(4));
                int[] iArr = uo0$a.a;
                switch (iArr[e03VarForBits.ordinal()]) {
                    case 5:
                        break;
                    case 6:
                    case 7:
                        z = true;
                        break;
                    case 8:
                        if (qqVar.a() < 16) {
                            throw as1.getFormatInstance();
                        }
                        iD = qqVar.d(8);
                        iD2 = qqVar.d(8);
                        break;
                        break;
                    case 9:
                        characterSetECIByValue = z90.getCharacterSetECIByValue(g(qqVar));
                        if (characterSetECIByValue == null) {
                            throw as1.getFormatInstance();
                        }
                        break;
                        break;
                    case 10:
                        int iD3 = qqVar.d(4);
                        int iD4 = qqVar.d(e03VarForBits.getCharacterCountBits(v85Var));
                        if (iD3 == 1) {
                            d(qqVar, sb, iD4);
                        }
                        break;
                    default:
                        int iD5 = qqVar.d(e03VarForBits.getCharacterCountBits(v85Var));
                        int i = iArr[e03VarForBits.ordinal()];
                        if (i == 1) {
                            f(qqVar, sb, iD5);
                        } else if (i == 2) {
                            b(qqVar, sb, iD5, z);
                        } else if (i == 3) {
                            c(qqVar, sb, iD5, characterSetECIByValue, arrayList, map);
                        } else {
                            if (i != 4) {
                                throw as1.getFormatInstance();
                            }
                            e(qqVar, sb, iD5);
                        }
                        break;
                }
                if (e03VarForBits == e03.TERMINATOR) {
                    String string = sb.toString();
                    if (arrayList.isEmpty()) {
                        arrayList = null;
                    }
                    return new kp0(bArr2, string, arrayList, b91Var != null ? b91Var.toString() : null, iD, iD2);
                }
                bArr2 = bArr;
            } catch (IllegalArgumentException unused) {
                throw as1.getFormatInstance();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    public static void b(qq qqVar, StringBuilder sb, int i, boolean z) throws as1 {
        while (i > 1) {
            if (qqVar.a() < 11) {
                throw as1.getFormatInstance();
            }
            int iD = qqVar.d(11);
            sb.append(h(iD / 45));
            sb.append(h(iD % 45));
            i -= 2;
        }
        if (i == 1) {
            if (qqVar.a() < 6) {
                throw as1.getFormatInstance();
            }
            sb.append(h(qqVar.d(6)));
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        } else {
                            sb.setCharAt(length, (char) 29);
                        }
                    } else {
                        sb.setCharAt(length, (char) 29);
                    }
                }
            }
        }
    }

    public static void c(qq qqVar, StringBuilder sb, int i, z90 z90Var, Collection collection, Map map) throws as1 {
        if ((i << 3) > qqVar.a()) {
            throw as1.getFormatInstance();
        }
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) qqVar.d(8);
        }
        try {
            sb.append(new String(bArr, z90Var == null ? oo4.a(bArr, map) : z90Var.name()));
            collection.add(bArr);
        } catch (UnsupportedEncodingException unused) {
            throw as1.getFormatInstance();
        }
    }

    public static void d(qq qqVar, StringBuilder sb, int i) throws as1 {
        if (i * 13 > qqVar.a()) {
            throw as1.getFormatInstance();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int iD = qqVar.d(13);
            int i3 = (iD % 96) | ((iD / 96) << 8);
            int i4 = i3 + (i3 < 2560 ? 41377 : 42657);
            bArr[i2] = (byte) (i4 >> 8);
            bArr[i2 + 1] = (byte) i4;
            i2 += 2;
            i--;
        }
        try {
            sb.append(new String(bArr, "GB2312"));
        } catch (UnsupportedEncodingException unused) {
            throw as1.getFormatInstance();
        }
    }

    public static void e(qq qqVar, StringBuilder sb, int i) throws as1 {
        if (i * 13 > qqVar.a()) {
            throw as1.getFormatInstance();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int iD = qqVar.d(13);
            int i3 = (iD % 192) | ((iD / 192) << 8);
            int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
            bArr[i2] = (byte) (i4 >> 8);
            bArr[i2 + 1] = (byte) i4;
            i2 += 2;
            i--;
        }
        try {
            sb.append(new String(bArr, "SJIS"));
        } catch (UnsupportedEncodingException unused) {
            throw as1.getFormatInstance();
        }
    }

    public static void f(qq qqVar, StringBuilder sb, int i) throws as1 {
        while (i >= 3) {
            if (qqVar.a() < 10) {
                throw as1.getFormatInstance();
            }
            int iD = qqVar.d(10);
            if (iD >= 1000) {
                throw as1.getFormatInstance();
            }
            sb.append(h(iD / 100));
            sb.append(h((iD / 10) % 10));
            sb.append(h(iD % 10));
            i -= 3;
        }
        if (i == 2) {
            if (qqVar.a() < 7) {
                throw as1.getFormatInstance();
            }
            int iD2 = qqVar.d(7);
            if (iD2 >= 100) {
                throw as1.getFormatInstance();
            }
            sb.append(h(iD2 / 10));
            sb.append(h(iD2 % 10));
            return;
        }
        if (i == 1) {
            if (qqVar.a() < 4) {
                throw as1.getFormatInstance();
            }
            int iD3 = qqVar.d(4);
            if (iD3 >= 10) {
                throw as1.getFormatInstance();
            }
            sb.append(h(iD3));
        }
    }

    public static int g(qq qqVar) throws as1 {
        int iD = qqVar.d(8);
        if ((iD & bc.d) == 0) {
            return iD & 127;
        }
        if ((iD & 192) == 128) {
            return qqVar.d(8) | ((iD & 63) << 8);
        }
        if ((iD & 224) == 192) {
            return qqVar.d(16) | ((iD & 31) << 16);
        }
        throw as1.getFormatInstance();
    }

    public static char h(int i) throws as1 {
        char[] cArr = a;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw as1.getFormatInstance();
    }
}
