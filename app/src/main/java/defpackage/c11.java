package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class c11 {
    public static volatile xz3 a;

    static {
        vz3.b().c(b70.a(), new z01());
    }

    public static /* synthetic */ void a(uz3 uz3Var) {
        a = new xz3(f11.a(uz3Var));
        wn2.a("DeviceQuirks", "camera2 DeviceQuirks = " + xz3.d(a));
    }

    public static tz3 b(Class cls) {
        return a.b(cls);
    }

    public static xz3 c() {
        return a;
    }
}
