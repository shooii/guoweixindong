package com.huawei.secure.android.common.ssl.hostname;

import com.iflytek.sparkchain.media.speech.SpeechError;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a {
    private final String a;
    private final int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private char[] g;

    public a(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.a = name;
        this.b = name.length();
    }

    private String a() {
        int i;
        int i2;
        char c;
        int i3 = this.c;
        this.d = i3;
        this.e = i3;
        while (true) {
            int i4 = this.c;
            int i5 = this.b;
            char[] cArr = this.g;
            if (i4 >= i5) {
                int i6 = this.d;
                return new String(cArr, i6, this.e - i6);
            }
            char c2 = cArr[i4];
            if (c2 != ' ') {
                if (c2 != ';') {
                    if (c2 == '\\') {
                        int i7 = this.e;
                        this.e = i7 + 1;
                        cArr[i7] = b();
                        this.c++;
                    } else if (c2 != '+' && c2 != ',') {
                        int i8 = this.e;
                        this.e = i8 + 1;
                        cArr[i8] = c2;
                        this.c = i4 + 1;
                    }
                }
                int i9 = this.d;
                return new String(cArr, i9, this.e - i9);
            }
            int i10 = this.e;
            this.f = i10;
            this.c = i4 + 1;
            this.e = i10 + 1;
            cArr[i10] = ' ';
            while (true) {
                i = this.c;
                i2 = this.b;
                if (i >= i2) {
                    break;
                }
                char[] cArr2 = this.g;
                if (cArr2[i] != ' ') {
                    break;
                }
                int i11 = this.e;
                this.e = i11 + 1;
                cArr2[i11] = ' ';
                this.c = i + 1;
            }
            if (i == i2 || (c = this.g[i]) == ',' || c == '+' || c == ';') {
                char[] cArr3 = this.g;
                int i12 = this.d;
                return new String(cArr3, i12, this.f - i12);
            }
        }
    }

    private char c() {
        int i;
        int i2;
        int iA = a(this.c);
        this.c++;
        if (iA < 128) {
            return (char) iA;
        }
        if (iA < 192 || iA > 247) {
            return '?';
        }
        if (iA <= 223) {
            i = iA & 31;
            i2 = 1;
        } else if (iA <= 239) {
            i = iA & 15;
            i2 = 2;
        } else {
            i = iA & 7;
            i2 = 3;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            if (i5 == this.b || this.g[i5] != '\\') {
                return '?';
            }
            int i6 = i4 + 2;
            this.c = i6;
            int iA2 = a(i6);
            this.c++;
            if ((iA2 & 192) != 128) {
                return '?';
            }
            i = (i << 6) + (iA2 & 63);
        }
        return (char) i;
    }

    private String d() {
        char[] cArr;
        char c;
        int i = this.c;
        if (i + 4 >= this.b) {
            ik5.a("Unexpected end of DN: ", this.a);
            return null;
        }
        this.d = i;
        this.c = i + 1;
        while (true) {
            int i2 = this.c;
            if (i2 == this.b || (c = (cArr = this.g)[i2]) == '+' || c == ',' || c == ';') {
                this.e = i2;
                break;
            }
            if (c == ' ') {
                this.e = i2;
                this.c = i2 + 1;
                while (true) {
                    int i3 = this.c;
                    if (i3 >= this.b || this.g[i3] != ' ') {
                        break;
                    }
                    this.c = i3 + 1;
                }
            } else {
                if (c >= 'A' && c <= 'F') {
                    cArr[i2] = (char) (c + ' ');
                }
                this.c = i2 + 1;
            }
        }
        int i4 = this.e;
        int i5 = this.d;
        int i6 = i4 - i5;
        if (i6 < 5 || (i6 & 1) == 0) {
            ik5.a("Unexpected end of DN: ", this.a);
            return null;
        }
        int i7 = i6 / 2;
        byte[] bArr = new byte[i7];
        int i8 = i5 + 1;
        for (int i9 = 0; i9 < i7; i9++) {
            bArr[i9] = (byte) a(i8);
            i8 += 2;
        }
        return new String(this.g, this.d, i6);
    }

    private String e() {
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        char c2;
        char c3;
        int i5;
        char c4;
        char c5;
        while (true) {
            i = this.c;
            i2 = this.b;
            if (i >= i2 || this.g[i] != ' ') {
                break;
            }
            this.c = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.d = i;
        this.c = i + 1;
        while (true) {
            i3 = this.c;
            i4 = this.b;
            if (i3 >= i4 || (c5 = this.g[i3]) == '=' || c5 == ' ') {
                break;
            }
            this.c = i3 + 1;
        }
        if (i3 >= i4) {
            ik5.a("Unexpected end of DN: ", this.a);
            return null;
        }
        this.e = i3;
        if (this.g[i3] == ' ') {
            while (true) {
                i3 = this.c;
                i5 = this.b;
                if (i3 >= i5 || (c4 = this.g[i3]) == '=' || c4 != ' ') {
                    break;
                }
                this.c = i3 + 1;
            }
            if (this.g[i3] != '=' || i3 == i5) {
                ik5.a("Unexpected end of DN: ", this.a);
                return null;
            }
        }
        this.c = i3 + 1;
        while (true) {
            int i6 = this.c;
            if (i6 >= this.b || this.g[i6] != ' ') {
                break;
            }
            this.c = i6 + 1;
        }
        int i7 = this.e;
        int i8 = this.d;
        if (i7 - i8 > 4) {
            char[] cArr = this.g;
            if (cArr[i8 + 3] == '.' && (((c = cArr[i8]) == 'O' || c == 'o') && (((c2 = cArr[i8 + 1]) == 'I' || c2 == 'i') && ((c3 = cArr[i8 + 2]) == 'D' || c3 == 'd')))) {
                i8 += 4;
                this.d = i8;
            }
        }
        return new String(this.g, i8, i7 - i8);
    }

    private String f() {
        int i = this.c + 1;
        this.c = i;
        this.d = i;
        this.e = i;
        while (true) {
            int i2 = this.c;
            if (i2 == this.b) {
                ik5.a("Unexpected end of DN: ", this.a);
                return null;
            }
            char[] cArr = this.g;
            char c = cArr[i2];
            if (c == '\"') {
                this.c = i2 + 1;
                while (true) {
                    int i3 = this.c;
                    if (i3 >= this.b || this.g[i3] != ' ') {
                        break;
                    }
                    this.c = i3 + 1;
                }
                char[] cArr2 = this.g;
                int i4 = this.d;
                return new String(cArr2, i4, this.e - i4);
            }
            int i5 = this.e;
            if (c == '\\') {
                cArr[i5] = b();
            } else {
                cArr[i5] = c;
            }
            this.c++;
            this.e++;
        }
    }

    public List<String> b(String str) {
        String strF;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = this.a.toCharArray();
        List<String> arrayList = Collections.EMPTY_LIST;
        String strE = e();
        if (strE == null) {
            return arrayList;
        }
        do {
            int i = this.c;
            if (i >= this.b) {
                return arrayList;
            }
            char c = this.g[i];
            if (c == '\"') {
                strF = f();
            } else if (c != '#') {
                strF = (c == '+' || c == ',' || c == ';') ? "" : a();
            } else {
                strF = d();
            }
            if (str.equalsIgnoreCase(strE)) {
                if (arrayList.isEmpty()) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(strF);
            }
            int i2 = this.c;
            if (i2 >= this.b) {
                return arrayList;
            }
            char c2 = this.g[i2];
            if (c2 != ',' && c2 != ';' && c2 != '+') {
                ik5.a("Malformed DN: ", this.a);
                return null;
            }
            this.c = i2 + 1;
            strE = e();
        } while (strE != null);
        ik5.a("Malformed DN: ", this.a);
        return null;
    }

    private char b() {
        int i = this.c + 1;
        this.c = i;
        if (i != this.b) {
            char c = this.g[i];
            if (c != ' ' && c != '%' && c != '\\' && c != '_' && c != '\"' && c != '#') {
                switch (c) {
                    default:
                        switch (c) {
                            case SpeechError.TIP_ERROR_IVP_TOO_LOW /* 59 */:
                            case '<':
                            case SpeechError.TIP_ERROR_IVP_UTTER_TOO_SHORT /* 61 */:
                            case '>':
                                break;
                            default:
                                return c();
                        }
                    case '*':
                    case '+':
                    case ',':
                        return c;
                }
            }
            return c;
        }
        ik5.a("Unexpected end of DN: ", this.a);
        return (char) 0;
    }

    private int a(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 < this.b) {
            char[] cArr = this.g;
            char c = cArr[i];
            if (c >= '0' && c <= '9') {
                i2 = c - '0';
            } else if (c >= 'a' && c <= 'f') {
                i2 = c - 'W';
            } else {
                if (c < 'A' || c > 'F') {
                    ik5.a("Malformed DN: ", this.a);
                    return 0;
                }
                i2 = c - '7';
            }
            char c2 = cArr[i4];
            if (c2 >= '0' && c2 <= '9') {
                i3 = c2 - '0';
            } else if (c2 >= 'a' && c2 <= 'f') {
                i3 = c2 - 'W';
            } else {
                if (c2 < 'A' || c2 > 'F') {
                    ik5.a("Malformed DN: ", this.a);
                    return 0;
                }
                i3 = c2 - '7';
            }
            return (i2 << 4) + i3;
        }
        ik5.a("Malformed DN: ", this.a);
        return 0;
    }

    public String a(String str) {
        String strF;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = this.a.toCharArray();
        String strE = e();
        if (strE == null) {
            return null;
        }
        do {
            int i = this.c;
            if (i == this.b) {
                return null;
            }
            char c = this.g[i];
            if (c == '\"') {
                strF = f();
            } else if (c == '#') {
                strF = d();
            } else if (c != '+' && c != ',' && c != ';') {
                strF = a();
            } else {
                strF = "";
            }
            if (str.equalsIgnoreCase(strE)) {
                return strF;
            }
            int i2 = this.c;
            if (i2 >= this.b) {
                return null;
            }
            char c2 = this.g[i2];
            if (c2 != ',' && c2 != ';' && c2 != '+') {
                ik5.a("Malformed DN: ", this.a);
                return null;
            }
            this.c = i2 + 1;
            strE = e();
        } while (strE != null);
        ik5.a("Malformed DN: ", this.a);
        return null;
    }
}
