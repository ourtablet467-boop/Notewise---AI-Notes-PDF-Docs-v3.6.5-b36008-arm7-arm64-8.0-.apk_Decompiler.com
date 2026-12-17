package am;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f419b;

    public e(p balloon) {
        Intrinsics.checkNotNullParameter(balloon, "balloon");
        this.f419b = balloon;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f419b.c();
    }
}
