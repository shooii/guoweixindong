package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class s74 extends p0 {
    public final Set a;
    public final Set b;
    public final Set c;
    public final Set d;
    public final Set e;
    public final Set f;
    public final eh0 g;

    public s74(qg0 qg0Var, eh0 eh0Var) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (lx0 lx0Var : qg0Var.c()) {
            if (lx0Var.d()) {
                if (lx0Var.f()) {
                    hashSet4.add(lx0Var.b());
                } else {
                    hashSet.add(lx0Var.b());
                }
            } else if (lx0Var.c()) {
                hashSet3.add(lx0Var.b());
            } else if (lx0Var.f()) {
                hashSet5.add(lx0Var.b());
            } else {
                hashSet2.add(lx0Var.b());
            }
        }
        if (!qg0Var.f().isEmpty()) {
            hashSet.add(oz3.class);
        }
        this.a = Collections.unmodifiableSet(hashSet);
        this.b = Collections.unmodifiableSet(hashSet2);
        this.c = Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        this.e = Collections.unmodifiableSet(hashSet5);
        this.f = qg0Var.f();
        this.g = eh0Var;
    }

    @Override // defpackage.eh0
    public gz3 a(Class cls) {
        if (this.e.contains(cls)) {
            return this.g.a(cls);
        }
        throw new ox0(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", cls));
    }

    @Override // defpackage.p0, defpackage.eh0
    public Set b(Class cls) {
        if (this.d.contains(cls)) {
            return this.g.b(cls);
        }
        throw new ox0(String.format("Attempting to request an undeclared dependency Set<%s>.", cls));
    }

    @Override // defpackage.eh0
    public gz3 c(Class cls) {
        if (this.b.contains(cls)) {
            return this.g.c(cls);
        }
        throw new ox0(String.format("Attempting to request an undeclared dependency Provider<%s>.", cls));
    }

    @Override // defpackage.p0, defpackage.eh0
    public Object get(Class cls) {
        if (!this.a.contains(cls)) {
            throw new ox0(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        Object obj = this.g.get(cls);
        return !cls.equals(oz3.class) ? obj : new s74$a(this.f, (oz3) obj);
    }
}
