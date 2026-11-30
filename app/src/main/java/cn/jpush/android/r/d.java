package cn.jpush.android.r;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowManager$LayoutParams;
import cn.jpush.android.helper.Logger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    private boolean a = false;
    private String b = "";
    private WindowManager c;

    public boolean a(Context context, cn.jpush.android.u.b bVar) {
        try {
            this.b = "";
            if (bVar == null) {
                Logger.w("InAppWinManager", "notify inapp show failed, wrapper is null");
                return false;
            }
            cn.jpush.android.t.a aVarK = bVar.k();
            View viewE = bVar.e();
            if (viewE == null) {
                Logger.w("InAppWinManager", "notify inapp show failed, wbView is null");
                return false;
            }
            this.c = b(context);
            if (context instanceof Activity) {
                this.b = context.getClass().getCanonicalName();
                context = context.getApplicationContext();
            }
            if (this.c == null) {
                Logger.w("InAppWinManager", "notify inapp show failed, wm is null");
                return false;
            }
            WindowManager$LayoutParams windowManager$LayoutParamsA = a(context, aVarK);
            if (windowManager$LayoutParamsA == null) {
                Logger.w("InAppWinManager", "notify inapp show failed, layout param is null");
                return false;
            }
            this.c.addView(viewE, windowManager$LayoutParamsA);
            bVar.h();
            this.a = true;
            return true;
        } catch (Throwable th) {
            Logger.w("InAppWinManager", "notify inapp show failed, " + th.getMessage());
            return false;
        }
    }

    public void b(Context context, cn.jpush.android.u.b bVar) {
        try {
            if (bVar == null || context == null) {
                Logger.w("InAppWinManager", "destroy param is null, wrapper: " + bVar);
                return;
            }
            View viewE = bVar.e();
            if (viewE != null) {
                if (this.c != null && a(bVar)) {
                    this.c.removeViewImmediate(viewE);
                    this.a = false;
                    Logger.d("InAppWinManager", "[destroy] - window manager removeViewImmediate view succeed.");
                }
                bVar.c();
            }
            this.b = "";
        } catch (Throwable th) {
            Logger.w("InAppWinManager", "notify inapp destroy failed, " + th.getMessage());
        }
    }

    private WindowManager b(Context context) {
        if (context != null) {
            return (WindowManager) context.getSystemService("window");
        }
        Logger.w("InAppWinManager", "getWindowManager context is null");
        return null;
    }

    public boolean b(cn.jpush.android.u.b bVar) {
        return (bVar == null || bVar.e() == null) ? false : true;
    }

    private WindowManager$LayoutParams a(Context context, cn.jpush.android.t.a aVar) {
        if (aVar == null || context == null) {
            return null;
        }
        try {
            WindowManager$LayoutParams windowManager$LayoutParams = new WindowManager$LayoutParams(aVar.c(), aVar.d(), 1003, aVar.a() | 131112, -3);
            windowManager$LayoutParams.x = 0;
            windowManager$LayoutParams.y = a(context);
            windowManager$LayoutParams.dimAmount = 0.3f;
            windowManager$LayoutParams.gravity = aVar.b();
            windowManager$LayoutParams.windowAnimations = 0;
            return windowManager$LayoutParams;
        } catch (Throwable th) {
            Logger.w("InAppWinManager", "[getLayoutParams] error." + th.getMessage());
            return null;
        }
    }

    public static int a(Context context) {
        int dimensionPixelSize = 48;
        if (context != null) {
            try {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", "dimen", "android"));
            } catch (Throwable th) {
                Logger.w("InAppWinManager", "get status bar height error, " + th.getMessage());
            }
        }
        Logger.d("InAppWinManager", "status bar height: " + dimensionPixelSize);
        return dimensionPixelSize;
    }

    public boolean a(cn.jpush.android.u.b bVar) {
        if (bVar != null && bVar.e() != null) {
            boolean zIsShown = bVar.e().isShown();
            Logger.d("InAppWinManager", "webview is displayed, status: " + zIsShown + ", isDisplayed: " + this.a);
            if (zIsShown && this.a) {
                return true;
            }
        }
        return false;
    }

    public boolean a(String str) {
        Logger.d("InAppWinManager", "[checkShouldDestroy], showActivityName: " + this.b + ", curActivityName: " + str);
        return TextUtils.equals(str, this.b);
    }
}
