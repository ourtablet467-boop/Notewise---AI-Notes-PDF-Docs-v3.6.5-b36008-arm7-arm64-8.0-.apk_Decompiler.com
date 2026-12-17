package sk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private final int androidId;
    private final long createdAt;
    private final String fullData;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final String f39334id;
    private final String message;
    private final String title;

    public c(int i11, String id2, String fullData, long j11, String str, String str2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(fullData, "fullData");
        this.androidId = i11;
        this.f39334id = id2;
        this.fullData = fullData;
        this.createdAt = j11;
        this.title = str;
        this.message = str2;
    }

    public final int getAndroidId() {
        return this.androidId;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getFullData() {
        return this.fullData;
    }

    public final String getId() {
        return this.f39334id;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTitle() {
        return this.title;
    }
}
