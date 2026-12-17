package g1;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b1 extends m1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f19609b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(Throwable readException, int i11) {
        super(i11);
        Intrinsics.checkNotNullParameter(readException, "readException");
        this.f19609b = readException;
    }
}
