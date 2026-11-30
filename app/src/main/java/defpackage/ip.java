package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ip {
    public Locale A;
    public boolean B = true;
    public Class C;
    public String a;
    public String b;
    public Class c;
    public Method d;
    public String e;
    public Class[] f;
    public String[] g;
    public Class h;
    public Constructor i;
    public Constructor j;
    public Method k;
    public String[] l;
    public long m;
    public long n;
    public boolean o;
    public String p;
    public String[] q;
    public String[] r;
    public String[] s;
    public boolean t;
    public boolean u;
    public Class v;
    public Class w;
    public Class[] x;
    public String y;
    public String z;

    public void a(String str) {
        String str2 = this.y;
        if (str2 == null) {
            this.y = ie2.of("required", (Object) vd2.of((Object) str)).toString();
            return;
        }
        ie2 object = ie2.parseObject(str2);
        object.getJSONArray("required").add(str);
        this.y = object.toString();
    }
}
