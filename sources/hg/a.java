package hg;

import vd.d;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f22217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jg.d f22218d;

    public /* synthetic */ a(d dVar, jg.d dVar2, int i11) {
        this.f22216b = i11;
        this.f22217c = dVar;
        this.f22218d = dVar2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22216b) {
            case 0:
                this.f22217c.a(this.f22218d);
                break;
            default:
                this.f22217c.a(this.f22218d);
                break;
        }
    }
}
