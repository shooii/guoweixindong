package com.tencent.liteav.sdkcommon;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.ViewGroup$LayoutParams;
import android.view.WindowManager;
import android.view.WindowManager$LayoutParams;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.LinearLayout$LayoutParams;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::dashboard")
public class DashboardManager {
    private static final int LOG_MAX_SIZE = 15000;
    private static final String TAG = "DashboardManager";
    private final Context mAppContext;
    private final g mDashboardManagerView;
    private boolean mIsInit;
    private final g$a mSelectedDashboardChangeListener;
    private String mSelectedDashboardId;
    private final Handler mUIHandler;
    private final ArrayList<String> mDashboards = new ArrayList<>();
    private final Map<String, String> mDashboardStatus = new HashMap();
    private final Map<String, StringBuilder> mDashboardLogs = new HashMap();

    public DashboardManager() {
        DashboardManager$1 dashboardManager$1 = new DashboardManager$1(this);
        this.mSelectedDashboardChangeListener = dashboardManager$1;
        LiteavLog.i(TAG, "java DashBoardManager Construct");
        this.mIsInit = false;
        Context applicationContext = ContextUtils.getApplicationContext();
        this.mAppContext = applicationContext;
        this.mDashboardManagerView = new g(applicationContext, dashboardManager$1);
        this.mUIHandler = new Handler(Looper.getMainLooper());
    }

    public static /* synthetic */ ArrayList access$000(DashboardManager dashboardManager) {
        return dashboardManager.mDashboards;
    }

    public static /* synthetic */ String access$100(DashboardManager dashboardManager) {
        return dashboardManager.mSelectedDashboardId;
    }

    public static /* synthetic */ String access$102(DashboardManager dashboardManager, String str) {
        dashboardManager.mSelectedDashboardId = str;
        return str;
    }

    public static /* synthetic */ Map access$200(DashboardManager dashboardManager) {
        return dashboardManager.mDashboardStatus;
    }

    public static /* synthetic */ g access$300(DashboardManager dashboardManager) {
        return dashboardManager.mDashboardManagerView;
    }

    public static /* synthetic */ Map access$400(DashboardManager dashboardManager) {
        return dashboardManager.mDashboardLogs;
    }

    private void addDashboardInternal(String str) {
        if (this.mDashboards.contains(str)) {
            return;
        }
        this.mDashboards.add(str);
        g gVar = this.mDashboardManagerView;
        gVar.e.add(str);
        if (gVar.l == null) {
            gVar.l = gVar.e.getItem(0);
            gVar.o.a(0);
        }
        gVar.a();
    }

    private void appendLogInternal(String str, String str2) {
        g gVar;
        TextView textView;
        if (this.mDashboards.contains(str)) {
            StringBuilder sb = this.mDashboardLogs.get(str);
            if (sb == null) {
                sb = new StringBuilder();
                this.mDashboardLogs.put(str, sb);
            }
            sb.append(str2);
            sb.append("\n");
            if (sb.length() > 15000) {
                sb.delete(0, sb.length() / 2);
            }
            if (!str.equals(this.mSelectedDashboardId) || (textView = (gVar = this.mDashboardManagerView).i) == null) {
                return;
            }
            textView.append(str2 + "\n");
            ScrollView scrollView = gVar.k;
            if (scrollView == null || scrollView.getScrollY() + gVar.k.getHeight() + gVar.a(100) < gVar.i.getMeasuredHeight()) {
                return;
            }
            gVar.d.post(i.a(gVar));
        }
    }

    private boolean checkPermission() {
        if (LiteavSystemInfo.getSystemOSVersionInt() <= 23 || Settings.canDrawOverlays(this.mAppContext)) {
            return true;
        }
        Toast.makeText(this.mAppContext, "no system alert window permission, please authorize", 0).show();
        return false;
    }

    private boolean init() {
        if (this.mIsInit) {
            return true;
        }
        g gVar = this.mDashboardManagerView;
        Context context = gVar.c;
        if (context == null) {
            Log.e("DashboardManagerView", "dashBoardManagerView context is null", new Object[0]);
        } else {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            gVar.f = windowManager;
            if (windowManager != null) {
                windowManager.getDefaultDisplay().getMetrics(gVar.a);
                gVar.n = gVar.a.heightPixels - gVar.a(50);
                g gVar2 = this.mDashboardManagerView;
                WindowManager$LayoutParams windowManager$LayoutParams = gVar2.b;
                windowManager$LayoutParams.type = 2038;
                windowManager$LayoutParams.format = 1;
                windowManager$LayoutParams.gravity = 8388659;
                windowManager$LayoutParams.width = gVar2.a.widthPixels;
                windowManager$LayoutParams.height = gVar2.n;
                windowManager$LayoutParams.x = 0;
                windowManager$LayoutParams.y = 0;
                windowManager$LayoutParams.flags = 32;
                LinearLayout linearLayout = new LinearLayout(gVar2.c);
                linearLayout.setLayoutParams(new ViewGroup$LayoutParams(-1, -1));
                linearLayout.setOrientation(1);
                linearLayout.setOnTouchListener(new g$b(gVar2, (byte) 0));
                LinearLayout$LayoutParams linearLayout$LayoutParams = new LinearLayout$LayoutParams(gVar2.a(70), gVar2.a(40));
                Button button = new Button(gVar2.c);
                button.setText("Resize");
                button.setLayoutParams(linearLayout$LayoutParams);
                button.setOnClickListener(j.a(gVar2, button));
                Button button2 = new Button(gVar2.c);
                button2.setText("close");
                linearLayout$LayoutParams.leftMargin = gVar2.a(10);
                button2.setLayoutParams(linearLayout$LayoutParams);
                button2.setOnClickListener(k.a(gVar2));
                LinearLayout linearLayout2 = new LinearLayout(gVar2.c);
                linearLayout2.addView(button);
                linearLayout2.addView(button2);
                linearLayout2.setLayoutParams(new ViewGroup$LayoutParams(-1, -2));
                linearLayout2.setOrientation(0);
                linearLayout2.setBackgroundColor(-7829368);
                linearLayout2.setAlpha(0.5f);
                linearLayout.addView(linearLayout2);
                Spinner spinner = new Spinner(gVar2.c);
                gVar2.j = spinner;
                spinner.setAdapter((SpinnerAdapter) gVar2.e);
                LinearLayout$LayoutParams linearLayout$LayoutParams2 = new LinearLayout$LayoutParams(-1, gVar2.a(30));
                linearLayout$LayoutParams2.topMargin = gVar2.a(2);
                gVar2.j.setLayoutParams(linearLayout$LayoutParams2);
                gVar2.j.setOnItemSelectedListener(new g$c(gVar2, (byte) 0));
                gVar2.j.setBackgroundColor(-7829368);
                gVar2.j.setAlpha(0.5f);
                linearLayout.addView(gVar2.j);
                gVar2.h = new TextView(gVar2.c);
                LinearLayout$LayoutParams linearLayout$LayoutParams3 = new LinearLayout$LayoutParams(-1, gVar2.a(160));
                linearLayout$LayoutParams3.topMargin = gVar2.a(10);
                linearLayout$LayoutParams3.leftMargin = gVar2.a(10);
                linearLayout$LayoutParams3.rightMargin = gVar2.a(3);
                gVar2.h.setLayoutParams(linearLayout$LayoutParams3);
                gVar2.h.setTextColor(-65536);
                linearLayout.addView(gVar2.h);
                gVar2.k = new ScrollView(gVar2.c);
                LinearLayout$LayoutParams linearLayout$LayoutParams4 = new LinearLayout$LayoutParams(-1, gVar2.b());
                linearLayout$LayoutParams4.leftMargin = gVar2.a(10);
                linearLayout$LayoutParams4.rightMargin = gVar2.a(3);
                gVar2.k.setLayoutParams(linearLayout$LayoutParams4);
                gVar2.k.setVerticalScrollBarEnabled(true);
                gVar2.i = new TextView(gVar2.c);
                gVar2.i.setLayoutParams(new LinearLayout$LayoutParams(-1, -2));
                gVar2.i.setTextColor(-65536);
                gVar2.k.addView(gVar2.i);
                gVar2.k.fullScroll(130);
                linearLayout.addView(gVar2.k);
                gVar2.g = linearLayout;
                gVar2.o.a(0);
                this.mIsInit = true;
                return true;
            }
            Log.e("DashboardManagerView", "get windowManager is fail", new Object[0]);
        }
        return false;
    }

    public static /* synthetic */ void lambda$addDashboard$1(DashboardManager dashboardManager, String str) {
        dashboardManager.addDashboardInternal(str);
    }

    public static /* synthetic */ void lambda$appendLog$5(DashboardManager dashboardManager, String str, String str2) {
        dashboardManager.appendLogInternal(str, str2);
    }

    public static /* synthetic */ void lambda$removeAllDashboard$3(DashboardManager dashboardManager) {
        dashboardManager.removeAllDashboardInternal();
    }

    public static /* synthetic */ void lambda$removeDashboard$2(DashboardManager dashboardManager, String str) {
        dashboardManager.removeDashboardInternal(str);
    }

    public static /* synthetic */ void lambda$setStatus$4(DashboardManager dashboardManager, String str, String str2) {
        dashboardManager.setStatusInternal(str, str2);
    }

    public static /* synthetic */ void lambda$showDashboard$0(DashboardManager dashboardManager, boolean z) {
        dashboardManager.showDashboardInternal(z);
    }

    private void removeAllDashboardInternal() {
        this.mDashboards.clear();
        this.mDashboardStatus.clear();
        this.mDashboardLogs.clear();
        g gVar = this.mDashboardManagerView;
        gVar.e.clear();
        gVar.l = null;
        TextView textView = gVar.h;
        if (textView != null) {
            textView.setText("");
        }
        TextView textView2 = gVar.i;
        if (textView2 != null) {
            textView2.setText("");
        }
    }

    private void removeDashboardInternal(String str) {
        if (this.mDashboards.contains(str)) {
            this.mDashboards.remove(str);
            this.mDashboardStatus.remove(str);
            this.mDashboardLogs.remove(str);
            g gVar = this.mDashboardManagerView;
            if (str.equals(gVar.l)) {
                int position = gVar.e.getPosition(gVar.l);
                if (position != gVar.e.getCount() - 1) {
                    int i = position + 1;
                    gVar.l = gVar.e.getItem(i);
                    gVar.o.a(position);
                    Spinner spinner = gVar.j;
                    if (spinner != null) {
                        spinner.setSelection(i);
                    }
                } else if (position > 0) {
                    int i2 = position - 1;
                    gVar.l = gVar.e.getItem(i2);
                    gVar.o.a(i2);
                    Spinner spinner2 = gVar.j;
                    if (spinner2 != null) {
                        spinner2.setSelection(i2);
                    }
                }
            }
            gVar.e.remove(str);
            if (gVar.e.getCount() == 0) {
                gVar.l = null;
            }
            gVar.a();
        }
    }

    private void setStatusInternal(String str, String str2) {
        if (this.mDashboards.contains(str)) {
            this.mDashboardStatus.put(str, str2);
            if (str.equals(this.mSelectedDashboardId)) {
                this.mDashboardManagerView.b(str2);
            }
        }
    }

    private void showDashboardInternal(boolean z) {
        if (!z || (checkPermission() && init())) {
            this.mDashboardManagerView.a(z);
        } else {
            LiteavLog.i(TAG, "init or check permission is fail");
        }
    }

    public int addDashboard(String str) {
        LiteavLog.i(TAG, "addDashboard dashboardId = ".concat(String.valueOf(str)));
        this.mUIHandler.post(b.a(this, str));
        return 0;
    }

    public int appendLog(String str, String str2) {
        this.mUIHandler.post(f.a(this, str, str2));
        return 0;
    }

    public int removeAllDashboard() {
        LiteavLog.i(TAG, "removeAllDashboard ");
        this.mUIHandler.post(d.a(this));
        return 0;
    }

    public int removeDashboard(String str) {
        LiteavLog.i(TAG, "removeDashboard dashboardId = ".concat(String.valueOf(str)));
        this.mUIHandler.post(c.a(this, str));
        return 0;
    }

    public int setStatus(String str, String str2) {
        this.mUIHandler.post(e.a(this, str, str2));
        return 0;
    }

    public int showDashboard(boolean z) {
        LiteavLog.i(TAG, "showDashBoard isShow = ".concat(String.valueOf(z)));
        this.mUIHandler.post(a.a(this, z));
        return 0;
    }
}
