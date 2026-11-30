package com.iflytek.sparkchain.media.record;

import android.media.AudioRecord;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.iflytek.sparkchain.core.media.record.PcmRecorder$PcmRecordListener;
import com.iflytek.sparkchain.media.RecorderHelper$Params;
import com.iflytek.sparkchain.media.speech.SpeechError;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class PcmRecorder extends Thread {
    public static final int MSG_RELEASE_RECORD = 2;
    public static final int MSG_START_RECORD = 0;
    public static final int MSG_STOP_RECORD = 1;
    public static final int RATE16K = 16000;
    public static final int READ_INTERVAL40MS = 40;
    private static final int RECORD_BUFFER_TIMES_FOR_FRAME = 4;
    private static final String TAG = "PcmRecorder";
    private PcmRecorder$startFinishListener finishListener;
    private int mAudioSource;
    public Handler mRecordHandle;
    private final short DEFAULT_BIT_SAMPLES = 16;
    private byte[] mDataBuffer = null;
    private AudioRecord mRecorder = null;
    private b mOutListener = null;
    private AtomicBoolean exit = new AtomicBoolean(false);
    private double checkDataSum = 0.0d;
    private double checkStandDev = 0.0d;
    private int mRate = 16000;
    private int mInterval = 40;
    private int mReadInterval = 40;
    private short mChannel = 1;
    private int audioFormat = 2;
    private int mBufferSize = 0;

    public PcmRecorder(RecorderHelper$Params recorderHelper$Params, b bVar) {
        setListener(bVar);
        init(recorderHelper$Params.getSource(), recorderHelper$Params.getRate(), recorderHelper$Params.getChannel(), recorderHelper$Params.getFormat(), recorderHelper$Params.getSize());
    }

    public static /* synthetic */ void access$1000(PcmRecorder pcmRecorder, boolean z) {
        pcmRecorder.stop(z);
    }

    public static /* synthetic */ void access$1100(PcmRecorder pcmRecorder) {
        pcmRecorder.release();
    }

    public static /* synthetic */ b access$1200(PcmRecorder pcmRecorder) {
        return pcmRecorder.mOutListener;
    }

    public static /* synthetic */ AtomicBoolean access$500(PcmRecorder pcmRecorder) {
        return pcmRecorder.exit;
    }

    public static /* synthetic */ AudioRecord access$600(PcmRecorder pcmRecorder) {
        return pcmRecorder.mRecorder;
    }

    public static /* synthetic */ void access$700(PcmRecorder pcmRecorder) throws InterruptedException, SpeechError {
        pcmRecorder.initRetry();
    }

    public static /* synthetic */ void access$800(PcmRecorder pcmRecorder) throws InterruptedException, SpeechError {
        pcmRecorder.startRetry();
    }

    public static /* synthetic */ void access$900(PcmRecorder pcmRecorder) throws InterruptedException, SpeechError {
        pcmRecorder.startRecord();
    }

    private int calculateVolume(byte[] bArr) {
        double dAbs = 0.0d;
        for (int i = 0; i < bArr.length; i += 2) {
            int i2 = (bArr[i] & 255) + ((bArr[i + 1] & 255) << 8);
            if (i2 >= 32768) {
                i2 = 65535 - i2;
            }
            dAbs += (double) Math.abs(i2);
        }
        return (int) (Math.log10(((dAbs / ((double) bArr.length)) / 2.0d) + 1.0d) * 10.0d);
    }

    private double checkAudio(byte[] bArr, int i) {
        double dPow = 0.0d;
        if (bArr == null || i <= 0) {
            return 0.0d;
        }
        double d = 0.0d;
        for (byte b : bArr) {
            d += (double) b;
        }
        double length = d / ((double) bArr.length);
        for (byte b2 : bArr) {
            dPow += Math.pow(((double) b2) - length, 2.0d);
        }
        return Math.sqrt(dPow / ((double) (bArr.length - 1)));
    }

    private void init(int i, int i2, short s, int i3, int i4) {
        this.mAudioSource = i;
        this.mRate = i2;
        this.mChannel = s;
        this.audioFormat = i3;
        this.mBufferSize = i4;
        int i5 = this.mInterval;
        if (i5 < 40 || i5 > 100) {
            this.mInterval = 40;
        }
        this.mReadInterval = 10;
        setPriority(10);
        setFinishListener(new PcmRecorder$1(this));
        start();
    }

    private void initRetry() throws InterruptedException, SpeechError {
        if (this.exit.get()) {
            return;
        }
        try {
            initRecord(this.mChannel, this.mRate, this.mInterval, this.audioFormat, this.mBufferSize);
        } catch (Exception unused) {
            Thread.sleep(40L);
            throw new SpeechError(ErrorCode.ERROR_AUDIO_RECORD);
        }
    }

    private int readRecordData() throws SpeechError {
        b bVar;
        String str;
        AudioRecord audioRecord = this.mRecorder;
        if (audioRecord == null) {
            str = "mRecorder is null";
        } else {
            if (this.mOutListener != null) {
                byte[] bArr = this.mDataBuffer;
                int i = audioRecord.read(bArr, 0, bArr.length);
                if (i > 0 && (bVar = this.mOutListener) != null) {
                    bVar.onBuffer(this.mDataBuffer, 0, i);
                    this.mOutListener.onDecibel(calculateVolume(this.mDataBuffer));
                    return i;
                }
                if (i >= 0) {
                    return i;
                }
                Log.e(TAG, "Record read data error: " + i);
                b bVar2 = this.mOutListener;
                if (bVar2 != null) {
                    bVar2.onError(new SpeechError(ErrorCode.ERROR_AUDIO_RECORD));
                }
                throw new SpeechError(ErrorCode.ERROR_AUDIO_RECORD);
            }
            str = "mOutListener is null";
        }
        Log.e(TAG, str);
        return 0;
    }

    private void release() {
        synchronized (this) {
            try {
                AudioRecord audioRecord = this.mRecorder;
                if (audioRecord != null) {
                    audioRecord.release();
                    this.mRecorder = null;
                    b bVar = this.mOutListener;
                    if (bVar != null) {
                        bVar.onRelease();
                        this.mOutListener = null;
                    }
                }
            } catch (Exception e) {
                Log.e(TAG, "Exception：" + e.toString());
            }
        }
    }

    private void startRecord() throws InterruptedException, SpeechError {
        b bVar = this.mOutListener;
        boolean z = true;
        if (bVar != null) {
            bVar.onStart(true);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (!this.exit.get()) {
            int recordData = readRecordData();
            if (z) {
                this.checkDataSum += (double) recordData;
                double d = this.checkStandDev;
                byte[] bArr = this.mDataBuffer;
                this.checkStandDev = d + checkAudio(bArr, bArr.length);
                Log.e(TAG, "checkAudio:checkStandDev=" + this.checkStandDev);
                if (System.currentTimeMillis() - jCurrentTimeMillis >= 1000) {
                    if (this.checkDataSum == 0.0d || this.checkStandDev == 0.0d) {
                        Log.e(TAG, "checkDataSum=" + this.checkDataSum + ",checkStandDev=" + this.checkStandDev);
                        Log.e(TAG, "cannot get record permission, get invalid audio data.");
                        throw new SpeechError(ErrorCode.ERROR_AUDIO_RECORD);
                    }
                    z = false;
                }
            }
            if (this.mDataBuffer.length > recordData) {
                Thread.sleep(this.mReadInterval);
            }
        }
    }

    private void startRetry() throws InterruptedException, SpeechError {
        int i = 0;
        while (!this.exit.get()) {
            try {
                this.mRecorder.startRecording();
                if (this.mRecorder.getRecordingState() == 3) {
                    return;
                }
                Log.e(TAG, "recorder state is not recoding");
                throw new SpeechError(ErrorCode.ERROR_AUDIO_RECORD);
            } catch (Exception unused) {
                i++;
                if (i >= 10) {
                    Log.e(TAG, "recoder start failed");
                    throw new SpeechError(ErrorCode.ERROR_AUDIO_RECORD);
                }
                Thread.sleep(40L);
            }
        }
    }

    private void stop(boolean z) {
        if (z) {
            synchronized (this) {
                try {
                    try {
                        AudioRecord audioRecord = this.mRecorder;
                        if (audioRecord != null) {
                            if (3 == audioRecord.getRecordingState() && 1 == this.mRecorder.getState()) {
                                this.mRecorder.release();
                                this.mRecorder = null;
                            }
                            b bVar = this.mOutListener;
                            if (bVar != null) {
                                bVar.onRelease();
                                this.mOutListener = null;
                            }
                        }
                    } catch (Exception e) {
                        Log.e(TAG, "Exception: " + e.toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void finalize() throws Throwable {
        releaseRecord();
        super.finalize();
    }

    public void initRecord(short s, int i, int i2, int i3, int i4) throws SpeechError {
        if (this.mRecorder != null) {
            release();
        }
        int i5 = (i2 * i) / 1000;
        int i6 = ((i5 * 64) * s) / 8;
        int i7 = s == 1 ? 2 : 3;
        int minBufferSize = AudioRecord.getMinBufferSize(i, i7, i3);
        AudioRecord audioRecord = new AudioRecord(this.mAudioSource, i, i7, i3, i6 < minBufferSize ? minBufferSize : i6);
        this.mRecorder = audioRecord;
        if (i4 == 0) {
            i4 = ((i5 * s) * 16) / 8;
        }
        this.mDataBuffer = new byte[i4];
        if (audioRecord.getState() != 1) {
            this.mRecorder.getState();
            b bVar = this.mOutListener;
            if (bVar != null) {
                bVar.onError(new SpeechError(ErrorCode.ERROR_AUDIO_RECORD));
            }
            throw new SpeechError(ErrorCode.ERROR_AUDIO_RECORD);
        }
    }

    public void releaseRecord() {
        if (this.mRecordHandle == null) {
            Log.e(TAG, "mRecordHandle is NULL");
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        this.mRecordHandle.sendMessage(messageObtain);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            initRetry();
            startRetry();
            Looper.prepare();
            this.mRecordHandle = new PcmRecorder$3(this);
            this.finishListener.onFinish();
            Looper.loop();
        } catch (Exception e) {
            Log.e("PcmRecord", "Exception：" + e.getMessage());
            b bVar = this.mOutListener;
            if (bVar != null) {
                bVar.onError(new SpeechError(ErrorCode.ERROR_AUDIO_RECORD));
            }
        }
    }

    public void setFinishListener(PcmRecorder$startFinishListener pcmRecorder$startFinishListener) {
        this.finishListener = pcmRecorder$startFinishListener;
    }

    public void setListener(PcmRecorder$PcmRecordListener pcmRecorder$PcmRecordListener) {
        this.mOutListener = new PcmRecorder$2(this, pcmRecorder$PcmRecordListener);
    }

    public void startRecording() {
        if (this.mRecordHandle == null) {
            Log.e(TAG, "mRecordHandle is NULL");
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        this.mRecordHandle.sendMessage(messageObtain);
    }

    public void stopRecord(boolean z) {
        if (this.mRecordHandle == null) {
            Log.e(TAG, "mRecordHandle is NULL");
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = Boolean.valueOf(z);
        this.exit.set(true);
        this.mRecordHandle.sendMessage(messageObtain);
    }

    public void setListener(b bVar) {
        this.mOutListener = bVar;
    }

    public PcmRecorder(PcmRecorder$Builder pcmRecorder$Builder, PcmRecorder$PcmRecordListener pcmRecorder$PcmRecordListener) {
        setListener(pcmRecorder$PcmRecordListener);
        init(PcmRecorder$Builder.access$000(pcmRecorder$Builder), PcmRecorder$Builder.access$100(pcmRecorder$Builder), PcmRecorder$Builder.access$200(pcmRecorder$Builder), PcmRecorder$Builder.access$300(pcmRecorder$Builder), PcmRecorder$Builder.access$400(pcmRecorder$Builder));
    }
}
