package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.ExoPlayer.b;
import androidx.media3.ui.PlayerView;
import com.bumptech.glide.a;
import defpackage.a72;
import defpackage.b72;
import defpackage.c72;
import defpackage.d72;
import defpackage.e72;
import defpackage.f72;
import defpackage.g72;
import defpackage.gh5$l;
import defpackage.sg4;
import java.io.File;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import okio.Segment;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ImagePreviewActivity extends db {
    public ExoPlayer D;
    public ImageView E;
    public ImageView F;
    public SeekBar G;
    public TextView H;
    public boolean I = false;
    public final Handler J = new Handler(Looper.getMainLooper());
    public final Runnable K = new ImagePreviewActivity$c(this);

    public static /* synthetic */ void A0(ImagePreviewActivity imagePreviewActivity, View view) {
        imagePreviewActivity.N0(view);
    }

    public static /* synthetic */ void B0(ImagePreviewActivity imagePreviewActivity, View view) {
        imagePreviewActivity.R0(view);
    }

    public static /* bridge */ /* synthetic */ Handler C0(ImagePreviewActivity imagePreviewActivity) {
        return imagePreviewActivity.J;
    }

    public static /* bridge */ /* synthetic */ boolean D0(ImagePreviewActivity imagePreviewActivity) {
        return imagePreviewActivity.I;
    }

    public static /* bridge */ /* synthetic */ ImageView E0(ImagePreviewActivity imagePreviewActivity) {
        return imagePreviewActivity.F;
    }

    public static /* bridge */ /* synthetic */ ExoPlayer F0(ImagePreviewActivity imagePreviewActivity) {
        return imagePreviewActivity.D;
    }

    public static /* bridge */ /* synthetic */ SeekBar G0(ImagePreviewActivity imagePreviewActivity) {
        return imagePreviewActivity.G;
    }

    public static /* bridge */ /* synthetic */ TextView H0(ImagePreviewActivity imagePreviewActivity) {
        return imagePreviewActivity.H;
    }

    public static /* bridge */ /* synthetic */ void I0(ImagePreviewActivity imagePreviewActivity, boolean z) {
        imagePreviewActivity.I = z;
    }

    public static /* bridge */ /* synthetic */ String J0(ImagePreviewActivity imagePreviewActivity, long j) {
        return imagePreviewActivity.L0(j);
    }

    private void K0() {
        ExoPlayer exoPlayer = this.D;
        if (exoPlayer != null) {
            boolean zIsPlaying = exoPlayer.isPlaying();
            ImageView imageView = this.E;
            if (zIsPlaying) {
                imageView.setVisibility(0);
                this.D.pause();
            } else {
                imageView.setVisibility(8);
                this.D.play();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void N0(View view) {
        finish();
    }

    private /* synthetic */ void P0(View view) {
        K0();
    }

    public static /* synthetic */ void v0(ImagePreviewActivity imagePreviewActivity, View view) {
        imagePreviewActivity.P0(view);
    }

    public static /* synthetic */ void w0(ImagePreviewActivity imagePreviewActivity, String str, View view) {
        imagePreviewActivity.M0(str, view);
    }

    public static /* synthetic */ boolean x0(ImagePreviewActivity imagePreviewActivity, String str, View view) {
        return imagePreviewActivity.Q0(str, view);
    }

    public static /* synthetic */ void y0(ImagePreviewActivity imagePreviewActivity, View view) {
        imagePreviewActivity.O0(view);
    }

    public static /* synthetic */ gh5 z0(View view, gh5 gh5Var) {
        s92 s92VarF = gh5Var.f(gh5$l.c());
        view.setPadding(s92VarF.a, s92VarF.b, s92VarF.c, s92VarF.d);
        return gh5Var;
    }

    public final String L0(long j) {
        long j2 = j / 1000;
        return String.format("%02d:%02d", Long.valueOf(j2 / 60), Long.valueOf(j2 % 60));
    }

    public final /* synthetic */ void M0(String str, View view) {
        S0(str);
    }

    public final /* synthetic */ void O0(View view) {
        K0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ boolean Q0(String str, View view) {
        new sg4().a(this, str);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void R0(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S0(String str) {
        File file = new File(str);
        if (file.exists()) {
            Uri uriH = FileProvider.h(this, getPackageName() + ".fileprovider", file);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("video/*");
            intent.putExtra("android.intent.extra.STREAM", uriH);
            intent.addFlags(1);
            startActivity(Intent.createChooser(intent, "share video"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super/*bt1*/.onCreate(bundle);
        getWindow().setFlags(Segment.SHARE_MINIMUM, Segment.SHARE_MINIMUM);
        e61.a(this);
        setContentView(R.layout.y);
        va5.o0(findViewById(R.id.m5), new a72());
        String stringExtra = getIntent().getStringExtra("image_url");
        if (getIntent().getIntExtra("view_type", 0) != 1) {
            ImageView imageView = (ImageView) findViewById(R.id.K1);
            imageView.setVisibility(0);
            a.u(this).s(stringExtra).y0(imageView);
            imageView.setOnLongClickListener(new f72(this, stringExtra));
            imageView.setOnClickListener(new g72(this));
            return;
        }
        boolean booleanExtra = getIntent().getBooleanExtra("share", false);
        ImageView imageView2 = (ImageView) findViewById(R.id.X1);
        imageView2.setVisibility(booleanExtra ? 0 : 8);
        imageView2.setOnClickListener(new b72(this, stringExtra));
        ((FrameLayout) findViewById(R.id.G)).setVisibility(0);
        findViewById(R.id.a1).setOnClickListener(new c72(this));
        this.F = (ImageView) findViewById(R.id.c1);
        a.u(this).s(stringExtra).i(1000000L).y0(this.F);
        ImageView imageView3 = (ImageView) findViewById(R.id.I1);
        this.E = imageView3;
        imageView3.setOnClickListener(new d72(this));
        PlayerView playerViewFindViewById = findViewById(R.id.v5);
        playerViewFindViewById.setOnClickListener(new e72(this));
        this.G = (SeekBar) findViewById(R.id.V5);
        this.H = (TextView) findViewById(R.id.X8);
        ExoPlayer exoPlayerE = new ExoPlayer.b(this).e();
        this.D = exoPlayerE;
        playerViewFindViewById.setPlayer(exoPlayerE);
        if (!TextUtils.isEmpty(stringExtra)) {
            if (stringExtra.startsWith("http")) {
                this.D.l(new wy3$b(new qt0$b().c(true)).b(eu2.b(stringExtra)));
            } else {
                this.D.l(new wy3$b(new vs0$a(this)).b(eu2.a(Uri.fromFile(new File(stringExtra)))));
            }
            playerViewFindViewById.setUseController(false);
            this.D.j(true);
            this.D.prepare();
            this.D.play();
        }
        this.J.post(this.K);
        this.D.C(new ImagePreviewActivity$a(this));
        this.G.setOnSeekBarChangeListener(new ImagePreviewActivity$b(this));
    }

    public void onDestroy() {
        super.onDestroy();
        this.J.removeCallbacks(this.K);
        ExoPlayer exoPlayer = this.D;
        if (exoPlayer != null) {
            exoPlayer.release();
        }
    }
}
