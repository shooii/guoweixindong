package com.jieli.jl_audio_decode.opus;

import com.jieli.jl_audio_decode.opus.model.OggConfigure;
import com.jieli.jl_audio_decode.opus.model.OpusOption;
import defpackage.ao;
import defpackage.jm3;
import defpackage.jo0;
import defpackage.mn3;
import defpackage.nn3;
import defpackage.o3;
import defpackage.on3;
import defpackage.pn3;
import defpackage.qn3;
import defpackage.rn3;
import defpackage.vl3;
import defpackage.wl3;
import defpackage.z71;
import defpackage.z81;
import java.util.Locale;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class OpusManager extends ao {
    private static final String TAG = "OpusManager";
    public static boolean isLog;
    private o3 mAddStreamDataThread;
    private jo0 mDecodeFileThread;
    private volatile jm3 mDecodeStateCb;
    private volatile vl3 mDecodeStreamCb;
    private z71 mEncodeFileThread;
    private volatile jm3 mEncodeStateCb;
    private volatile wl3 mEncodeStreamCb;
    private o3 mEncodeStreamDataThread;
    private volatile long managerAddr = initNativeID();

    static {
        try {
            System.loadLibrary("jl_opus");
        } catch (Exception e) {
            e.printStackTrace();
        }
        isLog = false;
    }

    public OpusManager() throws mn3 {
        if (this.managerAddr == 0) {
            throw new mn3("Can not load jl_opus lib");
        }
    }

    public static /* synthetic */ void a(OpusManager opusManager, long j) {
        o3 o3Var = opusManager.mAddStreamDataThread;
        if (o3Var == null || o3Var.getId() != j) {
            return;
        }
        opusManager.mAddStreamDataThread = null;
        opusManager.setDecodeStreamCb(null);
    }

    private void addEncodeStreamData(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        if (this.mEncodeStreamDataThread == null) {
            o3 o3Var = new o3(this, 0, this.mEncodeStreamCb, new qn3(this));
            this.mEncodeStreamDataThread = o3Var;
            o3Var.start();
        }
        this.mEncodeStreamDataThread.f(bArr);
    }

    private void addStreamData(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        if (this.mAddStreamDataThread == null) {
            o3 o3Var = new o3(this, 2, this.mDecodeStreamCb, new on3(this));
            this.mAddStreamDataThread = o3Var;
            o3Var.start();
        }
        this.mAddStreamDataThread.f(bArr);
    }

    public static /* synthetic */ void b(OpusManager opusManager, long j) {
        o3 o3Var = opusManager.mEncodeStreamDataThread;
        if (o3Var == null || o3Var.getId() != j) {
            return;
        }
        opusManager.mEncodeStreamDataThread = null;
        opusManager.setEncodeStreamCb(null);
    }

    public static /* synthetic */ void c(OpusManager opusManager, String str, String str2, OggConfigure oggConfigure, jm3 jm3Var) {
        int iTranscodingOggFile = opusManager.transcodingOggFile(opusManager.managerAddr, str, str2, oggConfigure);
        if (iTranscodingOggFile == 0 || jm3Var == null) {
            return;
        }
        jm3Var.onError(iTranscodingOggFile, z81.a(iTranscodingOggFile));
    }

    public static /* synthetic */ void d(OpusManager opusManager, long j) {
        jo0 jo0Var = opusManager.mDecodeFileThread;
        if (jo0Var == null || jo0Var.getId() != j) {
            return;
        }
        opusManager.mDecodeFileThread = null;
        opusManager.setDecodeStateCb(null);
    }

    private native int decodeAudioFile(String str, String str2, long j, OpusOption opusOption);

    private native void decodeAudioStream(int i, long j, OpusOption opusOption);

    public static /* synthetic */ void e(OpusManager opusManager, long j) {
        z71 z71Var = opusManager.mEncodeFileThread;
        if (z71Var == null || z71Var.getId() != j) {
            return;
        }
        opusManager.mEncodeFileThread = null;
        opusManager.setEncodeStateCb(null);
    }

    private native int encodeOpusFile(String str, String str2, long j, OpusOption opusOption);

    private native void encodeOpusStream(int i, long j, OpusOption opusOption);

    private native int getAudioStreamState(long j);

    private native int getEncodeStreamState(long j);

    private native int getTranscodingStreamState(long j);

    private native long initNativeID();

    private void logContent(String str, String str2) {
        if (!isLog || str2 == null) {
            return;
        }
        String.format(Locale.ENGLISH, "[%s]\t%s", str, str2);
    }

    private native int nativeDestroy(long j);

    private native boolean saveAudioStream(byte[] bArr, long j);

    private native boolean savePcmStream(byte[] bArr, long j);

    private void setDecodeStateCb(jm3 jm3Var) {
        this.mDecodeStateCb = jm3Var;
    }

    private void setDecodeStreamCb(vl3 vl3Var) {
        this.mDecodeStreamCb = vl3Var;
    }

    private void setEncodeStateCb(jm3 jm3Var) {
        this.mEncodeStateCb = jm3Var;
    }

    private void setEncodeStreamCb(wl3 wl3Var) {
        this.mEncodeStreamCb = wl3Var;
    }

    private void startDecodeFileThread(String str, String str2, OpusOption opusOption) {
        if (this.mDecodeFileThread == null) {
            jo0 jo0Var = new jo0(this, str, str2, opusOption, this.mDecodeStateCb, new pn3(this));
            this.mDecodeFileThread = jo0Var;
            jo0Var.start();
        }
    }

    private void startEncodeFileThread(String str, String str2, OpusOption opusOption) {
        if (this.mEncodeFileThread == null) {
            z71 z71Var = new z71(this, str, str2, opusOption, this.mEncodeStateCb, new rn3(this));
            this.mEncodeFileThread = z71Var;
            z71Var.start();
        }
    }

    private void stopAddDataThread() {
        o3 o3Var = this.mAddStreamDataThread;
        if (o3Var != null) {
            o3Var.h();
        }
    }

    private void stopAddEncodeDataThread() {
        o3 o3Var = this.mEncodeStreamDataThread;
        if (o3Var != null) {
            o3Var.h();
        }
    }

    private void stopDecodeFileThread() {
        jo0 jo0Var = this.mDecodeFileThread;
        if (jo0Var != null) {
            jo0Var.interrupt();
        }
    }

    private void stopEncodeFileThread() {
        z71 z71Var = this.mEncodeFileThread;
        if (z71Var != null) {
            z71Var.interrupt();
        }
    }

    private native int transcodingOggFile(long j, String str, String str2, OggConfigure oggConfigure);

    private native void transcodingOggStream(long j, int i, OggConfigure oggConfigure);

    private native boolean writeOpusStream(long j, byte[] bArr);

    public void decodeFile(String str, String str2, OpusOption opusOption, jm3 jm3Var) {
        if (this.mDecodeFileThread == null) {
            setDecodeStateCb(jm3Var);
            startDecodeFileThread(str, str2, opusOption);
        } else if (jm3Var != null) {
            jm3Var.onError(-1003, "In process, please wait.");
        }
    }

    public void encodeFile(String str, String str2, OpusOption opusOption, jm3 jm3Var) {
        if (this.mEncodeFileThread == null) {
            setEncodeStateCb(jm3Var);
            startEncodeFileThread(str, str2, opusOption);
        } else if (jm3Var != null) {
            jm3Var.onError(-1003, "In process, please wait.");
        }
    }

    public boolean isDecodeStream() {
        return getAudioStreamState(this.managerAddr) == 1;
    }

    public boolean isEncodeStream() {
        return getEncodeStreamState(this.managerAddr) == 1;
    }

    public boolean isTranscoding() {
        return getTranscodingStreamState(this.managerAddr) == 1;
    }

    @Override // defpackage.ao
    public boolean nativeAddAudioStream(int i, byte[] bArr) {
        logContent("nativeAddAudioStream", String.format(Locale.ENGLISH, "dataType : %d, data size : %d", Integer.valueOf(i), Integer.valueOf(bArr == null ? 0 : bArr.length)));
        long j = this.managerAddr;
        return i == 0 ? savePcmStream(bArr, j) : saveAudioStream(bArr, j);
    }

    @Override // defpackage.ao
    public int nativeDecodeFile(String str, String str2, OpusOption opusOption) {
        if (opusOption == null) {
            opusOption = new OpusOption();
        }
        return decodeAudioFile(str, str2, this.managerAddr, opusOption);
    }

    public void nativeDecodeStream(int i) {
        nativeDecodeStream(i, new OpusOption());
    }

    @Override // defpackage.ao
    public int nativeEncodeFile(String str, String str2, OpusOption opusOption) {
        return encodeOpusFile(str, str2, this.managerAddr, opusOption);
    }

    public void onDecodeStreamReceive(int i, byte[] bArr) {
        if (this.mDecodeStreamCb == null) {
            return;
        }
        this.mDecodeStreamCb.c(bArr);
    }

    public void onEncodeStreamReceive(int i, byte[] bArr) {
        if (this.mEncodeStreamCb == null) {
            return;
        }
        this.mEncodeStreamCb.b(bArr);
    }

    public void onStateCallback(int i, int i2, int i3, String str) {
        switch (i) {
            case 1:
            case 5:
                if (this.mDecodeStateCb != null) {
                    if (i2 == 0) {
                        this.mDecodeStateCb.a(str);
                        break;
                    } else if (i2 == 1) {
                        this.mDecodeStateCb.onStart();
                        break;
                    } else if (i2 == 2) {
                        this.mDecodeStateCb.onError(i3, str);
                        break;
                    }
                }
                break;
            case 2:
                if (this.mEncodeStateCb != null) {
                    if (i2 == 0) {
                        this.mEncodeStateCb.a(str);
                        break;
                    } else if (i2 == 1) {
                        this.mEncodeStateCb.onStart();
                        break;
                    } else if (i2 == 2) {
                        this.mEncodeStateCb.onError(i3, str);
                        break;
                    }
                }
                break;
            case 3:
            case 6:
                if (this.mDecodeStreamCb != null) {
                    if (i2 == 0) {
                        this.mDecodeStreamCb.a(str);
                        break;
                    } else if (i2 == 1) {
                        this.mDecodeStreamCb.onStart();
                        break;
                    } else if (i2 == 2) {
                        this.mDecodeStreamCb.onError(i3, str);
                        break;
                    }
                }
                break;
            case 4:
                if (this.mEncodeStreamCb != null) {
                    if (i2 == 0) {
                        this.mEncodeStreamCb.a(str);
                        break;
                    } else if (i2 == 1) {
                        this.mEncodeStreamCb.onStart();
                        break;
                    } else if (i2 == 2) {
                        this.mEncodeStreamCb.onError(i3, str);
                        break;
                    }
                }
                break;
        }
    }

    public void release() {
        if (isDecodeStream()) {
            stopDecodeStream();
        }
        if (isEncodeStream()) {
            stopEncodeStream();
        }
        stopDecodeFileThread();
        stopEncodeFileThread();
        stopAddDataThread();
        stopAddEncodeDataThread();
        setDecodeStateCb(null);
        setDecodeStateCb(null);
        setDecodeStateCb(null);
        setEncodeStreamCb(null);
        if (nativeDestroy(this.managerAddr) == 0) {
            this.managerAddr = 0L;
        }
    }

    public void startDecodeStream(OpusOption opusOption, vl3 vl3Var) {
        if (!isDecodeStream()) {
            setDecodeStreamCb(vl3Var);
            nativeDecodeStream(1, opusOption);
        } else if (vl3Var != null) {
            vl3Var.onError(-1003, "Decoding Stream is working, please don't open again.");
        }
    }

    public void startEncodeStream(OpusOption opusOption, wl3 wl3Var) {
        if (!isEncodeStream()) {
            setEncodeStreamCb(wl3Var);
            encodeOpusStream(1, this.managerAddr, opusOption);
        } else if (wl3Var != null) {
            wl3Var.onError(-1003, "Encoding Stream is working, please don't open again.");
        }
    }

    public void startTranscodingStream(OggConfigure oggConfigure, vl3 vl3Var) {
        if (!isTranscoding()) {
            setDecodeStreamCb(vl3Var);
            transcodingOggStream(this.managerAddr, 1, oggConfigure);
        } else if (vl3Var != null) {
            vl3Var.onError(-1003, z81.a(-1003));
        }
    }

    public void stopDecodeStream() {
        if (isDecodeStream()) {
            nativeDecodeStream(0, new OpusOption());
        }
    }

    public void stopEncodeStream() {
        if (isEncodeStream()) {
            encodeOpusStream(0, this.managerAddr, new OpusOption());
        }
    }

    public void stopTranscodingStream() {
        if (isTranscoding()) {
            transcodingOggStream(this.managerAddr, 0, null);
        }
    }

    public void transcodingOggFile(String str, String str2, OggConfigure oggConfigure, jm3 jm3Var) {
        if (!isTranscoding()) {
            setDecodeStateCb(jm3Var);
            Executors.newSingleThreadExecutor().submit(new nn3(this, str, str2, oggConfigure, jm3Var));
        } else if (jm3Var != null) {
            jm3Var.onError(-1003, z81.a(-1003));
        }
    }

    public void writeAudioStream(byte[] bArr) {
        if (isDecodeStream()) {
            addStreamData(bArr);
        }
    }

    public void writeEncodeStream(byte[] bArr) {
        if (isEncodeStream()) {
            addEncodeStreamData(bArr);
        }
    }

    public void writeTransCodingStream(byte[] bArr) {
        if (isTranscoding()) {
            writeOpusStream(this.managerAddr, bArr);
        }
    }

    public void nativeDecodeStream(int i, OpusOption opusOption) {
        decodeAudioStream(i, this.managerAddr, opusOption);
    }

    public int nativeEncodeFile(String str, String str2) {
        return nativeEncodeFile(str, str2, new OpusOption());
    }

    @Deprecated
    public int nativeDecodeFile(String str, String str2) {
        return nativeDecodeFile(str, str2, new OpusOption());
    }

    public void decodeFile(String str, String str2, jm3 jm3Var) {
        decodeFile(str, str2, new OpusOption(), jm3Var);
    }

    public void encodeFile(String str, String str2, jm3 jm3Var) {
        encodeFile(str, str2, new OpusOption(), jm3Var);
    }

    public void startDecodeStream(vl3 vl3Var) {
        startDecodeStream(new OpusOption(), vl3Var);
    }

    public void startEncodeStream(wl3 wl3Var) {
        startEncodeStream(new OpusOption(), wl3Var);
    }

    public void startTranscodingStream(vl3 vl3Var) {
        startTranscodingStream(new OggConfigure(), vl3Var);
    }

    public void transcodingOggFile(String str, String str2, jm3 jm3Var) {
        transcodingOggFile(str, str2, new OggConfigure(), jm3Var);
    }
}
