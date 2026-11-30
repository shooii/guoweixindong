package cn.jpush.android.api;

import android.R$color;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.view.WindowManager$LayoutParams;
import android.webkit.WebView;
import android.widget.ImageButton;
import cn.jpush.android.d.d;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SystemAlertHelper {
    private static int a = 400;
    private static int b = 600;
    private static ImageButton c;
    private static WindowManager d;
    private static WebView e;

    private static DisplayMetrics a(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (displayMetrics == null) {
            return null;
        }
        Logger.d("SystemAlertHelper", "width : " + displayMetrics.widthPixels);
        Logger.d("SystemAlertHelper", "height : " + displayMetrics.heightPixels);
        Logger.d("SystemAlertHelper", "density : " + displayMetrics.density);
        Logger.d("SystemAlertHelper", "densityDpi : " + displayMetrics.densityDpi);
        Logger.d("SystemAlertHelper", "xdpi : " + displayMetrics.xdpi);
        Logger.d("SystemAlertHelper", "ydpi : " + displayMetrics.ydpi);
        return displayMetrics;
    }

    private static void b(Context context, WindowManager windowManager, WebView webView, ImageButton imageButton) {
        int i;
        int i2;
        DisplayMetrics displayMetricsA = a(context);
        if (displayMetricsA != null) {
            int i3 = (displayMetricsA.widthPixels * 3) / 4;
            a = i3;
            int i4 = displayMetricsA.heightPixels / 2;
            b = i4;
            i = i3 / 2;
            i2 = -(i4 / 2);
        } else {
            i = 200;
            i2 = -300;
        }
        WindowManager$LayoutParams windowManager$LayoutParams = new WindowManager$LayoutParams();
        windowManager$LayoutParams.format = 1;
        windowManager$LayoutParams.gravity = 17;
        windowManager$LayoutParams.type = 2003;
        windowManager$LayoutParams.flags |= 552;
        windowManager$LayoutParams.width = a;
        windowManager$LayoutParams.height = b;
        windowManager$LayoutParams.x = -1;
        windowManager$LayoutParams.y = -1;
        windowManager.addView(webView, windowManager$LayoutParams);
        imageButton.setBackgroundColor(context.getResources().getColor(R$color.transparent));
        imageButton.setImageDrawable(context.getResources().getDrawable(context.getResources().getIdentifier("jpush_close", "drawable", context.getPackageName())));
        windowManager$LayoutParams.width = -2;
        windowManager$LayoutParams.height = -2;
        windowManager$LayoutParams.y = i2;
        windowManager$LayoutParams.x = i;
        windowManager.addView(imageButton, windowManager$LayoutParams);
    }

    public static /* synthetic */ ImageButton c() {
        return c;
    }

    public static void close() {
        WindowManager windowManager = d;
        if (windowManager == null) {
            return;
        }
        try {
            WebView webView = e;
            if (webView != null) {
                windowManager.removeView(webView);
            }
            ImageButton imageButton = c;
            if (imageButton != null) {
                d.removeView(imageButton);
            }
        } catch (Throwable unused) {
        }
        d = null;
        e = null;
        c = null;
    }

    public static Bitmap getImageFromAssetsFile(Context context, String str) {
        Bitmap bitmapDecodeStream = null;
        try {
            InputStream inputStreamOpen = context.getResources().getAssets().open(str);
            bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
            inputStreamOpen.close();
            return bitmapDecodeStream;
        } catch (IOException unused) {
            return bitmapDecodeStream;
        }
    }

    public static int getWindowHeight() {
        return b;
    }

    public static int getWindowWidth() {
        return a;
    }

    public static void startActivityByName(WebView webView, String str, String str2) {
        Context appContext;
        Logger.d("SystemAlertHelper", "action --- startActivityByName--------activityName : " + str + "----- params : " + str2);
        if (TextUtils.isEmpty(str)) {
            Logger.ee("SystemAlertHelper", "The activity name is null or empty, Give up..");
        }
        if (webView == null || (appContext = JPushConstants.getAppContext(webView.getContext())) == null) {
            return;
        }
        try {
            Intent intent = new Intent(webView.getContext(), Class.forName(str));
            intent.putExtra(JPushInterface.EXTRA_ACTIVITY_PARAM, str2);
            intent.setFlags(268435456);
            appContext.startActivity(intent);
            close();
        } catch (Exception unused) {
            Logger.ee("SystemAlertHelper", "The activity name is invalid, Give up..");
        }
    }

    public static void systemAlert(Context context, d dVar) {
        new Handler(Looper.getMainLooper()).post(new SystemAlertHelper$1("SystemAlertHelper#systemAlert", dVar, context));
    }

    public static void systemAlert() {
    }

    public static /* synthetic */ WebView b() {
        return e;
    }

    public static /* synthetic */ WindowManager a() {
        return d;
    }

    public static /* synthetic */ WindowManager a(WindowManager windowManager) {
        d = windowManager;
        return windowManager;
    }

    public static /* synthetic */ WebView a(WebView webView) {
        e = webView;
        return webView;
    }

    public static /* synthetic */ ImageButton a(ImageButton imageButton) {
        c = imageButton;
        return imageButton;
    }

    public static /* synthetic */ void a(Context context, WindowManager windowManager, WebView webView, ImageButton imageButton) {
        b(context, windowManager, webView, imageButton);
    }
}
