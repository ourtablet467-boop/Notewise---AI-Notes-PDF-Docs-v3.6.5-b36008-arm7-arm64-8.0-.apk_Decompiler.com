package g1;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class h0 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f19668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d1 f19669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f19670c;

    public h0(File file, d1 serializer) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.f19668a = file;
        this.f19669b = serializer;
        this.f19670c = new AtomicBoolean(false);
    }

    @Override // g1.a
    public final void close() {
        this.f19670c.set(true);
    }
}
