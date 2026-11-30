package defpackage;

import java.lang.reflect.Constructor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mt0$a {
    public final mt0$a$a a;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public Constructor c;

    public mt0$a(mt0$a$a mt0_a_a) {
        this.a = mt0_a_a;
    }

    public nd1 a(Object... objArr) {
        Constructor constructorB = b();
        if (constructorB == null) {
            return null;
        }
        try {
            return (nd1) constructorB.newInstance(objArr);
        } catch (Exception e) {
            wk0.a("Unexpected error creating extractor", e);
            return null;
        }
    }

    public final Constructor b() {
        synchronized (this.b) {
            if (this.b.get()) {
                return this.c;
            }
            try {
                return this.a.a();
            } catch (ClassNotFoundException unused) {
                this.b.set(true);
                return this.c;
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating extension", e);
            }
        }
    }
}
