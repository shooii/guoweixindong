package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.os.Process;
import android.os.SystemClock;
import com.microsoft.cognitiveservices.speech.audio.PushAudioInputStream;
import java.util.Arrays;
import net.bitdynamic.bitdynamicapp.BleServices;
import net.bitdynamic.bitdynamicapp.model.NodeInfoModel;
import net.bitdynamic.bitdynamicapp.model.NodeServiceModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class x34 {
    public Activity a;
    public cj2 b;
    public cj2 c;
    public rz2 d;
    public PushAudioInputStream e;
    public Thread f;
    public e34 g;
    public AudioRecord l;
    public int p;
    public l35 h = null;
    public di5 i = null;
    public ei5 j = new ei5();
    public es3 k = new es3();
    public int m = 16000;
    public int n = 16;
    public int o = 2;
    public boolean q = false;
    public boolean r = true;
    public final StringBuilder s = new StringBuilder();
    public boolean t = false;

    public x34(Activity activity) {
        this.a = activity;
    }

    public static /* synthetic */ void a(x34 x34Var, String str, String str2) {
        x34Var.t(str, str2);
    }

    public static /* synthetic */ void b(x34 x34Var) {
        x34Var.s();
    }

    public static /* synthetic */ void c(x34 x34Var) {
        x34Var.u();
    }

    public static /* synthetic */ void d(x34 x34Var) {
        x34Var.r();
    }

    public static /* synthetic */ void e(x34 x34Var) {
        x34Var.q();
    }

    public static /* bridge */ /* synthetic */ Activity f(x34 x34Var) {
        return x34Var.a;
    }

    public static /* bridge */ /* synthetic */ di5 g(x34 x34Var) {
        return x34Var.i;
    }

    public static /* bridge */ /* synthetic */ void h(x34 x34Var, String str) {
        x34Var.y(str);
    }

    public static /* bridge */ /* synthetic */ void i(x34 x34Var, String str, String str2) {
        x34Var.I(str, str2);
    }

    public static /* bridge */ /* synthetic */ void j(x34 x34Var, String str, String str2) {
        x34Var.J(str, str2);
    }

    public void A() {
        AudioRecord audioRecord = this.l;
        if (audioRecord == null || audioRecord.getState() != 1) {
            m();
            AudioRecord audioRecord2 = this.l;
            if (audioRecord2 == null || audioRecord2.getState() != 1) {
                return;
            }
        }
        this.l.startRecording();
        rz2 rz2Var = this.d;
        if (rz2Var != null) {
            rz2Var.w();
        }
        D();
    }

    public final void B() {
        rz2 rz2Var = this.d;
        if (rz2Var == null) {
            n();
        } else {
            rz2Var.w();
        }
        PushAudioInputStream pushAudioInputStreamCreate = PushAudioInputStream.create();
        this.e = pushAudioInputStreamCreate;
        this.d.I(pushAudioInputStreamCreate, new x34$d(this));
    }

    public void C() {
        try {
            Intent intent = new Intent(this.a, (Class<?>) BleServices.class);
            intent.setAction("ACTION_START_RECORD");
            this.a.startService(intent);
            if (this.t) {
                b04 b04Var = new b04(this.a);
                us.h = b04Var;
                b04Var.t(this.b.getTranslateCode(), this.c.getTranslateCode());
                us.h.v(new x34$a(this));
                us.h.l();
                return;
            }
            if (fy1.E.isEmpty()) {
                if (!fy1.w || !cl4.p(this.b.getTranslateCode()) || !cl4.p(this.c.getTranslateCode())) {
                    B();
                    l35 l35Var = this.h;
                    if (l35Var == null) {
                        l35Var = new l35();
                        this.h = l35Var;
                    }
                    l35Var.d();
                    return;
                }
                z(g85.b("q6v7//n+qq0="), g85.b("/P+rr6mv+P75rv7+qqiqpPiu/67/qqn8paX+/KSvpK4="), g85.b("0Pf+59PZyOrS2fau0PDI5cTwz/DHysjn0srIqNP3x/Q="));
                l35 l35Var2 = this.h;
                if (l35Var2 != null) {
                    l35Var2.d();
                }
                if (this.d == null) {
                    n();
                    return;
                }
                return;
            }
            NodeInfoModel nodeInfoModel = (NodeInfoModel) fy1.E.get(0);
            if (cl4.o(nodeInfoModel.getAsrService())) {
                this.g = null;
                this.e = null;
                E();
                return;
            }
            if (cl4.L(nodeInfoModel.getAsrService(), this.b.getTranslateCode()) && cl4.L(nodeInfoModel.getAsrService(), this.c.getTranslateCode())) {
                NodeServiceModel asrService = nodeInfoModel.getAsrService();
                z(asrService.getNodeDesc(), asrService.getNodeKey(), asrService.getNodeSecrest());
                l35 l35Var3 = this.h;
                if (l35Var3 != null) {
                    l35Var3.b(nodeInfoModel.getTranslateService());
                }
            } else {
                cl4.q(nodeInfoModel.getAsrService());
                B();
                l35 l35Var4 = new l35();
                this.h = l35Var4;
                l35Var4.b(nodeInfoModel.getTranslateService());
            }
            cl4.s(nodeInfoModel.getTtsService());
            if (this.d == null) {
                n();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void D() {
        try {
            Thread thread = this.f;
            if (thread != null) {
                this.q = false;
                this.f = null;
                try {
                    thread.join(200L);
                } catch (InterruptedException unused) {
                }
            }
            this.q = true;
            Thread thread2 = new Thread(new v34(this), "AudioRecordThread");
            this.f = thread2;
            thread2.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void E() {
        o();
        this.a.runOnUiThread(new t34(this));
    }

    public void F() {
        H();
        rz2 rz2Var = this.d;
        if (rz2Var != null) {
            rz2Var.N();
        }
    }

    public void G() {
        try {
            if (this.t) {
                b04 b04Var = us.h;
                if (b04Var != null) {
                    b04Var.k();
                    us.h = null;
                }
            } else {
                Thread thread = this.f;
                if (thread != null) {
                    try {
                        thread.join(500L);
                    } catch (InterruptedException unused) {
                    }
                    this.f = null;
                }
                rz2 rz2Var = this.d;
                if (rz2Var != null) {
                    rz2Var.N();
                    this.d.O();
                }
                PushAudioInputStream pushAudioInputStream = this.e;
                if (pushAudioInputStream != null) {
                    pushAudioInputStream.close();
                    this.e = null;
                }
                di5 di5Var = this.i;
                if (di5Var != null) {
                    di5Var.m();
                    this.i = null;
                }
                e34 e34Var = this.g;
                if (e34Var != null) {
                    e34Var.e();
                    this.g = null;
                }
                es3 es3Var = this.k;
                if (es3Var != null) {
                    es3Var.n();
                    this.k = null;
                }
            }
            Intent intent = new Intent(this.a, (Class<?>) BleServices.class);
            intent.setAction("ACTION_STOP_RECORD");
            this.a.startService(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final synchronized void H() {
        this.q = false;
        AudioRecord audioRecord = this.l;
        if (audioRecord != null) {
            try {
                audioRecord.stop();
            } catch (Exception unused) {
            }
            try {
                this.l.release();
            } catch (Exception unused2) {
            }
            this.l = null;
        }
        AudioManager audioManager = (AudioManager) this.a.getSystemService("audio");
        audioManager.setMode(0);
        audioManager.setSpeakerphoneOn(true);
    }

    public final void I(String str, String str2) {
        if (str2 != null) {
            try {
                if (str2.trim().isEmpty()) {
                    return;
                }
                String strE = this.h.e(str, this.c.getTranslateCode(), str2);
                if (strE == null || strE.trim().isEmpty()) {
                    return;
                }
                l(strE, str2);
                cl4.I(this.a);
                this.s.append(strE);
                this.d.F(true, -1, strE, this.c.getSpeechCode());
            } catch (Exception e) {
                e.toString();
            }
        }
    }

    public final void J(String str, String str2) {
        String translateCode;
        String translateCode2 = "cn";
        if (this.b.getTranslateCode().equals(str2) || this.c.getTranslateCode().equals(str2)) {
            String translateCode3 = (!this.b.getTranslateCode().equals(str2) || this.c.getTranslateCode().startsWith("zh")) ? "cn" : this.c.getTranslateCode();
            if (!this.c.getTranslateCode().equals(str2)) {
                translateCode2 = translateCode3;
            } else if (!this.b.getTranslateCode().startsWith("zh")) {
                translateCode2 = this.b.getTranslateCode();
            }
        } else {
            if (this.b.getTranslateCode().startsWith("zh") && str2.equals("zh")) {
                translateCode = this.c.getTranslateCode();
            } else if (this.c.getTranslateCode().startsWith("zh") && str2.equals("zh")) {
                translateCode = this.b.getTranslateCode();
            } else {
                if (str2.equals("zh")) {
                    str2 = "cn";
                }
                if (!this.c.getTranslateCode().startsWith("zh")) {
                    translateCode2 = this.c.getTranslateCode();
                }
            }
            translateCode2 = translateCode;
            str2 = "cn";
        }
        try {
            cl4.I(this.a);
            String strC = this.j.c(str2, translateCode2, str);
            if (strC != null) {
                l(strC, str);
                new Thread(new w34(this, strC, translateCode2)).start();
            }
        } catch (Exception e) {
            e.toString();
            e.printStackTrace();
        }
    }

    public void k() {
        if (this.s.length() == 0) {
            return;
        }
        new Thread(new s34(this)).start();
    }

    public final void l(String str, String str2) {
        try {
            if (this.r) {
                BleServices.c0(str2);
            }
            BleServices.d0(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void m() {
        try {
            H();
            this.q = true;
            this.p = AudioRecord.getMinBufferSize(this.m, this.n, this.o) * 4;
            this.l = new AudioRecord(1, this.m, this.n, this.o, this.p);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void n() {
        this.d = new rz2(new String[]{this.b.getSpeechCode(), this.c.getSpeechCode()});
    }

    public final void o() {
        if (this.i == null) {
            di5 di5Var = new di5();
            this.i = di5Var;
            di5Var.l();
            this.i.o(new x34$b(this));
            ei5 ei5Var = this.j;
            if (ei5Var == null) {
                ei5Var = new ei5();
                this.j = ei5Var;
            }
            ei5Var.f();
        }
    }

    public boolean p() {
        return this.t;
    }

    public final /* synthetic */ void q() {
        SystemClock.sleep(500L);
        if (this.d == null) {
            n();
        }
        this.d.w();
        SystemClock.sleep(500L);
        String speechCode = this.c.getSpeechCode();
        this.d.F(true, -1, this.s.toString(), speechCode);
        this.s.setLength(0);
    }

    public final /* synthetic */ void r() {
        this.g.f();
    }

    public final /* synthetic */ void s() {
        this.i.g();
    }

    public final /* synthetic */ void t(String str, String str2) {
        this.k.i(-1, 0, str, str2);
    }

    public final void u() {
        AudioRecord audioRecord;
        try {
            try {
                Process.setThreadPriority(-16);
                byte[] bArr = new byte[this.p];
                while (this.q && this.l != null) {
                    try {
                        synchronized (this) {
                            try {
                                audioRecord = this.l;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (audioRecord == null) {
                            break;
                        }
                        if (audioRecord.getRecordingState() != 3) {
                            SystemClock.sleep(10L);
                        } else {
                            int i = audioRecord.read(bArr, 0, this.p);
                            if (!this.q) {
                                break;
                            }
                            if (i > 0) {
                                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, i);
                                PushAudioInputStream pushAudioInputStream = this.e;
                                if (pushAudioInputStream != null) {
                                    pushAudioInputStream.write(bArrCopyOfRange);
                                }
                                e34 e34Var = this.g;
                                if (e34Var != null) {
                                    e34Var.m(bArrCopyOfRange);
                                }
                                di5 di5Var = this.i;
                                if (di5Var != null) {
                                    di5Var.p(bArrCopyOfRange);
                                }
                            } else {
                                SystemClock.sleep(10L);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            H();
        } catch (Throwable th2) {
            H();
            throw th2;
        }
    }

    public void v(cj2 cj2Var) {
        this.b = cj2Var;
    }

    public void w(boolean z) {
        this.t = z;
    }

    public void x(cj2 cj2Var) {
        this.c = cj2Var;
    }

    public final void y(String str) {
        if (str == null || str.trim().isEmpty() || !this.r) {
            return;
        }
        BleServices.c0(str);
    }

    public final void z(String str, String str2, String str3) {
        try {
            e34 e34Var = new e34();
            this.g = e34Var;
            e34Var.k(str, str2, str3);
            this.g.l(new x34$c(this));
            this.a.runOnUiThread(new u34(this));
            this.h = new l35();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
