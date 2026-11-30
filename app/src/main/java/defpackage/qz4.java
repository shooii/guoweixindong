package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.content.res.Resources$Theme;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qz4 extends ContextWrapper {
    public static final Object c = new Object();
    public static ArrayList d;
    public final Resources a;
    public final Resources$Theme b;

    public qz4(Context context) {
        super(context);
        if (!r85.c()) {
            this.a = new sz4(this, context.getResources());
            this.b = null;
            return;
        }
        r85 r85Var = new r85(this, context.getResources());
        this.a = r85Var;
        Resources$Theme resources$ThemeNewTheme = r85Var.newTheme();
        this.b = resources$ThemeNewTheme;
        resources$ThemeNewTheme.setTo(context.getTheme());
    }

    public static boolean a(Context context) {
        if ((context instanceof qz4) || (context.getResources() instanceof sz4) || (context.getResources() instanceof r85)) {
            return false;
        }
        return r85.c();
    }

    public static Context b(Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (c) {
            try {
                ArrayList arrayList = d;
                if (arrayList == null) {
                    d = new ArrayList();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference weakReference = (WeakReference) d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            d.remove(size);
                        }
                    }
                    for (int size2 = d.size() - 1; size2 >= 0; size2--) {
                        WeakReference weakReference2 = (WeakReference) d.get(size2);
                        qz4 qz4Var = weakReference2 != null ? (qz4) weakReference2.get() : null;
                        if (qz4Var != null && qz4Var.getBaseContext() == context) {
                            return qz4Var;
                        }
                    }
                }
                qz4 qz4Var2 = new qz4(context);
                d.add(new WeakReference(qz4Var2));
                return qz4Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources$Theme getTheme() {
        Resources$Theme resources$Theme = this.b;
        return resources$Theme == null ? super.getTheme() : resources$Theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        Resources$Theme resources$Theme = this.b;
        if (resources$Theme == null) {
            super.setTheme(i);
        } else {
            resources$Theme.applyStyle(i, true);
        }
    }
}
