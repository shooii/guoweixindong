package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LevelListDrawable;
import android.os.Bundle;
import android.text.Html;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.TextView;
import com.bumptech.glide.a;
import defpackage.g85;
import defpackage.gh5.l;
import defpackage.gx2;
import defpackage.hx2;
import defpackage.ix2;
import defpackage.oo;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.model.MessageInfoModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MessageDetailActivity extends oo {
    public static /* synthetic */ Drawable J0(MessageDetailActivity messageDetailActivity, TextView textView, String str) {
        return messageDetailActivity.O0(textView, str);
    }

    public static /* synthetic */ gh5 K0(View view, gh5 gh5Var) {
        s92 s92VarF = gh5Var.f(gh5.l.c());
        view.setPadding(s92VarF.a, s92VarF.b, s92VarF.c, s92VarF.d);
        return gh5Var;
    }

    public static /* synthetic */ void L0(MessageDetailActivity messageDetailActivity, View view) {
        messageDetailActivity.N0(view);
    }

    public static /* bridge */ /* synthetic */ void M0(MessageDetailActivity messageDetailActivity, String str) {
        messageDetailActivity.Q0(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void N0(View view) {
        finish();
    }

    public final /* synthetic */ Drawable O0(TextView textView, String str) {
        LevelListDrawable levelListDrawable = new LevelListDrawable();
        a.v(textView.getContext()).s(str).v0(new MessageDetailActivity$a(this, textView, levelListDrawable));
        return levelListDrawable;
    }

    public final void P0(Spannable spannable) {
        for (ImageSpan imageSpan : (ImageSpan[]) spannable.getSpans(0, spannable.length(), ImageSpan.class)) {
            int spanStart = spannable.getSpanStart(imageSpan);
            int spanEnd = spannable.getSpanEnd(imageSpan);
            String source = imageSpan.getSource();
            spannable.removeSpan(imageSpan);
            spannable.setSpan(new MessageDetailActivity$b(this, source), spanStart, spanEnd, 33);
            spannable.setSpan(imageSpan, spanStart, spanEnd, 33);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q0(String str) {
        try {
            Intent intent = new Intent((Context) this, (Class<?>) ImagePreviewActivity.class);
            intent.putExtra("image_url", str);
            startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e61.a(this);
        setContentView(R.layout.F);
        va5.o0(findViewById(R.id.m5), new gx2());
        findViewById(R.id.S0).setOnClickListener(new hx2(this));
        MessageInfoModel messageInfoModel = (MessageInfoModel) getIntent().getSerializableExtra("message");
        TextView textView = (TextView) findViewById(R.id.a9);
        TextView textView2 = (TextView) findViewById(R.id.X8);
        TextView textView3 = (TextView) findViewById(R.id.K6);
        if (messageInfoModel != null) {
            messageInfoModel.toString();
            textView.setText(messageInfoModel.getTitle());
            textView2.setText(g85.v(messageInfoModel.getCreateTime()));
            Spannable spannable = (Spannable) Html.fromHtml(messageInfoModel.getContent(), 0, new ix2(this, textView3), null);
            P0(spannable);
            textView3.setText(spannable);
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
            textView3.setHighlightColor(0);
        }
    }
}
