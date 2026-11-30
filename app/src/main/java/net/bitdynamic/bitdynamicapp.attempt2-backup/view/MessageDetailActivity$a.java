package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LevelListDrawable;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MessageDetailActivity$a extends sm0 {
    public final /* synthetic */ TextView d;
    public final /* synthetic */ LevelListDrawable e;
    public final /* synthetic */ MessageDetailActivity f;

    public MessageDetailActivity$a(MessageDetailActivity messageDetailActivity, TextView textView, LevelListDrawable levelListDrawable) {
        this.f = messageDetailActivity;
        this.d = textView;
        this.e = levelListDrawable;
    }

    public /* bridge */ /* synthetic */ void b(Object obj, b35 b35Var) {
        h((Drawable) obj, b35Var);
    }

    public void h(Drawable drawable, b35 b35Var) {
        int width = this.d.getWidth();
        int intrinsicHeight = (drawable.getIntrinsicHeight() * width) / drawable.getIntrinsicWidth();
        drawable.setBounds(0, 0, width, intrinsicHeight);
        this.e.addLevel(1, 1, drawable);
        this.e.setBounds(0, 0, width, intrinsicHeight);
        this.e.setLevel(1);
        this.d.invalidate();
        TextView textView = this.d;
        textView.setText(textView.getText());
    }

    public void d(Drawable drawable) {
    }
}
