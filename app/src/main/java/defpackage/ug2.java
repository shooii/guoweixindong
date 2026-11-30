package defpackage;

import android.media.AudioTrack;
import android.os.SystemClock;
import android.util.Log;
import com.jieli.jl_audio_decode.opus.OpusManager;
import com.jieli.jl_audio_decode.opus.model.OpusOption;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ug2 {
    public static final char[] k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final SimpleDateFormat l = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
    public static final SimpleDateFormat m = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault());
    public AudioTrack c;
    public OpusManager a = null;
    public ByteArrayOutputStream b = null;
    public final Queue d = new LinkedList();
    public final Queue e = new LinkedList();
    public volatile boolean f = false;
    public volatile boolean g = false;
    public FileOutputStream h = null;
    public final Object i = new Object();
    public OpusManager j = null;

    public static /* synthetic */ void a(ug2 ug2Var) {
        ug2Var.l();
    }

    public static /* bridge */ /* synthetic */ Queue b(ug2 ug2Var) {
        return ug2Var.d;
    }

    public static /* bridge */ /* synthetic */ Queue c(ug2 ug2Var) {
        return ug2Var.e;
    }

    public static /* bridge */ /* synthetic */ void d(ug2 ug2Var) {
        ug2Var.n();
    }

    public final void e() {
        synchronized (this.i) {
            FileOutputStream fileOutputStream = this.h;
            if (fileOutputStream == null) {
                return;
            }
            try {
                fileOutputStream.flush();
                this.h.close();
            } catch (IOException e) {
                Log.w("AABB", "关闭opus日志文件失败: " + e.getMessage());
            }
            this.h = null;
        }
    }

    public OpusOption f() {
        OpusOption opusOption = new OpusOption();
        opusOption.setChannel(2);
        opusOption.setSampleRate(16000);
        opusOption.setPacketSize(80);
        opusOption.setHasHead(false);
        return opusOption;
    }

    public void g(byte[] bArr) {
        try {
            if (this.a == null) {
                k();
            }
            if (this.a.isDecodeStream()) {
                this.a.writeAudioStream(bArr);
                return;
            }
            this.a.startDecodeStream(f(), new ug2$c(this));
            this.a.writeAudioStream(bArr);
        } catch (Exception e) {
            e.toString();
            e.printStackTrace();
        }
    }

    public void h(byte[] bArr) {
        try {
            if (this.a == null) {
                k();
            }
            boolean zIsEncodeStream = this.a.isEncodeStream();
            OpusManager opusManager = this.a;
            if (zIsEncodeStream) {
                opusManager.writeEncodeStream(bArr);
                return;
            }
            opusManager.startEncodeStream(new ug2$a(this));
            OpusManager opusManager2 = this.a;
            if (opusManager2 != null) {
                opusManager2.writeEncodeStream(bArr);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void i(byte[] bArr) {
        try {
            OpusManager opusManager = this.j;
            if (opusManager == null) {
                try {
                    opusManager = new OpusManager();
                    this.j = opusManager;
                } catch (mn3 e) {
                    Log.w("AABB", "初始化OpusManager失败" + e);
                    this.j = null;
                    return;
                }
            }
            boolean zIsEncodeStream = opusManager.isEncodeStream();
            OpusManager opusManager2 = this.j;
            if (zIsEncodeStream) {
                opusManager2.writeEncodeStream(bArr);
                return;
            }
            opusManager2.startEncodeStream(new ug2$b(this));
            OpusManager opusManager3 = this.j;
            if (opusManager3 != null) {
                opusManager3.writeEncodeStream(bArr);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final byte[] j() {
        byte[] bArr = new byte[40];
        Arrays.fill(bArr, (byte) 0);
        System.arraycopy(new byte[]{75, 65, 30, 6, -29, 121, -56, -55, 87, -64}, 0, bArr, 0, 10);
        return bArr;
    }

    public final void k() {
        try {
            this.a = new OpusManager();
        } catch (mn3 e) {
            Log.w("AABB", "初始化OpusManager失败" + e);
            this.a = null;
        }
    }

    public final /* synthetic */ void l() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (this.g && this.a != null) {
            byte[] bArrM = m(this.d);
            byte[] bArrM2 = m(this.e);
            byte[] bArr = new byte[80];
            System.arraycopy(bArrM, 0, bArr, 0, 40);
            System.arraycopy(bArrM2, 0, bArr, 40, 40);
            us.p(bArr);
            jElapsedRealtime += 20;
            long jElapsedRealtime2 = jElapsedRealtime - SystemClock.elapsedRealtime();
            if (jElapsedRealtime2 > 0) {
                SystemClock.sleep(jElapsedRealtime2);
            } else {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
        }
    }

    public final byte[] m(Queue queue) {
        synchronized (queue) {
            try {
                byte[] bArr = (byte[]) queue.poll();
                if (bArr == null) {
                    return j();
                }
                if (bArr.length == 40) {
                    return bArr;
                }
                byte[] bArr2 = new byte[40];
                System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, 40));
                return bArr2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n() {
        if (this.g) {
            return;
        }
        this.g = true;
        new Thread(new tg2(this)).start();
    }

    public void o() {
        try {
            OpusManager opusManager = this.a;
            if (opusManager != null) {
                opusManager.stopDecodeStream();
                this.a.release();
                this.a = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void p() {
        this.g = false;
        synchronized (this.d) {
            this.d.clear();
        }
        synchronized (this.e) {
            this.e.clear();
        }
        OpusManager opusManager = this.a;
        if (opusManager != null) {
            opusManager.stopEncodeStream();
            this.a.release();
            this.a = null;
        }
        OpusManager opusManager2 = this.j;
        if (opusManager2 != null) {
            opusManager2.stopEncodeStream();
            this.j.release();
            this.j = null;
        }
        e();
    }

    public void q(byte[] bArr) {
        AudioTrack audioTrack = this.c;
        if (audioTrack == null) {
            return;
        }
        audioTrack.write(bArr, 0, bArr.length);
    }
}
