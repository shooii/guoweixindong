package defpackage;

import com.huawei.hms.framework.network.grs.GrsBaseInfo$CountryCodeSource;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class fk2 {
    public static final iy1 b = new iy1("LibraryVersion", "");
    public static final fk2 c = new fk2();
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    public static fk2 a() {
        return c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v7 */
    public String b(String str) throws Throwable {
        ?? r4;
        InputStream resourceAsStream;
        iy1 iy1Var;
        ew3.f(str, "Please provide a valid libraryName");
        if (this.a.containsKey(str)) {
            return (String) this.a.get(str);
        }
        Properties properties = new Properties();
        ?? r3 = 0;
        r3 = 0;
        r3 = 0;
        InputStream inputStream = null;
        try {
            try {
                resourceAsStream = fk2.class.getResourceAsStream(String.format("/%s.properties", str));
                try {
                    if (resourceAsStream != null) {
                        properties.load(resourceAsStream);
                        String property = properties.getProperty("version", null);
                        iy1Var = b;
                        iy1Var.e("LibraryVersion", str + " version is " + property);
                        r3 = property;
                    } else {
                        iy1Var = b;
                        iy1Var.f("LibraryVersion", "Failed to get app version for libraryName: " + str);
                    }
                } catch (IOException e) {
                    e = e;
                    r4 = r3;
                    inputStream = resourceAsStream;
                    iy1 iy1Var2 = b;
                    iy1Var2.d("LibraryVersion", "Failed to get app version for libraryName: " + str, e);
                    ?? r2 = r4;
                    resourceAsStream = inputStream;
                    r3 = r2;
                    iy1Var = iy1Var2;
                } catch (Throwable th) {
                    th = th;
                    r3 = resourceAsStream;
                    if (r3 != 0) {
                        g52.a(r3);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
            r4 = 0;
        }
        if (resourceAsStream != null) {
            g52.a(resourceAsStream);
        }
        if (r3 == 0) {
            iy1Var.b("LibraryVersion", ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
            r3 = GrsBaseInfo$CountryCodeSource.UNKNOWN;
        }
        this.a.put(str, r3);
        return r3;
    }
}
