package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.ag;
import defpackage.bg;
import defpackage.cg;
import defpackage.gh5.l;
import defpackage.oo;
import defpackage.tf;
import defpackage.uf;
import defpackage.vf;
import defpackage.wf;
import defpackage.xf;
import defpackage.yf;
import defpackage.zf;
import java.io.File;
import java.io.IOException;
import java.util.List;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.db.dao.AudioHistoryDao;
import net.bitdynamic.bitdynamicapp.model.AudioHistoryModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AudioHistoryActivity extends oo {
    public RecyclerView F;
    public LinearLayout G;
    public cg H;
    public AudioHistoryDao I;
    public MediaPlayer J;
    public Handler K;
    public int L = -1;
    public final Runnable M = new AudioHistoryActivity$a(this);

    public static /* synthetic */ void J0(AudioHistoryActivity audioHistoryActivity) {
        audioHistoryActivity.Z0();
    }

    public static /* synthetic */ void K0(AudioHistoryActivity audioHistoryActivity, View view) {
        audioHistoryActivity.e1(view);
    }

    public static /* synthetic */ void L0(AudioHistoryActivity audioHistoryActivity, List list) {
        audioHistoryActivity.c1(list);
    }

    public static /* synthetic */ void M0(AudioHistoryActivity audioHistoryActivity, int i, MediaPlayer mediaPlayer) {
        audioHistoryActivity.f1(i, mediaPlayer);
    }

    public static /* synthetic */ boolean N0(AudioHistoryActivity audioHistoryActivity, MediaPlayer mediaPlayer, int i, int i2) {
        return audioHistoryActivity.h1(mediaPlayer, i, i2);
    }

    public static /* synthetic */ gh5 O0(View view, gh5 gh5Var) {
        s92 s92VarF = gh5Var.f(gh5.l.c());
        view.setPadding(s92VarF.a, s92VarF.b, s92VarF.c, s92VarF.d);
        return gh5Var;
    }

    public static /* synthetic */ void P0(AudioHistoryActivity audioHistoryActivity) {
        audioHistoryActivity.d1();
    }

    public static /* synthetic */ void Q0(AudioHistoryActivity audioHistoryActivity, AudioHistoryModel audioHistoryModel) {
        audioHistoryActivity.b1(audioHistoryModel);
    }

    public static /* synthetic */ void R0(AudioHistoryActivity audioHistoryActivity, MediaPlayer mediaPlayer) {
        audioHistoryActivity.g1(mediaPlayer);
    }

    public static /* bridge */ /* synthetic */ cg S0(AudioHistoryActivity audioHistoryActivity) {
        return audioHistoryActivity.H;
    }

    public static /* bridge */ /* synthetic */ MediaPlayer T0(AudioHistoryActivity audioHistoryActivity) {
        return audioHistoryActivity.J;
    }

    public static /* bridge */ /* synthetic */ int U0(AudioHistoryActivity audioHistoryActivity) {
        return audioHistoryActivity.L;
    }

    public static /* bridge */ /* synthetic */ Handler V0(AudioHistoryActivity audioHistoryActivity) {
        return audioHistoryActivity.K;
    }

    public static /* bridge */ /* synthetic */ void W0(AudioHistoryActivity audioHistoryActivity, int i, AudioHistoryModel audioHistoryModel) {
        audioHistoryActivity.Y0(i, audioHistoryModel);
    }

    public static /* bridge */ /* synthetic */ void X0(AudioHistoryActivity audioHistoryActivity, int i, AudioHistoryModel audioHistoryModel) {
        audioHistoryActivity.j1(i, audioHistoryModel);
    }

    private void Z0() {
        new Thread(new tf(this)).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a1() {
        findViewById(R.id.S0).setOnClickListener(new wf(this));
        RecyclerView recyclerViewFindViewById = findViewById(R.id.A5);
        this.F = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(this));
        cg cgVar = new cg(this);
        this.H = cgVar;
        cgVar.I(new AudioHistoryActivity$b(this));
        this.F.setAdapter(this.H);
        this.G = (LinearLayout) findViewById(R.id.f4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void d1() {
        runOnUiThread(new vf(this, this.I.getAll()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void e1(View view) {
        finish();
    }

    private void i1() {
        this.K.removeCallbacks(this.M);
        MediaPlayer mediaPlayer = this.J;
        if (mediaPlayer != null) {
            try {
                if (mediaPlayer.isPlaying()) {
                    this.J.stop();
                }
                this.J.reset();
                this.J.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.J = null;
        }
        this.L = -1;
        this.H.K();
    }

    public final void Y0(int i, AudioHistoryModel audioHistoryModel) {
        if (this.L == i) {
            i1();
        }
        new Thread(new xf(this, audioHistoryModel)).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void b1(AudioHistoryModel audioHistoryModel) {
        File file = new File(getExternalCacheDir(), audioHistoryModel.getFileName());
        if (file.exists()) {
            file.delete();
        }
        this.I.delete(audioHistoryModel);
        runOnUiThread(new bg(this));
    }

    public final /* synthetic */ void c1(List list) {
        if (list == null || list.isEmpty()) {
            this.F.setVisibility(8);
            this.G.setVisibility(0);
        } else {
            this.G.setVisibility(8);
            this.F.setVisibility(0);
            this.H.E(list);
            this.H.l();
        }
    }

    public final /* synthetic */ void f1(int i, MediaPlayer mediaPlayer) {
        mediaPlayer.start();
        this.L = i;
        this.H.J(i, 0, mediaPlayer.getDuration() / 1000);
        this.K.post(this.M);
    }

    public final /* synthetic */ void g1(MediaPlayer mediaPlayer) {
        i1();
    }

    public final /* synthetic */ boolean h1(MediaPlayer mediaPlayer, int i, int i2) {
        Log.w("AABB", "MediaPlayer error: " + i + ", " + i2);
        i1();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j1(int i, AudioHistoryModel audioHistoryModel) {
        MediaPlayer mediaPlayer;
        MediaPlayer mediaPlayer2;
        if (this.L == i && (mediaPlayer2 = this.J) != null && mediaPlayer2.isPlaying()) {
            this.J.pause();
            this.K.removeCallbacks(this.M);
            return;
        }
        if (this.L == i && (mediaPlayer = this.J) != null) {
            mediaPlayer.start();
            this.K.post(this.M);
            return;
        }
        i1();
        File file = new File(getExternalCacheDir(), audioHistoryModel.getFileName());
        if (!file.exists()) {
            Log.w("AABB", "音频文件不存在: " + audioHistoryModel.getFileName());
            return;
        }
        try {
            MediaPlayer mediaPlayer3 = new MediaPlayer();
            this.J = mediaPlayer3;
            mediaPlayer3.setDataSource(file.getAbsolutePath());
            this.J.setOnPreparedListener(new yf(this, i));
            this.J.setOnCompletionListener(new zf(this));
            this.J.setOnErrorListener(new ag(this));
            this.J.prepareAsync();
        } catch (IOException e) {
            Log.w("AABB", "播放音频失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e61.a(this);
        setContentView(R.layout.h);
        va5.o0(findViewById(R.id.m5), new uf());
        this.K = new Handler(Looper.getMainLooper());
        a1();
        this.I = MyApplication.e.audioHistoryDao();
    }

    @Override // defpackage.oo
    public void onDestroy() {
        super.onDestroy();
        i1();
        Handler handler = this.K;
        if (handler != null) {
            handler.removeCallbacks(this.M);
        }
    }

    public void onResume() {
        super/*bt1*/.onResume();
        Z0();
    }
}
