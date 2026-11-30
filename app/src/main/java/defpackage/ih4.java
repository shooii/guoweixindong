package defpackage;

import android.content.Context;
import android.media.AudioAttributes$Builder;
import android.media.AudioFormat$Builder;
import android.media.AudioTrack;
import android.media.AudioTrack$Builder;
import android.util.Log;
import com.k2fsa.sherpa.onnx.GenerationConfig;
import com.k2fsa.sherpa.onnx.OfflineTts;
import com.k2fsa.sherpa.onnx.OfflineTtsConfig;
import com.k2fsa.sherpa.onnx.OfflineTtsKokoroModelConfig;
import com.k2fsa.sherpa.onnx.OfflineTtsMatchaModelConfig;
import com.k2fsa.sherpa.onnx.OfflineTtsModelConfig;
import com.k2fsa.sherpa.onnx.OfflineTtsSupertonicModelConfig;
import io.netty.util.internal.StringUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import net.bitdynamic.bitdynamicapp.model.SherpaModelInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ih4 {
    public Context a;
    public OfflineTts b;
    public AudioTrack d;
    public int f;
    public ExecutorService n;
    public Thread o;
    public SherpaModelInfo c = null;
    public boolean e = false;
    public final BlockingQueue g = new LinkedBlockingQueue();
    public final ConcurrentHashMap h = new ConcurrentHashMap();
    public final AtomicInteger i = new AtomicInteger(0);
    public final AtomicInteger j = new AtomicInteger(0);
    public final Object k = new Object();
    public final Object l = new Object();
    public long m = 0;
    public volatile boolean p = false;
    public volatile boolean q = false;
    public final AtomicInteger r = new AtomicInteger(0);

    public ih4(Context context) {
        this.a = context;
    }

    public static /* synthetic */ void a(ih4 ih4Var) {
        ih4Var.l();
    }

    public static /* synthetic */ void b(ih4 ih4Var) {
        ih4Var.r();
    }

    public static void c(StringBuilder sb, List list) {
        String strTrim = sb.toString().trim();
        if (!strTrim.isEmpty()) {
            list.add(strTrim);
        }
        sb.setLength(0);
    }

    public static List q(String str) {
        int i;
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            return arrayList;
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            sb.append(cCharAt);
            boolean z = true;
            boolean z2 = "。！？；!?;".indexOf(cCharAt) >= 0;
            if (cCharAt == '.') {
                if (i2 > 0 && (i = i2 + 1) < str.length() && Character.isDigit(str.charAt(i2 - 1)) && Character.isDigit(str.charAt(i))) {
                    z = false;
                }
                z2 = z;
            }
            if (z2) {
                c(sb, arrayList);
            } else if (sb.length() >= 120) {
                char[] cArr = {65292, StringUtil.COMMA, 12289, 65306, ':'};
                int length = -1;
                for (int i3 = 0; i3 < 5; i3++) {
                    length = Math.max(length, sb.lastIndexOf(String.valueOf(cArr[i3])));
                }
                if (length < 40) {
                    length = sb.lastIndexOf(" ");
                }
                if (length < 40) {
                    length = sb.length();
                }
                String strTrim = sb.substring(0, length).trim();
                if (!strTrim.isEmpty()) {
                    arrayList.add(strTrim);
                }
                sb.delete(0, length);
            }
        }
        c(sb, arrayList);
        return arrayList;
    }

    public final void d() {
        if (this.p) {
            return;
        }
        synchronized (this) {
            try {
                if (this.p) {
                    return;
                }
                this.p = true;
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                this.n = executorServiceNewSingleThreadExecutor;
                executorServiceNewSingleThreadExecutor.execute(new gh4(this));
                Thread thread = new Thread(new hh4(this), "TtsPlayback");
                this.o = thread;
                thread.start();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        try {
            i();
            f();
        } catch (Exception e) {
            Log.e("AABB", "init error：" + e.getMessage());
            e.printStackTrace();
        }
    }

    public final void f() {
        int iSampleRate = this.b.sampleRate();
        this.f = iSampleRate;
        int minBufferSize = AudioTrack.getMinBufferSize(iSampleRate, 4, 4);
        if (minBufferSize <= 0) {
            minBufferSize = (this.f * 4) / 4;
        }
        this.d = new AudioTrack$Builder().setAudioAttributes(new AudioAttributes$Builder().setUsage(1).setContentType(2).build()).setAudioFormat(new AudioFormat$Builder().setEncoding(4).setSampleRate(this.f).setChannelMask(4).build()).setBufferSizeInBytes(Math.max(minBufferSize * 2, (this.f * 4) / 4)).setPerformanceMode(1).setTransferMode(1).build();
    }

    public final void g(String str, OfflineTtsConfig offlineTtsConfig) {
        try {
            OfflineTtsKokoroModelConfig offlineTtsKokoroModelConfig = new OfflineTtsKokoroModelConfig();
            offlineTtsKokoroModelConfig.setModel(str + "/model.onnx");
            offlineTtsKokoroModelConfig.setVoices(str + "/voices.bin");
            offlineTtsKokoroModelConfig.setTokens(str + "/tokens.txt");
            offlineTtsKokoroModelConfig.setDataDir(str + "/espeak-ng-data");
            if (new File(str + "/dict").exists()) {
                offlineTtsKokoroModelConfig.setDictDir(str + "/dict");
            }
            if (new File(str + "/lexicon-us-en.txt").exists()) {
                if (new File(str + "/lexicon-zh.txt").exists()) {
                    offlineTtsKokoroModelConfig.setLexicon(str + "/lexicon-us-en.txt," + str + "/lexicon-zh.txt");
                }
            }
            OfflineTtsModelConfig offlineTtsModelConfig = new OfflineTtsModelConfig();
            offlineTtsModelConfig.setKokoro(offlineTtsKokoroModelConfig);
            offlineTtsConfig.setModel(offlineTtsModelConfig);
            if (new File(str + "/phone-zh.fst").exists()) {
                offlineTtsConfig.setRuleFsts(str + "/phone-zh.fst," + str + "/date-zh.fst," + str + "/number-zh.fst");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void h(String str, OfflineTtsConfig offlineTtsConfig) {
        OfflineTtsMatchaModelConfig offlineTtsMatchaModelConfig = new OfflineTtsMatchaModelConfig();
        offlineTtsMatchaModelConfig.setAcousticModel(str + "/model-steps-3.onnx");
        offlineTtsMatchaModelConfig.setVocoder(str + "/vocos-16khz-univ.onnx");
        offlineTtsMatchaModelConfig.setLexicon(str + "/lexicon.txt");
        offlineTtsMatchaModelConfig.setTokens(str + "/tokens.txt");
        offlineTtsMatchaModelConfig.setDataDir(str + "/espeak-ng-data");
        OfflineTtsModelConfig offlineTtsModelConfig = new OfflineTtsModelConfig();
        offlineTtsModelConfig.setMatcha(offlineTtsMatchaModelConfig);
        offlineTtsConfig.setModel(offlineTtsModelConfig);
        offlineTtsConfig.setRuleFsts(str + "/phone-zh.fst," + str + "/date-zh.fst," + str + "/number-zh.fst");
    }

    public final void i() throws Exception {
        try {
            String str = g85.j(this.a).getAbsolutePath() + "/";
            String strConcat = str.concat(this.c.getPath().substring(0, this.c.getPath().indexOf(".zip")));
            if (!new File(strConcat).exists()) {
                String str2 = str + this.c.getPath();
                if (!new File(str2).exists()) {
                    throw new Exception("模型不存在");
                }
                ji5.a(str2, str);
            }
            if (!new File(strConcat).exists()) {
                throw new Exception("模型不存在");
            }
            OfflineTtsConfig offlineTtsConfig = new OfflineTtsConfig();
            if (this.c.getModelType() == 1) {
                h(strConcat, offlineTtsConfig);
            } else if (this.c.getModelType() == 0) {
                j(strConcat, offlineTtsConfig);
            } else if (this.c.getModelType() == 2) {
                g(strConcat, offlineTtsConfig);
            }
            this.b = new OfflineTts(null, offlineTtsConfig);
            if (this.c.getModelType() == 0) {
                pw3.T(true);
            } else if (this.c.getModelType() == 1) {
                pw3.L(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    public final void j(String str, OfflineTtsConfig offlineTtsConfig) {
        try {
            OfflineTtsSupertonicModelConfig offlineTtsSupertonicModelConfig = new OfflineTtsSupertonicModelConfig();
            offlineTtsSupertonicModelConfig.setDurationPredictor(str + "/duration_predictor.int8.onnx");
            offlineTtsSupertonicModelConfig.setTextEncoder(str + "/text_encoder.int8.onnx");
            offlineTtsSupertonicModelConfig.setVectorEstimator(str + "/vector_estimator.int8.onnx");
            offlineTtsSupertonicModelConfig.setVocoder(str + "/vocoder.int8.onnx");
            offlineTtsSupertonicModelConfig.setTtsJson(str + "/tts.json");
            offlineTtsSupertonicModelConfig.setUnicodeIndexer(str + "/unicode_indexer.bin");
            offlineTtsSupertonicModelConfig.setVoiceStyle(str + "/voice.bin");
            OfflineTtsModelConfig offlineTtsModelConfig = new OfflineTtsModelConfig();
            offlineTtsModelConfig.setSupertonic(offlineTtsSupertonicModelConfig);
            offlineTtsConfig.setModel(offlineTtsModelConfig);
        } catch (Exception e) {
            e.getMessage();
            e.getMessage();
        }
    }

    public boolean k() {
        return this.b != null;
    }

    public final void l() {
        boolean z;
        int i;
        float[] fArr;
        boolean z2;
        while (this.p) {
            int i2 = this.j.get();
            ih4$b ih4_b = (ih4$b) this.h.get(Integer.valueOf(i2));
            if (ih4_b == null) {
                synchronized (this.k) {
                    try {
                        if (this.h.get(Integer.valueOf(i2)) == null) {
                            try {
                                this.k.wait(50L);
                            } catch (InterruptedException unused) {
                                return;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            AudioTrack audioTrack = this.d;
            if (audioTrack == null) {
                return;
            }
            if (audioTrack.getPlayState() != 3) {
                audioTrack.play();
            }
            if (audioTrack.getChannelCount() > 1) {
                int i3 = ih4_b.b;
                if (i3 == 1) {
                    audioTrack.setStereoVolume(1.0f, 0.0f);
                } else if (i3 == 0) {
                    audioTrack.setStereoVolume(0.0f, 1.0f);
                }
            }
            while (this.p && audioTrack == this.d) {
                synchronized (ih4_b) {
                    try {
                        z2 = ih4_b.d || ih4_b.c >= (this.f * 3) / 10;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (z2) {
                    break;
                }
                try {
                    Thread.sleep(20L);
                } catch (InterruptedException unused2) {
                    return;
                }
            }
            int i4 = ih4_b.b;
            int i5 = 0;
            while (this.p && audioTrack == this.d) {
                synchronized (ih4_b) {
                    try {
                        z = ih4_b.d;
                        if (i5 < ih4_b.a.size()) {
                            i = i5 + 1;
                            fArr = (float[]) ih4_b.a.get(i5);
                        } else {
                            i = i5;
                            fArr = null;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                if (fArr != null) {
                    try {
                        audioTrack.write(fArr, 0, fArr.length, 0);
                        this.m += (long) fArr.length;
                    } catch (Exception e) {
                        Log.e("AABB", "播放失败[" + i2 + "]: " + e.getMessage());
                    }
                } else if (z) {
                    break;
                } else {
                    Thread.sleep(20L);
                }
                i5 = i;
            }
            this.h.remove(Integer.valueOf(i2));
            this.j.incrementAndGet();
            if (this.i.get() <= i2 + 1) {
                long jCurrentTimeMillis = System.currentTimeMillis() + 3000;
                while (this.p && audioTrack == this.d && audioTrack.getPlaybackHeadPosition() < this.m && System.currentTimeMillis() < jCurrentTimeMillis) {
                    Thread.sleep(10L);
                }
                audioTrack.getPlaybackHeadPosition();
                audioTrack.getUnderrunCount();
                try {
                    audioTrack.pause();
                    audioTrack.flush();
                } catch (Exception e2) {
                    Log.w("AABB", "重置播放流失败: " + e2.getMessage());
                }
                this.m = 0L;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0078 A[Catch: Exception -> 0x0065, TryCatch #0 {Exception -> 0x0065, blocks: (B:6:0x0011, B:8:0x005e, B:15:0x006d, B:17:0x0078, B:18:0x007b, B:20:0x0086, B:21:0x008a, B:22:0x0091, B:13:0x0067), top: B:26:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0086 A[Catch: Exception -> 0x0065, TryCatch #0 {Exception -> 0x0065, blocks: (B:6:0x0011, B:8:0x005e, B:15:0x006d, B:17:0x0078, B:18:0x007b, B:20:0x0086, B:21:0x008a, B:22:0x0091, B:13:0x0067), top: B:26:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x008a A[Catch: Exception -> 0x0065, TryCatch #0 {Exception -> 0x0065, blocks: (B:6:0x0011, B:8:0x005e, B:15:0x006d, B:17:0x0078, B:18:0x007b, B:20:0x0086, B:21:0x008a, B:22:0x0091, B:13:0x0067), top: B:26:0x0011 }] */
    public void m() {
        File file;
        String[] strArr = {"supertonic-3.zip", "matcha-icefall-zh-en.zip"};
        for (int i = 0; i < 2; i++) {
            String str = strArr[i];
            try {
                String str2 = g85.j(this.a).getAbsolutePath() + "/";
                String str3 = str2 + "/" + str.substring(0, str.indexOf(".zip"));
                String str4 = str2 + "/" + str;
                if (str.equals("supertonic-3.zip")) {
                    if (pw3.v()) {
                        continue;
                    } else {
                        file = new File(str3);
                        if (file.exists()) {
                            g85.c(file);
                        }
                        if (new File(str4).exists()) {
                            throw new Exception("模型不存在");
                        }
                        ji5.a(str4, str2);
                    }
                } else if (pw3.l()) {
                    continue;
                } else {
                    file = new File(str3);
                    if (file.exists()) {
                        g85.c(file);
                    }
                    if (new File(str4).exists()) {
                        throw new Exception("模型不存在");
                    }
                    ji5.a(str4, str2);
                }
            } catch (Exception e) {
                e.getMessage();
                e.printStackTrace();
            }
        }
    }

    public void n() {
        try {
            this.q = true;
            this.p = false;
            ExecutorService executorService = this.n;
            if (executorService != null) {
                executorService.shutdownNow();
                try {
                    if (!this.n.awaitTermination(5L, TimeUnit.SECONDS)) {
                        Log.w("AABB", "synthesisPool未能在5秒内终止，继续等待ongoing calls...");
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
                this.n = null;
            }
            s();
            Thread thread = this.o;
            if (thread != null) {
                thread.interrupt();
                this.o = null;
            }
            synchronized (this.k) {
                this.k.notifyAll();
            }
            this.g.clear();
            this.h.clear();
            this.i.set(0);
            this.j.set(0);
            AudioTrack audioTrack = this.d;
            if (audioTrack != null) {
                audioTrack.release();
                this.d = null;
            }
            OfflineTts offlineTts = this.b;
            if (offlineTts != null) {
                offlineTts.release();
                this.b = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void o(SherpaModelInfo sherpaModelInfo) {
        this.c = sherpaModelInfo;
    }

    public void p(String str, String str2, int i) {
        if (this.q) {
            return;
        }
        for (String str3 : q(str2)) {
            this.g.offer(new ih4$c(this.i.getAndIncrement(), str, str3, i));
        }
        d();
    }

    public final void r() {
        while (this.p) {
            try {
                ih4$c ih4_c = (ih4$c) this.g.take();
                int i = ih4_c.a;
                this.r.incrementAndGet();
                ih4$b ih4_b = new ih4$b(ih4_c.d);
                this.h.put(Integer.valueOf(ih4_c.a), ih4_b);
                try {
                    try {
                        if (this.p) {
                            GenerationConfig generationConfig = new GenerationConfig();
                            generationConfig.setSid(0);
                            generationConfig.setSpeed(1.0f);
                            if (this.e) {
                                HashMap map = new HashMap();
                                map.put("lang", ih4_c.b);
                                generationConfig.setExtra(map);
                            }
                            synchronized (this.l) {
                                try {
                                    this.b.generateWithConfigAndCallback(ih4_c.c, generationConfig, new ih4$a(this, ih4_b));
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            synchronized (ih4_b) {
                                ih4_b.d = true;
                            }
                            this.r.decrementAndGet();
                            synchronized (this.r) {
                                this.r.notifyAll();
                            }
                            synchronized (this.k) {
                                this.k.notifyAll();
                            }
                        } else {
                            synchronized (ih4_b) {
                                ih4_b.d = true;
                            }
                            this.r.decrementAndGet();
                            synchronized (this.r) {
                                this.r.notifyAll();
                            }
                            synchronized (this.k) {
                                this.k.notifyAll();
                            }
                        }
                    } catch (Exception e) {
                        Log.e("AABB", "合成失败[" + ih4_c.a + "]: " + e.getMessage());
                        synchronized (ih4_b) {
                            ih4_b.d = true;
                            this.r.decrementAndGet();
                            synchronized (this.r) {
                                this.r.notifyAll();
                                synchronized (this.k) {
                                    this.k.notifyAll();
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    synchronized (ih4_b) {
                        ih4_b.d = true;
                        this.r.decrementAndGet();
                        synchronized (this.r) {
                            this.r.notifyAll();
                            synchronized (this.k) {
                                this.k.notifyAll();
                                throw th2;
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public final void s() {
        if (this.r.get() == 0) {
            return;
        }
        this.r.get();
        long jCurrentTimeMillis = System.currentTimeMillis() + 5000;
        synchronized (this.r) {
            while (this.r.get() > 0) {
                long jCurrentTimeMillis2 = jCurrentTimeMillis - System.currentTimeMillis();
                if (jCurrentTimeMillis2 <= 0) {
                    Log.w("AABB", "等待合成调用完成超时");
                    break;
                } else {
                    try {
                        this.r.wait(jCurrentTimeMillis2);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
    }
}
