package x4;

import kotlin.jvm.internal.Intrinsics;
import u4.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements d50.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f45006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w f45007c;

    public /* synthetic */ i(w wVar, int i11) {
        this.f45006b = i11;
        this.f45007c = wVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // d50.a
    public final Object invoke(Object obj) {
        boolean zContains;
        String key = (String) obj;
        switch (this.f45006b) {
            case 0:
                Intrinsics.checkNotNullParameter(key, "key");
                zContains = this.f45007c.b().contains(key);
                break;
            default:
                Intrinsics.checkNotNullParameter(key, "key");
                zContains = this.f45007c.b().contains(key);
                break;
        }
        return Boolean.valueOf(!zContains);
    }
}
