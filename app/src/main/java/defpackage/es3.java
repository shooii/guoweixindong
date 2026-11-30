package defpackage;

import android.media.AudioAttributes$Builder;
import android.media.AudioFormat$Builder;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.iflytek.sparkchain.core.tts.OnlineTTS;
import com.iflytek.sparkchain.core.tts.TTSCallbacks;
import io.netty.handler.codec.rtsp.RtspHeaders$Values;
import java.util.LinkedList;
import java.util.Queue;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.model.XunfeiKeyModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class es3 {
    public int a;
    public AudioTrack b;
    public boolean c;
    public boolean d;
    public Queue e;
    public Handler f;
    public es3$c g;
    public int h;
    public int i;
    public TTSCallbacks j;

    public es3(es3$c es3_c) {
        this.a = 16000;
        this.c = false;
        this.d = false;
        this.e = new LinkedList();
        this.f = new Handler(Looper.getMainLooper());
        this.g = null;
        this.h = 0;
        this.i = 0;
        this.j = new es3$b(this);
        this.g = es3_c;
        e();
    }

    public static /* synthetic */ void a(es3 es3Var, String str) {
        es3Var.g(str);
    }

    public static /* synthetic */ void b(es3 es3Var) {
        es3Var.f();
    }

    public static /* bridge */ /* synthetic */ boolean c(es3 es3Var) {
        return es3Var.c;
    }

    public static /* bridge */ /* synthetic */ void d(es3 es3Var) {
        es3Var.h();
    }

    public final void e() {
        this.d = false;
        new Thread(new cs3(this)).start();
    }

    public final /* synthetic */ void f() {
        try {
            int minBufferSize = AudioTrack.getMinBufferSize(this.a, 4, 2);
            if (minBufferSize <= 0) {
                Log.e("AABB", "获取 AudioTrack buffer 失败: " + minBufferSize);
                return;
            }
            this.i = minBufferSize;
            AudioTrack audioTrack = new AudioTrack(new AudioAttributes$Builder().setUsage(1).setContentType(2).build(), new AudioFormat$Builder().setEncoding(2).setSampleRate(this.a).setChannelMask(4).build(), this.i, 1, 0);
            if (audioTrack.getState() != 1) {
                Log.e("AABB", "AudioTrack 初始化失败");
                audioTrack.release();
            } else {
                this.b = audioTrack;
                audioTrack.play();
            }
        } catch (Exception e) {
            Log.e("AABB", "AudioTrack 初始化异常: " + e.getMessage());
        }
    }

    public final /* synthetic */ void g(String str) {
        try {
            JSONObject object = JSON.parseObject(str);
            String string = object.getString("vcn");
            String string2 = object.getString("text");
            int intValue = object.getIntValue(RtspHeaders$Values.MODE);
            int intValue2 = object.getIntValue("side");
            if (intValue != 0 && this.h != intValue) {
                this.h = intValue;
                if (intValue == 2) {
                    o();
                    SystemClock.sleep(1000L);
                } else {
                    p();
                    SystemClock.sleep(1000L);
                }
            }
            m(intValue2, string, string2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void h() {
        String str = (String) this.e.poll();
        if (str != null) {
            this.c = true;
            new Thread(new ds3(this, str)).start();
            return;
        }
        this.c = false;
        es3$c es3_c = this.g;
        if (es3_c != null) {
            es3_c.onComplete();
        }
    }

    public void i(int i, int i2, String str, String str2) {
        XunfeiKeyModel xunfeiKeyModel = (XunfeiKeyModel) fy1.y.get(str2);
        if (xunfeiKeyModel != null && !TextUtils.isEmpty(xunfeiKeyModel.getSpeaker())) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("text", str);
            jSONObject.put("vcn", xunfeiKeyModel.getSpeaker());
            jSONObject.put(RtspHeaders$Values.MODE, Integer.valueOf(i2));
            jSONObject.put("side", Integer.valueOf(i));
            this.e.offer(jSONObject.toJSONString());
        }
        if (this.c) {
            return;
        }
        h();
    }

    public void j(String str, String str2) {
        k(str, str2, 0);
    }

    public void k(String str, String str2, int i) {
        i(0, 0, str, str2);
    }

    public void l() {
        try {
            AudioTrack audioTrack = this.b;
            if (audioTrack != null) {
                this.c = true;
                audioTrack.play();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void m(int i, String str, String str2) {
        if (this.b == null) {
            e();
        }
        OnlineTTS onlineTTS = new OnlineTTS(str);
        onlineTTS.aue("raw");
        onlineTTS.auf("audio/L16;rate=" + this.a);
        onlineTTS.bgs(0);
        onlineTTS.registerCallbacks(new es3$a(this, i));
        onlineTTS.aRun(str2);
    }

    public void n() {
        try {
            this.d = true;
            this.c = false;
            this.e.clear();
            AudioTrack audioTrack = this.b;
            if (audioTrack != null) {
                audioTrack.stop();
                this.b.release();
                this.b = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void o() {
        try {
            AudioManager audioManager = (AudioManager) MyApplication.c.getSystemService("audio");
            audioManager.setMode(3);
            audioManager.startBluetoothSco();
            audioManager.setBluetoothScoOn(true);
            audioManager.setSpeakerphoneOn(false);
            audioManager.setStreamVolume(3, audioManager.getStreamMaxVolume(3), 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void p() {
        try {
            AudioManager audioManager = (AudioManager) MyApplication.c.getSystemService("audio");
            audioManager.setMode(3);
            audioManager.setSpeakerphoneOn(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void q(int i, byte[] bArr) {
        AudioTrack audioTrack;
        try {
            if (this.d || (audioTrack = this.b) == null || bArr.length <= 0) {
                return;
            }
            if (i == 1) {
                audioTrack.setStereoVolume(1.0f, 0.0f);
            } else if (i == 2) {
                audioTrack.setStereoVolume(0.0f, 1.0f);
            }
            yh.a(bArr);
            int i2 = 0;
            while (i2 < bArr.length && !this.d) {
                int iWrite = this.b.write(bArr, i2, Math.min(this.i, bArr.length - i2));
                if (iWrite < 0) {
                    return;
                } else {
                    i2 += iWrite;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public es3() {
        this.a = 16000;
        this.c = false;
        this.d = false;
        this.e = new LinkedList();
        this.f = new Handler(Looper.getMainLooper());
        this.g = null;
        this.h = 0;
        this.i = 0;
        this.j = new es3$b(this);
        e();
    }
}
