package a9;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements v8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n40.a f213b;

    public /* synthetic */ e(n40.a aVar, int i11) {
        this.f212a = i11;
        this.f213b = aVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // n40.a
    public final Object get() {
        switch (this.f212a) {
            case 0:
                String packageName = ((Context) this.f213b.get()).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
            default:
                return new o((Context) this.f213b.get(), "com.google.android.datatransport.events", Integer.valueOf(o.f239e).intValue());
        }
    }
}
