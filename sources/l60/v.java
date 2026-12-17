package l60;

import java.io.File;
import java.io.FileInputStream;
import java.io.RandomAccessFile;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class v extends n {
    @Override // l60.n
    public final u b(z file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return new u(new RandomAccessFile(file.toFile(), "r"));
    }

    @Override // l60.n
    public final k0 i(z file) {
        Intrinsics.checkNotNullParameter(file, "file");
        File file2 = file.toFile();
        Intrinsics.checkNotNullParameter(file2, "<this>");
        return new e(new FileInputStream(file2), m0.f27210d);
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
