package ko;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w implements d50.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ px.d f26639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f26640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f26641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f26642f;

    public /* synthetic */ w(px.d dVar, String str, String str2, long j11, int i11) {
        this.f26638b = i11;
        this.f26639c = dVar;
        this.f26640d = str;
        this.f26641e = str2;
        this.f26642f = j11;
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // d50.a
    public final Object invoke(Object obj) throws Exception {
        switch (this.f26638b) {
            case 0:
                px.d dVar = this.f26639c;
                long j11 = this.f26642f;
                p5.c cVarP0 = ((p5.a) obj).P0("UPDATE RMPagePreviewUploadQueue SET state = ? WHERE pageId = ? AND noteId = ? AND enqueueTimestamp = ?");
                try {
                    cVarP0.c(1, dVar.getNumber());
                    String str = this.f26640d;
                    if (str == null) {
                        cVarP0.g(2);
                    } else {
                        cVarP0.a0(2, str);
                    }
                    String str2 = this.f26641e;
                    if (str2 == null) {
                        cVarP0.g(3);
                    } else {
                        cVarP0.a0(3, str2);
                    }
                    cVarP0.c(4, j11);
                    cVarP0.H0();
                    cVarP0.close();
                } catch (Throwable th2) {
                    cVarP0.close();
                    throw th2;
                }
                break;
            case 1:
                px.d dVar2 = this.f26639c;
                long j12 = this.f26642f;
                p5.c cVarP1 = ((p5.a) obj).P0("UPDATE RMPageSyncQueue SET state = ? WHERE noteId = ? AND pageId = ? AND enqueueTimestamp = ?");
                try {
                    cVarP1.c(1, dVar2.getNumber());
                    String str3 = this.f26640d;
                    if (str3 == null) {
                        cVarP1.g(2);
                    } else {
                        cVarP1.a0(2, str3);
                    }
                    String str4 = this.f26641e;
                    if (str4 == null) {
                        cVarP1.g(3);
                    } else {
                        cVarP1.a0(3, str4);
                    }
                    cVarP1.c(4, j12);
                    cVarP1.H0();
                    cVarP1.close();
                } catch (Throwable th3) {
                    cVarP1.close();
                    throw th3;
                }
                break;
            default:
                px.d dVar3 = this.f26639c;
                long j13 = this.f26642f;
                p5.c cVarP2 = ((p5.a) obj).P0("UPDATE RMPageThumbnailUploadQueue SET state = ? WHERE pageId = ? AND noteId = ? AND enqueueTimestamp = ?");
                try {
                    cVarP2.c(1, dVar3.getNumber());
                    String str5 = this.f26640d;
                    if (str5 == null) {
                        cVarP2.g(2);
                    } else {
                        cVarP2.a0(2, str5);
                    }
                    String str6 = this.f26641e;
                    if (str6 == null) {
                        cVarP2.g(3);
                    } else {
                        cVarP2.a0(3, str6);
                    }
                    cVarP2.c(4, j13);
                    cVarP2.H0();
                    cVarP2.close();
                } catch (Throwable th4) {
                    cVarP2.close();
                    throw th4;
                }
                break;
        }
        return null;
    }
}
