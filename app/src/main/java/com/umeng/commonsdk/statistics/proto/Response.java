package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.bv;
import com.umeng.analytics.pro.db;
import com.umeng.analytics.pro.de;
import com.umeng.analytics.pro.dk;
import com.umeng.analytics.pro.dl;
import com.umeng.analytics.pro.dq;
import com.umeng.analytics.pro.dr;
import com.umeng.analytics.pro.dv;
import com.umeng.analytics.pro.dx;
import com.umeng.analytics.pro.dy;
import com.umeng.analytics.pro.ed;
import com.umeng.analytics.pro.ei;
import com.umeng.analytics.pro.el;
import com.umeng.analytics.pro.em;
import com.umeng.analytics.pro.en;
import com.umeng.analytics.pro.eo;
import com.umeng.analytics.pro.ep;
import defpackage.sk5;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Response implements de<Response, Response$e>, Serializable, Cloneable {
    private static final int __RESP_CODE_ISSET_ID = 0;
    public static final Map<Response$e, dq> metaDataMap;
    private static final Map<Class<? extends el>, em> schemes;
    private static final long serialVersionUID = -4549277923241195391L;
    private byte __isset_bitfield;
    public d imprint;
    public String msg;
    private Response$e[] optionals;
    public int resp_code;
    private static final ei STRUCT_DESC = new ei("Response");
    private static final dy RESP_CODE_FIELD_DESC = new dy("resp_code", (byte) 8, 1);
    private static final dy MSG_FIELD_DESC = new dy("msg", (byte) 11, 2);
    private static final dy IMPRINT_FIELD_DESC = new dy(bv.X, (byte) 12, 3);

    static {
        HashMap map = new HashMap();
        schemes = map;
        map.put(en.class, new Response$b(null));
        map.put(eo.class, new Response$d(null));
        EnumMap enumMap = new EnumMap(Response$e.class);
        enumMap.put(Response$e.RESP_CODE, new dq("resp_code", (byte) 1, new dr((byte) 8)));
        enumMap.put(Response$e.MSG, new dq("msg", (byte) 2, new dr((byte) 11)));
        enumMap.put(Response$e.IMPRINT, new dq(bv.X, (byte) 2, new dv((byte) 12, d.class)));
        Map<Response$e, dq> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        metaDataMap = mapUnmodifiableMap;
        dq.a(Response.class, mapUnmodifiableMap);
    }

    public Response(Response response) {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new Response$e[]{Response$e.MSG, Response$e.IMPRINT};
        this.__isset_bitfield = response.__isset_bitfield;
        this.resp_code = response.resp_code;
        if (response.isSetMsg()) {
            this.msg = response.msg;
        }
        if (response.isSetImprint()) {
            this.imprint = new d(response.imprint);
        }
    }

    public static /* synthetic */ ei access$300() {
        return STRUCT_DESC;
    }

    public static /* synthetic */ dy access$400() {
        return RESP_CODE_FIELD_DESC;
    }

    public static /* synthetic */ dy access$500() {
        return MSG_FIELD_DESC;
    }

    public static /* synthetic */ dy access$600() {
        return IMPRINT_FIELD_DESC;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.__isset_bitfield = (byte) 0;
            read(new dx(new ep(objectInputStream)));
        } catch (dk e) {
            sk5.a(e.getMessage());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new dx(new ep(objectOutputStream)));
        } catch (dk e) {
            sk5.a(e.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.de
    public void clear() {
        setResp_codeIsSet(false);
        this.resp_code = 0;
        this.msg = null;
        this.imprint = null;
    }

    @Override // com.umeng.analytics.pro.de
    public Response deepCopy() {
        return new Response(this);
    }

    @Override // com.umeng.analytics.pro.de
    public /* bridge */ /* synthetic */ dl fieldForId(int i) {
        return fieldForId(i);
    }

    public d getImprint() {
        return this.imprint;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResp_code() {
        return this.resp_code;
    }

    public boolean isSetImprint() {
        return this.imprint != null;
    }

    public boolean isSetMsg() {
        return this.msg != null;
    }

    public boolean isSetResp_code() {
        return db.a(this.__isset_bitfield, 0);
    }

    @Override // com.umeng.analytics.pro.de
    public void read(ed edVar) throws dk {
        schemes.get(edVar.D()).b().b(edVar, this);
    }

    public Response setImprint(d dVar) {
        this.imprint = dVar;
        return this;
    }

    public void setImprintIsSet(boolean z) {
        if (z) {
            return;
        }
        this.imprint = null;
    }

    public Response setMsg(String str) {
        this.msg = str;
        return this;
    }

    public void setMsgIsSet(boolean z) {
        if (z) {
            return;
        }
        this.msg = null;
    }

    public Response setResp_code(int i) {
        this.resp_code = i;
        setResp_codeIsSet(true);
        return this;
    }

    public void setResp_codeIsSet(boolean z) {
        this.__isset_bitfield = db.a(this.__isset_bitfield, 0, z);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Response(resp_code:");
        sb.append(this.resp_code);
        if (isSetMsg()) {
            sb.append(", ");
            sb.append("msg:");
            String str = this.msg;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        if (isSetImprint()) {
            sb.append(", ");
            sb.append("imprint:");
            d dVar = this.imprint;
            if (dVar == null) {
                sb.append("null");
            } else {
                sb.append(dVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public void unsetImprint() {
        this.imprint = null;
    }

    public void unsetMsg() {
        this.msg = null;
    }

    public void unsetResp_code() {
        this.__isset_bitfield = db.b(this.__isset_bitfield, 0);
    }

    public void validate() throws dk {
        d dVar = this.imprint;
        if (dVar != null) {
            dVar.l();
        }
    }

    @Override // com.umeng.analytics.pro.de
    public void write(ed edVar) throws dk {
        schemes.get(edVar.D()).b().a(edVar, this);
    }

    @Override // com.umeng.analytics.pro.de
    public Response$e fieldForId(int i) {
        return Response$e.a(i);
    }

    @Override // com.umeng.analytics.pro.de
    public /* bridge */ /* synthetic */ de deepCopy() {
        return deepCopy();
    }

    public Response(int i) {
        this();
        this.resp_code = i;
        setResp_codeIsSet(true);
    }

    public Response() {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new Response$e[]{Response$e.MSG, Response$e.IMPRINT};
    }
}
