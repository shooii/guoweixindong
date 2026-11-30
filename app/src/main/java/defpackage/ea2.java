package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import com.journeyapps.barcodescanner.CaptureActivity;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ea2 {
    public static final Collection h = g("UPC_A", "UPC_E", "EAN_8", "EAN_13", "RSS_14");
    public static final Collection i = g("UPC_A", "UPC_E", "EAN_8", "EAN_13", "RSS_14", "CODE_39", "CODE_93", "CODE_128", "ITF", "RSS_14", "RSS_EXPANDED");
    public static final Collection j = null;
    public final Activity a;
    public Fragment b;
    public ws1 c;
    public Collection e;
    public Class f;
    public final Map d = new HashMap(3);
    public int g = 49374;

    public ea2(Activity activity) {
        this.a = activity;
    }

    public static List g(String... strArr) {
        return Collections.unmodifiableList(Arrays.asList(strArr));
    }

    public final ea2 a(String str, Object obj) {
        this.d.put(str, obj);
        return this;
    }

    public final void b(Intent intent) {
        for (Map$Entry map$Entry : this.d.entrySet()) {
            String str = (String) map$Entry.getKey();
            Object value = map$Entry.getValue();
            if (value instanceof Integer) {
                intent.putExtra(str, (Integer) value);
            } else if (value instanceof Long) {
                intent.putExtra(str, (Long) value);
            } else if (value instanceof Boolean) {
                intent.putExtra(str, (Boolean) value);
            } else if (value instanceof Double) {
                intent.putExtra(str, (Double) value);
            } else if (value instanceof Float) {
                intent.putExtra(str, (Float) value);
            } else if (value instanceof Bundle) {
                intent.putExtra(str, (Bundle) value);
            } else if (value instanceof int[]) {
                intent.putExtra(str, (int[]) value);
            } else if (value instanceof long[]) {
                intent.putExtra(str, (long[]) value);
            } else if (value instanceof boolean[]) {
                intent.putExtra(str, (boolean[]) value);
            } else if (value instanceof double[]) {
                intent.putExtra(str, (double[]) value);
            } else if (value instanceof float[]) {
                intent.putExtra(str, (float[]) value);
            } else if (value instanceof String[]) {
                intent.putExtra(str, (String[]) value);
            } else {
                intent.putExtra(str, value.toString());
            }
        }
    }

    public Intent c() {
        Intent intent = new Intent(this.a, (Class<?>) d());
        intent.setAction("com.google.zxing.client.android.SCAN");
        if (this.e != null) {
            StringBuilder sb = new StringBuilder();
            for (String str : this.e) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(str);
            }
            intent.putExtra("SCAN_FORMATS", sb.toString());
        }
        intent.addFlags(67108864);
        intent.addFlags(524288);
        b(intent);
        return intent;
    }

    public Class d() {
        Class cls = this.f;
        if (cls != null) {
            return cls;
        }
        Class clsE = e();
        this.f = clsE;
        return clsE;
    }

    public Class e() {
        return CaptureActivity.class;
    }

    public final void f() {
        j(c(), this.g);
    }

    public ea2 h(Class cls) {
        this.f = cls;
        return this;
    }

    public ea2 i(boolean z) {
        a("SCAN_ORIENTATION_LOCKED", Boolean.valueOf(z));
        return this;
    }

    public void j(Intent intent, int i2) {
        Fragment fragment = this.b;
        if (fragment != null) {
            fragment.startActivityForResult(intent, i2);
            return;
        }
        ws1 ws1Var = this.c;
        if (ws1Var != null) {
            ws1Var.startActivityForResult(intent, i2);
        } else {
            this.a.startActivityForResult(intent, i2);
        }
    }
}
