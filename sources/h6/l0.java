package h6;

import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f22107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p6.p f22108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f22109c;

    public l0(UUID id2, p6.p workSpec, Set tags) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.f22107a = id2;
        this.f22108b = workSpec;
        this.f22109c = tags;
    }
}
