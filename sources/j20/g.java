package j20;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f24499a = c.b(16) + 16;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f24500b = c.b(8) + 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f24501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f24502d;

    static {
        boolean z5;
        try {
            Class.forName("com.fasterxml.jackson.core.JsonFactory");
            z5 = true;
        } catch (ClassNotFoundException unused) {
            z5 = false;
        }
        f24501c = z5;
        f24502d = new byte[0];
    }

    public static String a(h hVar) {
        if (!f24501c) {
            return "";
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            d dVar = new d(byteArrayOutputStream);
            try {
                dVar.e1(hVar);
                dVar.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return new String(byteArray, 1, byteArray.length - 2, StandardCharsets.UTF_8);
            } catch (Throwable th2) {
                try {
                    dVar.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e10) {
            throw new UncheckedIOException("Serialization error, this is likely a bug in OpenTelemetry.", e10);
        }
    }

    public static int b(b bVar, byte[] bArr) {
        if (bArr.length == 0) {
            return 0;
        }
        int i11 = bVar.f24476c;
        int length = bArr.length;
        return c.b(length) + length + i11;
    }

    public static int c(b bVar, long j11) {
        if (j11 == 0) {
            return 0;
        }
        int i11 = bVar.f24476c;
        int i12 = c.f24478e;
        return i11 + 8;
    }

    public static int d(b bVar, e eVar) {
        int iA = eVar.a();
        return c.b(iA) + bVar.f24476c + iA;
    }

    public static int e(b bVar, e[] eVarArr) {
        int i11 = bVar.f24476c;
        int iB = 0;
        for (e eVar : eVarArr) {
            int iA = eVar.a();
            iB += c.b(iA) + i11 + iA;
        }
        return iB;
    }

    public static byte[] f(String str) {
        return (str == null || str.isEmpty()) ? f24502d : str.getBytes(StandardCharsets.UTF_8);
    }
}
