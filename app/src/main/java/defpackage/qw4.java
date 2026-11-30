package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager$NameNotFoundException;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qw4 implements Iterable {
    public final ArrayList a = new ArrayList();
    public final Context b;

    public qw4(Context context) {
        this.b = context;
    }

    public static qw4 f(Context context) {
        return new qw4(context);
    }

    public qw4 a(Intent intent) {
        this.a.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public qw4 c(Activity activity) {
        Intent intentH = activity instanceof qw4$a ? ((qw4$a) activity).h() : null;
        if (intentH == null) {
            intentH = x33.a(activity);
        }
        if (intentH != null) {
            ComponentName component = intentH.getComponent();
            if (component == null) {
                component = intentH.resolveActivity(this.b.getPackageManager());
            }
            d(component);
            a(intentH);
        }
        return this;
    }

    public qw4 d(ComponentName componentName) {
        int size = this.a.size();
        try {
            Intent intentB = x33.b(this.b, componentName);
            while (intentB != null) {
                this.a.add(size, intentB);
                intentB = x33.b(this.b, intentB.getComponent());
            }
            return this;
        } catch (PackageManager$NameNotFoundException e) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    public void g() {
        h(null);
    }

    public void h(Bundle bundle) {
        if (this.a.isEmpty()) {
            uk5.a("No intents added to TaskStackBuilder; cannot startActivities");
            return;
        }
        Intent[] intentArr = (Intent[]) this.a.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (mk0.h(this.b, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.b.startActivity(intent);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.a.iterator();
    }
}
