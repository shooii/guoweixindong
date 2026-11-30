package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.media.AudioRecord;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.microsoft.cognitiveservices.speech.audio.PushAudioInputStream;
import defpackage.ag5;
import defpackage.bg5;
import defpackage.ej2;
import defpackage.m42;
import defpackage.n35;
import defpackage.oo;
import defpackage.rz2;
import defpackage.uf5;
import defpackage.vd1;
import defpackage.vf5;
import defpackage.wf5;
import defpackage.xf5;
import defpackage.yf5;
import defpackage.zf5;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.model.FaceDialogueModel;
import okhttp3.WebSocket;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketSpeechActivity extends oo {
    public ImageView F;
    public TextView G;
    public TextView H;
    public TextView I;
    public RecyclerView J;
    public RecyclerView K;
    public vd1 L;
    public vd1 M;
    public WebSocket P;
    public AudioRecord U;
    public int Y;
    public rz2 c0;
    public PushAudioInputStream d0;
    public List N = new ArrayList();
    public List O = new ArrayList();
    public boolean Q = false;
    public String R = "wss://test.console.bitdynamic.net/ws";
    public m42 S = new m42();
    public boolean T = false;
    public int V = 16000;
    public int W = 16;
    public int X = 2;
    public ExecutorService Z = Executors.newSingleThreadExecutor();
    public ByteArrayOutputStream e0 = new ByteArrayOutputStream();

    public static /* synthetic */ void J0(WebSocketSpeechActivity webSocketSpeechActivity, FaceDialogueModel faceDialogueModel, String str, String str2) {
        webSocketSpeechActivity.d1(faceDialogueModel, str, str2);
    }

    public static /* synthetic */ void K0(WebSocketSpeechActivity webSocketSpeechActivity, View view) {
        webSocketSpeechActivity.Y0(view);
    }

    public static /* synthetic */ void L0(WebSocketSpeechActivity webSocketSpeechActivity) {
        webSocketSpeechActivity.a1();
    }

    public static /* synthetic */ void M0(WebSocketSpeechActivity webSocketSpeechActivity) {
        webSocketSpeechActivity.X0();
    }

    public static /* synthetic */ void N0(WebSocketSpeechActivity webSocketSpeechActivity) {
        webSocketSpeechActivity.W0();
    }

    public static /* synthetic */ void O0(WebSocketSpeechActivity webSocketSpeechActivity) {
        webSocketSpeechActivity.b1();
    }

    public static /* synthetic */ void P0(WebSocketSpeechActivity webSocketSpeechActivity) {
        webSocketSpeechActivity.c1();
    }

    public static /* synthetic */ void Q0(WebSocketSpeechActivity webSocketSpeechActivity, View view) {
        webSocketSpeechActivity.Z0(view);
    }

    public static /* bridge */ /* synthetic */ TextView R0(WebSocketSpeechActivity webSocketSpeechActivity) {
        return webSocketSpeechActivity.I;
    }

    public static /* bridge */ /* synthetic */ void S0(WebSocketSpeechActivity webSocketSpeechActivity) {
        webSocketSpeechActivity.g1();
    }

    public static /* bridge */ /* synthetic */ void T0(WebSocketSpeechActivity webSocketSpeechActivity, String str) {
        webSocketSpeechActivity.k1(str);
    }

    private void U0() {
        RecyclerView recyclerViewFindViewById = findViewById(R.id.C2);
        this.J = recyclerViewFindViewById;
        recyclerViewFindViewById.post(new wf5(this));
        RecyclerView recyclerViewFindViewById2 = findViewById(R.id.D2);
        this.K = recyclerViewFindViewById2;
        recyclerViewFindViewById2.post(new xf5(this));
    }

    private void V0() {
        ImageView imageView = (ImageView) findViewById(R.id.S0);
        this.F = imageView;
        imageView.setOnClickListener(new uf5(this));
        this.G = (TextView) findViewById(R.id.A8);
        this.H = (TextView) findViewById(R.id.w8);
        this.I = (TextView) findViewById(R.id.x8);
        this.G.setOnClickListener(new vf5(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void Y0(View view) {
        finish();
    }

    private /* synthetic */ void Z0(View view) {
        boolean z = this.Q;
        this.Q = !z;
        TextView textView = this.G;
        if (z) {
            textView.setText("开 始");
            j1();
        } else {
            textView.setText("停 止");
            this.H.setVisibility(8);
            i1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void f1() {
        runOnUiThread(new ag5(this));
    }

    private void h1() {
        try {
            byte[] bArr = new byte[this.Y];
            while (this.Q) {
                int i = this.U.read(bArr, 0, this.Y);
                if (i > 0) {
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, i);
                    if (this.P != null && this.T) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("dataType", 2);
                        jSONObject.put("data", Base64.encodeToString(bArrCopyOfRange, 2));
                        this.P.send(ByteString.encodeString(jSONObject.toJSONString(), Charset.forName("utf-8")));
                    }
                    PushAudioInputStream pushAudioInputStream = this.d0;
                    if (pushAudioInputStream != null) {
                        pushAudioInputStream.write(bArrCopyOfRange);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void W0() {
        this.J.setLayoutManager(new LinearLayoutManager(this));
        vd1 vd1Var = new vd1(this, this.N);
        this.L = vd1Var;
        this.J.setAdapter(vd1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void X0() {
        this.K.setLayoutManager(new LinearLayoutManager(this));
        vd1 vd1Var = new vd1(this, this.O);
        this.M = vd1Var;
        this.K.setAdapter(vd1Var);
    }

    public final /* synthetic */ void a1() {
        this.M.l();
        if (this.O.size() > 1) {
            this.K.x1(this.O.size() - 1);
        }
    }

    public final /* synthetic */ void b1() {
        this.L.l();
        if (this.N.size() > 1) {
            this.J.x1(this.N.size() - 1);
        }
    }

    public final /* synthetic */ void c1() {
        h1();
    }

    public final /* synthetic */ void d1(FaceDialogueModel faceDialogueModel, String str, String str2) {
        l1(faceDialogueModel, str, str2);
    }

    public final void e1() {
        this.c0 = new rz2(new String[]{ej2.q().getSpeechCode(), ej2.T().getSpeechCode()});
        PushAudioInputStream pushAudioInputStreamCreate = PushAudioInputStream.create();
        this.d0 = pushAudioInputStreamCreate;
        this.c0.H(pushAudioInputStreamCreate, new WebSocketSpeechActivity$a(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g1() {
        runOnUiThread(new bg5(this));
    }

    public void i1() {
        this.Y = AudioRecord.getMinBufferSize(this.V, this.W, this.X);
        AudioRecord audioRecord = new AudioRecord(7, this.V, this.W, this.X, this.Y);
        this.U = audioRecord;
        audioRecord.startRecording();
        e1();
        this.Z.submit(new yf5(this));
    }

    public void j1() {
        AudioRecord audioRecord = this.U;
        if (audioRecord != null) {
            if (audioRecord.getRecordingState() == 3) {
                this.U.stop();
            }
            this.U.release();
            this.U = null;
        }
        rz2 rz2Var = this.c0;
        if (rz2Var != null) {
            rz2Var.O();
        }
        PushAudioInputStream pushAudioInputStream = this.d0;
        if (pushAudioInputStream != null) {
            pushAudioInputStream.close();
            this.d0 = null;
        }
    }

    public final void k1(String str) {
        try {
            n35 n35Var = new n35();
            String strA = n35Var.a(str);
            String translateCode = ej2.q().getTranslateCode();
            FaceDialogueModel faceDialogueModel = new FaceDialogueModel();
            FaceDialogueModel faceDialogueModel2 = new FaceDialogueModel();
            faceDialogueModel.setMode(1);
            faceDialogueModel2.setMode(1);
            faceDialogueModel.setOriginText(str);
            faceDialogueModel2.setOriginText(str);
            if (ej2.q().getTranslateCode().equalsIgnoreCase(strA)) {
                faceDialogueModel.setSide(0);
                faceDialogueModel2.setSide(0);
                translateCode = ej2.T().getTranslateCode();
            } else {
                faceDialogueModel.setSide(1);
                faceDialogueModel2.setSide(1);
            }
            this.O.add(faceDialogueModel);
            f1();
            this.N.add(faceDialogueModel2);
            g1();
            new Thread(new zf5(this, faceDialogueModel2, translateCode, str)).start();
            faceDialogueModel.setTranslateText(n35Var.b(str, strA, translateCode));
            f1();
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void l1(FaceDialogueModel faceDialogueModel, String str, String str2) {
        this.S.v(str, str2, new WebSocketSpeechActivity$b(this, faceDialogueModel));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.d0);
        V0();
        U0();
        s2.l(this, new String[]{"android.permission.RECORD_AUDIO"}, 111);
    }

    @Override // defpackage.oo
    public void onDestroy() {
        super.onDestroy();
        j1();
    }
}
