package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.service.WakedResultReceiver;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.ByteArrayOutputStream;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dt$a extends el {
    static int a = 1;
    static int b = 2;
    static int c = 3;
    private Context d;
    private ds f;
    private int g;
    private List<ds> h;

    public dt$a(Context context, int i) {
        this.d = context;
        this.g = i;
    }

    @Override // com.amap.api.col.s.el
    public final void a() {
        ds dsVar;
        int i = this.g;
        if (i == 1) {
            try {
                if (this.d != null && this.f != null) {
                    synchronized (dt.class) {
                        try {
                            Context context = this.d;
                            if (context != null && (dsVar = this.f) != null) {
                                dt.a(context, dsVar.a());
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return;
            } catch (Throwable th2) {
                cs.c(th2, "stm", "as");
                return;
            }
        }
        if (i != 2) {
            if (i == 3) {
                try {
                    if (this.d == null) {
                        return;
                    }
                    Cdo cdoA = du.a(dt.a());
                    du.a(this.d, cdoA, cq.h, 1000, 307200, WakedResultReceiver.WAKE_TYPE_KEY);
                    if (cdoA.g == null) {
                        cdoA.g = new dv(new dz(this.d, new dw(new ea(new ec()))));
                    }
                    cdoA.h = 3600000;
                    if (TextUtils.isEmpty(cdoA.i)) {
                        cdoA.i = "cKey";
                    }
                    if (cdoA.f == null) {
                        Context context2 = this.d;
                        cdoA.f = new eg(context2, cdoA.h, cdoA.i, new ed(cdoA.a, new ee(context2, dt.a, dt.b() * DataUtil.SIZE_1K, dt.b * DataUtil.SIZE_1K, "staticUpdate", dt.c() * DataUtil.SIZE_1K)));
                    }
                    dp.a(cdoA);
                    return;
                } catch (Throwable th3) {
                    cs.c(th3, "stm", "usd");
                    return;
                }
            }
            return;
        }
        try {
            synchronized (dt.class) {
                if (this.h != null && this.d != null) {
                    byte[] byteArray = new byte[0];
                    ByteArrayOutputStream byteArrayOutputStream = null;
                    try {
                        try {
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            try {
                                for (ds dsVar2 : this.h) {
                                    if (dsVar2 != null) {
                                        byteArrayOutputStream2.write(dsVar2.a());
                                    }
                                }
                                byteArray = byteArrayOutputStream2.toByteArray();
                                byteArrayOutputStream2.close();
                            } catch (Throwable th4) {
                                th = th4;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                try {
                                    cs.c(th, "stm", "aStB");
                                    if (byteArrayOutputStream != null) {
                                        byteArrayOutputStream.close();
                                    }
                                    dt.a(this.d, byteArray);
                                } catch (Throwable th5) {
                                    if (byteArrayOutputStream == null) {
                                        throw th5;
                                    }
                                    try {
                                        byteArrayOutputStream.close();
                                        throw th5;
                                    } catch (Throwable th6) {
                                        th6.printStackTrace();
                                        throw th5;
                                    }
                                }
                            }
                        } catch (Throwable th7) {
                            th7.printStackTrace();
                        }
                    } catch (Throwable th8) {
                        th = th8;
                    }
                    dt.a(this.d, byteArray);
                }
            }
        } catch (Throwable th9) {
            cs.c(th9, "stm", "apb");
        }
    }

    public dt$a(Context context, int i, List<ds> list) {
        this(context, i);
        this.h = list;
    }

    public dt$a(Context context, int i, ds dsVar) {
        this(context, i);
        this.f = dsVar;
    }
}
