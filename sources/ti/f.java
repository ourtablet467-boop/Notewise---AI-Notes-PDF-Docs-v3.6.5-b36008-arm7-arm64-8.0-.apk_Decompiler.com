package ti;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends e {
    private final d50.a create;
    private Object obj;

    public f(d50.a create) {
        Intrinsics.checkNotNullParameter(create, "create");
        this.create = create;
    }

    @Override // ti.e
    public Object resolve(b provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Object obj = this.obj;
        if (obj != null) {
            return obj;
        }
        Object objInvoke = this.create.invoke(provider);
        this.obj = objInvoke;
        return objInvoke;
    }
}
