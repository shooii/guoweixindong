package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class m81$e implements Iterable {
    public final List a;

    public m81$e() {
        this(new ArrayList(2));
    }

    public static m81$d f(y64 y64Var) {
        return new m81$d(y64Var, ka1.a());
    }

    public void a(y64 y64Var, Executor executor) {
        this.a.add(new m81$d(y64Var, executor));
    }

    public boolean c(y64 y64Var) {
        return this.a.contains(f(y64Var));
    }

    public void clear() {
        this.a.clear();
    }

    public m81$e d() {
        return new m81$e(new ArrayList(this.a));
    }

    public void g(y64 y64Var) {
        this.a.remove(f(y64Var));
    }

    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.a.iterator();
    }

    public int size() {
        return this.a.size();
    }

    public m81$e(List list) {
        this.a = list;
    }
}
