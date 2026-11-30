package defpackage;

import android.os.ConditionVariable;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class uh4 implements hv {
    public static final HashSet l = new HashSet();
    public final File a;
    public final mv b;
    public final uv c;
    public final ov d;
    public final HashMap e;
    public final Random f;
    public final boolean g;
    public long h;
    public long i;
    public boolean j;
    public hv$a k;

    public uh4(File file, mv mvVar, uv uvVar, ov ovVar) {
        if (!s(file)) {
            qh4.a("Another SimpleCache instance uses the folder: ", file);
            throw null;
        }
        this.a = file;
        this.b = mvVar;
        this.c = uvVar;
        this.d = ovVar;
        this.e = new HashMap();
        this.f = new Random();
        this.g = mvVar.b();
        this.h = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new uh4$a(this, "ExoPlayer:SimpleCacheInit", conditionVariable).start();
        conditionVariable.block();
    }

    public static /* synthetic */ void i(uh4 uh4Var) {
        uh4Var.p();
    }

    public static /* synthetic */ mv j(uh4 uh4Var) {
        return uh4Var.b;
    }

    public static void m(File file) throws hv$a {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        nn2.c("SimpleCache", str);
        throw new hv$a(str);
    }

    public static long n(File file) {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        File file2 = new File(file, Long.toString(jAbs, 16) + ".uid");
        if (file2.createNewFile()) {
            return jAbs;
        }
        fi5.a("Failed to create UID file: ", file2);
        return 0L;
    }

    public static long r(File[] fileArr) {
        int length = fileArr.length;
        for (int i = 0; i < length; i++) {
            File file = fileArr[i];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return w(name);
                } catch (NumberFormatException unused) {
                    nn2.c("SimpleCache", "Malformed UID file: " + file);
                    file.delete();
                }
            }
        }
        return -1L;
    }

    public static synchronized boolean s(File file) {
        return l.add(file.getAbsoluteFile());
    }

    public static long w(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    @Override // defpackage.hv
    public synchronized File a(String str, long j, long j2) throws Throwable {
        Throwable th;
        try {
            try {
                fw3.s(!this.j);
                l();
                tv tvVarF = this.c.f(str);
                fw3.n(tvVarF);
                fw3.s(tvVarF.g(j, j2));
                if (!this.a.exists()) {
                    try {
                        m(this.a);
                        y();
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                this.b.a(this, str, j, j2);
                File file = new File(this.a, Integer.toString(this.f.nextInt(10)));
                if (!file.exists()) {
                    m(file);
                }
                return vh4.i(file, tvVarF.a, j, System.currentTimeMillis());
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // defpackage.hv
    public synchronized ik0 b(String str) {
        fw3.s(!this.j);
        return this.c.h(str);
    }

    @Override // defpackage.hv
    public synchronized void c(rv rvVar) {
        fw3.s(!this.j);
        tv tvVar = (tv) fw3.n(this.c.f(rvVar.a));
        tvVar.l(rvVar.b);
        this.c.n(tvVar.b);
        notifyAll();
    }

    @Override // defpackage.hv
    public synchronized rv d(String str, long j, long j2) {
        fw3.s(!this.j);
        l();
        vh4 vh4VarO = o(str, j, j2);
        if (vh4VarO.d) {
            return z(str, vh4VarO);
        }
        if (this.c.k(str).i(j, vh4VarO.c)) {
            return vh4VarO;
        }
        return null;
    }

    @Override // defpackage.hv
    public synchronized void e(rv rvVar) {
        fw3.s(!this.j);
        x(rvVar);
    }

    @Override // defpackage.hv
    public synchronized rv f(String str, long j, long j2) {
        rv rvVarD;
        fw3.s(!this.j);
        l();
        while (true) {
            rvVarD = d(str, j, j2);
            if (rvVarD == null) {
                wait();
            }
        }
        return rvVarD;
    }

    @Override // defpackage.hv
    public synchronized void g(File file, long j) {
        boolean z = true;
        fw3.s(!this.j);
        if (file.exists()) {
            if (j == 0) {
                file.delete();
                return;
            }
            vh4 vh4Var = (vh4) fw3.n(vh4.f(file, j, this.c));
            tv tvVar = (tv) fw3.n(this.c.f(vh4Var.a));
            fw3.s(tvVar.g(vh4Var.b, vh4Var.c));
            long jA = ik0.a(tvVar.c());
            if (jA != -1) {
                if (vh4Var.b + vh4Var.c > jA) {
                    z = false;
                }
                fw3.s(z);
            }
            if (this.d == null) {
                k(vh4Var);
                this.c.q();
                notifyAll();
                return;
            }
            try {
                this.d.h(file.getName(), vh4Var.c, vh4Var.f);
                k(vh4Var);
                try {
                    this.c.q();
                    notifyAll();
                    return;
                } catch (IOException e) {
                    throw new hv$a(e);
                }
            } catch (IOException e2) {
                throw new hv$a(e2);
            }
            throw th;
        }
    }

    @Override // defpackage.hv
    public synchronized void h(String str, jk0 jk0Var) {
        fw3.s(!this.j);
        l();
        this.c.d(str, jk0Var);
        try {
            this.c.q();
        } catch (IOException e) {
            throw new hv$a(e);
        }
    }

    public final void k(vh4 vh4Var) {
        this.c.k(vh4Var.a).a(vh4Var);
        this.i += vh4Var.c;
        t(vh4Var);
    }

    public synchronized void l() {
        hv$a hv_a = this.k;
        if (hv_a != null) {
            throw hv_a;
        }
    }

    public final vh4 o(String str, long j, long j2) {
        vh4 vh4VarD;
        tv tvVarF = this.c.f(str);
        if (tvVarF == null) {
            return vh4.g(str, j, j2);
        }
        while (true) {
            vh4VarD = tvVarF.d(j, j2);
            if (!vh4VarD.d || ((File) fw3.n(vh4VarD.e)).length() == vh4VarD.c) {
                break;
            }
            y();
        }
        return vh4VarD;
    }

    public final void p() {
        if (!this.a.exists()) {
            try {
                m(this.a);
            } catch (hv$a e) {
                this.k = e;
                return;
            }
        }
        File[] fileArrListFiles = this.a.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + this.a;
            nn2.c("SimpleCache", str);
            this.k = new hv$a(str);
            return;
        }
        long jR = r(fileArrListFiles);
        this.h = jR;
        if (jR == -1) {
            try {
                jR = n(this.a);
                this.h = jR;
            } catch (IOException e2) {
                String str2 = "Failed to create cache UID: " + this.a;
                nn2.d("SimpleCache", str2, e2);
                this.k = new hv$a(str2, e2);
                return;
            }
        }
        try {
            this.c.l(jR);
            ov ovVar = this.d;
            if (ovVar != null) {
                ovVar.e(this.h);
                Map mapB = this.d.b();
                q(this.a, true, fileArrListFiles, mapB);
                this.d.g(mapB.keySet());
            } else {
                q(this.a, true, fileArrListFiles, null);
            }
            this.c.p();
            try {
                this.c.q();
            } catch (IOException e3) {
                nn2.d("SimpleCache", "Storing index file failed", e3);
            }
        } catch (IOException e4) {
            String str3 = "Failed to initialize cache indices: " + this.a;
            nn2.d("SimpleCache", str3, e4);
            this.k = new hv$a(str3, e4);
        }
    }

    public final void q(File file, boolean z, File[] fileArr, Map map) {
        long j;
        long j2;
        if (fileArr == null || fileArr.length == 0) {
            if (z) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z && name.indexOf(46) == -1) {
                q(file2, false, file2.listFiles(), map);
            } else if (!z || (!uv.m(name) && !name.endsWith(".uid"))) {
                nv nvVar = map != null ? (nv) map.remove(name) : null;
                if (nvVar != null) {
                    j = nvVar.a;
                    j2 = nvVar.b;
                } else {
                    j = -1;
                    j2 = -9223372036854775807L;
                }
                vh4 vh4VarE = vh4.e(file2, j, j2, this.c);
                if (vh4VarE != null) {
                    k(vh4VarE);
                } else {
                    file2.delete();
                }
            }
        }
    }

    public final void t(vh4 vh4Var) {
        ArrayList arrayList = (ArrayList) this.e.get(vh4Var.a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((hv$b) arrayList.get(size)).e(this, vh4Var);
            }
        }
        this.b.e(this, vh4Var);
    }

    public final void u(rv rvVar) {
        ArrayList arrayList = (ArrayList) this.e.get(rvVar.a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((hv$b) arrayList.get(size)).c(this, rvVar);
            }
        }
        this.b.c(this, rvVar);
    }

    public final void v(vh4 vh4Var, rv rvVar) {
        ArrayList arrayList = (ArrayList) this.e.get(vh4Var.a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((hv$b) arrayList.get(size)).d(this, vh4Var, rvVar);
            }
        }
        this.b.d(this, vh4Var, rvVar);
    }

    public final void x(rv rvVar) {
        tv tvVarF = this.c.f(rvVar.a);
        if (tvVarF == null || !tvVarF.j(rvVar)) {
            return;
        }
        this.i -= rvVar.c;
        if (this.d != null) {
            String name = ((File) fw3.n(rvVar.e)).getName();
            try {
                this.d.f(name);
            } catch (IOException unused) {
                nn2.h("SimpleCache", "Failed to remove file index entry for: " + name);
            }
        }
        this.c.n(tvVarF.b);
        u(rvVar);
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.c.g().iterator();
        while (it.hasNext()) {
            for (rv rvVar : ((tv) it.next()).e()) {
                if (((File) fw3.n(rvVar.e)).length() != rvVar.c) {
                    arrayList.add(rvVar);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            x((rv) arrayList.get(i));
        }
    }

    public final vh4 z(String str, vh4 vh4Var) {
        boolean z;
        if (!this.g) {
            return vh4Var;
        }
        String name = ((File) fw3.n(vh4Var.e)).getName();
        long j = vh4Var.c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ov ovVar = this.d;
        if (ovVar != null) {
            try {
                ovVar.h(name, j, jCurrentTimeMillis);
            } catch (IOException unused) {
                nn2.h("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z = false;
        } else {
            z = true;
        }
        vh4 vh4VarK = ((tv) fw3.n(this.c.f(str))).k(vh4Var, jCurrentTimeMillis, z);
        v(vh4Var, vh4VarK);
        return vh4VarK;
    }

    public uh4(File file, mv mvVar, yn0 yn0Var, byte[] bArr, boolean z, boolean z2) {
        this(file, mvVar, new uv(yn0Var, file, bArr, z, z2), (yn0Var == null || z2) ? null : new ov(yn0Var));
    }

    public uh4(File file, mv mvVar, yn0 yn0Var) {
        this(file, mvVar, yn0Var, null, false, false);
    }
}
