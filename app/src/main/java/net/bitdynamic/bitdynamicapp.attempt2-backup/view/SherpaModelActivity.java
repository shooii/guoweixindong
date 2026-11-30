package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import defpackage.bh4;
import defpackage.ch4;
import defpackage.dh4;
import defpackage.fh4;
import defpackage.gh5$l;
import defpackage.oo;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.model.SherpaModelInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SherpaModelActivity extends oo {
    public final List F = new ArrayList();
    public fh4 G;

    public static /* synthetic */ void J0(SherpaModelActivity sherpaModelActivity, int i, SherpaModelInfo sherpaModelInfo) {
        sherpaModelActivity.O0(i, sherpaModelInfo);
    }

    public static /* synthetic */ gh5 K0(View view, gh5 gh5Var) {
        s92 s92VarF = gh5Var.f(gh5$l.c());
        view.setPadding(s92VarF.a, s92VarF.b, s92VarF.c, s92VarF.d);
        return gh5Var;
    }

    public static /* synthetic */ void L0(SherpaModelActivity sherpaModelActivity, View view) {
        sherpaModelActivity.P0(view);
    }

    private void M0() {
        this.F.clear();
        JSONArray array = JSON.parseArray("[{\"name\":\"英语流式模型\",\"recognizerType\":1,\"modelType\":0,\"path\":\"sherpa-onnx-nemotron-speech-streaming-en-0.6b-int8-2026-01-14\"},{\"name\":\"中英流式模型\",\"recognizerType\":1,\"modelType\":1,\"path\":\"sherpa-onnx-streaming-paraformer-bilingual-zh-en-int8\"},{\"name\":\"英语语流式模型\",\"recognizerType\":1,\"modelType\":2,\"path\":\"sherpa-onnx-streaming-zipformer-en-kroko-2025-08-06\"},{\"name\":\"西班牙语流式模型\",\"recognizerType\":1,\"modelType\":2,\"path\":\"sherpa-onnx-streaming-zipformer-es-kroko-2025-08-06\"},{\"name\":\"法语流式模型\",\"recognizerType\":1,\"modelType\":2,\"path\":\"sherpa-onnx-streaming-zipformer-fr-kroko-2025-08-06\"},{\"name\":\"德语流式模型\",\"recognizerType\":1,\"modelType\":2,\"path\":\"sherpa-onnx-streaming-zipformer-de-kroko-2025-08-06\"},{\"name\":\"中文流式模型\",\"recognizerType\":1,\"modelType\":5,\"path\":\"sherpa-onnx-lstm-zh-2023-02-20\"},{\"name\":\"英语非流式模型\",\"recognizerType\":0,\"modelType\":0,\"path\":\"sherpa-onnx-nemo-fast-conformer-ctc-en-24500-int8\"},{\"name\":\"中英日非流式模型，支持方言\",\"recognizerType\":0,\"modelType\":1,\"path\":\"sherpa-onnx-funasr-nano-int8-2025-12-30\"},{\"name\":\"中英日韩粤非流式模型\",\"recognizerType\":0,\"modelType\":2,\"path\":\"sherpa-onnx-sense-voice-zh-en-ja-ko-yue-int8-2025-09-09\"},{\"name\":\"中文非流式模型\",\"recognizerType\":0,\"modelType\":3,\"path\":\"sherpa-onnx-zipformer-ctc-zh-int8-2025-07-03\"}{\"name\":\"英德西法非流式模型\",\"recognizerType\":0,\"modelType\":4,\"path\":\"sherpa-onnx-nemo-fast-conformer-transducer-en-de-es-fr-14288-int8\"}{\"name\":\"10种语言非流式模型\",\"recognizerType\":0,\"modelType\":4,\"path\":\"sherpa-onnx-nemo-fast-conformer-transducer-be-de-en-es-fr-hr-it-pl-ru-uk-20k-int8\"}{\"name\":\"千问3非流式模型\",\"recognizerType\":0,\"modelType\":5,\"path\":\"sherpa-onnx-qwen3-asr-0.6B-int8-2026-03-25\"}]");
        for (int i = 0; i < array.size(); i++) {
            this.F.add((SherpaModelInfo) array.getObject(i, SherpaModelInfo.class));
        }
        this.G.B(this.F);
        this.G.E(new dh4(this));
        this.G.l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void N0() {
        findViewById(R.id.S0).setOnClickListener(new ch4(this));
        RecyclerView recyclerViewFindViewById = findViewById(R.id.A5);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(this));
        fh4 fh4Var = new fh4(this);
        this.G = fh4Var;
        recyclerViewFindViewById.setAdapter(fh4Var);
        M0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void P0(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void O0(int i, SherpaModelInfo sherpaModelInfo) {
        Intent intent = new Intent();
        intent.putExtra("sherpa", sherpaModelInfo);
        setResult(-1, intent);
        finish();
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e61.a(this);
        setContentView(R.layout.Q);
        va5.o0(findViewById(R.id.m5), new bh4());
        N0();
    }
}
