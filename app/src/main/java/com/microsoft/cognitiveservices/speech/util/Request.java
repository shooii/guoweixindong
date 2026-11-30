package com.microsoft.cognitiveservices.speech.util;

import com.iflytek.sparkchain.utils.Encrypter;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Vector;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
class Request implements Runnable {
    private byte[] m_body;
    private HttpURLConnection m_connection;
    private final HttpClient m_parent;
    private String m_request_id;

    public Request(HttpClient httpClient, String str, String str2, byte[] bArr, String str3, int[] iArr, byte[] bArr2) throws IOException {
        this.m_parent = httpClient;
        HttpURLConnection httpURLConnection = (HttpURLConnection) httpClient.newUrl(str).openConnection();
        this.m_connection = httpURLConnection;
        httpURLConnection.setRequestMethod(str2);
        this.m_body = bArr;
        if (bArr.length > 0) {
            this.m_connection.setFixedLengthStreamingMode(bArr.length);
            this.m_connection.setDoOutput(true);
        }
        this.m_request_id = str3;
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 >= iArr.length) {
                return;
            }
            int i4 = iArr[i];
            Charset charset = StandardCharsets.UTF_8;
            String str4 = new String(bArr2, i2, i4, charset);
            int i5 = i2 + iArr[i];
            String str5 = new String(bArr2, i5, iArr[i3], charset);
            i2 = i5 + iArr[i3];
            this.m_connection.setRequestProperty(str4, str5);
            i += 2;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int responseCode;
        String[] strArr;
        int i = 0;
        String[] strArr2 = new String[0];
        byte[] bArr = new byte[0];
        try {
            try {
                if (this.m_body.length > 0) {
                    this.m_connection.getOutputStream().write(this.m_body);
                }
                responseCode = this.m_connection.getResponseCode();
                try {
                    Map<String, List<String>> headerFields = this.m_connection.getHeaderFields();
                    Vector vector = new Vector();
                    for (Map$Entry<String, List<String>> map$Entry : headerFields.entrySet()) {
                        if (map$Entry.getKey() != null) {
                            for (String str : map$Entry.getValue()) {
                                vector.add(map$Entry.getKey());
                                vector.add(str);
                            }
                        }
                    }
                    strArr = (String[]) vector.toArray(strArr2);
                    try {
                        BufferedInputStream bufferedInputStream = responseCode >= 300 ? new BufferedInputStream(this.m_connection.getErrorStream()) : new BufferedInputStream(this.m_connection.getInputStream());
                        byte[] bArr2 = new byte[Encrypter.BUFFER_SIZE];
                        Vector<byte[]> vector2 = new Vector();
                        int i2 = 0;
                        while (true) {
                            int i3 = bufferedInputStream.read(bArr2, 0, Encrypter.BUFFER_SIZE);
                            if (i3 < 0) {
                                break;
                            } else if (i3 > 0) {
                                vector2.add(Arrays.copyOfRange(bArr2, 0, i3));
                                i2 += i3;
                            }
                        }
                        bArr = new byte[i2];
                        int i4 = 0;
                        for (byte[] bArr3 : vector2) {
                            for (byte b : bArr3) {
                                bArr[i4] = b;
                                i4++;
                            }
                        }
                        this.m_connection.disconnect();
                    } catch (Exception unused) {
                        i = responseCode;
                        strArr2 = strArr;
                        this.m_connection.disconnect();
                        responseCode = i;
                        strArr = strArr2;
                    }
                } catch (Exception unused2) {
                    i = responseCode;
                }
            } catch (Throwable th) {
                this.m_connection.disconnect();
                throw th;
            }
        } catch (Exception unused3) {
        }
        this.m_parent.dispatchCallback(this.m_request_id, responseCode, strArr, bArr);
    }
}
