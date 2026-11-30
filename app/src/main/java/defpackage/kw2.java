package defpackage;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.w;
import java.io.File;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;
import net.bitdynamic.bitdynamicapp.R$color;
import net.bitdynamic.bitdynamicapp.R$drawable;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.R$mipmap;
import net.bitdynamic.bitdynamicapp.component.AudioWaveProgressBar;
import net.bitdynamic.bitdynamicapp.model.AiMeetingModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class kw2 extends ws1 {
    public LinearLayout f0;
    public ImageView g0;
    public TextView h0;
    public TextView i0;
    public AudioWaveProgressBar j0;
    public boolean k0 = false;
    public AiMeetingModel l0;
    public Timer m0;
    public TimerTask n0;
    public MediaPlayer o0;

    public static /* synthetic */ void O1(kw2 kw2Var, MediaPlayer mediaPlayer) {
        kw2Var.a2(mediaPlayer);
    }

    public static /* synthetic */ void P1(kw2 kw2Var, MediaPlayer mediaPlayer) {
        kw2Var.b2(mediaPlayer);
    }

    public static /* synthetic */ void Q1(kw2 kw2Var, View view) {
        kw2Var.Y1(view);
    }

    public static /* synthetic */ void R1(kw2 kw2Var, AiMeetingModel aiMeetingModel) {
        kw2Var.Z1(aiMeetingModel);
    }

    public static /* bridge */ /* synthetic */ MediaPlayer S1(kw2 kw2Var) {
        return kw2Var.o0;
    }

    public static /* bridge */ /* synthetic */ AudioWaveProgressBar T1(kw2 kw2Var) {
        return kw2Var.j0;
    }

    public static /* bridge */ /* synthetic */ TextView U1(kw2 kw2Var) {
        return kw2Var.h0;
    }

    private void V1() {
        if (!this.k0) {
            W1();
            f2();
            return;
        }
        this.f0.setBackgroundResource(R$drawable.j);
        this.g0.setImageResource(R$mipmap.m);
        this.h0.setTextColor(mk0.b(v(), R$color.p));
        AiMeetingModel aiMeetingModel = this.l0;
        if (aiMeetingModel != null) {
            d2(aiMeetingModel.getFileName());
        }
    }

    private void W1() {
        this.h0.setTextColor(mk0.b(v(), R$color.k));
        this.f0.setBackgroundResource(R$drawable.n);
        this.g0.setImageResource(R$mipmap.j0);
        this.j0.setProgress(0.0f);
        AiMeetingModel aiMeetingModel = this.l0;
        if (aiMeetingModel != null) {
            this.h0.setText(g85.i(aiMeetingModel.getDuration()));
        }
    }

    private void X1(View view) {
        this.f0 = (LinearLayout) view.findViewById(R$id.O2);
        this.g0 = (ImageView) view.findViewById(R$id.J1);
        this.h0 = (TextView) view.findViewById(R$id.o8);
        this.j0 = (AudioWaveProgressBar) view.findViewById(R$id.y5);
        this.i0 = (TextView) view.findViewById(R$id.b8);
        AiMeetingModel aiMeetingModel = this.l0;
        if (aiMeetingModel != null && aiMeetingModel.getContent() != null) {
            this.i0.setText(this.l0.getContent());
        }
        V1();
        this.g0.setOnClickListener(new iw2(this));
    }

    private /* synthetic */ void Y1(View view) {
        this.k0 = !this.k0;
        V1();
    }

    private void d2(String str) {
        File file = new File(m().getExternalCacheDir(), str);
        if (!file.exists()) {
            file.getAbsolutePath();
            return;
        }
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.o0 = mediaPlayer;
            mediaPlayer.setDataSource(file.getAbsolutePath());
            this.o0.prepareAsync();
            this.o0.setOnPreparedListener(new gw2(this));
            this.o0.setOnCompletionListener(new hw2(this));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void e2() {
        int duration = this.o0.getDuration();
        this.m0 = new Timer();
        kw2$a kw2_a = new kw2$a(this, duration);
        this.n0 = kw2_a;
        this.m0.schedule(kw2_a, 0L, duration / 100);
    }

    private void f2() {
        g2();
        MediaPlayer mediaPlayer = this.o0;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            return;
        }
        this.o0.stop();
        this.o0.release();
        this.o0 = null;
    }

    private void g2() {
        try {
            TimerTask timerTask = this.n0;
            if (timerTask != null) {
                timerTask.cancel();
                this.n0 = null;
            }
            Timer timer = this.m0;
            if (timer != null) {
                timer.cancel();
                this.m0 = null;
            }
        } catch (Exception e) {
            e.toString();
        }
    }

    public void O0() {
        super.O0();
        V1();
    }

    public void S0(View view, Bundle bundle) {
        super.S0(view, bundle);
        c2();
    }

    public final /* synthetic */ void Z1(AiMeetingModel aiMeetingModel) {
        this.l0 = aiMeetingModel;
        if (aiMeetingModel == null || aiMeetingModel.getContent() == null) {
            return;
        }
        this.i0.setText(this.l0.getContent());
    }

    public final /* synthetic */ void a2(MediaPlayer mediaPlayer) {
        mediaPlayer.start();
        e2();
    }

    public final /* synthetic */ void b2(MediaPlayer mediaPlayer) {
        f2();
        this.k0 = false;
        W1();
    }

    public final void c2() {
        ((xg4) new w(v1()).b(xg4.class)).a().h(Z(), new fw2(this));
    }

    public View x0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R$layout.w0, viewGroup, false);
        X1(viewInflate);
        return viewInflate;
    }

    public void y0() {
        super.y0();
        if (this.k0) {
            f2();
        }
    }
}
