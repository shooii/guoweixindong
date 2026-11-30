package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import defpackage.af4;
import defpackage.bf4;
import defpackage.cf4;
import defpackage.df4;
import defpackage.oo;
import defpackage.ze4;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ServerSupportActivity extends oo {
    public TextView F;
    public TextView G;
    public ImageView H;
    public ImageView I;
    public ImageView J;

    public static /* synthetic */ void J0(ServerSupportActivity serverSupportActivity, View view) {
        serverSupportActivity.T0(view);
    }

    public static /* synthetic */ void K0(ServerSupportActivity serverSupportActivity, View view) {
        serverSupportActivity.U0(view);
    }

    public static /* synthetic */ void L0(ServerSupportActivity serverSupportActivity, View view) {
        serverSupportActivity.R0(view);
    }

    public static /* synthetic */ void M0(ServerSupportActivity serverSupportActivity, View view) {
        serverSupportActivity.Q0(view);
    }

    public static /* synthetic */ void N0(ServerSupportActivity serverSupportActivity, View view) {
        serverSupportActivity.S0(view);
    }

    private void P0() {
        this.H = (ImageView) findViewById(R.id.S0);
        this.I = (ImageView) findViewById(R.id.j1);
        this.J = (ImageView) findViewById(R.id.k1);
        this.F = (TextView) findViewById(R.id.M8);
        this.G = (TextView) findViewById(R.id.o9);
        this.H.setOnClickListener(new ze4(this));
        this.I.setOnClickListener(new af4(this));
        this.J.setOnClickListener(new bf4(this));
        this.F.setOnClickListener(new cf4(this));
        this.G.setOnClickListener(new df4(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void Q0(View view) {
        finish();
    }

    private /* synthetic */ void R0(View view) {
        O0(this.F.getText().toString());
    }

    private /* synthetic */ void S0(View view) {
        O0(this.G.getText().toString());
    }

    private /* synthetic */ void T0(View view) {
        V0(this.F.getText().toString());
    }

    private /* synthetic */ void U0(View view) {
        V0(this.G.getText().toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O0(String str) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Copied Text", str));
        Toast.makeText((Context) this, (CharSequence) getString(R.string.u), 0).show();
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList.Itr.checkForComodification(Unknown Source)
    	at java.base/java.util.ArrayList.Itr.next(Unknown Source)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    /* JADX WARN: Multi-variable type inference failed */
    public final void V0(String str) {
        Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("mailto:").buildUpon().appendQueryParameter("to", TextUtils.join(",", new String[]{str})).appendQueryParameter("subject", "").appendQueryParameter("body", "").build());
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(Intent.createChooser(intent, "Email"));
        } else {
            Toast.makeText((Context) this, (CharSequence) getString(R.string.U), 0).show();
        }
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.O);
        P0();
    }
}
