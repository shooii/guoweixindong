package defpackage;

import android.graphics.drawable.Drawable;
import android.text.Html$ImageGetter;
import android.widget.TextView;
import net.bitdynamic.bitdynamicapp.view.MessageDetailActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class ix2 implements Html$ImageGetter {
    public final /* synthetic */ MessageDetailActivity a;
    public final /* synthetic */ TextView b;

    public /* synthetic */ ix2(MessageDetailActivity messageDetailActivity, TextView textView) {
        this.a = messageDetailActivity;
        this.b = textView;
    }

    @Override // android.text.Html$ImageGetter
    public final Drawable getDrawable(String str) {
        return MessageDetailActivity.J0(this.a, this.b, str);
    }
}
