package v1;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f41998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function0 f41999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile m f42000c;

    public l(int i11, m glManager) {
        i onDetach = i.f41995d;
        Intrinsics.checkNotNullParameter(glManager, "glManager");
        Intrinsics.checkNotNullParameter(onDetach, "onDetach");
        this.f41998a = i11;
        this.f41999b = onDetach;
        this.f42000c = glManager;
    }
}
