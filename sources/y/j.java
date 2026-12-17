package y;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j extends g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k f45775i;

    public j(k kVar) {
        this.f45775i = kVar;
    }

    @Override // y.g
    public final String h() {
        h hVar = (h) this.f45775i.f45776b.get();
        if (hVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + hVar.f45771a + "]";
    }
}
