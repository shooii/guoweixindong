package cn.jiguang.commons.n;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import cn.jiguang.commons.L.ad;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private static Context a = null;
    private static boolean c = false;
    private static c d;
    private static a e;
    private static Object f = new Object();
    private static HandlerThread g;
    private static Handler h;
    private static String i;
    private static String j;
    private static String k;
    private static String l;

    private c() {
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a2  */
    public static void a(Context context) {
        Cursor cursorQuery;
        Exception exc;
        StringBuilder sb;
        if (context == null) {
            c = false;
        } else {
            PackageManager packageManager = context.getPackageManager();
            String strD = ad.d("rIjLIWp9yd1+l2BByOWYjPjGCBlvF2tDounrABnhodw=");
            if (packageManager == null || packageManager.resolveContentProvider(strD, 0) == null) {
                c = false;
            } else {
                try {
                    cursorQuery = context.getContentResolver().query(Uri.parse(ad.d("SyfFpc71r1BITMlIo0m1Vt2cR3sdiPGnMd0WMSsF4yU8+J95KN/jHVtZShu2ONYO")), null, null, new String[]{"supported"}, null);
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.moveToFirst();
                            int columnIndex = cursorQuery.getColumnIndex("value");
                            if (columnIndex >= 0) {
                                c = "0".equals(cursorQuery.getString(columnIndex));
                            } else {
                                c = false;
                            }
                        } catch (Throwable unused) {
                            try {
                                cn.jiguang.commons.w.a.a("MeizuIdManager", "mz not support");
                                c = false;
                                if (cursorQuery != null) {
                                    try {
                                        cursorQuery.close();
                                    } catch (Exception e2) {
                                        exc = e2;
                                        sb = new StringBuilder("close cursor error: ");
                                        sb.append(exc.getMessage());
                                        cn.jiguang.commons.w.a.a("MeizuIdManager", sb.toString());
                                    }
                                }
                            } catch (Throwable th) {
                                if (cursorQuery == null) {
                                    throw th;
                                }
                                try {
                                    cursorQuery.close();
                                    throw th;
                                } catch (Exception e3) {
                                    cn.jiguang.commons.w.a.a("MeizuIdManager", "close cursor error: " + e3.getMessage());
                                    throw th;
                                }
                            }
                        }
                    }
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Exception e4) {
                            exc = e4;
                            sb = new StringBuilder("close cursor error: ");
                            sb.append(exc.getMessage());
                            cn.jiguang.commons.w.a.a("MeizuIdManager", sb.toString());
                        }
                    }
                } catch (Throwable unused2) {
                    cursorQuery = null;
                }
            }
        }
        cn.jiguang.commons.w.a.a("MeizuIdManager", "check meizu supported:" + c);
    }

    private void c(int i2) {
        String str;
        Message messageObtainMessage = h.obtainMessage();
        messageObtainMessage.what = 11;
        Bundle bundle = new Bundle();
        if (i2 == 0) {
            str = "ggTIEepvzybHoO4C7/s5eQ==";
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    str = "bRmfYSLDPlLJ9XQro1+/dQ==";
                }
                messageObtainMessage.setData(bundle);
                h.sendMessage(messageObtainMessage);
            }
            str = "QlAKJNz4iTmDadRoCSAs4A==";
        }
        bundle.putString("type", ad.d(str));
        messageObtainMessage.setData(bundle);
        h.sendMessage(messageObtainMessage);
    }

    private static void d() {
        HandlerThread handlerThread = g;
        if (handlerThread == null || !handlerThread.isAlive()) {
            f();
        }
    }

    private static void f() {
        HandlerThread handlerThread = new HandlerThread("jg_c_meizu_db");
        g = handlerThread;
        handlerThread.start();
        h = new c$a(g.getLooper());
    }

    private static void h() {
        HandlerThread handlerThread = g;
        if (handlerThread != null && handlerThread.isAlive()) {
            try {
                g.quitSafely();
            } catch (Throwable th) {
                cn.jiguang.commons.w.a.f("MeizuIdManager", "quit thread err: " + th.getMessage());
            }
        }
        g = null;
        h = null;
    }

    public String e() {
        if (!g()) {
            return null;
        }
        String str = j;
        if (str != null) {
            return str;
        }
        a(0);
        return j;
    }

    public boolean g() {
        return c;
    }

    public static /* synthetic */ Object c() {
        return f;
    }

    public static c c(Context context) {
        if (d == null) {
            synchronized (c.class) {
                try {
                    if (d == null) {
                        d = new c();
                        a = context;
                        e = new a(context);
                        a(a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public static /* synthetic */ String a(String str) {
        i = str;
        return str;
    }

    public void a(int i2) {
        String string;
        StringBuilder sb;
        String str;
        d();
        try {
            synchronized (f) {
                c(i2);
                long jUptimeMillis = SystemClock.uptimeMillis();
                try {
                    f.wait(2000L);
                } catch (InterruptedException e2) {
                    cn.jiguang.commons.w.a.f("MeizuIdManager", "lock wait err: " + e2.getMessage());
                }
                if (SystemClock.uptimeMillis() - jUptimeMillis < 2000) {
                    if (i2 == 0) {
                        j = i;
                        i = null;
                        sb = new StringBuilder("query aaid: ");
                        str = j;
                    } else if (i2 == 1) {
                        String str2 = i;
                        if (str2 == null) {
                            string = "get ids-va failed";
                        } else {
                            k = str2;
                            i = null;
                            sb = new StringBuilder("query aaid: ");
                            str = k;
                        }
                    } else if (i2 == 2) {
                        String str3 = i;
                        if (str3 == null) {
                            string = "get ids-aa failed";
                        } else {
                            l = str3;
                            i = null;
                            sb = new StringBuilder("query aaid: ");
                            str = l;
                        }
                    }
                    sb.append(str);
                    string = sb.toString();
                } else {
                    string = "query timeout";
                }
                cn.jiguang.commons.w.a.a("MeizuIdManager", string);
            }
            h();
        } catch (Throwable th) {
            h();
            throw th;
        }
    }

    public static /* synthetic */ a a() {
        return e;
    }
}
