package vo;

import cy.na;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Callable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f43489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f43490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ na f43491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f43492e;

    public /* synthetic */ f(i iVar, na naVar, String str, int i11) {
        this.f43489b = i11;
        this.f43490c = iVar;
        this.f43491d = naVar;
        this.f43492e = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f43489b) {
            case 0:
                return this.f43490c.j(this.f43491d, this.f43492e);
            case 1:
                return Long.valueOf(this.f43490c.H(this.f43491d, this.f43492e));
            default:
                this.f43490c.o(this.f43491d, this.f43492e);
                return null;
        }
    }
}
