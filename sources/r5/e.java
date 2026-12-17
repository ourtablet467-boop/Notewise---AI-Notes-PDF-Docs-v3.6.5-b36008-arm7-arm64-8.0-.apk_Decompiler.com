package r5;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends RuntimeException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f37690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f37691c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f callbackName, Throwable cause) {
        super(cause);
        Intrinsics.checkNotNullParameter(callbackName, "callbackName");
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.f37690b = callbackName;
        this.f37691c = cause;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f37691c;
    }
}
