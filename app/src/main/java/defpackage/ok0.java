package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.Resources$Theme;
import android.view.LayoutInflater;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ok0 extends ContextWrapper {
    public static Configuration f;
    public int a;
    public Resources$Theme b;
    public LayoutInflater c;
    public Configuration d;
    public Resources e;

    public ok0(Context context, int i) {
        super(context);
        this.a = i;
    }

    public static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        Configuration configuration2 = f;
        if (configuration2 == null) {
            configuration2 = new Configuration();
            configuration2.fontScale = BitmapDescriptorFactory.HUE_RED;
            f = configuration2;
        }
        return configuration.equals(configuration2);
    }

    public void a(Configuration configuration) {
        if (this.e != null) {
            uk5.a("getResources() or getAssets() has already been called");
        } else if (this.d == null) {
            this.d = new Configuration(configuration);
        } else {
            uk5.a("Override configuration has already been set");
        }
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final Resources b() {
        Resources resources = this.e;
        if (resources != null) {
            return resources;
        }
        Configuration configuration = this.d;
        if (configuration == null || e(configuration)) {
            Resources resources2 = super.getResources();
            this.e = resources2;
            return resources2;
        }
        Resources resources3 = ok0$a.a(this, this.d).getResources();
        this.e = resources3;
        return resources3;
    }

    public int c() {
        return this.a;
    }

    public final void d() {
        boolean z = this.b == null;
        if (z) {
            this.b = getResources().newTheme();
            Resources$Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.b.setTo(theme);
            }
        }
        f(this.b, this.a, z);
    }

    public void f(Resources$Theme resources$Theme, int i, boolean z) {
        resources$Theme.applyStyle(i, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        LayoutInflater layoutInflater = this.c;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        LayoutInflater layoutInflaterCloneInContext = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        this.c = layoutInflaterCloneInContext;
        return layoutInflaterCloneInContext;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources$Theme getTheme() {
        Resources$Theme resources$Theme = this.b;
        if (resources$Theme != null) {
            return resources$Theme;
        }
        if (this.a == 0) {
            this.a = n24.c;
        }
        d();
        return this.b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.a != i) {
            this.a = i;
            d();
        }
    }

    public ok0(Context context, Resources$Theme resources$Theme) {
        super(context);
        this.b = resources$Theme;
    }
}
