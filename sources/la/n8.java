package la;

import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class n8 {
    public static IOException a(File file, IOException iOException) {
        StringBuilder sb2 = new StringBuilder("Inoperable file:");
        try {
            sb2.append(" canonical[" + file.getCanonicalPath() + "] freeSpace[" + file.getFreeSpace() + ']');
        } catch (IOException unused) {
            sb2.append(" failed to attach additional metadata");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new IOException(string, iOException);
    }

    public static IOException b(File file, IOException iOException) {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return a(file, iOException);
        }
        if (!parentFile.exists()) {
            return a(file, iOException);
        }
        if (parentFile.isFile()) {
            if (parentFile.canRead()) {
                return parentFile.canWrite() ? a(file, iOException) : a(file, iOException);
            }
            return parentFile.canWrite() ? a(file, iOException) : a(file, iOException);
        }
        if (parentFile.canRead()) {
            return parentFile.canWrite() ? a(file, iOException) : a(file, iOException);
        }
        return parentFile.canWrite() ? a(file, iOException) : a(file, iOException);
    }
}
