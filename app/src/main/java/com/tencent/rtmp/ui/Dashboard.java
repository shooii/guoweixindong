package com.tencent.rtmp.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.FrameLayout$LayoutParams;
import android.widget.LinearLayout;
import android.widget.LinearLayout$LayoutParams;
import android.widget.ScrollView;
import android.widget.TextView;
import com.amap.api.services.core.AMapException;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Dashboard extends LinearLayout {
    private final StringBuilder a;
    private final SimpleDateFormat b;
    private TextView c;
    private TextView d;
    private ScrollView e;
    private int f;
    private boolean g;

    public Dashboard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new StringBuilder();
        this.b = new SimpleDateFormat("HH:mm:ss.SSS", Locale.ENGLISH);
        this.f = AMapException.CODE_AMAP_ROUTE_OUT_OF_SERVICE;
        this.g = false;
        setOrientation(1);
        setVisibility(8);
    }

    private void a() {
        if (this.c != null) {
            return;
        }
        this.c = new TextView(getContext());
        this.d = new TextView(getContext());
        this.e = new ScrollView(getContext());
        this.c.setLayoutParams(new LinearLayout$LayoutParams(-1, -2));
        this.c.setTextColor(-49023);
        this.c.setTypeface(Typeface.MONOSPACE);
        LinearLayout$LayoutParams linearLayout$LayoutParams = new LinearLayout$LayoutParams(-1, -1);
        this.e.setPadding(0, 10, 0, 0);
        this.e.setLayoutParams(linearLayout$LayoutParams);
        this.e.setVerticalScrollBarEnabled(true);
        this.e.setScrollbarFadingEnabled(true);
        this.d.setLayoutParams(new FrameLayout$LayoutParams(-1, -1));
        this.d.setTextColor(-49023);
        this.e.addView(this.d);
        addView(this.c);
        addView(this.e);
        if (this.a.length() <= 0) {
            this.a.append("liteav sdk version:\n");
        }
        this.d.setText(this.a.toString());
    }

    public void setEventTextSize(float f) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setTextSize(f);
        }
    }

    public void setMessageMaxLength(int i) {
        this.f = i;
    }

    public void setShowLevel(int i) {
        if (i == 0) {
            TextView textView = this.c;
            if (textView != null) {
                textView.setVisibility(4);
            }
            ScrollView scrollView = this.e;
            if (scrollView != null) {
                scrollView.setVisibility(4);
            }
            setVisibility(4);
            return;
        }
        if (i != 1) {
            a();
            this.c.setVisibility(0);
            this.e.setVisibility(0);
            setVisibility(0);
            return;
        }
        a();
        this.c.setVisibility(0);
        this.e.setVisibility(4);
        setVisibility(0);
    }

    public void setStatusText(CharSequence charSequence) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setStatusTextSize(float f) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextSize(f);
        }
    }

    public Dashboard(Context context) {
        this(context, null);
    }
}
