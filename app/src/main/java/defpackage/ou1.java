package defpackage;

import com.alibaba.fastjson.parser.JSONToken;
import com.amap.api.location.AMapLocation;
import com.bluetrum.devicemanager.cmd.Command;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ou1 {
    public final mi2 a;
    public int[] b;
    public int[] c;
    public int[] d;
    public int[] e;
    public short f;
    public short g;
    public int h;
    public int[] i;

    public ou1(mi2 mi2Var) {
        this.a = mi2Var;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0165  */
    /* JADX WARN: Code duplicated, block: B:117:0x016a  */
    /* JADX WARN: Code duplicated, block: B:161:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:193:0x0240  */
    /* JADX WARN: Code duplicated, block: B:196:0x0246  */
    /* JADX WARN: Code duplicated, block: B:202:0x0251  */
    /* JADX WARN: Code duplicated, block: B:50:0x0096  */
    public static int d(hu4 hu4Var, String str, int i) {
        int iH;
        char cCharAt = str.charAt(i);
        if (cCharAt == 'F') {
            return 4194306;
        }
        String strSubstring = "com/alibaba/fastjson2/reader/FieldReader";
        String strSubstring2 = null;
        if (cCharAt != 'L') {
            if (cCharAt != 'S') {
                if (cCharAt == 'V') {
                    return 0;
                }
                if (cCharAt != 'I') {
                    if (cCharAt == 'J') {
                        return 4194308;
                    }
                    if (cCharAt != 'Z') {
                        if (cCharAt == '[') {
                            int i2 = i + 1;
                            while (str.charAt(i2) == '[') {
                                i2++;
                            }
                            char cCharAt2 = str.charAt(i2);
                            if (cCharAt2 == 'F') {
                                iH = 4194306;
                            } else if (cCharAt2 == 'L') {
                                if (i != 0) {
                                    strSubstring = null;
                                } else if (!str.equals("[Lcom/alibaba/fastjson2/writer/FieldWriter;")) {
                                    if (str.equals("[Lcom/alibaba/fastjson2/reader/FieldReader;")) {
                                        strSubstring = "Lcom/alibaba/fastjson2/reader/FieldReader";
                                    } else {
                                        strSubstring = null;
                                    }
                                }
                                if (strSubstring == null) {
                                    strSubstring = str.substring(i2 + 1, str.length() - 1);
                                }
                                iH = hu4Var.h(strSubstring) | 8388608;
                            } else if (cCharAt2 == 'S') {
                                iH = 4194316;
                            } else if (cCharAt2 == 'Z') {
                                iH = 4194313;
                            } else if (cCharAt2 == 'I') {
                                iH = 4194305;
                            } else if (cCharAt2 != 'J') {
                                switch (cCharAt2) {
                                    case 'B':
                                        iH = 4194314;
                                        break;
                                    case 'C':
                                        iH = 4194315;
                                        break;
                                    case 'D':
                                        iH = 4194307;
                                        break;
                                    default:
                                        ce4.a();
                                        return 0;
                                }
                            } else {
                                iH = 4194308;
                            }
                            return ((i2 - i) << 26) | iH;
                        }
                        switch (cCharAt) {
                            case 'B':
                            case 'C':
                                break;
                            case 'D':
                                return 4194307;
                            default:
                                ce4.a();
                                return 0;
                        }
                    }
                }
            }
            return 4194305;
        }
        char c = 3;
        byte b = -1;
        if (i == 0) {
            switch (str.hashCode()) {
                case -1603319396:
                    if (str.equals("Lcom/alibaba/fastjson2/writer/FieldWriter;")) {
                        b = 0;
                    }
                    break;
                case -484446980:
                    if (str.equals("Lcom/alibaba/fastjson2/reader/FieldReader;")) {
                        b = 1;
                    }
                    break;
                case -26611358:
                    if (str.equals("Lcom/alibaba/fastjson2/JSONReader;")) {
                        b = 2;
                    }
                    break;
                case 8167489:
                    if (str.equals("Lsun/misc/Unsafe;")) {
                        b = c;
                    }
                    break;
                case 126245681:
                    if (str.equals("Ljava/util/List;")) {
                        c = 4;
                        b = c;
                        break;
                    }
                    strSubstring2 = strSubstring;
                    break;
                case 296832740:
                    if (str.equals("Ljava/util/function/Supplier;")) {
                        c = 5;
                        b = c;
                        break;
                    }
                    strSubstring2 = strSubstring;
                    break;
                case 495983538:
                    if (str.equals("Lcom/alibaba/fastjson2/JSONWriter;")) {
                        c = 6;
                        b = c;
                        break;
                    }
                    strSubstring2 = strSubstring;
                    break;
                case 961047515:
                    if (str.equals("Lcom/alibaba/fastjson2/reader/ObjectReader;")) {
                        c = 7;
                        b = c;
                        break;
                    }
                    strSubstring2 = strSubstring;
                    break;
                case 1379658506:
                    if (str.equals("Ljava/lang/String;")) {
                        c = '\b';
                        b = c;
                        break;
                    }
                    strSubstring2 = strSubstring;
                    break;
                case 1518216451:
                    if (str.equals("Ljava/lang/Class;")) {
                        c = '\t';
                        b = c;
                        break;
                    }
                    strSubstring2 = strSubstring;
                    break;
                case 1601768860:
                    if (str.equals("Ljava/lang/Object;")) {
                        c = '\n';
                        b = c;
                        break;
                    }
                    strSubstring2 = strSubstring;
                    break;
                case 2052705071:
                    if (str.equals("Ljava/lang/reflect/Type;")) {
                        c = 11;
                        b = c;
                        break;
                    }
                    strSubstring2 = strSubstring;
                    break;
            }
            switch (b) {
                case 0:
                    strSubstring = "com/alibaba/fastjson2/writer/FieldWriter";
                    break;
                case 1:
                    break;
                case 2:
                    strSubstring = "com/alibaba/fastjson2/JSONReader";
                    break;
                case 3:
                    strSubstring = "sun/misc/Unsafe";
                    break;
                case 4:
                    strSubstring = "java/util/List";
                    break;
                case 5:
                    strSubstring = "java/util/function/Supplier";
                    break;
                case 6:
                    strSubstring = "com/alibaba/fastjson2/JSONWriter";
                    break;
                case 7:
                    strSubstring = "com/alibaba/fastjson2/reader/ObjectReader";
                    break;
                case 8:
                    strSubstring = "java/lang/String";
                    break;
                case 9:
                    strSubstring = "java/lang/Class";
                    break;
                case 10:
                    strSubstring = "java/lang/Object";
                    break;
                case 11:
                    strSubstring = "java/lang/reflect/Type";
                    break;
                default:
                    strSubstring = null;
                    break;
            }
            strSubstring2 = strSubstring;
        } else if (i != 2) {
            if (i == 3) {
                switch (str) {
                    case "(J)Lcom/alibaba/fastjson2/reader/FieldReader;":
                        break;
                    case "(I)Ljava/lang/Object;":
                        strSubstring = "java/lang/Object";
                        break;
                    case "(I)Ljava/lang/Integer;":
                        strSubstring = "java/lang/Integer";
                        break;
                    default:
                        strSubstring = null;
                        break;
                }
                strSubstring2 = strSubstring;
            } else if (i != 36) {
                if (i != 54) {
                    switch (str) {
                        case "(Lcom/alibaba/fastjson2/JSONReader;Ljava/lang/reflect/Type;Ljava/lang/Object;J)Ljava/lang/Object;":
                            if (i == 79) {
                                strSubstring2 = "java/lang/Object";
                                break;
                            }
                            break;
                        case "(Lcom/alibaba/fastjson2/JSONWriter;Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson2/writer/ObjectWriter;":
                            if (i == 60) {
                                strSubstring2 = "com/alibaba/fastjson2/writer/ObjectWriter";
                                break;
                            }
                            break;
                        case "(Lcom/alibaba/fastjson2/writer/FieldWriter;Ljava/lang/Object;)Ljava/lang/String;":
                            if (i == 62) {
                                strSubstring2 = "java/lang/String";
                                break;
                            }
                            break;
                        case "(Lcom/alibaba/fastjson2/JSONWriter;Ljava/lang/Class;)Lcom/alibaba/fastjson2/writer/ObjectWriter;":
                            if (i == 53) {
                                strSubstring2 = "com/alibaba/fastjson2/writer/ObjectWriter";
                                break;
                            }
                            break;
                    }
                } else if (str.equals("(Lcom/alibaba/fastjson2/JSONReader;Ljava/lang/Class;J)Lcom/alibaba/fastjson2/reader/ObjectReader;")) {
                    strSubstring2 = "com/alibaba/fastjson2/reader/ObjectReader";
                } else if (str.equals("(Lcom/alibaba/fastjson2/JSONReader;Ljava/lang/Class;J)Ljava/lang/Object;")) {
                    strSubstring2 = "java/lang/Object";
                }
            } else if (str.equals("(Lcom/alibaba/fastjson2/JSONReader;)Ljava/lang/Object;")) {
                strSubstring2 = "java/lang/Object";
            } else if (str.equals("(Lcom/alibaba/fastjson2/JSONReader;)Lcom/alibaba/fastjson2/reader/ObjectReader;")) {
                strSubstring2 = "com/alibaba/fastjson2/reader/ObjectReader";
            }
        } else if (str.equals("()Ljava/lang/Class;")) {
            strSubstring2 = "java/lang/Class";
        } else if (str.equals("()Ljava/lang/String;")) {
            strSubstring2 = "java/lang/String";
        }
        if (strSubstring2 == null) {
            strSubstring2 = str.substring(i + 1, str.length() - 1);
        }
        return hu4Var.h(strSubstring2) | 8388608;
    }

    public static boolean h(hu4 hu4Var, int i, int[] iArr, int i2) {
        int iMin;
        int iH;
        int i3 = iArr[i2];
        if (i3 == i) {
            return false;
        }
        if ((67108863 & i) == 4194309) {
            if (i3 == 4194309) {
                return false;
            }
            i = 4194309;
        }
        if (i3 == 0) {
            iArr[i2] = i;
            return true;
        }
        int i4 = i3 & (-67108864);
        int iG = 4194304;
        if (i4 == 0 && (i3 & 62914560) != 8388608) {
            if (i3 != 4194309 || ((i & (-67108864)) == 0 && (i & 62914560) != 8388608)) {
                i = 4194304;
            }
            iG = i;
        } else {
            if (i == 4194309) {
                return false;
            }
            if ((i & (-4194304)) != ((-4194304) & i3)) {
                int i5 = i & (-67108864);
                if (i5 != 0 || (i & 62914560) == 8388608) {
                    if (i5 != 0 && (i & 62914560) != 8388608) {
                        i5 -= 67108864;
                    }
                    if (i4 != 0 && (i3 & 62914560) != 8388608) {
                        i4 -= 67108864;
                    }
                    iMin = Math.min(i5, i4) | 8388608;
                    iH = hu4Var.h("java/lang/Object");
                    iG = iMin | iH;
                }
            } else if ((i3 & 62914560) == 8388608) {
                iG = (i & (-67108864)) | 8388608 | hu4Var.g(i & 1048575, 1048575 & i3);
            } else {
                iMin = ((i & (-67108864)) - 67108864) | 8388608;
                iH = hu4Var.h("java/lang/Object");
                iG = iMin | iH;
            }
        }
        if (iG == i3) {
            return false;
        }
        iArr[i2] = iG;
        return true;
    }

    public final void a(uy2 uy2Var) {
        int[] iArr = this.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = 2;
            if (i2 >= iArr.length) {
                break;
            }
            int i6 = iArr[i2];
            if (i6 != 4194308 && i6 != 4194307) {
                i5 = 1;
            }
            i2 += i5;
            if (i6 == 4194304) {
                i4++;
            } else {
                i3 += i4 + 1;
                i4 = 0;
            }
        }
        int[] iArr2 = this.c;
        int i7 = 0;
        int i8 = 0;
        while (i7 < iArr2.length) {
            int i9 = iArr2[i7];
            i7 += (i9 == 4194308 || i9 == 4194307) ? 2 : 1;
            i8++;
        }
        int iJ = uy2Var.j(this.a.b, i3, i8);
        int i10 = 0;
        while (true) {
            int i11 = i3 - 1;
            if (i3 <= 0) {
                break;
            }
            int i12 = iArr[i10];
            i10 += (i12 == 4194308 || i12 == 4194307) ? 2 : 1;
            uy2Var.g(iJ, i12);
            i3 = i11;
            iJ++;
        }
        while (true) {
            int i13 = i8 - 1;
            if (i8 <= 0) {
                uy2Var.i();
                return;
            }
            int i14 = iArr2[i];
            i += (i14 == 4194308 || i14 == 4194307) ? 2 : 1;
            uy2Var.g(iJ, i14);
            i8 = i13;
            iJ++;
        }
    }

    public final void b(int i) {
        int[] iArr = this.i;
        if (iArr == null) {
            iArr = new int[2];
            this.i = iArr;
        }
        int length = iArr.length;
        int i2 = this.h;
        if (i2 >= length) {
            iArr = new int[Math.max(i2 + 1, length * 2)];
            System.arraycopy(this.i, 0, iArr, 0, length);
            this.i = iArr;
        }
        int i3 = this.h;
        this.h = i3 + 1;
        iArr[i3] = i;
    }

    public void c(int i, int i2, gu4 gu4Var, hu4 hu4Var) {
        switch (i) {
            case 0:
            case 116:
            case 117:
            case 118:
            case 119:
            case 145:
            case 146:
            case 147:
            case 167:
            case 177:
                break;
            case 1:
                m(4194309);
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 16:
            case 17:
            case JSONToken.SET /* 21 */:
                m(4194305);
                break;
            case 9:
            case 10:
            case JSONToken.TREE_SET /* 22 */:
                m(4194308);
                m(4194304);
                break;
            case 11:
            case 12:
            case 13:
            case JSONToken.UNDEFINED /* 23 */:
                m(4194306);
                break;
            case 14:
            case 15:
            case JSONToken.SEMI /* 24 */:
                m(4194307);
                m(4194304);
                break;
            case 18:
                int i3 = gu4Var.b;
                switch (i3) {
                    case 3:
                        m(4194305);
                        break;
                    case 4:
                        m(4194306);
                        break;
                    case 5:
                        m(4194308);
                        m(4194304);
                        break;
                    case 6:
                        m(4194307);
                        m(4194304);
                        break;
                    case 7:
                        m(hu4Var.h("java/lang/Class") | 8388608);
                        break;
                    case 8:
                        m(hu4Var.h("java/lang/String") | 8388608);
                        break;
                    default:
                        switch (i3) {
                            case 15:
                                m(hu4Var.h("java/lang/invoke/MethodHandle") | 8388608);
                                break;
                            case 16:
                                m(hu4Var.h("java/lang/invoke/MethodType") | 8388608);
                                break;
                            case 17:
                                n(hu4Var, gu4Var.e);
                                break;
                            default:
                                mj5.a();
                                break;
                        }
                        break;
                }
                break;
            case 19:
            case 20:
            case JSONToken.HEX /* 26 */:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case AMapLocation.ERROR_CODE_NO_COMPENSATION_CACHE /* 33 */:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 48:
            case 49:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
            case 69:
            case 70:
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 85:
            case 86:
            case 90:
            case 91:
            case 93:
            case 94:
            case 98:
            case 99:
            case 102:
            case 103:
            case 106:
            case 107:
            case 110:
            case 111:
            case 114:
            case 115:
            case 133:
            case 134:
            case 135:
            case 137:
            case 138:
            case 140:
            case 141:
            case 144:
            case 168:
            case 169:
            case 186:
            case 188:
            case 189:
            case 196:
            case 197:
            default:
                ce4.a();
                break;
            case JSONToken.DOT /* 25 */:
                m(g(i2));
                break;
            case 46:
            case 51:
            case 52:
            case 53:
            case 96:
            case 100:
            case 104:
            case 108:
            case 112:
            case 120:
            case 122:
            case 124:
            case 126:
            case 128:
            case 130:
            case 136:
            case 142:
            case 149:
            case 150:
                k(2);
                m(4194305);
                break;
            case 47:
            case 143:
                k(2);
                m(4194308);
                m(4194304);
                break;
            case 50:
                k(1);
                int iJ = j();
                if (iJ != 4194309) {
                    iJ -= 67108864;
                }
                m(iJ);
                break;
            case 54:
            case 56:
            case 58:
                p(i2, j());
                if (i2 > 0) {
                    int i4 = i2 - 1;
                    int iG = g(i4);
                    if (iG == 4194308 || iG == 4194307) {
                        p(i4, 4194304);
                    } else {
                        int i5 = iG & 62914560;
                        if (i5 == 16777216 || i5 == 20971520) {
                            p(i4, iG | 1048576);
                        }
                    }
                }
                break;
            case 55:
            case 57:
                k(1);
                p(i2, j());
                p(i2 + 1, 4194304);
                if (i2 > 0) {
                    int i6 = i2 - 1;
                    int iG2 = g(i6);
                    if (iG2 == 4194308 || iG2 == 4194307) {
                        p(i6, 4194304);
                    } else {
                        int i7 = iG2 & 62914560;
                        if (i7 == 16777216 || i7 == 20971520) {
                            p(i6, iG2 | 1048576);
                        }
                    }
                }
                break;
            case 87:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 170:
            case 171:
            case 172:
            case 174:
            case 176:
            case 191:
            case 194:
            case 195:
            case 198:
            case 199:
                k(1);
                break;
            case 88:
            case 159:
            case 160:
            case 161:
            case 162:
            case 163:
            case 164:
            case 165:
            case 166:
            case 173:
            case 175:
                k(2);
                break;
            case 89:
                int iJ2 = j();
                m(iJ2);
                m(iJ2);
                break;
            case 92:
                int iJ3 = j();
                int iJ4 = j();
                m(iJ4);
                m(iJ3);
                m(iJ4);
                m(iJ3);
                break;
            case 95:
                int iJ5 = j();
                int iJ6 = j();
                m(iJ5);
                m(iJ6);
                break;
            case 97:
            case 101:
            case 105:
            case 109:
            case 113:
            case 127:
            case 129:
            case 131:
                k(4);
                m(4194308);
                m(4194304);
                break;
            case 121:
            case 123:
            case 125:
                k(3);
                m(4194308);
                m(4194304);
                break;
            case 132:
                p(i2, 4194305);
                break;
            case 139:
            case 190:
            case 193:
                k(1);
                m(4194305);
                break;
            case 148:
            case 151:
            case 152:
                k(4);
                m(4194305);
                break;
            case 178:
                n(hu4Var, gu4Var.e);
                break;
            case 179:
                l(gu4Var.e);
                break;
            case 180:
                k(1);
                n(hu4Var, gu4Var.e);
                break;
            case 181:
                l(gu4Var.e);
                j();
                break;
            case 182:
            case 183:
            case 184:
            case 185:
                l(gu4Var.e);
                if (i != 184) {
                    int iJ7 = j();
                    if (i == 183 && gu4Var.d.charAt(0) == '<') {
                        b(iJ7);
                    }
                }
                n(hu4Var, gu4Var.e);
                break;
            case 187:
                m(hu4Var.j(gu4Var.e, i2) | 12582912);
                break;
            case 192:
                String str = gu4Var.e;
                j();
                if (str.charAt(0) != '[') {
                    m(hu4Var.h(str) | 8388608);
                } else {
                    n(hu4Var, str);
                }
                break;
        }
    }

    public final int e(int i, int i2) {
        int i3 = (-67108864) & i;
        int i4 = 62914560 & i;
        if (i4 == 16777216) {
            int i5 = i3 + this.b[i & 1048575];
            if ((i & 1048576) == 0 || !(i5 == 4194308 || i5 == 4194307)) {
                return i5;
            }
            return 4194304;
        }
        if (i4 != 20971520) {
            return i;
        }
        int i6 = i3 + this.c[i2 - (i & 1048575)];
        if ((i & 1048576) == 0 || !(i6 == 4194308 || i6 == 4194307)) {
            return i6;
        }
        return 4194304;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    /* JADX WARN: Code duplicated, block: B:23:0x004f A[LOOP:0: B:7:0x000d->B:23:0x004f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0037 A[SYNTHETIC] */
    public final int f(hu4 hu4Var, int i) {
        int i2;
        int iH;
        if (i == 4194310 || ((-4194304) & i) == 12582912) {
            for (int i3 = 0; i3 < this.h; i3++) {
                int i4 = this.i[i3];
                int i5 = (-67108864) & i4;
                int i6 = 62914560 & i4;
                int i7 = i4 & 1048575;
                if (i6 == 16777216) {
                    i2 = this.b[i7];
                } else {
                    if (i6 == 20971520) {
                        int[] iArr = this.c;
                        i2 = iArr[iArr.length - i7];
                    }
                    if (i == i4) {
                        if (i == 4194310) {
                            iH = hu4Var.h(hu4Var.b);
                        } else {
                            iH = hu4Var.h(hu4Var.h[i & 1048575].e);
                        }
                        return 8388608 | iH;
                    }
                }
                i4 = i2 + i5;
                if (i == i4) {
                    if (i == 4194310) {
                        iH = hu4Var.h(hu4Var.b);
                    } else {
                        iH = hu4Var.h(hu4Var.h[i & 1048575].e);
                    }
                    return 8388608 | iH;
                }
            }
        }
        return i;
    }

    public final int g(int i) {
        int[] iArr = this.d;
        if (iArr == null || i >= iArr.length) {
            return i | 16777216;
        }
        int i2 = iArr[i];
        if (i2 != 0) {
            return i2;
        }
        int i3 = 16777216 | i;
        iArr[i] = i3;
        return i3;
    }

    public final boolean i(hu4 hu4Var, ou1 ou1Var) {
        int i;
        int length = this.b.length;
        int length2 = this.c.length;
        boolean zH = true;
        boolean zH2 = ou1Var.b == null;
        if (zH2) {
            ou1Var.b = new int[length];
        }
        int i2 = 0;
        while (i2 < length) {
            int[] iArr = this.d;
            int iF = (iArr == null || i2 >= iArr.length || (i = iArr[i2]) == 0) ? this.b[i2] : e(i, length2);
            if (this.i != null) {
                iF = f(hu4Var, iF);
            }
            zH2 |= h(hu4Var, iF, ou1Var.b, i2);
            i2++;
        }
        int length3 = this.c.length + this.f;
        if (ou1Var.c == null) {
            ou1Var.c = new int[this.g + length3];
        } else {
            zH = zH2;
        }
        for (int i3 = 0; i3 < length3; i3++) {
            int iF2 = this.c[i3];
            if (this.i != null) {
                iF2 = f(hu4Var, iF2);
            }
            zH |= h(hu4Var, iF2, ou1Var.c, i3);
        }
        for (int i4 = 0; i4 < this.g; i4++) {
            int iE = e(this.e[i4], length2);
            if (this.i != null) {
                iE = f(hu4Var, iE);
            }
            zH |= h(hu4Var, iE, ou1Var.c, length3 + i4);
        }
        return zH;
    }

    public final int j() {
        short s = this.g;
        if (s <= 0) {
            short s2 = (short) (this.f - 1);
            this.f = s2;
            return (-s2) | 20971520;
        }
        int[] iArr = this.e;
        short s3 = (short) (s - 1);
        this.g = s3;
        return iArr[s3];
    }

    public final void k(int i) {
        short s = this.g;
        if (s >= i) {
            this.g = (short) (s - i);
        } else {
            this.f = (short) (this.f - (i - s));
            this.g = (short) 0;
        }
    }

    public final void l(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt == '(') {
            k((u45.b(str) >> 2) - 1);
        } else if (cCharAt == 'J' || cCharAt == 'D') {
            k(2);
        } else {
            k(1);
        }
    }

    public final void m(int i) {
        int[] iArr = this.e;
        if (iArr == null) {
            iArr = new int[10];
            this.e = iArr;
        }
        int length = iArr.length;
        short s = this.g;
        if (s >= length) {
            iArr = new int[Math.max(s + 1, length * 2)];
            System.arraycopy(this.e, 0, iArr, 0, length);
            this.e = iArr;
        }
        short s2 = this.g;
        short s3 = (short) (s2 + 1);
        this.g = s3;
        iArr[s2] = i;
        short s4 = (short) (this.f + s3);
        mi2 mi2Var = this.a;
        if (s4 > mi2Var.d) {
            mi2Var.d = s4;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void n(hu4 hu4Var, String str) {
        str.getClass();
        int i = 20;
        byte b = -1;
        switch (str.hashCode()) {
            case -2043530993:
                if (str.equals("(Ljava/lang/Enum;)V")) {
                    b = 0;
                }
                break;
            case -1428966913:
                if (str.equals("(Ljava/lang/String;)V")) {
                    b = 1;
                }
                break;
            case -470836938:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONWriter;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;J)V")) {
                    b = 2;
                }
                break;
            case -263498853:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONWriter;Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson2/writer/ObjectWriter;")) {
                    b = 3;
                }
                break;
            case -176321095:
                if (str.equals("(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;)V")) {
                    b = 4;
                }
                break;
            case -126180830:
                if (str.equals("()Ljava/lang/Class;")) {
                    b = 5;
                }
                break;
            case 39784:
                if (str.equals("()I")) {
                    b = 6;
                }
                break;
            case 39785:
                if (str.equals("()J")) {
                    b = 7;
                }
                break;
            case 39797:
                if (str.equals("()V")) {
                    b = 8;
                }
                break;
            case 39801:
                if (str.equals("()Z")) {
                    b = 9;
                }
                break;
            case 1263150:
                if (str.equals("(I)V")) {
                    b = 10;
                }
                break;
            case 1264111:
                if (str.equals("(J)V")) {
                    b = Command.INFO_AUTO_ANSWER;
                }
                break;
            case 1264115:
                if (str.equals("(J)Z")) {
                    b = 12;
                }
                break;
            case 149404307:
                if (str.equals("(Lcom/alibaba/fastjson2/writer/FieldWriter;Ljava/lang/Object;)Ljava/lang/String;")) {
                    b = Command.INFO_IS_TWS;
                }
                break;
            case 162211716:
                if (str.equals("(Ljava/lang/Object;Ljava/lang/reflect/Type;)Z")) {
                    b = 14;
                }
                break;
            case 204540071:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONWriter;)V")) {
                    b = 15;
                }
                break;
            case 204540075:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONWriter;)Z")) {
                    b = Command.INFO_FW_CHECKSUM;
                }
                break;
            case 438407678:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONWriter;ZLjava/util/List;)V")) {
                    b = 17;
                }
                break;
            case 1192622657:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONWriter;Ljava/lang/Enum;)V")) {
                    b = 18;
                }
                break;
            case 1422865092:
                if (str.equals("(I)Ljava/lang/Object;")) {
                    b = Command.INFO_ANC_GAIN_NUM;
                }
                break;
            case 1565685777:
                if (str.equals("(Ljava/lang/Object;)V")) {
                    b = 20;
                }
                break;
            case 1565685781:
                if (str.equals("(Ljava/lang/Object;)Z")) {
                    b = Command.INFO_ALL_EQ_SETTINGS;
                }
                break;
            case 1638725077:
                if (str.equals("(I)Ljava/lang/Integer;")) {
                    b = 22;
                }
                break;
            case 1655445243:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONWriter;Ljava/lang/Class;)Lcom/alibaba/fastjson2/writer/ObjectWriter;")) {
                    b = Command.INFO_PRODUCT_COLOR;
                }
                break;
            case 2045804348:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONWriter;I)V")) {
                    b = 24;
                }
                break;
            case 2045805309:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONWriter;J)V")) {
                    b = 25;
                }
                break;
        }
        switch (b) {
            case 0:
                i = 18;
                break;
            case 1:
            case 20:
            case JSONToken.SET /* 21 */:
                break;
            case 2:
                i = 97;
                break;
            case 3:
                i = 60;
                break;
            case 4:
                i = 72;
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                i = 2;
                break;
            case 10:
            case 11:
            case 12:
            case 19:
            case JSONToken.TREE_SET /* 22 */:
                i = 3;
                break;
            case 13:
                i = 62;
                break;
            case 14:
                i = 44;
                break;
            case 15:
            case 16:
                i = 36;
                break;
            case 17:
            case JSONToken.UNDEFINED /* 23 */:
                i = 53;
                break;
            case 18:
                i = 52;
                break;
            case JSONToken.SEMI /* 24 */:
            case JSONToken.DOT /* 25 */:
                i = 37;
                break;
            default:
                if (str.charAt(0) != '(') {
                    i = 0;
                } else {
                    int iMax = 1;
                    while (str.charAt(iMax) != ')') {
                        while (str.charAt(iMax) == '[') {
                            iMax++;
                        }
                        int i2 = iMax + 1;
                        iMax = str.charAt(iMax) == 'L' ? Math.max(i2, str.indexOf(59, i2) + 1) : i2;
                    }
                    i = iMax + 1;
                }
                break;
        }
        int iD = d(hu4Var, str, i);
        if (iD != 0) {
            m(iD);
            if (iD == 4194308 || iD == 4194307) {
                m(4194304);
            }
        }
    }

    public final void o(hu4 hu4Var, int i, String str, int i2) {
        int i3;
        int[] iArr = new int[i2];
        this.b = iArr;
        this.c = new int[0];
        if ((i & 8) == 0) {
            i3 = 1;
            if ((i & 262144) == 0) {
                iArr[0] = hu4Var.h(hu4Var.b) | 8388608;
            } else {
                iArr[0] = 4194310;
            }
        } else {
            i3 = 0;
        }
        for (u45 u45Var : u45.a(str)) {
            int iD = d(hu4Var, u45Var.d(), 0);
            int[] iArr2 = this.b;
            int i4 = i3 + 1;
            iArr2[i3] = iD;
            if (iD == 4194308 || iD == 4194307) {
                i3 += 2;
                iArr2[i4] = 4194304;
            } else {
                i3 = i4;
            }
        }
        while (i3 < i2) {
            this.b[i3] = 4194304;
            i3++;
        }
    }

    public final void p(int i, int i2) {
        int[] iArr = this.d;
        if (iArr == null) {
            iArr = new int[10];
            this.d = iArr;
        }
        int length = iArr.length;
        if (i >= length) {
            iArr = new int[Math.max(i + 1, length * 2)];
            System.arraycopy(this.d, 0, iArr, 0, length);
            this.d = iArr;
        }
        iArr[i] = i2;
    }
}
