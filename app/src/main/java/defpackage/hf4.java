package defpackage;

import android.app.Activity;
import android.content.Intent;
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
public class hf4 {
    public Activity a;
    public cj2 b;
    public cj2 c;
    public AudioRecord d;
    public int h;
    public rz2 i;
    public PushAudioInputStream j;
    public Thread k;
    public e34 l;
    public hf4$e s;
    public int e = 16000;
    public int f = 16;
    public int g = 2;
    public l35 m = null;
    public di5 n = null;
    public ei5 o = null;
    public final es3 p = new es3();
    public boolean q = false;
    public int r = 0;
    public bx4 t = null;

    public hf4(Activity activity) {
        this.a = activity;
    }

    public static /* synthetic */ void a(hf4 hf4Var) {
        hf4Var.m();
    }

    public static /* synthetic */ void b(hf4 hf4Var) {
        hf4Var.n();
    }

    public static /* synthetic */ void c(hf4 hf4Var) {
        hf4Var.l();
    }

    public static /* bridge */ /* synthetic */ hf4$e d(hf4 hf4Var) {
        return hf4Var.s;
    }

    public static /* bridge */ /* synthetic */ Activity e(hf4 hf4Var) {
        return hf4Var.a;
    }

    public static /* bridge */ /* synthetic */ di5 f(hf4 hf4Var) {
        return hf4Var.n;
    }

    public final void g() {
        try {
            y();
            this.q = true;
            this.h = AudioRecord.getMinBufferSize(this.e, this.f, this.g) * 4;
            AudioRecord audioRecord = new AudioRecord(7, this.e, this.f, this.g, this.h);
            this.d = audioRecord;
            if (audioRecord.getState() != 1) {
                this.d = new AudioRecord(1, this.e, this.f, this.g, this.h);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void h() {
        int i = this.r;
        cj2 cj2Var = this.b;
        if (i == 1) {
            this.i = new rz2(new String[]{cj2Var.getSpeechCode()});
        } else {
            this.i = new rz2(new String[]{cj2Var.getSpeechCode(), this.c.getSpeechCode()});
        }
    }

    public final void i(NodeInfoModel nodeInfoModel) {
        if (cl4.K(nodeInfoModel.getTtsService())) {
            cl4.p = true;
            return;
        }
        cl4.p = false;
        cl4.s(nodeInfoModel.getTtsService());
        h();
    }

    public final void j(NodeInfoModel nodeInfoModel) {
        if (this.n == null) {
            di5 di5Var = new di5();
            this.n = di5Var;
            di5Var.l();
            this.n.o(new hf4$b(this));
        }
        i(nodeInfoModel);
    }

    public boolean k(int i, String str, String str2) {
        bx4 bx4Var;
        if (!gj2.q().contains(str) || (bx4Var = this.t) == null || bx4Var.j == null) {
            return false;
        }
        bx4Var.r(i, str2);
        return true;
    }

    public final /* synthetic */ void l() {
        this.l.f();
    }

    public final /* synthetic */ void m() {
        this.n.g();
    }

    public final void n() {
        AudioRecord audioRecord;
        try {
            try {
                Process.setThreadPriority(-16);
                byte[] bArr = new byte[this.h];
                while (this.q && this.d != null) {
                    try {
                        synchronized (this) {
                            try {
                                audioRecord = this.d;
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
                            int i = audioRecord.read(bArr, 0, this.h);
                            if (!this.q) {
                                break;
                            }
                            if (i > 0) {
                                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, i);
                                PushAudioInputStream pushAudioInputStream = this.j;
                                if (pushAudioInputStream != null) {
                                    pushAudioInputStream.write(bArrCopyOfRange);
                                }
                                e34 e34Var = this.l;
                                if (e34Var != null) {
                                    e34Var.m(bArrCopyOfRange);
                                }
                                di5 di5Var = this.n;
                                if (di5Var != null) {
                                    di5Var.p(bArrCopyOfRange);
                                }
                                bx4 bx4Var = this.t;
                                if (bx4Var != null) {
                                    bx4Var.p(bArrCopyOfRange);
                                }
                            } else {
                                SystemClock.sleep(10L);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            } catch (Throwable th2) {
                y();
                throw th2;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        y();
    }

    public void o(cj2 cj2Var, cj2 cj2Var2) {
        this.b = cj2Var;
        this.c = cj2Var2;
    }

    public void p(int i) {
        this.r = i;
    }

    public void q(hf4$e hf4_e) {
        this.s = hf4_e;
    }

    public final void r(String str, String str2, String str3) {
        try {
            e34 e34Var = new e34();
            this.l = e34Var;
            e34Var.k(str, str2, str3);
            this.l.l(new hf4$c(this));
            this.a.runOnUiThread(new gf4(this));
            this.m = new l35();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void s() {
        AudioRecord audioRecord = this.d;
        if (audioRecord == null || audioRecord.getState() != 1) {
            g();
            AudioRecord audioRecord2 = this.d;
            if (audioRecord2 == null || audioRecord2.getState() != 1) {
                return;
            }
        }
        this.d.startRecording();
        v();
    }

    public final void t() {
        k43.e().f(this.a);
        rz2 rz2Var = this.i;
        if (rz2Var == null) {
            h();
        } else {
            rz2Var.w();
        }
        PushAudioInputStream pushAudioInputStreamCreate = PushAudioInputStream.create();
        this.j = pushAudioInputStreamCreate;
        this.i.I(pushAudioInputStreamCreate, new hf4$d(this));
    }

    public void u() {
        NodeInfoModel nodeInfoModel;
        NodeServiceModel asrService;
        try {
            Intent intent = new Intent(this.a, (Class<?>) BleServices.class);
            intent.setAction("ACTION_START_RECORD");
            this.a.startService(intent);
            if (!fy1.E.isEmpty() && (nodeInfoModel = (NodeInfoModel) fy1.E.get(0)) != null && (asrService = nodeInfoModel.getAsrService()) != null && NodeServiceModel.SERVICE_TENCENT.equals(asrService.getServiceNode())) {
                String nodeDesc = asrService.getNodeDesc();
                String nodeSecrest = asrService.getNodeSecrest();
                String nodeKey = asrService.getNodeKey();
                String nodeEndpoint = asrService.getNodeEndpoint();
                bx4 bx4Var = new bx4();
                this.t = bx4Var;
                bx4Var.n(nodeDesc, nodeSecrest, nodeKey, nodeDesc, nodeEndpoint);
                this.t.h(gj2.h(this.b.getTranslateCode()), this.b.getSpeechCode(), new String[]{this.b.getSpeechCode(), this.c.getSpeechCode()});
                this.t.q(new hf4$a(this));
                l35 l35Var = this.m;
                if (l35Var == null) {
                    l35Var = new l35();
                    this.m = l35Var;
                }
                l35Var.b(nodeInfoModel.getTranslateService());
                NodeServiceModel ttsService = nodeInfoModel.getTtsService();
                if (ttsService == null || !NodeServiceModel.SERVICE_TENCENT.equals(ttsService.getServiceNode())) {
                    cl4.s(nodeInfoModel.getTtsService());
                    if (this.i == null) {
                        h();
                    }
                } else {
                    this.t.o(ttsService);
                }
                s();
                return;
            }
            if (!fy1.E.isEmpty()) {
                NodeInfoModel nodeInfoModel2 = (NodeInfoModel) fy1.E.get(0);
                if (cl4.o(nodeInfoModel2.getAsrService())) {
                    this.l = null;
                    this.j = null;
                    w(nodeInfoModel2);
                } else {
                    if (cl4.L(nodeInfoModel2.getAsrService(), this.b.getTranslateCode()) && cl4.L(nodeInfoModel2.getAsrService(), this.c.getTranslateCode())) {
                        NodeServiceModel asrService2 = nodeInfoModel2.getAsrService();
                        r(asrService2.getNodeDesc(), asrService2.getNodeKey(), asrService2.getNodeSecrest());
                        l35 l35Var2 = this.m;
                        if (l35Var2 != null) {
                            l35Var2.b(nodeInfoModel2.getTranslateService());
                        }
                    } else {
                        cl4.q(nodeInfoModel2.getAsrService());
                        t();
                        l35 l35Var3 = new l35();
                        this.m = l35Var3;
                        l35Var3.b(nodeInfoModel2.getTranslateService());
                    }
                    cl4.s(nodeInfoModel2.getTtsService());
                    if (this.i == null) {
                        h();
                    }
                }
            } else if (fy1.w && cl4.p(this.b.getTranslateCode()) && cl4.p(this.c.getTranslateCode())) {
                r(g85.b("q6v7//n+qq0="), g85.b("/P+rr6mv+P75rv7+qqiqpPiu/67/qqn8paX+/KSvpK4="), g85.b("0Pf+59PZyOrS2fau0PDI5cTwz/DHysjn0srIqNP3x/Q="));
                l35 l35Var4 = this.m;
                if (l35Var4 != null) {
                    l35Var4.d();
                }
                if (this.i == null) {
                    h();
                }
            } else {
                t();
                l35 l35Var5 = this.m;
                if (l35Var5 == null) {
                    l35Var5 = new l35();
                    this.m = l35Var5;
                }
                l35Var5.d();
            }
            rz2 rz2Var = this.i;
            if (rz2Var != null) {
                rz2Var.w();
            }
            s();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void v() {
        try {
            Thread thread = this.k;
            if (thread != null) {
                this.q = false;
                this.k = null;
                try {
                    thread.join(200L);
                } catch (InterruptedException unused) {
                }
            }
            this.q = true;
            Thread thread2 = new Thread(new ef4(this), "AudioRecordThread");
            this.k = thread2;
            thread2.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void w(NodeInfoModel nodeInfoModel) {
        j(nodeInfoModel);
        this.a.runOnUiThread(new ff4(this));
    }

    public void x() {
        try {
            k43.e().g();
            Thread thread = this.k;
            if (thread != null) {
                try {
                    thread.join(500L);
                } catch (InterruptedException unused) {
                }
                this.k = null;
            }
            rz2 rz2Var = this.i;
            if (rz2Var != null) {
                rz2Var.N();
                this.i.O();
            }
            PushAudioInputStream pushAudioInputStream = this.j;
            if (pushAudioInputStream != null) {
                pushAudioInputStream.close();
                this.j = null;
            }
            di5 di5Var = this.n;
            if (di5Var != null) {
                di5Var.m();
                this.n = null;
            }
            e34 e34Var = this.l;
            if (e34Var != null) {
                e34Var.e();
                this.l = null;
            }
            bx4 bx4Var = this.t;
            if (bx4Var != null) {
                bx4Var.f();
                this.t = null;
            }
            Intent intent = new Intent(this.a, (Class<?>) BleServices.class);
            intent.setAction("ACTION_STOP_RECORD");
            this.a.startService(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final synchronized void y() {
        this.q = false;
        AudioRecord audioRecord = this.d;
        if (audioRecord != null) {
            try {
                audioRecord.stop();
            } catch (Exception unused) {
            }
            try {
                this.d.release();
            } catch (Exception unused2) {
            }
            this.d = null;
        }
    }
}
