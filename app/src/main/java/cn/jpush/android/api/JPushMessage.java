package cn.jpush.android.api;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JPushMessage implements Serializable {
    private static final long serialVersionUID = 1;
    public int a = 0;
    public int b = 0;
    private String c;
    private Set<String> d;
    private Map<String, Object> e;
    private String f;
    private int g;
    private boolean h;
    private boolean i;
    private int j;
    private String k;

    public int getAction() {
        return this.b;
    }

    public String getAlias() {
        return this.c;
    }

    public String getCheckTag() {
        return this.f;
    }

    public int getErrorCode() {
        return this.g;
    }

    public String getMobileNumber() {
        return this.k;
    }

    public Map<String, Object> getPros() {
        return this.e;
    }

    public int getProtoType() {
        return this.a;
    }

    public int getSequence() {
        return this.j;
    }

    public boolean getTagCheckStateResult() {
        return this.h;
    }

    public Set<String> getTags() {
        return this.d;
    }

    public boolean isTagCheckOperator() {
        return this.i;
    }

    public void setAction(int i) {
        this.b = i;
    }

    public void setAlias(String str) {
        this.c = str;
    }

    public void setCheckTag(String str) {
        this.f = str;
    }

    public void setErrorCode(int i) {
        this.g = i;
    }

    public void setMobileNumber(String str) {
        this.k = str;
    }

    public void setPros(Map<String, Object> map) {
        this.e = map;
    }

    public void setProtoType(int i) {
        this.a = i;
    }

    public void setSequence(int i) {
        this.j = i;
    }

    public void setTagCheckOperator(boolean z) {
        this.i = z;
    }

    public void setTagCheckStateResult(boolean z) {
        this.h = z;
    }

    public void setTags(Set<String> set) {
        this.d = set;
    }

    public String toString() {
        return "JPushMessage{alias='" + this.c + "', tags=" + this.d + ", pros=" + this.e + ", checkTag='" + this.f + "', errorCode=" + this.g + ", tagCheckStateResult=" + this.h + ", isTagCheckOperator=" + this.i + ", sequence=" + this.j + ", mobileNumber=" + this.k + '}';
    }
}
