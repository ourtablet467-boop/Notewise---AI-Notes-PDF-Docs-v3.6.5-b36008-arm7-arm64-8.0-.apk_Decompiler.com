package ff;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements jf.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f19255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f19256c;

    public /* synthetic */ c(Context context, String str, int i11) {
        this.f19254a = i11;
        this.f19255b = context;
        this.f19256c = str;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // jf.b
    public final Object get() {
        switch (this.f19254a) {
            case 0:
                return new k(this.f19255b, this.f19256c);
            default:
                return this.f19255b.getSharedPreferences(this.f19256c, 0);
        }
    }
}
