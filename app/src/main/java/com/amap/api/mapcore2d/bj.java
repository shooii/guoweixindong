package com.amap.api.mapcore2d;

import com.amap.api.maps2d.AMapException;
import com.amap.api.maps2d.MapsInitializer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
abstract class bj<T, V> extends ew {
    protected boolean a;
    protected T b;
    private int f;
    private int g;

    public bj() {
        this.a = false;
        this.f = 1;
        this.g = 2;
    }

    private V e() throws AMapException {
        try {
            return b(b());
        } catch (AMapException e) {
            d();
            throw new AMapException(e.getErrorMessage());
        } catch (Throwable th) {
            cm.a(th, "ProtocalHandler", "GetDataMayThrow");
            return null;
        }
    }

    public V a() throws AMapException {
        if (this.b != null) {
            return e();
        }
        return null;
    }

    public abstract V a(byte[] bArr) throws AMapException;

    public byte[] b() throws AMapException {
        int i = 0;
        while (i < this.f) {
            try {
                return this.c();
            } catch (cp e) {
                i++;
                if (i >= this.f) {
                    throw new AMapException(e.a());
                }
                try {
                    Thread.sleep(this.g * 1000);
                    cm.a(e, "ProtocalHandler", "getData");
                } catch (InterruptedException unused) {
                    throw new AMapException(e.getMessage());
                }
            }
        }
        return null;
    }

    public byte[] c() throws cp {
        int protocol = MapsInitializer.getProtocol();
        ev evVarA = ev.a(false);
        if (protocol == 1) {
            return this.a ? evVarA.b(this) : evVarA.d(this);
        }
        if (protocol == 2) {
            return this.a ? evVarA.a(this) : evVarA.e(this);
        }
        return null;
    }

    public V d() {
        return null;
    }

    public bj(T t) {
        this();
        this.b = t;
    }

    private V b(byte[] bArr) throws AMapException {
        return a(bArr);
    }
}
