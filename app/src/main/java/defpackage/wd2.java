package defpackage;

import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface wd2 {
    static String a(byte b) {
        if (b == 72) {
            return "INT32 " + Integer.toString(b);
        }
        if (b == 127) {
            return "SYMBOL " + Integer.toString(b);
        }
        switch (b) {
            case -111:
                return "BINARY " + Integer.toString(b);
            case wt3.ERROR_CODE_CONTENT_ALREADY_PLAYING /* -110 */:
                return "TYPED_ANY " + Integer.toString(b);
            case wt3.ERROR_CODE_END_OF_PLAYLIST /* -109 */:
                return "REFERENCE " + Integer.toString(b);
            default:
                switch (b) {
                    case -91:
                        return "OBJECT_END " + Integer.toString(b);
                    case -90:
                        return "OBJECT " + Integer.toString(b);
                    case -89:
                        return "LOCAL_TIME " + Integer.toString(b);
                    case -88:
                        return "LOCAL_DATETIME " + Integer.toString(b);
                    case -87:
                        return "LOCAL_DATE " + Integer.toString(b);
                    case -86:
                        return "TIMESTAMP_WITH_TIMEZONE " + Integer.toString(b);
                    case -85:
                        return "TIMESTAMP_MILLIS " + Integer.toString(b);
                    case -84:
                        return "TIMESTAMP_SECONDS " + Integer.toString(b);
                    case -83:
                        return "TIMESTAMP_MINUTES " + Integer.toString(b);
                    case -82:
                        return "TIMESTAMP " + Integer.toString(b);
                    case -81:
                        return "NULL " + Integer.toString(b);
                    case -80:
                        return "FALSE " + Integer.toString(b);
                    case -79:
                        return "TRUE " + Integer.toString(b);
                    case -78:
                    case -77:
                    case -76:
                    case -75:
                        return "DOUBLE " + Integer.toString(b);
                    case -74:
                    case -73:
                        return "FLOAT " + Integer.toString(b);
                    case -72:
                    case -71:
                        return "DECIMAL " + Integer.toString(b);
                    case -70:
                    case -69:
                        return "BIGINT " + Integer.toString(b);
                    case -68:
                        return "INT16 " + Integer.toString(b);
                    case -67:
                        return "INT8 " + Integer.toString(b);
                    case -66:
                    case -65:
                        return "INT64 " + Integer.toString(b);
                    default:
                        switch (b) {
                            case 122:
                                return "STR_UTF8 " + Integer.toString(b);
                            case 123:
                                return "STR_UTF16 " + Integer.toString(b);
                            case 124:
                                return "STR_UTF16LE " + Integer.toString(b);
                            case 125:
                                return "STR_UTF16BE " + Integer.toString(b);
                            default:
                                if (b >= -108 && b <= -92) {
                                    return "ARRAY " + Integer.toString(b);
                                }
                                if (b >= 73 && b <= 121) {
                                    return "STR_ASCII " + Integer.toString(b);
                                }
                                if (b >= -16 && b <= 47) {
                                    return "INT32 " + Integer.toString(b);
                                }
                                if (b >= 48 && b <= 63) {
                                    return "INT32 " + Integer.toString(b);
                                }
                                if (b >= 64 && b <= 71) {
                                    return "INT32 " + Integer.toString(b);
                                }
                                if (b >= -40 && b <= -17) {
                                    return "INT64 " + Integer.toString(b);
                                }
                                if (b >= -56 && b <= -41) {
                                    return "INT64 " + Integer.toString(b);
                                }
                                if (b < -64 || b > -57) {
                                    return Integer.toString(b);
                                }
                                return "INT64 " + Integer.toString(b);
                        }
                }
        }
    }

    static byte[] b(String str) {
        byte[] bArr;
        int length;
        int i = 0;
        if (str == null) {
            return new byte[]{-81};
        }
        if (md2.c == 8) {
            char[] cArrB = md2.b(str);
            int length2 = cArrB.length;
            if (length2 <= 47) {
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        byte[] bArr2 = new byte[cArrB.length + 1];
                        bArr2[0] = (byte) (length2 + 73);
                        while (i < length2) {
                            int i3 = i + 1;
                            bArr2[i3] = (byte) cArrB[i];
                            i = i3;
                        }
                        return bArr2;
                    }
                    if (cArrB[i2] > 127) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            Function function = md2.z;
            if (function != null && md2.y.applyAsInt(str) == 0 && (length = (bArr = (byte[]) function.apply(str)).length) <= 47) {
                byte[] bArr3 = new byte[bArr.length + 1];
                bArr3[0] = (byte) (length + 73);
                System.arraycopy(bArr, 0, bArr3, 1, bArr.length);
                return bArr3;
            }
        }
        jg2 jg2Var = new jg2(new ig2$a(ce2.C), null);
        try {
            jg2Var.S1(str);
            byte[] bArrL = jg2Var.l();
            jg2Var.close();
            return bArrL;
        } catch (Throwable th) {
            try {
                jg2Var.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
