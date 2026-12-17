package y1;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f45827a = new l();

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static androidx.graphics.surface.c a(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        if (dVar instanceof androidx.graphics.surface.a) {
            return ((androidx.graphics.surface.a) dVar).f980a;
        }
        throw new IllegalArgumentException("Parent implementation is only for Android T+.");
    }
}
