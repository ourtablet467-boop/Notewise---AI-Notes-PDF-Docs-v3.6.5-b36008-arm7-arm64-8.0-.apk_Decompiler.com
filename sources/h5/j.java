package h5;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f21898a;

    public j(String[] tables) {
        Intrinsics.checkNotNullParameter(tables, "tables");
        this.f21898a = tables;
    }

    public abstract void a(Set set);
}
