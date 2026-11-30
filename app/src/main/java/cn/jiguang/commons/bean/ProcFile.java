package cn.jiguang.commons.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ProcFile extends File implements Parcelable {
    public static final Parcelable$Creator<ProcFile> CREATOR = new ProcFile$a();
    public final String a;

    public ProcFile(Parcel parcel) {
        super(parcel.readString());
        this.a = parcel.readString();
    }

    public static String a(String str) throws IOException {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return sb.toString().trim();
                }
                sb.append(line);
                sb.append(System.lineSeparator());
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.io.File
    public long length() {
        return this.a.length();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(getAbsolutePath());
        parcel.writeString(this.a);
    }

    public ProcFile(String str) {
        super(str);
        this.a = a(str);
    }
}
