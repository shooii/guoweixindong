package com.iflytek.sparkchain.core.ast;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AST$ASTTransResult {
    private String dst;
    private String dst_fixed_part;
    private boolean end;
    private String from;
    private String isFinal;
    private String isOver;
    private String src;
    final /* synthetic */ AST this$0;
    private String to;
    private int type;

    public AST$ASTTransResult(AST ast) {
        this.this$0 = ast;
    }

    public String getDst() {
        return this.dst;
    }

    public String getDst_fixed_part() {
        return this.dst_fixed_part;
    }

    public String getFrom() {
        return this.from;
    }

    public String getIsFinal() {
        return this.isFinal;
    }

    public String getIsOver() {
        return this.isOver;
    }

    public String getSrc() {
        return this.src;
    }

    public String getTo() {
        return this.to;
    }

    public int getType() {
        return this.type;
    }

    public boolean isEnd() {
        return this.end;
    }

    public void setDst(String str) {
        this.dst = str;
    }

    public void setDst_fixed_part(String str) {
        this.dst_fixed_part = str;
    }

    public void setEnd(boolean z) {
        this.end = z;
    }

    public void setFrom(String str) {
        this.from = str;
    }

    public void setIsFinal(String str) {
        this.isFinal = str;
    }

    public void setIsOver(String str) {
        this.isOver = str;
    }

    public void setSrc(String str) {
        this.src = str;
    }

    public void setTo(String str) {
        this.to = str;
    }

    public void setType(int i) {
        this.type = i;
    }
}
