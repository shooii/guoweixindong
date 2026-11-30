package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.media.AudioRecord;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.microsoft.cognitiveservices.speech.audio.PushAudioInputStream;
import defpackage.a7;
import defpackage.ar3;
import defpackage.b7;
import defpackage.c7;
import defpackage.cl4;
import defpackage.d7;
import defpackage.gj2;
import defpackage.i7;
import defpackage.jx2;
import defpackage.l91;
import defpackage.mp4;
import defpackage.oo;
import defpackage.p91;
import defpackage.rz2;
import defpackage.x6;
import defpackage.xg4;
import defpackage.y6;
import defpackage.z6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.mipmap;
import net.bitdynamic.bitdynamicapp.R.string;
import net.bitdynamic.bitdynamicapp.component.SoundWaveView;
import net.bitdynamic.bitdynamicapp.db.dao.AiMeetingDao;
import net.bitdynamic.bitdynamicapp.model.AiMeetingModel;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiMeetingListActivity extends oo {
    public ImageView F;
    public ImageView G;
    public LinearLayout H;
    public LinearLayout I;
    public TextView J;
    public TextView K;
    public TextView L;
    public TextView M;
    public TextView N;
    public SoundWaveView O;
    public RecyclerView P;
    public i7 Q;
    public Timer V;
    public TimerTask W;
    public AiMeetingDao Y;
    public float Z;
    public AudioRecord g0;
    public PushAudioInputStream k0;
    public rz2 l0;
    public List R = new ArrayList();
    public boolean S = false;
    public boolean T = false;
    public boolean U = false;
    public int X = 0;
    public int c0 = 0;
    public List d0 = new ArrayList();
    public int e0 = 20;
    public boolean f0 = false;
    public int h0 = 16000;
    public int i0 = 16;
    public int j0 = 2;

    public static /* synthetic */ void J0(AiMeetingListActivity aiMeetingListActivity, View view) {
        aiMeetingListActivity.c1(view);
    }

    public static /* synthetic */ void L0(AiMeetingListActivity aiMeetingListActivity, View view) {
        aiMeetingListActivity.a1(view);
    }

    public static /* synthetic */ void M0(AiMeetingListActivity aiMeetingListActivity) {
        aiMeetingListActivity.Y0();
    }

    public static /* synthetic */ void N0(AiMeetingListActivity aiMeetingListActivity, List list) {
        aiMeetingListActivity.X0(list);
    }

    public static /* synthetic */ void O0(AiMeetingListActivity aiMeetingListActivity, View view) {
        aiMeetingListActivity.b1(view);
    }

    public static /* synthetic */ void P0(AiMeetingListActivity aiMeetingListActivity, View view) {
        aiMeetingListActivity.Z0(view);
    }

    public static /* bridge */ /* synthetic */ AiMeetingDao Q0(AiMeetingListActivity aiMeetingListActivity) {
        return aiMeetingListActivity.Y;
    }

    public static /* bridge */ /* synthetic */ boolean R0(AiMeetingListActivity aiMeetingListActivity) {
        return aiMeetingListActivity.U;
    }

    public static /* bridge */ /* synthetic */ void S0(AiMeetingListActivity aiMeetingListActivity, boolean z) {
        aiMeetingListActivity.U = z;
    }

    public static /* bridge */ /* synthetic */ void T0(AiMeetingListActivity aiMeetingListActivity) {
        aiMeetingListActivity.U0();
    }

    private void U0() {
        new Thread(new x6(this)).start();
    }

    private void V0() {
        this.O = (SoundWaveView) findViewById(R.id.Z5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void W0() {
        ImageView imageView = (ImageView) findViewById(R.id.S0);
        this.F = imageView;
        imageView.setOnClickListener(new y6(this));
        TextView textView = (TextView) findViewById(R.id.h9);
        this.J = textView;
        textView.setOnClickListener(new z6());
        this.H = (LinearLayout) findViewById(R.id.N4);
        this.I = (LinearLayout) findViewById(R.id.s4);
        this.G = (ImageView) findViewById(R.id.O1);
        this.L = (TextView) findViewById(R.id.A8);
        this.K = (TextView) findViewById(R.id.z8);
        this.M = (TextView) findViewById(R.id.N6);
        this.N = (TextView) findViewById(R.id.y8);
        gj2.r();
        this.H.setVisibility(0);
        this.I.setVisibility(8);
        this.H.setOnClickListener(new a7(this));
        this.G.setOnClickListener(new b7(this));
        this.K.setOnClickListener(new c7(this));
        this.P = findViewById(R.id.n5);
        this.P.setLayoutManager(new LinearLayoutManager(this));
        i7 i7Var = new i7(this);
        this.Q = i7Var;
        this.P.setAdapter(i7Var);
        this.Q.I(new AiMeetingListActivity$a(this));
        this.P.k(new AiMeetingListActivity$b(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void Z0(View view) {
        if (this.S) {
            Toast.makeText((Context) this, (CharSequence) getString(R.string.R1), 0).show();
        } else {
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void a1(View view) {
        if (cl4.v(this)) {
            if (!ar3.o(this)) {
                ar3.x(this);
            } else {
                xg4.f().A(null);
                startActivity(new Intent((Context) this, (Class<?>) AiMeetingDetailActivity.class));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void b1(View view) {
        this.S = true;
        boolean z = this.T;
        this.T = !z;
        this.G.setImageResource(!z ? R.mipmap.k0 : R.mipmap.i0);
        this.L.setText(getString(this.T ? R.string.W1 : R.string.q1));
    }

    private /* synthetic */ void c1(View view) {
        d1();
    }

    private void d1() {
        this.S = false;
        this.T = true;
        this.H.setVisibility(0);
        this.I.setVisibility(8);
        g1(false);
        p91.i();
        e1();
    }

    private void f1() {
        try {
            TimerTask timerTask = this.W;
            if (timerTask != null) {
                timerTask.cancel();
                this.W = null;
            }
            Timer timer = this.V;
            if (timer != null) {
                timer.cancel();
                this.V = null;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void g1(boolean z) {
        View decorView = getWindow().getDecorView();
        if (!z) {
            decorView.setSystemGestureExclusionRects(Collections.EMPTY_LIST);
        } else {
            int i = (int) (getResources().getDisplayMetrics().density * 30.0f);
            decorView.setSystemGestureExclusionRects(Arrays.asList(new Rect(0, 0, i, decorView.getHeight()), new Rect(decorView.getWidth() - i, 0, decorView.getWidth(), decorView.getHeight())));
        }
    }

    public final /* synthetic */ void X0(List list) {
        this.Q.E(list);
        this.Q.l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void Y0() {
        try {
            List<AiMeetingModel> all = this.Y.getAll();
            if (all != null) {
                runOnUiThread(new d7(this, all));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.S) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.Z = motionEvent.getX();
            } else if (action == 2 && Math.abs(motionEvent.getX() - this.Z) > ViewConfiguration.get(this).getScaledTouchSlop()) {
                return true;
            }
        }
        return super/*android.app.Activity*/.dispatchTouchEvent(motionEvent);
    }

    public void e1() {
        f1();
        AudioRecord audioRecord = this.g0;
        if (audioRecord != null) {
            audioRecord.stop();
            this.g0.release();
            this.g0 = null;
        }
        rz2 rz2Var = this.l0;
        if (rz2Var != null) {
            rz2Var.O();
        }
        PushAudioInputStream pushAudioInputStream = this.k0;
        if (pushAudioInputStream != null) {
            pushAudioInputStream.close();
            this.k0 = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        if (this.S) {
            Toast.makeText((Context) this, (CharSequence) getString(R.string.R1), 0).show();
        } else {
            super/*xg0*/.onBackPressed();
        }
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.d);
        W0();
        V0();
        this.Y = MyApplication.e.aiMeetingDao();
    }

    @Override // defpackage.oo
    public void onDestroy() {
        super.onDestroy();
        f1();
        p91.i();
    }

    @mp4(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(jx2 jx2Var) {
        if (jx2Var.b() == 8) {
            U0();
        }
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*bt1*/.onRequestPermissionsResult(i, strArr, iArr);
        ar3.v(i, strArr, iArr);
    }

    public void onResume() {
        super/*bt1*/.onResume();
        U0();
    }

    @Override // defpackage.oo
    public void onStart() {
        super.onStart();
        l91.c().p(this);
    }

    @Override // defpackage.oo
    public void onStop() {
        super.onStop();
        l91.c().r(this);
    }

    public static /* synthetic */ void K0(View view) {
    }
}
