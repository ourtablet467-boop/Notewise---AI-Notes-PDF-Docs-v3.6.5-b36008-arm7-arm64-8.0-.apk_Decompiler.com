package ko;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements d50.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ px.d f26594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f26595d;

    public /* synthetic */ k(px.d dVar, String str, int i11) {
        this.f26593b = i11;
        this.f26594c = dVar;
        this.f26595d = str;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // d50.a
    public final Object invoke(Object obj) throws Exception {
        switch (this.f26593b) {
            case 0:
                px.d dVar = this.f26594c;
                p5.c cVarP0 = ((p5.a) obj).P0("UPDATE RMFirestoreOperationQueue SET state = ? WHERE id = ?");
                try {
                    cVarP0.c(1, dVar.getNumber());
                    String str = this.f26595d;
                    if (str == null) {
                        cVarP0.g(2);
                    } else {
                        cVarP0.a0(2, str);
                    }
                    cVarP0.H0();
                    cVarP0.close();
                } catch (Throwable th2) {
                    cVarP0.close();
                    throw th2;
                }
                break;
            default:
                px.d dVar2 = this.f26594c;
                p5.c cVarP1 = ((p5.a) obj).P0("UPDATE RMLocalOcrQueue SET state = ? WHERE id = ?");
                try {
                    cVarP1.c(1, dVar2.getNumber());
                    String str2 = this.f26595d;
                    if (str2 == null) {
                        cVarP1.g(2);
                    } else {
                        cVarP1.a0(2, str2);
                    }
                    cVarP1.H0();
                } finally {
                    cVarP1.close();
                }
                break;
        }
        return null;
    }
}
