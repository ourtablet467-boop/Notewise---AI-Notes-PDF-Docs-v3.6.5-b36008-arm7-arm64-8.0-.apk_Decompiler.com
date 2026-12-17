package al;

import kotlin.jvm.internal.Intrinsics;
import xl.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final String f395id;
    private final f status;

    public a(String str, f status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.f395id = str;
        this.status = status;
    }

    public final String getId() {
        return this.f395id;
    }

    public final f getStatus() {
        return this.status;
    }
}
