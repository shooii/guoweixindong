package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Request;
import defpackage.vz4;
import defpackage.wz4;
import defpackage.xz4;
import defpackage.yz4;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class TlvRequest extends Request {
    public Map c;
    protected byte[] preGeneratedPayload;

    public TlvRequest(byte b) {
        super(b);
    }

    public final /* synthetic */ void a(HashMap map, Map$Entry map$Entry) {
        byte[] bArrObjectToByteArray;
        Object value = map$Entry.getValue();
        if (value == null || (bArrObjectToByteArray = objectToByteArray(value)) == null) {
            return;
        }
        map.put((Byte) map$Entry.getKey(), bArrObjectToByteArray);
    }

    public byte[] emptyByteArray() {
        return new byte[0];
    }

    public void generatePayload() {
        Map<Byte, byte[]> map = (Map) getTlvObjectMap().entrySet().stream().collect(new wz4(), new xz4(this), new yz4());
        this.c = map;
        this.preGeneratedPayload = generateTlvData(map);
    }

    public byte[] generateTlvData(Map<Byte, byte[]> map) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        map.forEach(new vz4(byteArrayOutputStream));
        return byteArrayOutputStream.toByteArray();
    }

    public byte[] getPreGeneratedPayload() {
        return this.preGeneratedPayload;
    }

    public Map<Byte, byte[]> getTlvDataMap() {
        return this.c;
    }

    public abstract Map<Byte, Object> getTlvObjectMap();

    public byte[] objectToByteArray(Object obj) {
        if (obj instanceof Byte) {
            return new byte[]{((Byte) obj).byteValue()};
        }
        if (obj instanceof Boolean) {
            return new byte[]{((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0};
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        return null;
    }

    public static /* synthetic */ void a(ByteArrayOutputStream byteArrayOutputStream, Byte b, byte[] bArr) {
        byteArrayOutputStream.write(b.byteValue());
        byteArrayOutputStream.write(bArr.length);
        byteArrayOutputStream.write(bArr, 0, bArr.length);
    }
}
