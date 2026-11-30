package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.ServiceSettings;
import com.iflytek.sparkchain.utils.DataUtil;
import defpackage.zi5;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class a<T, V> extends by {
    protected T b;
    protected Context e;
    protected boolean a = true;
    protected int c = 1;
    protected String d = "";
    private int k = 1;
    protected String f = "";

    public a(Context context, T t) {
        a(context, t);
    }

    private V A() throws AMapException {
        ai$c ai_cA;
        Object obj;
        try {
            ai$b ai_bD = d();
            boolean zB = ai.a().b(ai_bD);
            boolean z = false;
            V vB = (V) null;
            int i = 0;
            boolean z2 = false;
            while (i < this.c) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    try {
                        try {
                            int protocol = ServiceSettings.getInstance().getProtocol();
                            bx.a().a(this.e);
                            dl dlVarB = dl.b();
                            if (zB && (ai_cA = ai.a().a(ai_bD)) != null && (obj = ai_cA.a) != null) {
                                try {
                                    as.a(this.e, ai_bD.a, ai_cA.b);
                                    z2 = true;
                                    vB = (V) obj;
                                } catch (bq e) {
                                    e = e;
                                    z2 = true;
                                    vB = (V) obj;
                                    as.a(this.e, z(), System.currentTimeMillis() - jCurrentTimeMillis, z);
                                    int i2 = i + 1;
                                    if (i2 >= this.c) {
                                        if (!com.amap.api.maps2d.AMapException.ERROR_CONNECTION.equals(e.getMessage()) && !com.amap.api.maps2d.AMapException.ERROR_SOCKET.equals(e.getMessage()) && !com.amap.api.maps2d.AMapException.ERROR_UNKNOWN.equals(e.a()) && !com.amap.api.maps2d.AMapException.ERROR_UNKNOW_SERVICE.equals(e.getMessage())) {
                                            throw new AMapException(e.a(), 1, e.c());
                                        }
                                        throw new AMapException(AMapException.AMAP_CLIENT_NETWORK_EXCEPTION, 1, e.c());
                                    }
                                    try {
                                        Thread.sleep(this.k * 1000);
                                        if (zB && !z2) {
                                            ai.a().a(ai_bD, vB);
                                        }
                                        i = i2;
                                    } catch (InterruptedException unused) {
                                        if (!com.amap.api.maps2d.AMapException.ERROR_CONNECTION.equals(e.getMessage()) && !com.amap.api.maps2d.AMapException.ERROR_SOCKET.equals(e.getMessage()) && !com.amap.api.maps2d.AMapException.ERROR_UNKNOW_SERVICE.equals(e.getMessage())) {
                                            throw new AMapException(e.a(), 1, e.c());
                                        }
                                        throw new AMapException(AMapException.AMAP_CLIENT_NETWORK_EXCEPTION, 1, e.c());
                                    }
                                } catch (AMapException e2) {
                                    e = e2;
                                    z2 = true;
                                    vB = (V) obj;
                                    as.a(this.e, z(), System.currentTimeMillis() - jCurrentTimeMillis, z);
                                    i++;
                                    if (i >= this.c) {
                                        throw e;
                                    }
                                    if (zB && !z2) {
                                        ai.a().a(ai_bD, vB);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = true;
                                    vB = obj;
                                    if (zB) {
                                        ai.a().a(ai_bD, vB);
                                    }
                                    throw th;
                                }
                            }
                            if (vB == null) {
                                byte[] bArrA = a(protocol, dlVarB, this);
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                vB = b(bArrA);
                                as.a(this.e, z(), jCurrentTimeMillis2 - jCurrentTimeMillis, true);
                            }
                            i = this.c;
                            if (!zB || z2) {
                                z = false;
                            } else {
                                ai.a().a(ai_bD, vB);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            vB = null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (zB && !z2) {
                            ai.a().a(ai_bD, vB);
                        }
                        throw th;
                    }
                } catch (bq e3) {
                    e = e3;
                } catch (AMapException e4) {
                    e = e4;
                }
            }
            return (V) vB;
        } catch (AMapException e5) {
            throw e5;
        } catch (Throwable th4) {
            th4.printStackTrace();
            zi5.a(AMapException.AMAP_CLIENT_UNKNOWN_ERROR);
            return null;
        }
    }

    private String j() {
        return this.f;
    }

    private String z() {
        String strA = a();
        if (strA == null) {
            return null;
        }
        try {
            int iIndexOf = strA.indexOf(".com/");
            int iIndexOf2 = strA.indexOf("?");
            return iIndexOf2 == -1 ? strA.substring(iIndexOf + 5) : strA.substring(iIndexOf + 5, iIndexOf2);
        } catch (Throwable unused) {
            return null;
        }
    }

    public abstract V a(String str) throws AMapException;

    public V a(byte[] bArr) throws AMapException {
        String str;
        try {
            str = new String(bArr, DataUtil.UTF8);
        } catch (Exception e) {
            j.a(e, "ProtocalHandler", "loadData");
            str = null;
        }
        if (str == null || str.equals("")) {
            return null;
        }
        j.b(str);
        return a(str);
    }

    public abstract String a_();

    public final V b() throws AMapException {
        if (this.b == null) {
            return null;
        }
        try {
            return A();
        } catch (AMapException e) {
            as.a(z(), j(), e);
            throw e;
        }
    }

    @Override // com.amap.api.col.s.dm
    public final String c() {
        return "sea";
    }

    public ai$b d() {
        return null;
    }

    @Override // com.amap.api.col.s.dm
    public Map<String, String> e() {
        return null;
    }

    @Override // com.amap.api.col.s.dm
    public Map<String, String> f() {
        return null;
    }

    private V b(byte[] bArr) throws AMapException {
        return a(bArr);
    }

    private void a(Context context, T t) {
        this.e = context;
        this.b = t;
        this.c = 1;
        b(ServiceSettings.getInstance().getSoTimeOut());
        a(ServiceSettings.getInstance().getConnectionTimeOut());
    }

    private byte[] a(int i, dl dlVar, by byVar) throws bq {
        dn dnVarE;
        a(i == 1 ? dm$c.HTTP : dm$c.HTTPS);
        if (this.a) {
            dnVarE = dg.a(byVar);
        } else {
            dnVarE = dl.e(byVar);
        }
        if (dnVarE == null) {
            return null;
        }
        byte[] bArr = dnVarE.a;
        this.f = dnVarE.d;
        return bArr;
    }
}
