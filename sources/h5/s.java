package h5;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import na.ie;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f21950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f21951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f21952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f21953d;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public s(j observer, int[] tableIds, String[] tableNames) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        this.f21950a = observer;
        this.f21951b = tableIds;
        this.f21952c = tableNames;
        if (tableIds.length != tableNames.length) {
            throw new IllegalStateException("Check failed.");
        }
        this.f21953d = !(tableNames.length == 0) ? ie.c(tableNames[0]) : p40.u.f34279b;
    }
}
