package com.amap.api.mapcore2d;

import com.amap.api.maps2d.AMapException;
import java.util.ArrayList;
import java.util.Vector;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
abstract class f<T, V> extends aw {
    protected bo<T> a;
    private volatile boolean c;
    private Vector<Thread> d;
    private Runnable e;
    private Runnable f;
    private bq g;

    public f(az azVar) {
        super(azVar);
        this.c = true;
        this.d = null;
        this.e = new f$1(this);
        this.f = new f$2(this);
    }

    public abstract ArrayList<T> a(ArrayList<T> arrayList) throws AMapException;

    public void a() {
        if (this.d == null) {
            this.d = new Vector<>();
        }
        bq bqVar = new bq(f(), this.f, this.e);
        this.g = bqVar;
        bqVar.a();
    }

    public abstract ArrayList<T> b(ArrayList<T> arrayList) throws AMapException;

    @Override // com.amap.api.mapcore2d.aw
    public void b() {
        bo<T> boVar = this.a;
        if (boVar != null) {
            boVar.a();
        }
        e();
        bo<T> boVar2 = this.a;
        if (boVar2 != null) {
            boVar2.b();
        }
        this.a = null;
        this.f = null;
        this.e = null;
        this.b = null;
    }

    @Override // com.amap.api.mapcore2d.aw
    public void c() {
        super.c();
        e();
    }

    @Override // com.amap.api.mapcore2d.aw
    public void d() {
        try {
            if (this.c) {
                return;
            }
            this.c = true;
            if (this.d == null) {
                this.d = new Vector<>();
            }
            if (this.g == null) {
                bq bqVar = new bq(f(), this.f, this.e);
                this.g = bqVar;
                bqVar.a();
            }
        } catch (Throwable th) {
            cm.a(th, "AsyncServer", "onResume");
        }
    }

    public void e() {
        try {
            this.c = false;
            Vector<Thread> vector = this.d;
            if (vector != null) {
                int size = vector.size();
                for (int i = 0; i < size; i++) {
                    Thread thread = this.d.get(0);
                    if (thread != null) {
                        thread.interrupt();
                        this.d.remove(0);
                    }
                }
                this.d = null;
            }
            bq bqVar = this.g;
            if (bqVar != null) {
                bqVar.b();
                this.g = null;
            }
        } catch (Throwable th) {
            cm.a(th, "AsyncServer", "stopThreads");
        }
    }

    public abstract int f();

    public abstract int g();

    public static /* synthetic */ boolean b(f fVar) {
        return fVar.c;
    }

    public static /* synthetic */ Vector a(f fVar) {
        return fVar.d;
    }

    public static /* synthetic */ boolean a(f fVar, boolean z) {
        fVar.c = z;
        return z;
    }
}
