package defpackage;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.time.format.DateTimeParseException;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mo4 extends eg2 {
    public final int o;
    public final int p;
    public final String q;
    public final String r;
    public final Pattern s;
    public final boolean t;
    public final la u;
    public final rm3 v;
    public final String w;
    public final Set x;
    public final Predicate y;
    public static final Pattern z = Pattern.compile("^\\s*?(.+)@(.+?)\\s*$");
    public static final Pattern A = Pattern.compile("^\\[(.*)\\]$");
    public static final Pattern B = Pattern.compile("^\\s*(((\\\\.)|[^\\s\\p{Cntrl}\\(\\)<>@,;:'\\\\\\\"\\.\\[\\]]|')+|(\"[^\"]*\"))(\\.(((\\\\.)|[^\\s\\p{Cntrl}\\(\\)<>@,;:'\\\\\\\"\\.\\[\\]]|')+|(\"[^\"]*\")))*$");

    public mo4(ie2 ie2Var) {
        Set linkedHashSet;
        super(ie2Var);
        this.t = "string".equalsIgnoreCase(ie2Var.getString("type"));
        this.p = ie2Var.getIntValue("minLength", -1);
        this.o = ie2Var.getIntValue("maxLength", -1);
        String string = ie2Var.getString("pattern");
        this.r = string;
        this.s = string == null ? null : Pattern.compile(string);
        String string2 = ie2Var.getString("format");
        this.q = string2;
        Object obj = ie2Var.get("anyOf");
        if (obj instanceof vd2) {
            this.u = eg2.b((vd2) obj, String.class);
        } else {
            this.u = null;
        }
        Object obj2 = ie2Var.get("oneOf");
        if (obj2 instanceof vd2) {
            this.v = eg2.q((vd2) obj2, String.class);
        } else {
            this.v = null;
        }
        this.w = ie2Var.getString("const");
        Object obj3 = ie2Var.get("enum");
        if (obj3 instanceof Collection) {
            Collection collection = (Collection) obj3;
            linkedHashSet = new LinkedHashSet(collection.size());
            linkedHashSet.addAll(collection);
        } else {
            linkedHashSet = obj3 instanceof Object[] ? (Set) ie2Var.getObject("enum", z45.a(LinkedHashSet.class, String.class), new xf2$d[0]) : null;
        }
        this.x = linkedHashSet;
        if (string2 == null) {
            this.y = null;
        }
        string2.getClass();
        switch (string2) {
            case "duration":
                this.y = new ko4();
                break;
            case "date-time":
                this.y = new ho4();
                break;
            case "uri":
                this.y = new go4();
                break;
            case "date":
                this.y = new io4();
                break;
            case "ipv4":
                this.y = new eo4();
                break;
            case "ipv6":
                this.y = new fo4();
                break;
            case "time":
                this.y = new jo4();
                break;
            case "uuid":
                this.y = new lo4();
                break;
            case "email":
                this.y = new do4();
                break;
            default:
                this.y = null;
                break;
        }
    }

    public static /* synthetic */ boolean A(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                Duration.parse(str);
                return true;
            } catch (DateTimeParseException unused) {
            }
        }
        return false;
    }

    public static /* synthetic */ boolean B(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            new URI(str);
            return true;
        } catch (URISyntaxException unused) {
            return false;
        }
    }

    public static boolean C(String str) {
        if (str == null || str.endsWith(".")) {
            return false;
        }
        Matcher matcher = z.matcher(str);
        if (!matcher.matches()) {
            return false;
        }
        String strGroup = matcher.group(1);
        if (strGroup.length() > 64 || !B.matcher(strGroup).matches()) {
            return false;
        }
        String strGroup2 = matcher.group(2);
        Matcher matcher2 = A.matcher(strGroup2);
        if (!matcher2.matches()) {
            return w21.a(strGroup2) || w21.b(strGroup2);
        }
        String strGroup3 = matcher2.group(1);
        return c55.i0(strGroup3) || c55.k0(strGroup3);
    }

    @Override // defpackage.eg2
    public eg2$b k() {
        return eg2$b.String;
    }

    @Override // defpackage.eg2
    public ie2 s() {
        ie2 ie2Var = new ie2();
        ie2Var.put("type", "string");
        int i = this.p;
        if (i != -1) {
            ie2Var.put("minLength", Integer.valueOf(i));
        }
        String str = this.q;
        if (str != null) {
            ie2Var.put("format", str);
        }
        if (this.r != null) {
            ie2Var.put("pattern", this.s);
        }
        la laVar = this.u;
        if (laVar != null) {
            ie2Var.put("anyOf", laVar);
        }
        rm3 rm3Var = this.v;
        if (rm3Var != null) {
            ie2Var.put("oneOf", rm3Var);
        }
        String str2 = this.w;
        if (str2 != null) {
            ie2Var.put("const", str2);
        }
        Set set = this.x;
        if (set != null && !set.isEmpty()) {
            ie2Var.put("enum", this.x);
        }
        return ie2Var;
    }

    @Override // defpackage.eg2
    public h85 z(Object obj) {
        if (obj == null) {
            return this.t ? eg2.n : eg2.e;
        }
        if (!(obj instanceof String)) {
            return !this.t ? eg2.e : new h85(false, "expect type %s, but %s", eg2$b.String, obj.getClass());
        }
        String str = (String) obj;
        if (this.p >= 0 || this.o >= 0) {
            int iCodePointCount = str.codePointCount(0, str.length());
            int i = this.p;
            if (i >= 0 && iCodePointCount < i) {
                return new h85(false, "minLength not match, expect >= %s, but %s", Integer.valueOf(i), Integer.valueOf(str.length()));
            }
            int i2 = this.o;
            if (i2 >= 0 && iCodePointCount > i2) {
                return new h85(false, "maxLength not match, expect <= %s, but %s", Integer.valueOf(i2), Integer.valueOf(str.length()));
            }
        }
        Pattern pattern = this.s;
        if (pattern != null && !pattern.matcher(str).find()) {
            return new h85(false, "pattern not match, expect %s, but %s", this.r, str);
        }
        Predicate predicate = this.y;
        if (predicate != null && !predicate.test(str)) {
            return new h85(false, "format not match, expect %s, but %s", this.q, str);
        }
        la laVar = this.u;
        if (laVar != null) {
            h85 h85VarZ = laVar.z(str);
            if (!h85VarZ.b()) {
                return h85VarZ;
            }
        }
        rm3 rm3Var = this.v;
        if (rm3Var != null) {
            h85 h85VarZ2 = rm3Var.z(str);
            if (!h85VarZ2.b()) {
                return h85VarZ2;
            }
        }
        String str2 = this.w;
        if (str2 != null && !str2.equals(str)) {
            return new h85(false, "must be const %s, but %s", this.w, str);
        }
        Set set = this.x;
        return (set == null || set.contains(str)) ? eg2.e : new h85(false, "not in enum values, %s", str);
    }
}
