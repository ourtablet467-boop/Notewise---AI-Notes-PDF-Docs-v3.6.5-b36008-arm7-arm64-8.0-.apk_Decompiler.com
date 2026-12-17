package pa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends com.google.android.gms.internal.mlkit_vision_digital_ink.q3 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f34704g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j f34705h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(j jVar, int i11) {
        super(jVar);
        this.f34704g = i11;
        this.f34705h = jVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.android.gms.internal.mlkit_vision_digital_ink.q3
    public final Object a(int i11) {
        int i12 = this.f34704g;
        j jVar = this.f34705h;
        switch (i12) {
            case 0:
                Object obj = j.k;
                return jVar.b()[i11];
            case 1:
                return new i(jVar, i11);
            default:
                Object obj2 = j.k;
                return jVar.d()[i11];
        }
    }
}
