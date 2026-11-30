package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.View$OnClickListener;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class sc$a implements View$OnClickListener {
    public final View a;
    public final String b;
    public Method c;
    public Context d;

    public sc$a(View view, String str) {
        this.a = view;
        this.b = str;
    }

    public final void a(Context context) {
        String str;
        Method method;
        while (context != null) {
            try {
                if (!context.isRestricted() && (method = context.getClass().getMethod(this.b, View.class)) != null) {
                    this.c = method;
                    this.d = context;
                    return;
                }
            } catch (NoSuchMethodException unused) {
            }
            context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
        }
        int id = this.a.getId();
        if (id == -1) {
            str = "";
        } else {
            str = " with id '" + this.a.getContext().getResources().getResourceEntryName(id) + "'";
        }
        wf0.a("Could not find method ", this.b, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ", this.a.getClass(), str);
    }

    @Override // android.view.View$OnClickListener
    public void onClick(View view) {
        if (this.c == null) {
            a(this.a.getContext());
        }
        try {
            this.c.invoke(this.d, view);
        } catch (IllegalAccessException e) {
            wk0.a("Could not execute non-public method for android:onClick", e);
        } catch (InvocationTargetException e2) {
            wk0.a("Could not execute method for android:onClick", e2);
        }
    }
}
