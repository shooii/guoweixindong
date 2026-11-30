package cn.jpush.android.ad;

import android.view.View;
import android.view.View$OnAttachStateChangeListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import cn.jpush.android.helper.Logger;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$1 implements View$OnAttachStateChangeListener {
    final /* synthetic */ WebView a;

    public b$1(WebView webView) {
        this.a = webView;
    }

    @Override // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        WebSettings settings = this.a.getSettings();
        if (settings != null) {
            try {
                Method declaredMethod = settings.getClass().getDeclaredMethod("removeJavascriptInterface", String.class);
                if (declaredMethod != null) {
                    declaredMethod.invoke(this.a, "searchBoxJavaBridge_");
                    declaredMethod.invoke(this.a, "accessibility");
                    declaredMethod.invoke(this.a, "accessibilityTraversal");
                }
            } catch (Throwable th) {
                Logger.e("AndroidUtil", "removeJavascriptInterface failed, error:" + th);
            }
        }
    }

    @Override // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }
}
