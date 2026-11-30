package com.huawei.hms.activity;

import android.graphics.Rect;
import android.view.View;
import android.view.View$OnApplyWindowInsetsListener;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.huawei.hms.support.log.HMSLog;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BridgeActivity$a implements View$OnApplyWindowInsetsListener {
    final /* synthetic */ ViewGroup a;
    final /* synthetic */ BridgeActivity b;

    public BridgeActivity$a(BridgeActivity bridgeActivity, ViewGroup viewGroup) {
        this.b = bridgeActivity;
        this.a = viewGroup;
    }

    @Override // android.view.View$OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        try {
            Object objInvoke = Class.forName("com.huawei.android.view.WindowManagerEx$LayoutParamsEx").getMethod("getDisplaySideRegion", WindowInsets.class).invoke(null, windowInsets);
            if (objInvoke == null) {
                HMSLog.i("BridgeActivity", "sideRegion is null");
            } else {
                Rect rect = (Rect) Class.forName("com.huawei.android.view.DisplaySideRegionEx").getMethod("getSafeInsets", null).invoke(objInvoke, null);
                ViewGroup viewGroup = this.a;
                if (viewGroup != null) {
                    viewGroup.setPadding(rect.left, 0, rect.right, 0);
                }
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            HMSLog.e("BridgeActivity", "An exception occurred while reading: onApplyWindowInsets" + e.getMessage());
        }
        return view.onApplyWindowInsets(windowInsets);
    }
}
