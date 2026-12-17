package yd;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f46213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Serializable f46215d;

    public /* synthetic */ e(String str, String str2, Serializable serializable, int i11) {
        this.f46212a = i11;
        this.f46213b = str;
        this.f46214c = str2;
        this.f46215d = serializable;
    }

    public final InputStream a() {
        switch (this.f46212a) {
            case 0:
                byte[] bArr = (byte[]) this.f46215d;
                if (bArr == null || bArr.length == 0) {
                    return null;
                }
                return new ByteArrayInputStream(bArr);
            default:
                File file = (File) this.f46215d;
                FileInputStream fileInputStream = null;
                if (file.exists() && file.isFile()) {
                    try {
                        fileInputStream = new FileInputStream(file);
                    } catch (FileNotFoundException unused) {
                    }
                }
                return fileInputStream;
        }
    }
}
