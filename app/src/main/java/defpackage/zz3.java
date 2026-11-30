package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.k2fsa.sherpa.onnx.FeatureConfig;
import com.k2fsa.sherpa.onnx.OfflineModelConfig;
import com.k2fsa.sherpa.onnx.OfflineQwen3AsrModelConfig;
import com.k2fsa.sherpa.onnx.OfflineRecognizer;
import com.k2fsa.sherpa.onnx.OfflineRecognizerConfig;
import com.k2fsa.sherpa.onnx.OfflineStream;
import com.k2fsa.sherpa.onnx.SileroVadModelConfig;
import com.k2fsa.sherpa.onnx.Vad;
import com.k2fsa.sherpa.onnx.VadModelConfig;
import com.umeng.analytics.pro.bc;
import com.umeng.analytics.pro.bv;
import java.io.File;
import java.io.FileInputStream;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.bitdynamic.bitdynamicapp.model.SherpaModelInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class zz3 {
    public static boolean j = false;
    public Context a;
    public OfflineRecognizer b;
    public Vad c;
    public zz3$a g;
    public static final Object i = new Object();
    public static final String[] k = {"encoder.int8.onnx", "decoder.int8.onnx", "conv_frontend.onnx"};
    public boolean d = false;
    public volatile boolean e = false;
    public final ExecutorService f = Executors.newSingleThreadExecutor();
    public SherpaModelInfo h = null;

    public zz3(Context context) {
        this.a = context;
    }

    public static /* synthetic */ void a(zz3 zz3Var, float[] fArr, zz3$a zz3_a) {
        zz3Var.l(fArr, zz3_a);
    }

    public final String b(String str, String str2) {
        Map mapQ = q(str2);
        File file = new File(str);
        for (String str3 : k) {
            File file2 = new File(file, str3);
            if (!file2.isFile() || file2.length() == 0) {
                return str3 + " 缺失";
            }
            long[] jArr = (long[]) mapQ.get(str3);
            if (jArr != null) {
                if (file2.length() != jArr[0]) {
                    file2.length();
                    long j2 = jArr[0];
                    return str3 + " 大小不符(" + file2.length() + "/" + jArr[0] + ")";
                }
                if (e(file2) != jArr[1]) {
                    return str3 + " 内容损坏";
                }
            }
        }
        return null;
    }

    public synchronized void c(float[] fArr) {
        Vad vad;
        try {
            if (this.b != null && (vad = this.c) != null && this.d) {
                vad.acceptWaveform(fArr);
                d(this.c);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final void d(Vad vad) {
        while (!vad.empty()) {
            this.f.execute(new yz3(this, vad.front().getSamples(), this.g));
            vad.pop();
        }
    }

    public final long e(File file) {
        CRC32 crc32 = new CRC32();
        byte[] bArr = new byte[65536];
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                try {
                    int i2 = fileInputStream.read(bArr);
                    if (i2 <= 0) {
                        fileInputStream.close();
                        return crc32.getValue();
                    }
                    crc32.update(bArr, 0, i2);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
                e.getMessage();
                return -1L;
            }
        } catch (Exception e) {
            e.getMessage();
            return -1L;
        }
    }

    public synchronized void f() {
        Vad vad = this.c;
        if (vad == null || !this.d) {
            return;
        }
        try {
            vad.flush();
            d(vad);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public synchronized void g(Runnable runnable) {
        f();
        if (runnable == null) {
            return;
        }
        try {
            this.f.execute(runnable);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public boolean h() {
        synchronized (i) {
            this.d = false;
            try {
                SherpaModelInfo sherpaModelInfo = this.h;
                if (sherpaModelInfo != null && sherpaModelInfo.getRecognizerType() != 1) {
                    j();
                    if (!this.e) {
                        k();
                        this.d = true;
                        return this.d;
                    }
                    OfflineRecognizer offlineRecognizer = this.b;
                    if (offlineRecognizer != null) {
                        offlineRecognizer.release();
                        this.b = null;
                    }
                    return false;
                }
                return false;
            } catch (Exception e) {
                e.getMessage();
                e.printStackTrace();
            }
        }
    }

    public final void i(OfflineRecognizerConfig offlineRecognizerConfig, String str) {
        OfflineQwen3AsrModelConfig offlineQwen3AsrModelConfig = new OfflineQwen3AsrModelConfig();
        offlineQwen3AsrModelConfig.setEncoder(str + "/encoder.int8.onnx");
        offlineQwen3AsrModelConfig.setDecoder(str + "/decoder.int8.onnx");
        offlineQwen3AsrModelConfig.setConvFrontend(str + "/conv_frontend.onnx");
        offlineQwen3AsrModelConfig.setTokenizer(str + "/tokenizer");
        offlineQwen3AsrModelConfig.setMaxNewTokens(512);
        offlineQwen3AsrModelConfig.setMaxTotalLen(512);
        offlineQwen3AsrModelConfig.setSeed(42);
        offlineQwen3AsrModelConfig.setTopP(0.8f);
        offlineQwen3AsrModelConfig.setTemperature(1.0E-6f);
        OfflineModelConfig offlineModelConfig = new OfflineModelConfig();
        offlineModelConfig.setQwen3Asr(offlineQwen3AsrModelConfig);
        offlineModelConfig.setNumThreads(2);
        offlineModelConfig.setProvider(bv.w);
        offlineRecognizerConfig.setModelConfig(offlineModelConfig);
    }

    public final void j() throws Exception {
        OfflineRecognizerConfig offlineRecognizerConfig = new OfflineRecognizerConfig();
        String str = g85.j(this.a).getAbsolutePath() + "/";
        String strConcat = str.concat(this.h.getPath().substring(0, this.h.getPath().indexOf(".zip")));
        String str2 = str + this.h.getPath();
        String strB = b(strConcat, str2);
        if (strB != null) {
            if (j) {
                throw new Exception("模型文件不完整: " + strB + "，压缩包可能已损坏，请清理缓存后重新下载");
            }
            File file = new File(strConcat);
            if (file.exists()) {
                g85.c(file);
            }
            if (!new File(str2).exists()) {
                throw new Exception("模型文件不完整: " + strB + "，且压缩包不存在");
            }
            ji5.a(str2, str);
            String strB2 = b(strConcat, str2);
            if (strB2 != null) {
                j = true;
                throw new Exception("模型文件不完整: " + strB2 + "，压缩包可能已损坏，请清理缓存后重新下载");
            }
        }
        i(offlineRecognizerConfig, strConcat);
        FeatureConfig featureConfig = new FeatureConfig();
        featureConfig.setSampleRate(16000);
        featureConfig.setFeatureDim(bc.d);
        offlineRecognizerConfig.setFeatConfig(featureConfig);
        this.b = new OfflineRecognizer(null, offlineRecognizerConfig);
    }

    public final void k() {
        VadModelConfig vadModelConfig = new VadModelConfig();
        SileroVadModelConfig sileroVadModelConfig = new SileroVadModelConfig();
        sileroVadModelConfig.setModel("silero_vad.onnx");
        sileroVadModelConfig.setThreshold(0.5f);
        sileroVadModelConfig.setMinSpeechDuration(0.2f);
        sileroVadModelConfig.setMinSilenceDuration(0.6f);
        sileroVadModelConfig.setMaxSpeechDuration(10.0f);
        sileroVadModelConfig.setWindowSize(512);
        vadModelConfig.setSileroVadModelConfig(sileroVadModelConfig);
        vadModelConfig.setSampleRate(16000);
        vadModelConfig.setNumThreads(1);
        vadModelConfig.setProvider(bv.w);
        vadModelConfig.setDebug(false);
        this.c = new Vad(this.a.getAssets(), vadModelConfig);
    }

    public final /* synthetic */ void l(float[] fArr, zz3$a zz3_a) {
        String strN = n(fArr);
        if (TextUtils.isEmpty(strN) || zz3_a == null) {
            return;
        }
        zz3_a.c(strN);
    }

    public void m() {
        try {
            this.d = false;
            this.e = true;
            this.f.shutdown();
            Vad vad = this.c;
            if (vad != null) {
                vad.release();
                this.c.reset();
                this.c = null;
            }
            OfflineRecognizer offlineRecognizer = this.b;
            if (offlineRecognizer != null) {
                offlineRecognizer.release();
                this.b = null;
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final String n(float[] fArr) {
        OfflineRecognizer offlineRecognizer = this.b;
        if (offlineRecognizer == null || fArr == null || fArr.length == 0) {
            return "";
        }
        float fMax = 0.0f;
        for (float f : fArr) {
            fMax = Math.max(fMax, Math.abs(f));
        }
        if (fMax < 0.01f) {
            return "";
        }
        OfflineStream offlineStreamCreateStream = null;
        try {
            try {
                offlineStreamCreateStream = offlineRecognizer.createStream();
                offlineStreamCreateStream.acceptWaveform(fArr, 16000);
                offlineRecognizer.decode(offlineStreamCreateStream);
                String text = offlineRecognizer.getResult(offlineStreamCreateStream).getText();
                offlineStreamCreateStream.release();
                return text;
            } catch (Exception e) {
                e.getMessage();
                if (offlineStreamCreateStream != null) {
                    offlineStreamCreateStream.release();
                }
                return "";
            }
        } catch (Throwable th) {
            if (offlineStreamCreateStream != null) {
                offlineStreamCreateStream.release();
            }
            throw th;
        }
    }

    public void o(SherpaModelInfo sherpaModelInfo) {
        this.h = sherpaModelInfo;
    }

    public void p(zz3$a zz3_a) {
        this.g = zz3_a;
    }

    public final Map q(String str) {
        HashMap map = new HashMap();
        File file = new File(str);
        if (file.isFile()) {
            try {
                ZipFile zipFile = new ZipFile(file);
                try {
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                    while (enumerationEntries.hasMoreElements()) {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        for (String str2 : k) {
                            if (!zipEntryNextElement.getName().equals(str2)) {
                                if (zipEntryNextElement.getName().endsWith("/" + str2)) {
                                    if (zipEntryNextElement.getSize() > 0 && zipEntryNextElement.getCrc() >= 0) {
                                        map.put(str2, new long[]{zipEntryNextElement.getSize(), zipEntryNextElement.getCrc()});
                                    }
                                }
                            } else if (zipEntryNextElement.getSize() > 0) {
                                map.put(str2, new long[]{zipEntryNextElement.getSize(), zipEntryNextElement.getCrc()});
                            }
                        }
                    }
                    zipFile.close();
                } catch (Throwable th) {
                    try {
                        zipFile.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Exception e) {
                e.getMessage();
            }
            if (map.size() < k.length) {
                Objects.toString(map.keySet());
            }
        }
        return map;
    }
}
