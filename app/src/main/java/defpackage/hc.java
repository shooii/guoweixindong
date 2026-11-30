package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build$VERSION;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class hc {
    public static boolean a(View view, DragEvent dragEvent) {
        if (Build$VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && va5.A(view) != null) {
            Activity activityC = c(view);
            if (activityC == null) {
                Objects.toString(view);
                return false;
            }
            if (dragEvent.getAction() == 1) {
                return !(view instanceof TextView);
            }
            if (dragEvent.getAction() == 3) {
                return view instanceof TextView ? hc$a.a(dragEvent, (TextView) view, activityC) : hc$a.b(dragEvent, view, activityC);
            }
        }
        return false;
    }

    public static boolean b(TextView textView, int i) {
        if (Build$VERSION.SDK_INT >= 31 || va5.A(textView) == null || !(i == 16908322 || i == 16908337)) {
            return false;
        }
        ClipboardManager clipboardManager = (ClipboardManager) textView.getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            va5.T(textView, new fk0$a(primaryClip, 1).c(i != 16908322 ? 1 : 0).a());
        }
        return true;
    }

    public static Activity c(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
