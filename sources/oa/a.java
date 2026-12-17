package oa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends com.google.android.gms.internal.mlkit_vision_digital_ink.q3 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f31786g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d f31787h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(d dVar, int i11) {
        super(dVar);
        this.f31786g = i11;
        this.f31787h = dVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.android.gms.internal.mlkit_vision_digital_ink.q3
    public final Object a(int i11) {
        switch (this.f31786g) {
            case 0:
                Object[] objArr = this.f31787h.f31851d;
                objArr.getClass();
                return objArr[i11];
            case 1:
                return new c(this.f31787h, i11);
            default:
                Object[] objArr2 = this.f31787h.f31852e;
                objArr2.getClass();
                return objArr2[i11];
        }
    }
}
