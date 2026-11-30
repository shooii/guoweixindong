package defpackage;

import android.media.AudioAttributes$Builder;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat$Builder;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.LinkedList;
import java.util.Queue;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.model.SynthesizerBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class wh {
    public boolean h;
    public int a = 16000;
    public final int b = 4;
    public final int c = 2;
    public AudioTrack d = null;
    public Runnable e = null;
    public final Queue f = new LinkedList();
    public final Handler g = new Handler(Looper.getMainLooper());
    public boolean i = false;

    public void a(SynthesizerBuffer synthesizerBuffer) {
        this.f.offer(synthesizerBuffer);
        if (this.h) {
            return;
        }
        e();
    }

    public void b() {
        c(this.a);
    }

    public void c(int i) {
        this.a = i;
        this.h = false;
        this.i = false;
        this.f.clear();
    }

    public final void d() {
        this.h = false;
        g();
        e();
    }

    public final void e() {
        try {
            SynthesizerBuffer synthesizerBuffer = (SynthesizerBuffer) this.f.poll();
            if (synthesizerBuffer == null) {
                this.h = false;
            } else {
                this.h = true;
                f(synthesizerBuffer);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void f(SynthesizerBuffer synthesizerBuffer) {
        if (synthesizerBuffer != null) {
            try {
                if (synthesizerBuffer.getBuffer() != null) {
                    byte[] bArrArray = synthesizerBuffer.getBuffer().array();
                    if (bArrArray.length == 0) {
                        d();
                        return;
                    }
                    int minBufferSize = AudioTrack.getMinBufferSize(this.a, 4, 2);
                    this.d = new AudioTrack(synthesizerBuffer.getAudioUsage() == 1 ? new AudioAttributes$Builder().setUsage(2).setContentType(2).build() : new AudioAttributes$Builder().setUsage(1).setContentType(2).build(), new AudioFormat$Builder().setEncoding(2).setSampleRate(this.a).setChannelMask(4).build(), minBufferSize, 1, 0);
                    int i = 0;
                    if (synthesizerBuffer.isTypeSpeaker()) {
                        for (AudioDeviceInfo audioDeviceInfo : ((AudioManager) MyApplication.c.getSystemService("audio")).getDevices(2)) {
                            if (audioDeviceInfo.getType() == 2) {
                                this.d.setPreferredDevice(audioDeviceInfo);
                                break;
                            }
                        }
                    }
                    if (synthesizerBuffer.getSide() == 1) {
                        this.d.setStereoVolume(1.0f, 0.0f);
                    } else if (synthesizerBuffer.getSide() == 2) {
                        this.d.setStereoVolume(0.0f, 1.0f);
                    }
                    this.d.play();
                    while (i < bArrArray.length) {
                        int iMin = Math.min(minBufferSize, bArrArray.length - i);
                        if (this.i) {
                            break;
                        }
                        int iWrite = this.d.write(bArrArray, i, iMin);
                        if (iWrite < 0) {
                            d();
                            break;
                        }
                        i += iWrite;
                    }
                    d();
                    return;
                }
            } catch (Exception e) {
                Log.e("AABB", "播放音频数据失败：" + e.getMessage());
                e.printStackTrace();
                d();
                return;
            }
        }
        d();
    }

    public final void g() {
        AudioTrack audioTrack = this.d;
        if (audioTrack != null) {
            audioTrack.stop();
            this.d.release();
            this.d = null;
        }
    }

    public void h() {
        this.i = true;
        this.f.clear();
        g();
    }
}
