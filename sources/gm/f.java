package gm;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient l60.k f20649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient int f20650c;

    public f(h adapter, l60.k unknownFields) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(unknownFields, "unknownFields");
        this.f20649b = unknownFields;
    }

    public final l60.k a() {
        l60.k kVar = this.f20649b;
        if (kVar == null) {
            kVar = l60.k.f27200e;
        }
        return kVar;
    }
}
