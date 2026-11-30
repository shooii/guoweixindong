package com.iflytek.sparkchain.core.asr;

import android.media.AudioRecord;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AudioRecorder {
    private static AudioRecorder mInstance;
    private final String TAG;
    private int audioFormat;
    private int bufferSize;
    private AudioRecorder$AudioDataCallback callback;
    private int channels;
    private AtomicBoolean isStart;
    private AudioRecord mRecorder;
    private String path;
    Runnable recordRunnable;
    private Thread recordThread;
    private int sampleRateInHz;

    public AudioRecorder(int i, int i2, int i3) {
        this.TAG = "AudioRecorder";
        this.sampleRateInHz = 16000;
        this.audioFormat = 2;
        this.channels = 16;
        this.isStart = new AtomicBoolean();
        this.path = "/sdcard/iflytek/audio.wav";
        this.recordRunnable = new AudioRecorder$1(this);
        this.sampleRateInHz = i;
        this.audioFormat = i2;
        this.channels = i3;
        this.bufferSize = AudioRecord.getMinBufferSize(i, i3, i2);
        this.mRecorder = new AudioRecord(1, i, i3, i2, this.bufferSize);
    }

    public static /* synthetic */ AudioRecord access$000(AudioRecorder audioRecorder) {
        return audioRecorder.mRecorder;
    }

    public static /* synthetic */ AudioRecord access$002(AudioRecorder audioRecorder, AudioRecord audioRecord) {
        audioRecorder.mRecorder = audioRecord;
        return audioRecord;
    }

    public static /* synthetic */ int access$100(AudioRecorder audioRecorder) {
        return audioRecorder.bufferSize;
    }

    public static /* synthetic */ AtomicBoolean access$200(AudioRecorder audioRecorder) {
        return audioRecorder.isStart;
    }

    public static /* synthetic */ AudioRecorder$AudioDataCallback access$300(AudioRecorder audioRecorder) {
        return audioRecorder.callback;
    }

    public static AudioRecorder getInstance() {
        AudioRecorder audioRecorder;
        AudioRecorder audioRecorder2 = mInstance;
        if (audioRecorder2 != null) {
            return audioRecorder2;
        }
        synchronized (AudioRecorder.class) {
            try {
                audioRecorder = mInstance;
                if (audioRecorder == null) {
                    audioRecorder = new AudioRecorder();
                    mInstance = audioRecorder;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return audioRecorder;
    }

    private void startThread() {
        destroyThread();
        this.isStart.set(true);
        if (this.recordThread == null) {
            Thread thread = new Thread(this.recordRunnable);
            this.recordThread = thread;
            thread.start();
        }
    }

    public void destroyThread() {
        synchronized (this) {
            try {
                try {
                    try {
                        this.isStart.set(false);
                        Thread thread = this.recordThread;
                        if (thread != null) {
                            try {
                                if (thread.isAlive()) {
                                    try {
                                        this.recordThread.interrupt();
                                        this.recordThread.join();
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                    this.recordThread = null;
                                }
                            } catch (Throwable th) {
                                this.recordThread = null;
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                this.recordThread = null;
            } catch (Throwable th3) {
                this.recordThread = null;
                throw th3;
            }
        }
    }

    public void registerCallBack(AudioRecorder$AudioDataCallback audioRecorder$AudioDataCallback) {
        this.callback = audioRecorder$AudioDataCallback;
    }

    public void startRecord() {
        try {
            startThread();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stopRecord() {
        destroyThread();
        synchronized (this) {
            try {
                try {
                    try {
                        if (this.callback != null) {
                            this.callback = null;
                        }
                        AudioRecord audioRecord = this.mRecorder;
                        if (audioRecord != null) {
                            if (audioRecord.getState() == 1) {
                                this.mRecorder.stop();
                            }
                            AudioRecord audioRecord2 = this.mRecorder;
                            if (audioRecord2 != null) {
                                audioRecord2.release();
                            }
                            this.mRecorder = null;
                        }
                        if (mInstance != null) {
                            mInstance = null;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    mInstance = null;
                } catch (Throwable th) {
                    mInstance = null;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void writeDataToFile(String str, byte[] bArr, boolean z) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                file.createNewFile();
            }
            FileChannel channel = new FileOutputStream(str, z).getChannel();
            channel.write(ByteBuffer.wrap(bArr));
            channel.force(true);
            channel.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            Log.e("AudioRecorder", "writeFile:" + e2.toString());
        }
    }

    public AudioRecorder() {
        this(16000, 2, 16);
    }
}
