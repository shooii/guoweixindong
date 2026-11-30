package defpackage;

import android.view.InflateException;
import android.view.MenuItem;
import android.view.MenuItem$OnMenuItemClickListener;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ur4$a implements MenuItem$OnMenuItemClickListener {
    public static final Class[] c = {MenuItem.class};
    public Object a;
    public Method b;

    public ur4$a(Object obj, String str) {
        this.a = obj;
        Class<?> cls = obj.getClass();
        try {
            this.b = cls.getMethod(str, c);
        } catch (Exception e) {
            InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
            inflateException.initCause(e);
            throw inflateException;
        }
    }

    @Override // android.view.MenuItem$OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        try {
            Class<?> returnType = this.b.getReturnType();
            Class<?> cls = Boolean.TYPE;
            Method method = this.b;
            if (returnType == cls) {
                return ((Boolean) method.invoke(this.a, menuItem)).booleanValue();
            }
            method.invoke(this.a, menuItem);
            return true;
        } catch (Exception e) {
            t42.a(e);
            return false;
        }
    }
}
