package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Map$Entry;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class h60 implements c40$a {
    public final StringBuilder a = new StringBuilder();
    public final Object b;
    public int c;
    public final c40 d;
    public final Map e;
    public int f;

    public h60(c40 c40Var, int i) {
        Object obj = new Object();
        this.b = obj;
        this.e = new HashMap();
        this.c = i;
        synchronized (obj) {
            this.d = c40Var;
            this.f = this.c;
        }
    }

    public static boolean d(b50$a b50_a) {
        return b50_a != null && b50_a.holdsCameraSlot();
    }

    public static void h(r20 r20Var, b50$a b50_a) {
        if (v15.c()) {
            v15.d("CX:State[" + r20Var + "]", b50_a.ordinal());
        }
    }

    @Override // defpackage.c40$a
    public void a(int i, int i2) {
        synchronized (this.b) {
            boolean z = true;
            this.c = i2 == 2 ? 2 : 1;
            boolean z2 = i != 2 && i2 == 2;
            if (i != 2 || i2 == 2) {
                z = false;
            }
            if (z2 || z) {
                f();
            }
        }
    }

    public final h60$a b(String str) {
        for (r20 r20Var : this.e.keySet()) {
            if (str.equals(((w40) r20Var.b()).g())) {
                return (h60$a) this.e.get(r20Var);
            }
        }
        return null;
    }

    public boolean c() {
        synchronized (this.b) {
            try {
                Iterator it = this.e.entrySet().iterator();
                while (it.hasNext()) {
                    if (((h60$a) ((Map$Entry) it.next()).getValue()).a() == b50$a.CLOSING) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    public void e(r20 r20Var, b50$a b50_a, boolean z) {
        h60$a h60_aB;
        synchronized (this.b) {
            try {
                int i = this.f;
                if ((b50_a == b50$a.RELEASED ? k(r20Var) : l(r20Var, b50_a)) == b50_a) {
                    return;
                }
                HashMap map = null;
                if (this.d.e() == 2 && b50_a == b50$a.CONFIGURED) {
                    String strD = this.d.d(((w40) r20Var.b()).g());
                    if (strD != null) {
                        h60_aB = b(strD);
                    } else {
                        h60_aB = null;
                    }
                } else {
                    h60_aB = null;
                }
                if (i < 1 && this.f > 0) {
                    map = new HashMap();
                    for (Map$Entry map$Entry : this.e.entrySet()) {
                        if (((h60$a) map$Entry.getValue()).a() == b50$a.PENDING_OPEN) {
                            map.put((r20) map$Entry.getKey(), (h60$a) map$Entry.getValue());
                        }
                    }
                } else if (b50_a == b50$a.PENDING_OPEN && this.f > 0) {
                    map = new HashMap();
                    map.put(r20Var, (h60$a) this.e.get(r20Var));
                }
                if (map != null && !z) {
                    map.remove(r20Var);
                }
                if (map != null) {
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        ((h60$a) it.next()).c();
                    }
                }
                if (h60_aB != null) {
                    h60_aB.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        if (wn2.f("CameraStateRegistry")) {
            this.a.setLength(0);
            this.a.append("Recalculating open cameras:\n");
            this.a.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            this.a.append("-------------------------------------------------------------------\n");
        }
        int i = 0;
        for (Map$Entry map$Entry : this.e.entrySet()) {
            if (wn2.f("CameraStateRegistry")) {
                this.a.append(String.format(Locale.US, "%-45s%-22s\n", ((r20) map$Entry.getKey()).toString(), ((h60$a) map$Entry.getValue()).a() != null ? ((h60$a) map$Entry.getValue()).a().toString() : "UNKNOWN"));
            }
            if (d(((h60$a) map$Entry.getValue()).a())) {
                i++;
            }
        }
        if (wn2.f("CameraStateRegistry")) {
            this.a.append("-------------------------------------------------------------------\n");
            this.a.append(String.format(Locale.US, "Open count: %d (Max allowed: %d)", Integer.valueOf(i), Integer.valueOf(this.c)));
            wn2.a("CameraStateRegistry", this.a.toString());
        }
        this.f = Math.max(this.c - i, 0);
    }

    public void g(r20 r20Var, Executor executor, h60$b h60_b, h60$c h60_c) {
        synchronized (this.b) {
            hw3.j(!this.e.containsKey(r20Var), "Camera is already registered: " + r20Var);
            this.e.put(r20Var, new h60$a(null, executor, h60_b, h60_c));
        }
    }

    public boolean i(r20 r20Var) {
        boolean z;
        synchronized (this.b) {
            try {
                h60$a h60_a = (h60$a) hw3.h((h60$a) this.e.get(r20Var), "Camera must first be registered with registerCamera()");
                z = false;
                if (wn2.f("CameraStateRegistry")) {
                    this.a.setLength(0);
                    this.a.append(String.format(Locale.US, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", r20Var, Integer.valueOf(this.f), Boolean.valueOf(d(h60_a.a())), h60_a.a()));
                }
                if (this.f > 0 || d(h60_a.a())) {
                    b50$a b50_a = b50$a.OPENING;
                    h60_a.d(b50_a);
                    h(r20Var, b50_a);
                    z = true;
                }
                if (wn2.f("CameraStateRegistry")) {
                    this.a.append(String.format(Locale.US, " --> %s", z ? "SUCCESS" : "FAIL"));
                    wn2.a("CameraStateRegistry", this.a.toString());
                }
                if (z) {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public boolean j(String str, String str2) {
        synchronized (this.b) {
            try {
                boolean z = true;
                if (this.d.e() != 2) {
                    return true;
                }
                h60$a h60_aB = b(str);
                b50$a b50_aA = h60_aB != null ? h60_aB.a() : null;
                h60$a h60_aB2 = str2 != null ? b(str2) : null;
                b50$a b50_aA2 = h60_aB2 != null ? h60_aB2.a() : null;
                b50$a b50_a = b50$a.OPEN;
                boolean z2 = b50_a.equals(b50_aA) || b50$a.CONFIGURED.equals(b50_aA);
                boolean z3 = b50_a.equals(b50_aA2) || b50$a.CONFIGURED.equals(b50_aA2);
                if (!z2 || !z3) {
                    z = false;
                }
                return z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final b50$a k(r20 r20Var) {
        h60$a h60_a = (h60$a) this.e.remove(r20Var);
        if (h60_a == null) {
            return null;
        }
        f();
        return h60_a.a();
    }

    public final b50$a l(r20 r20Var, b50$a b50_a) {
        b50$a b50_aD = ((h60$a) hw3.h((h60$a) this.e.get(r20Var), "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()")).d(b50_a);
        b50$a b50_a2 = b50$a.OPENING;
        if (b50_a == b50_a2) {
            hw3.j(d(b50_a) || b50_aD == b50_a2, "Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()");
        }
        if (b50_aD != b50_a) {
            h(r20Var, b50_a);
            f();
        }
        return b50_aD;
    }
}
