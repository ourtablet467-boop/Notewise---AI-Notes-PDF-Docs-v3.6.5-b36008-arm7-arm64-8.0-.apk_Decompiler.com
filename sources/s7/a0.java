package s7;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a0 implements s, m7.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a0 f38999c = new a0(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f39000b;

    public /* synthetic */ a0(int i11) {
        this.f39000b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public static ByteArrayInputStream a(String str) {
        if (!str.startsWith("data:image")) {
            throw new IllegalArgumentException("Not a valid image data URL.");
        }
        int iIndexOf = str.indexOf(44);
        if (iIndexOf == -1) {
            throw new IllegalArgumentException("Missing comma in data URL.");
        }
        if (str.substring(0, iIndexOf).endsWith(";base64")) {
            return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
        }
        throw new IllegalArgumentException("Not a base64 image data URL.");
    }

    @Override // s7.s
    public r A(x xVar) {
        switch (this.f39000b) {
            case 0:
                return b0.f39004b;
            case 2:
                return new c(new a0(1), 0);
            case 4:
                return new c(new a0(3), 0);
            case 6:
                return new b0(1);
            case 11:
                return new z(xVar.b(Uri.class, AssetFileDescriptor.class), 0);
            case 12:
                return new z(xVar.b(Uri.class, ParcelFileDescriptor.class), 0);
            case 13:
                return new z(xVar.b(Uri.class, InputStream.class), 0);
            default:
                return new e0(xVar.b(h.class, InputStream.class));
        }
    }

    @Override // m7.b
    public boolean b(Object obj, File file, m7.i iVar) throws Throwable {
        try {
            i8.b.d((ByteBuffer) obj, file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("ByteBufferEncoder", 3);
            return false;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Class c() {
        switch (this.f39000b) {
            case 1:
                return ByteBuffer.class;
            case 3:
                return InputStream.class;
            case 8:
                return ParcelFileDescriptor.class;
            default:
                return InputStream.class;
        }
    }
}
