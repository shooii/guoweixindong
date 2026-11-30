package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.microsoft.cognitiveservices.speech.AutoDetectSourceLanguageConfig;
import com.microsoft.cognitiveservices.speech.ResultReason;
import com.microsoft.cognitiveservices.speech.SpeechConfig;
import com.microsoft.cognitiveservices.speech.SpeechSynthesizer;
import com.microsoft.cognitiveservices.speech.translation.SpeechTranslationConfig;
import com.microsoft.cognitiveservices.speech.translation.TranslationRecognitionEventArgs;
import com.microsoft.cognitiveservices.speech.translation.TranslationRecognizer;
import defpackage.oo;
import defpackage.q01;
import defpackage.r01;
import defpackage.s01;
import defpackage.t01;
import defpackage.u01;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceNoFoundActivity extends oo {
    public TextView F;
    public TextView G;
    public Button H;
    public boolean I = false;
    public TranslationRecognizer J;
    public SpeechSynthesizer K;

    public static /* synthetic */ void J0(DeviceNoFoundActivity deviceNoFoundActivity, View view) throws ExecutionException, InterruptedException {
        deviceNoFoundActivity.R0(view);
    }

    public static /* synthetic */ void K0(DeviceNoFoundActivity deviceNoFoundActivity, TranslationRecognitionEventArgs translationRecognitionEventArgs) {
        deviceNoFoundActivity.P0(translationRecognitionEventArgs);
    }

    public static /* synthetic */ void L0(Object obj, TranslationRecognitionEventArgs translationRecognitionEventArgs) {
        if (translationRecognitionEventArgs.getResult().getReason() == ResultReason.TranslatedSpeech) {
            new Thread(new u01()).start();
        }
    }

    public static /* synthetic */ void N0(DeviceNoFoundActivity deviceNoFoundActivity, Object obj, TranslationRecognitionEventArgs translationRecognitionEventArgs) {
        deviceNoFoundActivity.Q0(obj, translationRecognitionEventArgs);
    }

    public final void O0() {
        SpeechConfig.fromSubscription("80kMH2SyKJNTqAuWXxfuU8ZKVe7xali3xvRmniOYJqTgwNLMy0OVJQQJ99BBAC3pKaRXJ3w3AAAYACOGS2Yp", "eastasia").setSpeechRecognitionLanguage("zh-CN");
        SpeechConfig speechConfigFromSubscription = SpeechConfig.fromSubscription("80kMH2SyKJNTqAuWXxfuU8ZKVe7xali3xvRmniOYJqTgwNLMy0OVJQQJ99BBAC3pKaRXJ3w3AAAYACOGS2Yp", "eastasia");
        speechConfigFromSubscription.setSpeechSynthesisLanguage("zh-CN");
        speechConfigFromSubscription.setSpeechSynthesisVoiceName("zh-CN-XiaoxiaoNeural");
        this.K = new SpeechSynthesizer(speechConfigFromSubscription);
        SpeechTranslationConfig speechTranslationConfigFromSubscription = SpeechTranslationConfig.fromSubscription("80kMH2SyKJNTqAuWXxfuU8ZKVe7xali3xvRmniOYJqTgwNLMy0OVJQQJ99BBAC3pKaRXJ3w3AAAYACOGS2Yp", "eastasia");
        speechTranslationConfigFromSubscription.setSpeechRecognitionLanguage("zh-CN");
        speechTranslationConfigFromSubscription.addTargetLanguage("en-US");
        TranslationRecognizer translationRecognizer = new TranslationRecognizer(speechTranslationConfigFromSubscription, AutoDetectSourceLanguageConfig.fromLanguages(Arrays.asList("zh-CN", "en-US")));
        this.J = translationRecognizer;
        translationRecognizer.recognizing.addEventListener(new r01(this));
        this.J.recognized.addEventListener(new s01());
    }

    public final /* synthetic */ void P0(TranslationRecognitionEventArgs translationRecognitionEventArgs) {
        this.F.setText(translationRecognitionEventArgs.getResult().getText());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void Q0(Object obj, TranslationRecognitionEventArgs translationRecognitionEventArgs) {
        runOnUiThread(new t01(this, translationRecognitionEventArgs));
    }

    public final /* synthetic */ void R0(View view) throws ExecutionException, InterruptedException {
        S0();
    }

    public final void S0() throws ExecutionException, InterruptedException {
        boolean z = this.I;
        TranslationRecognizer translationRecognizer = this.J;
        if (z) {
            try {
                translationRecognizer.stopContinuousRecognitionAsync().get();
                this.H.setText("开始翻译");
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            try {
                translationRecognizer.startContinuousRecognitionAsync().get();
                this.H.setText("停止翻译");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        this.I = !this.I;
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.s);
        this.F = (TextView) findViewById(R.id.S);
        this.G = (TextView) findViewById(R.id.s5);
        this.H = (Button) findViewById(R.id.c);
        O0();
        this.H.setOnClickListener(new q01(this));
    }

    @Override // defpackage.oo
    public void onDestroy() {
        TranslationRecognizer translationRecognizer = this.J;
        if (translationRecognizer != null) {
            translationRecognizer.close();
        }
        SpeechSynthesizer speechSynthesizer = this.K;
        if (speechSynthesizer != null) {
            speechSynthesizer.close();
        }
        super.onDestroy();
    }

    public static /* synthetic */ void M0() {
    }
}
