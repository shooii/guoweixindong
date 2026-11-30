package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class li2 extends Error {
    public li2() {
        super("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public li2(String str) {
        super(str);
    }

    public li2(String str, Throwable th) {
        super(str, th);
    }

    public li2(Throwable th) {
        super(th);
    }
}
