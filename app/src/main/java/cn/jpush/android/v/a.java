package cn.jpush.android.v;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.data.JPushLocalNotification;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private static volatile a a;
    private static final Object e = new Object();
    private Handler b;
    private Context c;
    private String d;

    private a(Context context) {
        this.b = null;
        this.c = null;
        this.d = "";
        Logger.d("JPushLocalNotificationCenter", "Constructor : JPushLocalNotificationCenter");
        this.b = new Handler(Looper.getMainLooper());
        this.c = context;
        this.d = context.getPackageName();
    }

    private synchronized void e(Context context) {
        Throwable th;
        Exception exc;
        Logger.d("JPushLocalNotificationCenter", "triggerLNKillProcess");
        b bVarA = b.a(context);
        if (bVarA.a(false)) {
            Cursor cursor = null;
            try {
                try {
                    Cursor cursorA = bVarA.a(1, System.currentTimeMillis());
                    try {
                        if (cursorA.moveToFirst()) {
                            do {
                                c cVarA = b.a(cursorA);
                                if (cVarA != null) {
                                    a(context, cVarA.d());
                                    bVarA.b(cVarA.a(), 0, 0, 0, cVarA.d(), cVarA.f(), cVarA.e());
                                }
                            } while (cursorA.moveToNext());
                        }
                        cursorA.close();
                    } catch (Exception e2) {
                        exc = e2;
                        cursor = cursorA;
                        Logger.ww("JPushLocalNotificationCenter", "triggerLNKillProcess: " + exc.getMessage());
                        if (cursor != null) {
                            cursor.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorA;
                        if (cursor != null) {
                            cursor.close();
                        }
                        bVarA.b(false);
                        throw th;
                    }
                } catch (Exception e3) {
                    exc = e3;
                }
                bVarA.b(false);
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            Logger.e("JPushLocalNotificationCenter", "init LocalNotification cast expt: db open failed");
        }
    }

    public synchronized void a(Context context, JPushLocalNotification jPushLocalNotification) {
        try {
            Logger.dd("JPushLocalNotificationCenter", "add LocalNotification");
            long jCurrentTimeMillis = System.currentTimeMillis();
            long broadcastTime = jPushLocalNotification.getBroadcastTime() - jCurrentTimeMillis;
            if (cn.jpush.android.cache.a.d(context)) {
                Logger.d("JPushLocalNotificationCenter", "push has stopped");
            }
            long notificationId = jPushLocalNotification.getNotificationId();
            try {
                b bVarA = b.a(context);
                if (bVarA.a(notificationId, 0) != null) {
                    bVarA.b(notificationId, 1, 0, 0, jPushLocalNotification.toJSON(), jPushLocalNotification.getBroadcastTime(), jCurrentTimeMillis);
                } else {
                    bVarA.a(notificationId, 1, 0, 0, jPushLocalNotification.toJSON(), jPushLocalNotification.getBroadcastTime(), jCurrentTimeMillis);
                }
            } catch (Exception e2) {
                Logger.e("JPushLocalNotificationCenter", "exception:" + e2.getMessage());
            }
            if (broadcastTime < 300000) {
                a(jPushLocalNotification.getNotificationId(), broadcastTime, 0);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b(Context context) {
        Logger.dd("JPushLocalNotificationCenter", "clear all local notification ");
        int[] iArrA = b.a(context).a();
        if (iArrA != null && iArrA.length > 0) {
            Logger.d("JPushLocalNotificationCenter", " success");
            for (int i : iArrA) {
                JPushInterface.clearNotificationById(this.c, i);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0076 A[Catch: all -> 0x0058, TRY_ENTER, TryCatch #3 {all -> 0x0058, blocks: (B:27:0x0051, B:28:0x0054, B:44:0x008a, B:36:0x0076, B:37:0x0079, B:38:0x007c, B:39:0x007d), top: B:50:0x0001 }] */
    public synchronized void c(Context context) {
        a aVar;
        try {
            try {
                Logger.d("JPushLocalNotificationCenter", "init LocalNotification");
                b bVarA = b.a(context);
                if (bVarA.a(false)) {
                    Cursor cursorA = null;
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        cursorA = bVarA.a(jCurrentTimeMillis, 300000L);
                        if (cursorA.moveToFirst()) {
                            while (true) {
                                c cVarA = b.a(cursorA);
                                if (cVarA != null) {
                                    aVar = this;
                                    try {
                                        try {
                                            aVar.a(cVarA.a(), cVarA.f() - jCurrentTimeMillis, 0);
                                        } catch (Exception e2) {
                                            e = e2;
                                            Logger.e("JPushLocalNotificationCenter", "init LocalNotification cast expt:" + e);
                                            if (cursorA != null) {
                                                break;
                                            }
                                            bVarA.b(false);
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        Throwable th2 = th;
                                        if (cursorA != null) {
                                            cursorA.close();
                                        }
                                        bVarA.b(false);
                                        throw th2;
                                    }
                                } else {
                                    aVar = this;
                                }
                                if (!cursorA.moveToNext()) {
                                    break;
                                } else {
                                    this = aVar;
                                }
                            }
                        } else {
                            aVar = this;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        aVar = this;
                    } catch (Throwable th3) {
                        th = th3;
                        Throwable th4 = th;
                        if (cursorA != null) {
                            cursorA.close();
                        }
                        bVarA.b(false);
                        throw th4;
                    }
                    cursorA.close();
                    bVarA.b(false);
                } else {
                    aVar = this;
                    Logger.e("JPushLocalNotificationCenter", "init LocalNotification cast expt: db open failed");
                }
                return;
            } catch (Throwable th5) {
                th = th5;
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
        throw th;
    }

    public void d(Context context) {
        Logger.d("JPushLocalNotificationCenter", "LocalNotification onHeartBeat");
        JCoreHelper.futureExecutor(context, "JPushLocalNotificationCenter", new a$1(this, "JPushLocationNotificationCenter#onHeartBeat", context));
    }

    public static a a(Context context) {
        Logger.v("JPushLocalNotificationCenter", "getInstance");
        if (a == null) {
            synchronized (e) {
                try {
                    if (a == null) {
                        a = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    private synchronized void a(long j, long j2, int i) {
        try {
            Logger.d("JPushLocalNotificationCenter", "LocalNotification scheduleReadiedLN");
            if (this.b != null) {
                a$2 a_2 = new a$2(this, j);
                if (j2 <= 0) {
                    Logger.d("JPushLocalNotificationCenter", "post right now ");
                    this.b.post(a_2);
                } else {
                    Logger.d("JPushLocalNotificationCenter", "post delayed : " + j2);
                    this.b.postDelayed(a_2, j2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ Context a(a aVar) {
        return aVar.c;
    }

    public void a(Context context, String str) {
        Logger.d("JPushLocalNotificationCenter", "start LocalNotification broadCastToPushService");
        Bundle bundle = new Bundle();
        bundle.putString("local_notify_msg", str);
        JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "show_local_notify", bundle);
        Logger.d("JPushLocalNotificationCenter", "end LocalNotification broadCastToPushService");
    }

    public static /* synthetic */ void a(a aVar, Context context) {
        aVar.e(context);
    }

    public synchronized boolean a(Context context, long j) {
        Logger.dd("JPushLocalNotificationCenter", "remove LocalNotification ");
        long j2 = (int) j;
        try {
            b bVarA = b.a(context);
            c cVarA = bVarA.a(j2, 0);
            if (cVarA == null) {
                return false;
            }
            Logger.d("JPushLocalNotificationCenter", "remove local count : " + cVarA.b());
            bVarA.a(j2);
            JPushInterface.clearNotificationById(this.c, (int) j2);
            return true;
        } catch (Exception e2) {
            Logger.e("JPushLocalNotificationCenter", "exception:" + e2.getMessage());
            return false;
        }
        throw th;
    }
}
