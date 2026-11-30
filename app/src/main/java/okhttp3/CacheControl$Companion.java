package okhttp3;

import defpackage.ap4;
import defpackage.cp4;
import defpackage.ts0;
import io.netty.handler.codec.http.HttpHeaders$Names;
import io.netty.handler.codec.http.HttpHeaders$Values;
import io.netty.handler.codec.http2.Http2CodecUtil;
import io.netty.util.internal.StringUtil;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CacheControl$Companion {
    public /* synthetic */ CacheControl$Companion(ts0 ts0Var) {
        this();
    }

    private final int indexOfElement(String str, String str2, int i) {
        int length = str.length();
        while (i < length) {
            if (cp4.F(str2, str.charAt(i), false, 2, null)) {
                return i;
            }
            i++;
        }
        return str.length();
    }

    public static /* synthetic */ int indexOfElement$default(CacheControl$Companion cacheControl$Companion, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return cacheControl$Companion.indexOfElement(str, str2, i);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0049  */
    /* JADX WARN: Code duplicated, block: B:21:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:42:0x010a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0152  */
    /* JADX WARN: Code duplicated, block: B:57:0x0160  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x015a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x012e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x011c A[SYNTHETIC] */
    public final CacheControl parse(Headers headers) {
        int iIndexOfElement;
        int iIndexOfElement2;
        String string;
        boolean z;
        String string2;
        Headers headers2 = headers;
        headers2.getClass();
        int size = headers2.size();
        boolean z2 = true;
        boolean z3 = true;
        int i = 0;
        String str = null;
        boolean z4 = false;
        boolean z5 = false;
        int nonNegativeInt = -1;
        int nonNegativeInt2 = -1;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        int nonNegativeInt3 = -1;
        int nonNegativeInt4 = -1;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        while (i < size) {
            String strName = headers2.name(i);
            String strValue = headers2.value(i);
            if (ap4.p(strName, "Cache-Control", z2)) {
                if (str == null) {
                    str = strValue;
                }
                iIndexOfElement = 0;
                while (iIndexOfElement < strValue.length()) {
                    iIndexOfElement2 = indexOfElement(strValue, "=,;", iIndexOfElement);
                    string = cp4.s0(strValue.substring(iIndexOfElement, iIndexOfElement2)).toString();
                    z = z2;
                    if (iIndexOfElement2 != strValue.length() || strValue.charAt(iIndexOfElement2) == ',' || strValue.charAt(iIndexOfElement2) == ';') {
                        strValue = strValue;
                        iIndexOfElement = iIndexOfElement2 + 1;
                        string2 = null;
                    } else {
                        int iIndexOfNonWhitespace = Util.indexOfNonWhitespace(strValue, iIndexOfElement2 + 1);
                        if (iIndexOfNonWhitespace >= strValue.length() || strValue.charAt(iIndexOfNonWhitespace) != '\"') {
                            strValue = strValue;
                            iIndexOfElement = indexOfElement(strValue, ",;", iIndexOfNonWhitespace);
                            string2 = cp4.s0(strValue.substring(iIndexOfNonWhitespace, iIndexOfElement)).toString();
                        } else {
                            int i2 = iIndexOfNonWhitespace + 1;
                            String str2 = strValue;
                            int iO = cp4.O(str2, StringUtil.DOUBLE_QUOTE, i2, false, 4, null);
                            strValue = str2;
                            iIndexOfElement = iO + 1;
                            string2 = strValue.substring(i2, iO);
                        }
                    }
                    if (ap4.p("no-cache", string, z)) {
                        z4 = z;
                        z2 = z4;
                    } else if (ap4.p(HttpHeaders$Values.NO_STORE, string, z)) {
                        z5 = z;
                        z2 = z5;
                    } else {
                        if (ap4.p("max-age", string, z)) {
                            nonNegativeInt = Util.toNonNegativeInt(string2, -1);
                        } else if (ap4.p(HttpHeaders$Values.S_MAXAGE, string, z)) {
                            nonNegativeInt2 = Util.toNonNegativeInt(string2, -1);
                        } else if (ap4.p("private", string, z)) {
                            z6 = z;
                            z2 = z6;
                        } else if (ap4.p("public", string, z)) {
                            z7 = z;
                            z2 = z7;
                        } else if (ap4.p("must-revalidate", string, z)) {
                            z8 = z;
                            z2 = z8;
                        } else if (ap4.p("max-stale", string, z)) {
                            nonNegativeInt3 = Util.toNonNegativeInt(string2, Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE);
                        } else if (ap4.p("min-fresh", string, z)) {
                            nonNegativeInt4 = Util.toNonNegativeInt(string2, -1);
                        } else if (ap4.p("only-if-cached", string, z)) {
                            z9 = z;
                            z2 = z9;
                        } else if (ap4.p("no-transform", string, z)) {
                            z10 = z;
                            z2 = z10;
                        } else if (ap4.p("immutable", string, z)) {
                            z11 = z;
                            z2 = z11;
                        }
                        z2 = z;
                    }
                }
                i++;
                headers2 = headers;
                z2 = z2;
            } else {
                if (ap4.p(strName, HttpHeaders$Names.PRAGMA, z2)) {
                }
                i++;
                headers2 = headers;
                z2 = z2;
            }
            z3 = false;
            iIndexOfElement = 0;
            while (iIndexOfElement < strValue.length()) {
                iIndexOfElement2 = indexOfElement(strValue, "=,;", iIndexOfElement);
                string = cp4.s0(strValue.substring(iIndexOfElement, iIndexOfElement2)).toString();
                z = z2;
                if (iIndexOfElement2 != strValue.length()) {
                    strValue = strValue;
                    iIndexOfElement = iIndexOfElement2 + 1;
                    string2 = null;
                } else {
                    strValue = strValue;
                    iIndexOfElement = iIndexOfElement2 + 1;
                    string2 = null;
                }
                if (ap4.p("no-cache", string, z)) {
                    z4 = z;
                    z2 = z4;
                } else if (ap4.p(HttpHeaders$Values.NO_STORE, string, z)) {
                    z5 = z;
                    z2 = z5;
                } else {
                    if (ap4.p("max-age", string, z)) {
                        nonNegativeInt = Util.toNonNegativeInt(string2, -1);
                    } else if (ap4.p(HttpHeaders$Values.S_MAXAGE, string, z)) {
                        nonNegativeInt2 = Util.toNonNegativeInt(string2, -1);
                    } else if (ap4.p("private", string, z)) {
                        z6 = z;
                        z2 = z6;
                    } else if (ap4.p("public", string, z)) {
                        z7 = z;
                        z2 = z7;
                    } else if (ap4.p("must-revalidate", string, z)) {
                        z8 = z;
                        z2 = z8;
                    } else if (ap4.p("max-stale", string, z)) {
                        nonNegativeInt3 = Util.toNonNegativeInt(string2, Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE);
                    } else if (ap4.p("min-fresh", string, z)) {
                        nonNegativeInt4 = Util.toNonNegativeInt(string2, -1);
                    } else if (ap4.p("only-if-cached", string, z)) {
                        z9 = z;
                        z2 = z9;
                    } else if (ap4.p("no-transform", string, z)) {
                        z10 = z;
                        z2 = z10;
                    } else if (ap4.p("immutable", string, z)) {
                        z11 = z;
                        z2 = z11;
                    }
                    z2 = z;
                }
            }
            i++;
            headers2 = headers;
            z2 = z2;
        }
        return new CacheControl(z4, z5, nonNegativeInt, nonNegativeInt2, z6, z7, z8, nonNegativeInt3, nonNegativeInt4, z9, z10, z11, !z3 ? null : str, null);
    }

    private CacheControl$Companion() {
    }
}
