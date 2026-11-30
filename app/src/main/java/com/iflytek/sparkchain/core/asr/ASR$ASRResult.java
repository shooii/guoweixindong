package com.iflytek.sparkchain.core.asr;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ASR$ASRResult {
    private int begin;
    private String bestMatchText;
    private int end;
    private String sid;
    private int status;
    final /* synthetic */ ASR this$0;
    private List<Transcription> transcriptions;
    private List<Vad> vads;

    public ASR$ASRResult(ASR asr) {
        this.this$0 = asr;
    }

    public int getBegin() {
        return this.begin;
    }

    public String getBestMatchText() {
        return this.bestMatchText;
    }

    public int getEnd() {
        return this.end;
    }

    public String getSid() {
        return this.sid;
    }

    public int getStatus() {
        return this.status;
    }

    public List<Transcription> getTranscriptions() {
        return this.transcriptions;
    }

    public List<Vad> getVads() {
        return this.vads;
    }

    public void setBegin(int i) {
        this.begin = i;
    }

    public void setBestMatchText(String str) {
        this.bestMatchText = str;
    }

    public void setEnd(int i) {
        this.end = i;
    }

    public void setSid(String str) {
        this.sid = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setTranscriptions(List<Transcription> list) {
        this.transcriptions = list;
    }

    public void setVads(List<Vad> list) {
        this.vads = list;
    }
}
