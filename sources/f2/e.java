package f2;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends c {
    public e(c initialExtras) {
        Intrinsics.checkNotNullParameter(initialExtras, "initialExtras");
        LinkedHashMap initialExtras2 = initialExtras.f18908a;
        Intrinsics.checkNotNullParameter(initialExtras2, "initialExtras");
        this.f18908a.putAll(initialExtras2);
    }

    @Override // f2.c
    public final Object a(b key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f18908a.get(key);
    }

    public final void b(b key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f18908a.put(key, obj);
    }

    public /* synthetic */ e(int i11) {
        this(a.f18907b);
    }
}
