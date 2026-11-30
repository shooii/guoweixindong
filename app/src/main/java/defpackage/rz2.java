package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.microsoft.cognitiveservices.speech.AudioDataStream;
import com.microsoft.cognitiveservices.speech.AutoDetectSourceLanguageConfig;
import com.microsoft.cognitiveservices.speech.AutoDetectSourceLanguageResult;
import com.microsoft.cognitiveservices.speech.PropertyId;
import com.microsoft.cognitiveservices.speech.RecognitionEventArgs;
import com.microsoft.cognitiveservices.speech.Recognizer;
import com.microsoft.cognitiveservices.speech.ResultReason;
import com.microsoft.cognitiveservices.speech.SpeechConfig;
import com.microsoft.cognitiveservices.speech.SpeechRecognitionCanceledEventArgs;
import com.microsoft.cognitiveservices.speech.SpeechRecognitionEventArgs;
import com.microsoft.cognitiveservices.speech.SpeechRecognitionResult;
import com.microsoft.cognitiveservices.speech.SpeechRecognizer;
import com.microsoft.cognitiveservices.speech.SpeechSynthesisResult;
import com.microsoft.cognitiveservices.speech.SpeechSynthesizer;
import com.microsoft.cognitiveservices.speech.audio.AudioConfig;
import com.microsoft.cognitiveservices.speech.audio.AudioOutputStream;
import com.microsoft.cognitiveservices.speech.audio.PushAudioInputStream;
import com.microsoft.cognitiveservices.speech.translation.SpeechTranslationConfig;
import com.microsoft.cognitiveservices.speech.translation.TranslationRecognitionEventArgs;
import com.microsoft.cognitiveservices.speech.translation.TranslationRecognizer;
import com.microsoft.cognitiveservices.speech.translation.TranslationSynthesisEventArgs;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import net.bitdynamic.bitdynamicapp.model.SynthesizerBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class rz2 {
    public SpeechRecognizer a;
    public boolean b = false;
    public String[] c;
    public TranslationRecognizer d;
    public SpeechSynthesizer e;
    public final Map f;
    public boolean g;
    public wh h;

    public rz2(String[] strArr) {
        HashMap map = new HashMap();
        this.f = map;
        this.h = null;
        this.c = strArr;
        this.g = false;
        map.clear();
    }

    public static /* synthetic */ void a(rz2 rz2Var) {
        rz2Var.C();
    }

    public static /* synthetic */ void b(rz2$a rz2_a, Object obj, SpeechRecognitionEventArgs speechRecognitionEventArgs) {
        SpeechRecognitionResult result = speechRecognitionEventArgs.getResult();
        if (result.getReason() == ResultReason.RecognizingSpeech) {
            rz2_a.b(result.getText());
        }
    }

    public static /* synthetic */ void c(rz2 rz2Var, rz2$a rz2_a, Object obj, SpeechRecognitionEventArgs speechRecognitionEventArgs) {
        rz2Var.A(rz2_a, obj, speechRecognitionEventArgs);
    }

    public static /* synthetic */ void d(rz2 rz2Var) {
        rz2Var.B();
    }

    public static /* synthetic */ void e(rz2$d rz2_d, Object obj, TranslationRecognitionEventArgs translationRecognitionEventArgs) {
        String str;
        translationRecognitionEventArgs.getResult().toString();
        if (translationRecognitionEventArgs.getResult().getReason() == ResultReason.TranslatedSpeech) {
            String text = translationRecognitionEventArgs.getResult().getText();
            if (TextUtils.isEmpty(text)) {
                return;
            }
            Map translations = translationRecognitionEventArgs.getResult().getTranslations();
            str = "";
            if (translations == null || translations.isEmpty()) {
                str = "";
            } else {
                str = "";
                for (String str2 : translations.keySet()) {
                    str = (String) translations.get(str2);
                }
            }
            rz2_d.a(str2, text, str);
        }
    }

    public static /* synthetic */ void f(Future future, SpeechSynthesizer speechSynthesizer) {
        try {
            future.get();
        } catch (Exception unused) {
        }
        try {
            speechSynthesizer.close();
        } catch (Exception unused2) {
        }
    }

    public static /* synthetic */ void g(Object obj, SpeechRecognitionCanceledEventArgs speechRecognitionCanceledEventArgs) {
        speechRecognitionCanceledEventArgs.toString();
    }

    public static /* synthetic */ void h(rz2$b rz2_b, Object obj, SpeechRecognitionCanceledEventArgs speechRecognitionCanceledEventArgs) {
        speechRecognitionCanceledEventArgs.toString();
        rz2_b.onCanceled();
    }

    public static /* synthetic */ void i(Object obj, TranslationSynthesisEventArgs translationSynthesisEventArgs) {
        translationSynthesisEventArgs.getResult().getAudio();
    }

    public static /* synthetic */ void j(Object obj, SpeechRecognitionCanceledEventArgs speechRecognitionCanceledEventArgs) {
        speechRecognitionCanceledEventArgs.toString();
    }

    public static /* synthetic */ void k(rz2$b rz2_b, Object obj, SpeechRecognitionEventArgs speechRecognitionEventArgs) {
        rz2_b.b(speechRecognitionEventArgs.getResult().getText());
    }

    public static /* synthetic */ void l(rz2 rz2Var, rz2$c rz2_c, Object obj, SpeechRecognitionEventArgs speechRecognitionEventArgs) {
        rz2Var.z(rz2_c, obj, speechRecognitionEventArgs);
    }

    public static /* synthetic */ void m(rz2$a rz2_a, Object obj, SpeechRecognitionEventArgs speechRecognitionEventArgs) {
        SpeechRecognitionResult result = speechRecognitionEventArgs.getResult();
        if (result.getReason() != ResultReason.RecognizedSpeech || result.getText().trim().equals("")) {
            return;
        }
        rz2_a.c(result.getText());
    }

    public static /* synthetic */ void n(String str, rz2$d rz2_d, Object obj, TranslationRecognitionEventArgs translationRecognitionEventArgs) {
        translationRecognitionEventArgs.getResult().getTranslations().forEach(new fz2(str, translationRecognitionEventArgs.getResult().getText(), rz2_d));
    }

    public static /* synthetic */ void o(rz2$b rz2_b, Object obj, RecognitionEventArgs recognitionEventArgs) {
        recognitionEventArgs.toString();
        rz2_b.a();
    }

    public static /* synthetic */ void p(rz2$a rz2_a, Object obj, SpeechRecognitionEventArgs speechRecognitionEventArgs) {
        rz2_a.b(speechRecognitionEventArgs.getResult().getText());
    }

    public static /* synthetic */ void q(rz2 rz2Var) {
        rz2Var.D();
    }

    public static /* synthetic */ void r(rz2$b rz2_b, Object obj, SpeechRecognitionEventArgs speechRecognitionEventArgs) {
        if (speechRecognitionEventArgs.getResult().getReason() == ResultReason.RecognizedSpeech) {
            rz2_b.c(speechRecognitionEventArgs.getResult().getText());
        }
    }

    public static /* synthetic */ void s(rz2 rz2Var, String str, int i, String str2, boolean z) {
        rz2Var.y(str, i, str2, z);
    }

    public static /* synthetic */ void t(String str, String str2, rz2$d rz2_d, String str3, String str4) {
        if (str.equals(str3)) {
            rz2_d.b(str2, str4);
        }
    }

    public static /* synthetic */ void u(rz2$c rz2_c, Object obj, SpeechRecognitionEventArgs speechRecognitionEventArgs) {
        rz2_c.b(speechRecognitionEventArgs.getResult().getText());
    }

    public final /* synthetic */ void A(rz2$a rz2_a, Object obj, SpeechRecognitionEventArgs speechRecognitionEventArgs) {
        if (speechRecognitionEventArgs.getResult().getReason() == ResultReason.RecognizedSpeech) {
            SpeechRecognitionResult result = speechRecognitionEventArgs.getResult();
            if (this.c.length <= 1) {
                rz2_a.c(result.getText());
            } else {
                if (TextUtils.isEmpty(result.getText())) {
                    return;
                }
                AutoDetectSourceLanguageResult.fromResult(result).getLanguage();
            }
        }
    }

    public final /* synthetic */ void B() {
        try {
            this.g = true;
            this.f.clear();
            wh whVar = this.h;
            if (whVar != null) {
                whVar.b();
            }
            M();
            SpeechSynthesizer speechSynthesizer = this.e;
            if (speechSynthesizer != null) {
                this.e = null;
                Executors.newSingleThreadExecutor().execute(new nz2(speechSynthesizer.StopSpeakingAsync(), speechSynthesizer));
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final /* synthetic */ void C() {
        try {
            this.a.stopContinuousRecognitionAsync().get();
            this.a.close();
            this.a = null;
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final /* synthetic */ void D() {
        try {
            this.d.stopContinuousRecognitionAsync().get();
            this.d.close();
            this.d = null;
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void E(int i, String str, String str2) {
        F(false, i, str, str2);
    }

    public void F(boolean z, int i, String str, String str2) {
        if (this.g) {
            return;
        }
        new Thread(new bz2(this, str2, i, str, z)).start();
    }

    public void G(rz2$a rz2_a) {
        SpeechRecognizer speechRecognizer;
        try {
            SpeechConfig speechConfigFromSubscription = SpeechConfig.fromSubscription(cl4.b, cl4.d);
            String[] strArr = this.c;
            if (strArr.length > 0) {
                speechConfigFromSubscription.setSpeechRecognitionLanguage(strArr[0]);
            } else {
                speechConfigFromSubscription.setSpeechRecognitionLanguage(gj2.h.getSpeechCode());
            }
            AudioConfig audioConfigFromDefaultMicrophoneInput = AudioConfig.fromDefaultMicrophoneInput();
            String[] strArr2 = this.c;
            if (strArr2.length > 1) {
                speechRecognizer = new SpeechRecognizer(speechConfigFromSubscription, AutoDetectSourceLanguageConfig.fromLanguages(Arrays.asList(strArr2)), audioConfigFromDefaultMicrophoneInput);
                this.a = speechRecognizer;
            } else {
                speechRecognizer = new SpeechRecognizer(speechConfigFromSubscription, audioConfigFromDefaultMicrophoneInput);
                this.a = speechRecognizer;
            }
            speechRecognizer.recognizing.addEventListener(new gz2(rz2_a));
            this.a.recognized.addEventListener(new iz2(rz2_a));
            this.a.startContinuousRecognitionAsync().get();
        } catch (Exception e) {
            Log.e("AABB", "语音识别出错: " + e.getMessage());
            G(rz2_a);
        }
    }

    public void H(PushAudioInputStream pushAudioInputStream, rz2$a rz2_a) {
        J("20000", pushAudioInputStream, rz2_a);
    }

    public void I(PushAudioInputStream pushAudioInputStream, rz2$c rz2_c) {
        try {
            x("20000", pushAudioInputStream);
            this.a.recognizing.addEventListener(new yy2(rz2_c));
            this.a.recognized.addEventListener(new zy2(this, rz2_c));
            this.a.canceled.addEventListener(new az2());
            this.a.startContinuousRecognitionAsync();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void J(String str, PushAudioInputStream pushAudioInputStream, rz2$a rz2_a) {
        try {
            x(str, pushAudioInputStream);
            this.a.recognizing.addEventListener(new kz2(rz2_a));
            this.a.recognized.addEventListener(new lz2(this, rz2_a));
            this.a.canceled.addEventListener(new mz2());
            this.a.startContinuousRecognitionAsync();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void K(PushAudioInputStream pushAudioInputStream, rz2$b rz2_b) {
        SpeechRecognizer speechRecognizer;
        try {
            SpeechConfig speechConfigFromSubscription = SpeechConfig.fromSubscription(cl4.b, cl4.d);
            speechConfigFromSubscription.setProperty(PropertyId.Speech_SegmentationStrategy, "Time");
            speechConfigFromSubscription.setProperty(PropertyId.Speech_SegmentationSilenceTimeoutMs, "666");
            speechConfigFromSubscription.setProperty(PropertyId.Speech_SegmentationMaximumTimeMs, "20000");
            String[] strArr = this.c;
            if (strArr.length > 0) {
                speechConfigFromSubscription.setSpeechRecognitionLanguage(strArr[0]);
            } else {
                speechConfigFromSubscription.setSpeechRecognitionLanguage(gj2.h.getSpeechCode());
            }
            AudioConfig audioConfigFromStreamInput = AudioConfig.fromStreamInput(pushAudioInputStream);
            String[] strArr2 = this.c;
            if (strArr2.length > 1) {
                speechRecognizer = new SpeechRecognizer(speechConfigFromSubscription, AutoDetectSourceLanguageConfig.fromLanguages(Arrays.asList(strArr2)), audioConfigFromStreamInput);
                this.a = speechRecognizer;
            } else {
                speechRecognizer = new SpeechRecognizer(speechConfigFromSubscription, audioConfigFromStreamInput);
                this.a = speechRecognizer;
            }
            speechRecognizer.recognizing.addEventListener(new oz2(rz2_b));
            this.a.recognized.addEventListener(new pz2(rz2_b));
            ((Recognizer) this.a).speechEndDetected.addEventListener(new qz2(rz2_b));
            this.a.canceled.addEventListener(new xy2(rz2_b));
            this.a.recognizeOnceAsync();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void L(PushAudioInputStream pushAudioInputStream, rz2$d rz2_d) {
        try {
            SpeechTranslationConfig speechTranslationConfigFromSubscription = SpeechTranslationConfig.fromSubscription(g85.b("rseoz8jY0dvI2PH/+Kno+K+squv39Pjf19L11d6u/NLM3uXcpNrW2tHKzdTyzezx/PvE8NfMzNekpN7e3N6u7db8z8XXruqu3NzcxNze0try8+vc"), "eastasia");
            String[] strArr = this.c;
            if (strArr.length > 0) {
                speechTranslationConfigFromSubscription.setSpeechRecognitionLanguage(strArr[0]);
            } else {
                speechTranslationConfigFromSubscription.setSpeechRecognitionLanguage(gj2.h.getSpeechCode());
            }
            String[] strArr2 = this.c;
            String speechCode = strArr2.length > 1 ? strArr2[1] : gj2.i.getSpeechCode();
            speechTranslationConfigFromSubscription.addTargetLanguage(speechCode);
            speechTranslationConfigFromSubscription.setVoiceName("en-US-AvaNeural");
            TranslationRecognizer translationRecognizer = new TranslationRecognizer(speechTranslationConfigFromSubscription, AudioConfig.fromStreamInput(pushAudioInputStream));
            this.d = translationRecognizer;
            translationRecognizer.recognizing.addEventListener(new cz2(speechCode, rz2_d));
            this.d.recognized.addEventListener(new dz2(rz2_d));
            this.d.synthesizing.addEventListener(new ez2());
            this.d.startContinuousRecognitionAsync();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void M() {
        try {
            wh whVar = this.h;
            if (whVar != null) {
                whVar.h();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void N() {
        new Thread(new jz2(this)).start();
    }

    public void O() {
        if (this.a != null) {
            new Thread(new wy2(this)).start();
        }
        if (this.d != null) {
            new Thread(new hz2(this)).start();
        }
    }

    public final SynthesizerBuffer P(int i, SpeechSynthesizer speechSynthesizer, String str) {
        try {
            speechSynthesizer.SpeakTextAsync(" ");
            SpeechSynthesisResult speechSynthesisResultSpeakText = speechSynthesizer.SpeakText(str);
            SystemClock.sleep(100L);
            AudioDataStream audioDataStreamFromResult = AudioDataStream.fromResult(speechSynthesisResultSpeakText);
            byte[] bArr = new byte[4096];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                long data = audioDataStreamFromResult.readData(bArr);
                if (data <= 0) {
                    return new SynthesizerBuffer(i, ByteBuffer.wrap(byteArrayOutputStream.toByteArray()));
                }
                byteArrayOutputStream.write(bArr, 0, (int) data);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public ByteBuffer Q(String str, String str2) {
        try {
            SpeechConfig speechConfigFromSubscription = SpeechConfig.fromSubscription(cl4.c, cl4.e);
            speechConfigFromSubscription.setProperty(PropertyId.SpeechServiceResponse_SynthesisFirstByteLatencyMs, "100");
            speechConfigFromSubscription.setSpeechSynthesisLanguage(str2);
            SpeechSynthesizer speechSynthesizer = new SpeechSynthesizer(speechConfigFromSubscription, AudioConfig.fromStreamOutput(AudioOutputStream.createPullStream()));
            speechSynthesizer.SpeakTextAsync(" ");
            SpeechSynthesisResult speechSynthesisResultSpeakText = speechSynthesizer.SpeakText(str);
            try {
                SystemClock.sleep(100L);
                AudioDataStream audioDataStreamFromResult = AudioDataStream.fromResult(speechSynthesisResultSpeakText);
                byte[] bArr = new byte[4096];
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    long data = audioDataStreamFromResult.readData(bArr);
                    if (data <= 0) {
                        return ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
                    }
                    byteArrayOutputStream.write(bArr, 0, (int) data);
                }
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    public SpeechSynthesizer v(String str) {
        try {
            SpeechConfig speechConfigFromSubscription = SpeechConfig.fromSubscription(cl4.c, cl4.e);
            speechConfigFromSubscription.setProperty(PropertyId.SpeechServiceResponse_SynthesisFirstByteLatencyMs, "100");
            speechConfigFromSubscription.setSpeechSynthesisLanguage(str);
            return new SpeechSynthesizer(speechConfigFromSubscription, AudioConfig.fromStreamOutput(AudioOutputStream.createPullStream()));
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    public void w() {
        this.g = false;
        this.f.clear();
        wh whVar = this.h;
        if (whVar == null) {
            whVar = new wh();
            this.h = whVar;
        }
        whVar.b();
    }

    public final void x(String str, PushAudioInputStream pushAudioInputStream) {
        SpeechConfig speechConfigFromSubscription = SpeechConfig.fromSubscription(cl4.b, cl4.d);
        speechConfigFromSubscription.setProperty(PropertyId.Speech_SegmentationStrategy, "Time");
        speechConfigFromSubscription.setProperty(PropertyId.Speech_SegmentationSilenceTimeoutMs, "500");
        speechConfigFromSubscription.setProperty(PropertyId.Speech_SegmentationMaximumTimeMs, str);
        speechConfigFromSubscription.setProperty(PropertyId.SpeechServiceConnection_LanguageIdMode, "Continuous");
        Objects.toString(Arrays.asList(this.c));
        String[] strArr = this.c;
        if (strArr.length > 0) {
            speechConfigFromSubscription.setSpeechRecognitionLanguage(strArr[0]);
        } else {
            speechConfigFromSubscription.setSpeechRecognitionLanguage(gj2.h.getSpeechCode());
        }
        AudioConfig audioConfigFromStreamInput = AudioConfig.fromStreamInput(pushAudioInputStream);
        String[] strArr2 = this.c;
        if (strArr2.length > 1) {
            this.a = new SpeechRecognizer(speechConfigFromSubscription, AutoDetectSourceLanguageConfig.fromLanguages(Arrays.asList(strArr2)), audioConfigFromStreamInput);
        } else {
            this.a = new SpeechRecognizer(speechConfigFromSubscription, audioConfigFromStreamInput);
        }
    }

    public final /* synthetic */ void y(String str, int i, String str2, boolean z) {
        try {
            SpeechSynthesizer speechSynthesizer = (SpeechSynthesizer) this.f.get(str);
            this.e = speechSynthesizer;
            if (speechSynthesizer == null) {
                SpeechSynthesizer speechSynthesizerV = v(str);
                this.e = speechSynthesizerV;
                this.f.put(str, speechSynthesizerV);
            }
            SynthesizerBuffer synthesizerBufferP = P(i, this.e, str2);
            if (synthesizerBufferP != null) {
                if (z) {
                    synthesizerBufferP.setTypeSpeaker(true);
                    synthesizerBufferP.setAudioUsage(1);
                }
                this.h.a(synthesizerBufferP);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void z(rz2$c rz2_c, Object obj, SpeechRecognitionEventArgs speechRecognitionEventArgs) {
        if (speechRecognitionEventArgs.getResult().getReason() == ResultReason.RecognizedSpeech) {
            SpeechRecognitionResult result = speechRecognitionEventArgs.getResult();
            String language = null;
            try {
                if (this.c.length > 1 && !TextUtils.isEmpty(result.getText())) {
                    language = AutoDetectSourceLanguageResult.fromResult(result).getLanguage();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            rz2_c.a(language, result.getText());
        }
    }
}
