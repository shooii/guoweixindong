package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import android.util.Pair;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.umeng.analytics.pro.cl;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class aj implements Runnable {
    protected int a;
    protected long b;
    protected long c;
    private int d;
    private int e;
    private final Context f;
    private final int g;
    private final byte[] h;
    private final aa i;
    private final ac j;
    private final af k;
    private final ai l;
    private final int m;
    private final ah n;
    private final ah o;
    private String p;
    private final String q;
    private final Map<String, String> r;
    private boolean s;

    public aj(Context context, int i, int i2, byte[] bArr, String str, String str2, ah ahVar, int i3, int i4, boolean z) {
        this.d = 2;
        this.e = 30000;
        this.p = null;
        this.a = 0;
        this.b = 0L;
        this.c = 0L;
        this.s = false;
        this.f = context;
        this.i = aa.a(context);
        this.h = bArr;
        this.j = ac.a();
        af afVar = af.a;
        if (afVar == null) {
            afVar = new af(context);
            af.a = afVar;
        }
        this.k = afVar;
        ai aiVarA = ai.a();
        this.l = aiVarA;
        this.m = i;
        this.p = str;
        this.q = str2;
        this.n = ahVar;
        this.o = aiVarA.a;
        this.g = i2;
        if (i3 > 0) {
            this.d = i3;
        }
        if (i4 > 0) {
            this.e = i4;
        }
        this.s = z;
        this.r = null;
    }

    private Pair<Boolean, Boolean> a(Map<String, String> map) {
        int i;
        if (map == null || map.size() == 0) {
            al.d("[Upload] Headers is empty.", new Object[0]);
        } else if (!map.containsKey(cl.i)) {
            al.d("[Upload] Headers does not contain %s", cl.i);
        } else if (map.containsKey("Bugly-Version")) {
            String str = map.get("Bugly-Version");
            if (str.contains("bugly")) {
                al.c("[Upload] Bugly version from headers is: %s", str);
                try {
                    i = Integer.parseInt(map.get(cl.i));
                    try {
                        al.c("[Upload] Status from server is %d (pid=%d | tid=%d).", Integer.valueOf(i), Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                        if (i == 0) {
                            Boolean bool = Boolean.TRUE;
                            return new Pair<>(bool, bool);
                        }
                        a(false, 1, "status of server is ".concat(String.valueOf(i)));
                        Boolean bool2 = Boolean.FALSE;
                        return new Pair<>(bool2, bool2);
                    } catch (Throwable unused) {
                        a("[Upload] Failed to upload for format of status header is invalid: " + Integer.toString(i));
                        return new Pair<>(Boolean.FALSE, Boolean.TRUE);
                    }
                } catch (Throwable unused2) {
                    i = -1;
                }
            } else {
                al.d("[Upload] Bugly version is not valid: %s", str);
            }
        } else {
            al.d("[Upload] Headers does not contain %s", "Bugly-Version");
        }
        al.c("[Upload] Headers from server is not valid, just try again (pid=%d | tid=%d).", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        a("[Upload] Failed to upload for no status header.");
        if (map != null) {
            for (Map$Entry<String, String> map$Entry : map.entrySet()) {
                al.c(String.format("[key]: %s, [value]: %s", map$Entry.getKey(), map$Entry.getValue()), new Object[0]);
            }
        }
        al.c("[Upload] Failed to upload for no status header.", new Object[0]);
        return new Pair<>(Boolean.FALSE, Boolean.TRUE);
    }

    private static String b(String str) {
        if (ap.b(str)) {
            return str;
        }
        try {
            return String.format("%s?aid=%s", str, UUID.randomUUID().toString());
        } catch (Throwable th) {
            al.a(th);
            return str;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        ac acVar;
        Pair pair;
        boolean zBooleanValue;
        try {
            this.a = 0;
            this.b = 0L;
            this.c = 0L;
            if (ab.c(this.f) == null) {
                str = "network is not available";
            } else {
                byte[] bArr = this.h;
                if (bArr == null || bArr.length == 0) {
                    str = "request package is empty!";
                } else if (this.f == null || this.i == null || (acVar = this.j) == null || this.k == null) {
                    str = "illegal access error";
                } else {
                    str = acVar.c() == null ? "illegal local strategy" : null;
                }
            }
            if (str != null) {
                a(false, 0, str);
                return;
            }
            byte[] bArrA = ap.a(this.h);
            if (bArrA == null) {
                a(false, 0, "failed to zip request body");
                return;
            }
            HashMap map = new HashMap(10);
            map.put("tls", SdkVersion.MINI_VERSION);
            map.put("prodId", this.i.f());
            map.put("bundleId", this.i.d);
            map.put("appVer", this.i.p);
            Map<String, String> map2 = this.r;
            if (map2 != null) {
                map.putAll(map2);
            }
            map.put("cmd", Integer.toString(this.g));
            map.put("platformId", Byte.toString((byte) 1));
            map.put("sdkVer", this.i.i);
            map.put("strategylastUpdateTime", Long.toString(this.j.c().o));
            this.l.a(this.m, System.currentTimeMillis());
            String strB = this.p;
            this.j.c();
            int i = 0;
            int i2 = 0;
            while (true) {
                int i3 = i + 1;
                if (i >= this.d) {
                    a(false, i2, "failed after many attempts");
                    return;
                }
                if (i3 > 1) {
                    al.d("[Upload] Failed to upload last time, wait and try(%d) again.", Integer.valueOf(i3));
                    ap.b(this.e);
                    if (i3 == this.d) {
                        al.d("[Upload] Use the back-up url at the last time: %s", this.q);
                        strB = this.q;
                    }
                }
                al.c("[Upload] Send %d bytes", Integer.valueOf(bArrA.length));
                strB = b(strB);
                al.c("[Upload] Upload to %s with cmd %d (pid=%d | tid=%d).", strB, Integer.valueOf(this.g), Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                byte[] bArrA2 = this.k.a(strB, bArrA, this, map);
                Map<String, String> map3 = this.k.c;
                Pair<Boolean, Boolean> pairA = a(bArrA2, map3);
                if (((Boolean) pairA.first).booleanValue()) {
                    Pair<Boolean, Boolean> pairA2 = a(map3);
                    if (((Boolean) pairA2.first).booleanValue()) {
                        byte[] bArrB = ap.b(bArrA2);
                        if (bArrB != null) {
                            bArrA2 = bArrB;
                        }
                        br brVarA = ae.a(bArrA2);
                        if (brVarA == null) {
                            a(false, 1, "failed to decode response package");
                            Boolean bool = Boolean.FALSE;
                            pair = new Pair(bool, bool);
                        } else {
                            Integer numValueOf = Integer.valueOf(brVarA.b);
                            byte[] bArr2 = brVarA.c;
                            al.c("[Upload] Response cmd is: %d, length of sBuffer is: %d", numValueOf, Integer.valueOf(bArr2 == null ? 0 : bArr2.length));
                            if (a(brVarA, this.i, this.j)) {
                                a(true, 2, "successfully uploaded");
                                Boolean bool2 = Boolean.TRUE;
                                pair = new Pair(bool2, bool2);
                            } else {
                                a(false, 2, "failed to process response package");
                                Boolean bool3 = Boolean.FALSE;
                                pair = new Pair(bool3, bool3);
                            }
                        }
                        zBooleanValue = !((Boolean) pair.first).booleanValue() ? ((Boolean) pair.second).booleanValue() : false;
                    } else {
                        zBooleanValue = ((Boolean) pairA2.second).booleanValue();
                    }
                } else {
                    zBooleanValue = ((Boolean) pairA.second).booleanValue();
                }
                if (!zBooleanValue) {
                    return;
                }
                i2 = 1;
                i = i3;
            }
        } catch (Throwable th) {
            if (al.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    public final void b(long j) {
        this.c += j;
    }

    public aj(Context context, int i, int i2, byte[] bArr, String str, String str2, ah ahVar, boolean z) {
        this(context, i, i2, bArr, str, str2, ahVar, 2, 30000, z);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    /* JADX WARN: Code duplicated, block: B:12:0x001a  */
    private void a(boolean z, int i, String str) {
        String strValueOf;
        int i2 = this.g;
        if (i2 == 630) {
            strValueOf = CrashHianalyticsData.EVENT_ID_CRASH;
        } else if (i2 == 640) {
            strValueOf = "userinfo";
        } else if (i2 == 830) {
            strValueOf = CrashHianalyticsData.EVENT_ID_CRASH;
        } else if (i2 != 840) {
            strValueOf = String.valueOf(i2);
        } else {
            strValueOf = "userinfo";
        }
        if (z) {
            al.a("[Upload] Success: %s", strValueOf);
        } else {
            al.e("[Upload] Failed to upload(%d) %s: %s", Integer.valueOf(i), strValueOf, str);
        }
        if (this.b + this.c > 0) {
            this.l.a(this.l.a(this.s) + this.b + this.c, this.s);
        }
        ah ahVar = this.n;
        if (ahVar != null) {
            ahVar.a(z, str);
        }
        ah ahVar2 = this.o;
        if (ahVar2 != null) {
            ahVar2.a(z, str);
        }
    }

    private static boolean a(br brVar, aa aaVar, ac acVar) {
        if (brVar == null) {
            al.d("resp == null!", new Object[0]);
            return false;
        }
        byte b = brVar.a;
        if (b != 0) {
            al.e("resp result error %d", Byte.valueOf(b));
            return false;
        }
        try {
            if (!ap.b(brVar.g) && !aa.b().l().equals(brVar.g)) {
                w.a().a(ac.a, "device", brVar.g.getBytes("UTF-8"), true);
                aaVar.d(brVar.g);
            }
        } catch (Throwable th) {
            al.a(th);
        }
        aaVar.m = brVar.e;
        int i = brVar.b;
        if (i == 510) {
            byte[] bArr = brVar.c;
            if (bArr == null) {
                al.e("[Upload] Strategy data is null. Response cmd: %d", Integer.valueOf(i));
                return false;
            }
            bt btVar = (bt) ae.a(bArr, bt.class);
            if (btVar == null) {
                al.e("[Upload] Failed to decode strategy from server. Response cmd: %d", Integer.valueOf(brVar.b));
                return false;
            }
            acVar.a(btVar);
        }
        return true;
    }

    private Pair<Boolean, Boolean> a(byte[] bArr, Map<String, String> map) {
        if (bArr == null) {
            a("Failed to upload for no response!");
            return new Pair<>(Boolean.FALSE, Boolean.TRUE);
        }
        al.c("[Upload] Received %d bytes", Integer.valueOf(bArr.length));
        if (bArr.length == 0) {
            a(false, 1, "response data from server is empty");
            if (map != null) {
                for (Map$Entry<String, String> map$Entry : map.entrySet()) {
                    al.c("[Upload] HTTP headers from server: key = %s, value = %s", map$Entry.getKey(), map$Entry.getValue());
                }
            }
            Boolean bool = Boolean.FALSE;
            return new Pair<>(bool, bool);
        }
        Boolean bool2 = Boolean.TRUE;
        return new Pair<>(bool2, bool2);
    }

    public final void a(long j) {
        this.a++;
        this.b += j;
    }

    private static void a(String str) {
        al.e("[Upload] Failed to upload(%d): %s", 1, str);
    }
}
