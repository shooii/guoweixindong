package defpackage;

import com.alibaba.fastjson.parser.JSONToken;
import com.amap.api.location.AMapLocation;
import com.bluetrum.devicemanager.cmd.Command;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class u45 {
    public static final u45 e = new u45(0, "VZCBSIFJD", 0, 1);
    public static final u45 f = new u45(1, "VZCBSIFJD", 1, 2);
    public static final u45 g = new u45(2, "VZCBSIFJD", 2, 3);
    public static final u45 h = new u45(3, "VZCBSIFJD", 3, 4);
    public static final u45 i = new u45(4, "VZCBSIFJD", 4, 5);
    public static final u45 j = new u45(5, "VZCBSIFJD", 5, 6);
    public static final u45 k = new u45(6, "VZCBSIFJD", 6, 7);
    public static final u45 l;
    public static final u45 m;
    public static final u45 n;
    public static final u45 o;
    public static final u45 p;
    public static final u45 q;
    public static final u45 r;
    public static final u45 s;
    public static final u45 t;
    public static final u45 u;
    public static final u45[] v;
    public static final u45[] w;
    public static final u45[] x;
    public static final u45[] y;
    public static final u45[] z;
    public final int a;
    public final String b;
    public final int c;
    public final int d;

    static {
        u45 u45Var = new u45(7, "VZCBSIFJD", 7, 8);
        l = u45Var;
        m = new u45(8, "VZCBSIFJD", 8, 9);
        u45 u45Var2 = new u45(10, "Ljava/lang/Class;", 1, 16);
        n = u45Var2;
        u45 u45Var3 = new u45(10, "Ljava/lang/reflect/Type;", 1, 23);
        o = u45Var3;
        u45 u45Var4 = new u45(10, "Ljava/lang/Object;", 1, 17);
        p = u45Var4;
        u45 u45Var5 = new u45(10, "Ljava/lang/String;", 1, 17);
        q = u45Var5;
        u45 u45Var6 = new u45(10, "Ljava/util/List;", 1, 15);
        r = u45Var6;
        u45 u45Var7 = new u45(10, "Lcom/alibaba/fastjson2/JSONReader;", 1, 33);
        s = u45Var7;
        u45 u45Var8 = new u45(10, "Lcom/alibaba/fastjson2/JSONWriter;", 1, 33);
        t = u45Var8;
        u45 u45Var9 = new u45(10, "Ljava/util/function/Supplier;", 1, 28);
        u = u45Var9;
        v = new u45[]{u45Var2, u45Var5, u45Var5, u45Var, u45Var6};
        w = new u45[]{u45Var8, u45Var4, u45Var4, u45Var3, u45Var};
        x = new u45[]{u45Var2, u45Var9, u45Var7};
        y = new u45[]{u45Var};
        z = new u45[]{u45Var7, u45Var3, u45Var4, u45Var};
    }

    public u45(int i2, String str, int i3, int i4) {
        this.a = i2;
        this.b = str;
        this.c = i3;
        this.d = i4;
    }

    public static u45[] a(String str) {
        str.getClass();
        int i2 = 0;
        switch (str) {
            case "(Lcom/alibaba/fastjson2/JSONReader;Ljava/lang/reflect/Type;Ljava/lang/Object;J)Ljava/lang/Object;":
                return z;
            case "(Lcom/alibaba/fastjson2/JSONWriter;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;J)V":
                return w;
            case "(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;)V":
                return v;
            case "()V":
                return new u45[0];
            case "(J)Lcom/alibaba/fastjson2/reader/FieldReader;":
            case "(J)Ljava/lang/Object;":
                return y;
            case "(Ljava/lang/Class;Ljava/util/function/Supplier;[Lcom/alibaba/fastjson2/reader/FieldReader;)V":
                return x;
            default:
                int i3 = 0;
                int iMax = 1;
                while (str.charAt(iMax) != ')') {
                    while (str.charAt(iMax) == '[') {
                        iMax++;
                    }
                    int i4 = iMax + 1;
                    iMax = str.charAt(iMax) == 'L' ? Math.max(i4, str.indexOf(59, i4) + 1) : i4;
                    i3++;
                }
                u45[] u45VarArr = new u45[i3];
                int i5 = 1;
                while (str.charAt(i5) != ')') {
                    int i6 = i5;
                    while (str.charAt(i6) == '[') {
                        i6++;
                    }
                    int iMax2 = i6 + 1;
                    if (str.charAt(i6) == 'L') {
                        iMax2 = Math.max(iMax2, str.indexOf(59, iMax2) + 1);
                    }
                    u45VarArr[i2] = f(str, i5, iMax2);
                    i2++;
                    i5 = iMax2;
                }
                return u45VarArr;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int b(String str) {
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -2043530993:
                if (str.equals("(Ljava/lang/Enum;)V")) {
                    b = 0;
                }
                break;
            case -1854475207:
                if (str.equals("(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;JLcom/alibaba/fastjson2/schema/JSONSchema;Ljava/util/function/Supplier;Ljava/util/function/Function;[Lcom/alibaba/fastjson2/reader/FieldReader;)V")) {
                    b = 1;
                }
                break;
            case -1714881093:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONReader;)Ljava/lang/Object;")) {
                    b = 2;
                }
                break;
            case -1603304977:
                if (str.equals("(Ljava/lang/Object;JLjava/lang/Object;)V")) {
                    b = 3;
                }
                break;
            case -1428966913:
                if (str.equals("(Ljava/lang/String;)V")) {
                    b = 4;
                }
                break;
            case -1149691069:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONReader;Ljava/lang/Class;J)Lcom/alibaba/fastjson2/reader/ObjectReader;")) {
                    b = 5;
                }
                break;
            case -1010649456:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONReader;Ljava/lang/reflect/Type;Ljava/lang/Object;J)Ljava/lang/Object;")) {
                    b = 6;
                }
                break;
            case -585659236:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONReader;)Lcom/alibaba/fastjson2/reader/ObjectReader;")) {
                    b = 7;
                }
                break;
            case -470836938:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONWriter;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;J)V")) {
                    b = 8;
                }
                break;
            case -365204099:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONReader;Ljava/lang/Object;Ljava/lang/String;)V")) {
                    b = 9;
                }
                break;
            case -263498853:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONWriter;Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson2/writer/ObjectWriter;")) {
                    b = 10;
                }
                break;
            case -221520171:
                if (str.equals("(Ljava/util/List;Ljava/lang/reflect/Type;)V")) {
                    b = Command.INFO_AUTO_ANSWER;
                }
                break;
            case -176321095:
                if (str.equals("(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;)V")) {
                    b = 12;
                }
                break;
            case -126180830:
                if (str.equals("()Ljava/lang/Class;")) {
                    b = 13;
                }
                break;
            case -39224379:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONReader;Ljava/util/List;ILjava/lang/String;)V")) {
                    b = 14;
                }
                break;
            case 39784:
                if (str.equals("()I")) {
                    b = 15;
                }
                break;
            case 39785:
                if (str.equals("()J")) {
                    b = 16;
                }
                break;
            case 39797:
                if (str.equals("()V")) {
                    b = 17;
                }
                break;
            case 39801:
                if (str.equals("()Z")) {
                    b = 18;
                }
                break;
            case 1257388:
                if (str.equals("(C)Z")) {
                    b = Command.INFO_ANC_GAIN_NUM;
                }
                break;
            case 1263150:
                if (str.equals("(I)V")) {
                    b = 20;
                }
                break;
            case 1264111:
                if (str.equals("(J)V")) {
                    b = 21;
                }
                break;
            case 1264115:
                if (str.equals("(J)Z")) {
                    b = 22;
                }
                break;
            case 149404307:
                if (str.equals("(Lcom/alibaba/fastjson2/writer/FieldWriter;Ljava/lang/Object;)Ljava/lang/String;")) {
                    b = Command.INFO_PRODUCT_COLOR;
                }
                break;
            case 162211716:
                if (str.equals("(Ljava/lang/Object;Ljava/lang/reflect/Type;)Z")) {
                    b = 24;
                }
                break;
            case 204540071:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONWriter;)V")) {
                    b = 25;
                }
                break;
            case 204540075:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONWriter;)Z")) {
                    b = 26;
                }
                break;
            case 390338868:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONReader;Ljava/lang/Class;J)Ljava/lang/Object;")) {
                    b = Command.NOTIFICATION_MULTIPOINT_EVENT;
                }
                break;
            case 438407678:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONWriter;ZLjava/util/List;)V")) {
                    b = 28;
                }
                break;
            case 470778755:
                if (str.equals("(J)Lcom/alibaba/fastjson2/reader/FieldReader;")) {
                    b = Command.INFO_ANC_FADE_STATUS;
                }
                break;
            case 835331803:
                if (str.equals("(Ljava/lang/Class;Ljava/util/function/Supplier;[Lcom/alibaba/fastjson2/reader/FieldReader;)V")) {
                    b = 30;
                }
                break;
            case 1014040867:
                if (str.equals("(J)Ljava/lang/Object;")) {
                    b = Command.INFO_BASS_ENGINE_VALUE;
                }
                break;
            case 1192622657:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONWriter;Ljava/lang/Enum;)V")) {
                    b = 32;
                }
                break;
            case 1422865092:
                if (str.equals("(I)Ljava/lang/Object;")) {
                    b = 33;
                }
                break;
            case 1546574451:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONReader;Ljava/lang/Object;)V")) {
                    b = 34;
                }
                break;
            case 1565685777:
                if (str.equals("(Ljava/lang/Object;)V")) {
                    b = Command.COMMAND_AUTO_SHUTDOWN;
                }
                break;
            case 1565685781:
                if (str.equals("(Ljava/lang/Object;)Z")) {
                    b = Command.COMMAND_FACTORY_RESET;
                }
                break;
            case 1638725077:
                if (str.equals("(I)Ljava/lang/Integer;")) {
                    b = Command.COMMAND_WORK_MODE;
                }
                break;
            case 1655445243:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONWriter;Ljava/lang/Class;)Lcom/alibaba/fastjson2/writer/ObjectWriter;")) {
                    b = Command.COMMAND_IN_EAR_DETECT;
                }
                break;
            case 1942950347:
                if (str.equals("()Ljava/lang/String;")) {
                    b = Command.COMMAND_DEVICE_INFO;
                }
                break;
            case 2045804348:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONWriter;I)V")) {
                    b = 40;
                }
                break;
            case 2045805309:
                if (str.equals("(Lcom/alibaba/fastjson2/JSONWriter;J)V")) {
                    b = 41;
                }
                break;
        }
        switch (b) {
            case 0:
            case 4:
            case 20:
            case JSONToken.DOT /* 25 */:
            case 35:
                return 8;
            case 1:
                return 40;
            case 2:
            case 7:
            case 19:
            case JSONToken.HEX /* 26 */:
            case AMapLocation.ERROR_CODE_NO_COMPENSATION_CACHE /* 33 */:
            case 36:
            case 37:
                return 9;
            case 3:
            case 14:
                return 20;
            case 5:
            case 27:
                return 21;
            case 6:
                return 25;
            case 8:
            case 12:
                return 28;
            case 9:
            case 28:
            case 30:
            case 41:
                return 16;
            case 10:
            case JSONToken.TREE_SET /* 22 */:
            case JSONToken.UNDEFINED /* 23 */:
            case JSONToken.SEMI /* 24 */:
            case 29:
            case 31:
            case 38:
                return 13;
            case 11:
            case JSONToken.SET /* 21 */:
            case 32:
            case 34:
            case 40:
                return 12;
            case 13:
            case 15:
            case 18:
            case 39:
                return 5;
            case 16:
                return 6;
            case 17:
                return 4;
            default:
                char cCharAt = str.charAt(1);
                int i2 = 1;
                int i3 = 1;
                while (cCharAt != ')') {
                    if (cCharAt == 'J' || cCharAt == 'D') {
                        i2++;
                        i3 += 2;
                    } else {
                        while (str.charAt(i2) == '[') {
                            i2++;
                        }
                        int iMax = i2 + 1;
                        if (str.charAt(i2) == 'L') {
                            iMax = Math.max(iMax, str.indexOf(59, iMax) + 1);
                        }
                        i3++;
                        i2 = iMax;
                    }
                    cCharAt = str.charAt(i2);
                }
                char cCharAt2 = str.charAt(i2 + 1);
                if (cCharAt2 == 'V') {
                    return i3 << 2;
                }
                return (i3 << 2) | ((cCharAt2 == 'J' || cCharAt2 == 'D') ? 2 : 1);
        }
    }

    public static u45 f(String str, int i2, int i3) {
        char cCharAt = str.charAt(i2);
        if (cCharAt == '(') {
            return new u45(11, str, i2, i3);
        }
        if (cCharAt == 'F') {
            return k;
        }
        if (cCharAt != 'L') {
            if (cCharAt == 'S') {
                return i;
            }
            if (cCharAt == 'V') {
                return e;
            }
            if (cCharAt == 'I') {
                return j;
            }
            if (cCharAt == 'J') {
                return l;
            }
            if (cCharAt == 'Z') {
                return f;
            }
            if (cCharAt == '[') {
                return new u45(9, str, i2, i3);
            }
            switch (cCharAt) {
                case 'B':
                    return h;
                case 'C':
                    return g;
                case 'D':
                    return m;
                default:
                    ce4.a();
                    return null;
            }
        }
        int i4 = i3 - i2;
        if (i4 == 24) {
            u45 u45Var = o;
            if (str.regionMatches(i2, u45Var.b, 0, i4)) {
                return u45Var;
            }
        } else if (i4 == 29) {
            u45 u45Var2 = u;
            if (str.regionMatches(i2, u45Var2.b, 0, i4)) {
                return u45Var2;
            }
        } else if (i4 != 34) {
            switch (i4) {
                case 16:
                    u45 u45Var3 = r;
                    if (str.regionMatches(i2, u45Var3.b, 0, i4)) {
                        return u45Var3;
                    }
                    break;
                case 17:
                    u45 u45Var4 = n;
                    if (str.regionMatches(i2, u45Var4.b, 0, i4)) {
                        return u45Var4;
                    }
                    break;
                case 18:
                    u45 u45Var5 = q;
                    if (str.regionMatches(i2, u45Var5.b, 0, i4)) {
                        return u45Var5;
                    }
                    u45 u45Var6 = p;
                    if (str.regionMatches(i2, u45Var6.b, 0, i4)) {
                        return u45Var6;
                    }
                    break;
            }
        } else {
            u45 u45Var7 = t;
            if (str.regionMatches(i2, u45Var7.b, 0, i4)) {
                return u45Var7;
            }
            u45 u45Var8 = s;
            if (str.regionMatches(i2, u45Var8.b, 0, i4)) {
                return u45Var8;
            }
        }
        return new u45(10, str, i2 + 1, i3 - 1);
    }

    public String c() {
        switch (this.a) {
            case 0:
                return "void";
            case 1:
                return "boolean";
            case 2:
                return "char";
            case 3:
                return "byte";
            case 4:
                return "short";
            case 5:
                return "int";
            case 6:
                return "float";
            case 7:
                return "long";
            case 8:
                return "double";
            case 9:
                StringBuilder sb = new StringBuilder(f(this.b, this.c + e(), this.d).c());
                for (int iE = e(); iE > 0; iE--) {
                    sb.append("[]");
                }
                return sb.toString();
            case 10:
            case 12:
                return this.b.substring(this.c, this.d).replace('/', '.');
            case 11:
            default:
                mj5.a();
                return null;
        }
    }

    public String d() {
        int i2 = this.a;
        if (i2 != 10) {
            String str = this.b;
            if (i2 == 12) {
                return "L" + str.substring(this.c, this.d) + ';';
            }
            str.getClass();
            if (str.equals("VZCBSIFJD")) {
                if (this.c == 7 && this.d == 8) {
                    return "J";
                }
            } else if (str.equals("(Ljava/lang/Class;Ljava/util/function/Supplier;[Lcom/alibaba/fastjson2/reader/FieldReader;)V") && this.c == 47 && this.d == 90) {
                return "[Lcom/alibaba/fastjson2/reader/FieldReader;";
            }
            return this.b.substring(this.c, this.d);
        }
        String str2 = this.b;
        str2.getClass();
        switch (str2) {
            case "(Lcom/alibaba/fastjson2/JSONReader;Ljava/lang/reflect/Type;Ljava/lang/Object;J)Ljava/lang/Object;":
                int i3 = this.c;
                if (i3 == 2 && this.d == 34) {
                    return "Lcom/alibaba/fastjson2/JSONReader;";
                }
                if (i3 == 36 && this.d == 58) {
                    return "Ljava/lang/reflect/Type;";
                }
                if (i3 == 60 && this.d == 76) {
                    return "Ljava/lang/Object;";
                }
                break;
            case "(Lcom/alibaba/fastjson2/JSONWriter;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;J)V":
                int i4 = this.c;
                if (i4 == 2 && this.d == 34) {
                    return "Lcom/alibaba/fastjson2/JSONWriter;";
                }
                if (i4 == 36 && this.d == 52) {
                    return "Ljava/lang/Object;";
                }
                if (i4 == 54 && this.d == 70) {
                    return "Ljava/lang/Object;";
                }
                if (i4 == 72 && this.d == 94) {
                    return "Ljava/lang/reflect/Type;";
                }
                break;
            case "(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;)V":
                int i5 = this.c;
                if (i5 == 2 && this.d == 17) {
                    return "Ljava/lang/Class;";
                }
                if (i5 == 19 && this.d == 35) {
                    return "Ljava/lang/String;";
                }
                if (i5 == 37 && this.d == 53) {
                    return "Ljava/lang/String;";
                }
                if (i5 == 56 && this.d == 70) {
                    return "Ljava/util/List;";
                }
                break;
            case "(Ljava/lang/Class;Ljava/util/function/Supplier;[Lcom/alibaba/fastjson2/reader/FieldReader;)V":
                int i6 = this.c;
                if (i6 == 2 && this.d == 17) {
                    return "Ljava/lang/Class;";
                }
                if (i6 == 19 && this.d == 46) {
                    return "Ljava/util/function/Supplier;";
                }
                break;
        }
        return (this.c == 1 && this.d + 1 == this.b.length()) ? this.b : this.b.substring(this.c - 1, this.d + 1);
    }

    public int e() {
        int i2 = 1;
        while (this.b.charAt(this.c + i2) == '[') {
            i2++;
        }
        return i2;
    }
}
