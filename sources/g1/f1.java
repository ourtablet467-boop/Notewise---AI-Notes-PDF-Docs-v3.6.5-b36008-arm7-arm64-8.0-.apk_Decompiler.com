package g1;

import androidx.datastore.core.NativeSharedCounter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f1 implements g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NativeSharedCounter f19654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19655c;

    public f1(NativeSharedCounter nativeSharedCounter, long j11) {
        Intrinsics.checkNotNullParameter(nativeSharedCounter, "nativeSharedCounter");
        this.f19654b = nativeSharedCounter;
        this.f19655c = j11;
    }
}
