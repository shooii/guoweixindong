package com.iflytek.sparkchain.core.ast;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AST$ASTResult {
    private String contextId;
    private String data;
    private AST$ASTHotwordsResult hotwordsResult;
    private int isEnd;
    private String rawResult;
    private String replaceListId;
    private String replaceListSid;
    private String resType;
    private String sessionId;
    private int status;
    final /* synthetic */ AST this$0;
    private String transReplaceWordId;
    private AST$ASTTransResult transResult;
    private AST$ASTTtsResult ttsResult;
    private AST$ASTVoicePrintResult voicePrintResult;

    public AST$ASTResult(AST ast) {
        this.this$0 = ast;
    }

    public String getContextId() {
        return this.contextId;
    }

    public String getData() {
        return this.data;
    }

    public AST$ASTHotwordsResult getHotwordsResult() {
        return this.hotwordsResult;
    }

    public int getIsEnd() {
        return this.isEnd;
    }

    public String getRawResult() {
        return this.rawResult;
    }

    public String getReplaceListId() {
        return this.replaceListId;
    }

    public String getReplaceListSid() {
        return this.replaceListSid;
    }

    public String getResType() {
        return this.resType;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTransReplaceWordId() {
        return this.transReplaceWordId;
    }

    public AST$ASTTransResult getTransResult() {
        return this.transResult;
    }

    public AST$ASTTtsResult getTtsResult() {
        return this.ttsResult;
    }

    public AST$ASTVoicePrintResult getVoicePrintResult() {
        return this.voicePrintResult;
    }

    public void setContextId(String str) {
        this.contextId = str;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setHotwordsResult(AST$ASTHotwordsResult aST$ASTHotwordsResult) {
        this.hotwordsResult = aST$ASTHotwordsResult;
    }

    public void setIsEnd(int i) {
        this.isEnd = i;
    }

    public void setRawResult(String str) {
        this.rawResult = str;
    }

    public void setReplaceListId(String str) {
        this.replaceListId = str;
    }

    public void setReplaceListSid(String str) {
        this.replaceListSid = str;
    }

    public void setResType(String str) {
        this.resType = str;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setTransReplaceWordId(String str) {
        this.transReplaceWordId = str;
    }

    public void setTransResult(AST$ASTTransResult aST$ASTTransResult) {
        this.transResult = aST$ASTTransResult;
    }

    public void setTtsResult(AST$ASTTtsResult aST$ASTTtsResult) {
        this.ttsResult = aST$ASTTtsResult;
    }

    public void setVoicePrintResult(AST$ASTVoicePrintResult aST$ASTVoicePrintResult) {
        this.voicePrintResult = aST$ASTVoicePrintResult;
    }
}
