package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import defpackage.sk5;
import defpackage.xm5;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class KeywordRecognitionModel implements AutoCloseable {
    private boolean disposed = false;
    private SafeHandle keywordModelHandle;

    static {
        Class<?> cls = SpeechConfig.speechConfigClass;
    }

    public KeywordRecognitionModel(IntRef intRef) {
        this.keywordModelHandle = null;
        Contracts.throwIfNull(intRef, "modelHandle");
        this.keywordModelHandle = new SafeHandle(intRef.getValue(), SafeHandleType.KeywordModel);
    }

    private static final native long createKeywordRecognitionModelFromConfig(SafeHandle safeHandle, IntRef intRef);

    private static final native long createKeywordRecognitionModelFromFile(String str, IntRef intRef);

    public static KeywordRecognitionModel fromConfig(EmbeddedSpeechConfig embeddedSpeechConfig, List<String> list) {
        Contracts.throwIfNull(embeddedSpeechConfig, "embeddedSpeechConfig");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createKeywordRecognitionModelFromConfig(embeddedSpeechConfig.getImpl(), intRef));
        KeywordRecognitionModel keywordRecognitionModel = new KeywordRecognitionModel(intRef);
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            Contracts.throwIfFail(keywordRecognitionModelAddUserDefinedWakeWord(keywordRecognitionModel.getImpl(), it.next()));
        }
        return keywordRecognitionModel;
    }

    public static KeywordRecognitionModel fromFile(String str) throws Throwable {
        Contracts.throwIfFileDoesNotExist(str, "fileName");
        try {
            File file = new File(str);
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(new File(str)));
            byte[] bArr = new byte[2];
            bufferedInputStream.mark(4);
            int i = bufferedInputStream.read(bArr);
            bufferedInputStream.reset();
            boolean z = false;
            if (i == 2 && bArr[0] == 80 && bArr[1] == 75) {
                z = true;
            }
            if (z) {
                KeywordRecognitionModel keywordRecognitionModelFromStream = fromStream(bufferedInputStream, file.getName(), z);
                bufferedInputStream.close();
                return keywordRecognitionModelFromStream;
            }
            bufferedInputStream.close();
            IntRef intRef = new IntRef(0L);
            Contracts.throwIfFail(createKeywordRecognitionModelFromFile(file.getCanonicalPath(), intRef));
            return new KeywordRecognitionModel(intRef);
        } catch (FileNotFoundException unused) {
            xm5.a("fileName not found");
            return null;
        } catch (IOException e) {
            throw new IllegalArgumentException("could not access file " + e.toString());
        }
    }

    public static KeywordRecognitionModel fromStream(InputStream inputStream, String str, boolean z) throws Throwable {
        Contracts.throwIfNull(inputStream, "inputStream");
        Contracts.throwIfNullOrWhitespace(str, "name");
        FileOutputStream fileOutputStream = null;
        if (str.contains(File.separator) || str.contains(".") || str.contains(":")) {
            sk5.a("name must not contain separator, ., or :");
            return null;
        }
        String property = System.getProperty("java.io.tmpdir");
        Contracts.throwIfNullOrWhitespace(property, "tempFolder");
        String canonicalPath = new File(property).getCanonicalPath();
        Contracts.throwIfNullOrWhitespace(canonicalPath, "canonicalTempFolder");
        File canonicalFile = new File(canonicalPath, "speech-sdk-keyword-".concat(str)).getCanonicalFile();
        if (!canonicalFile.getCanonicalPath().startsWith(canonicalPath)) {
            ii5.a("invalid kws temp directory ", canonicalFile.getCanonicalPath());
            return null;
        }
        if (!canonicalFile.exists()) {
            if (!canonicalFile.mkdirs()) {
                xm5.a("cannot create directory");
                return null;
            }
            canonicalFile.deleteOnExit();
            if (!canonicalFile.isDirectory()) {
                xm5.a("path is not a directory");
                return null;
            }
            byte[] bArr = new byte[1048576];
            if (z) {
                ZipInputStream zipInputStream = new ZipInputStream(inputStream);
                while (true) {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        zipInputStream.close();
                        break;
                    }
                    if (!nextEntry.isDirectory()) {
                        String str2 = "";
                        String str3 = "" + nextEntry.getName();
                        if (str3.length() <= 128 && !str3.contains("..")) {
                            str2 = str3;
                        }
                        Contracts.throwIfNullOrWhitespace(str2, "zipEntry.name");
                        File file = new File(canonicalFile, str2);
                        if (!file.getCanonicalPath().startsWith(canonicalFile.getCanonicalPath())) {
                            ii5.a("invalid file ", file.getCanonicalPath());
                            return null;
                        }
                        if (file.exists() && !file.delete()) {
                            yt.a("could not delete ", file.getCanonicalPath());
                            return null;
                        }
                        file.deleteOnExit();
                        try {
                            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                            while (true) {
                                try {
                                    int i = zipInputStream.read(bArr);
                                    if (i <= 0) {
                                        break;
                                    }
                                    fileOutputStream2.write(bArr, 0, i);
                                } catch (Throwable th) {
                                    th = th;
                                    fileOutputStream = fileOutputStream2;
                                    safeClose(fileOutputStream);
                                    throw th;
                                }
                            }
                            safeClose(fileOutputStream2);
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                }
            } else {
                try {
                    FileOutputStream fileOutputStream3 = new FileOutputStream(new File(canonicalFile, "kws.table"));
                    while (true) {
                        try {
                            int i2 = inputStream.read(bArr);
                            if (i2 <= 0) {
                                break;
                            }
                            fileOutputStream3.write(bArr, 0, i2);
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream = fileOutputStream3;
                            safeClose(fileOutputStream);
                            throw th;
                        }
                    }
                    safeClose(fileOutputStream3);
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        File file2 = new File(canonicalFile, "kws.table");
        if (!file2.exists() || !file2.isFile()) {
            xm5.a("zip did not contain kws.table");
            return null;
        }
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createKeywordRecognitionModelFromFile(file2.getCanonicalPath(), intRef));
        return new KeywordRecognitionModel(intRef);
    }

    private static final native long keywordRecognitionModelAddUserDefinedWakeWord(SafeHandle safeHandle, String str);

    private static void safeClose(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.disposed) {
            return;
        }
        SafeHandle safeHandle = this.keywordModelHandle;
        if (safeHandle != null) {
            safeHandle.close();
            this.keywordModelHandle = null;
        }
        this.disposed = true;
    }

    public SafeHandle getImpl() {
        return this.keywordModelHandle;
    }

    public static KeywordRecognitionModel fromConfig(EmbeddedSpeechConfig embeddedSpeechConfig) {
        Contracts.throwIfNull(embeddedSpeechConfig, "embeddedSpeechConfig");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createKeywordRecognitionModelFromConfig(embeddedSpeechConfig.getImpl(), intRef));
        return new KeywordRecognitionModel(intRef);
    }
}
