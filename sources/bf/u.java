package bf;

import com.google.android.gms.tasks.Tasks;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ee.d f3164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g00.a f3165d;

    public /* synthetic */ u(ee.d dVar, g00.a aVar, int i11) {
        this.f3163b = i11;
        this.f3164c = dVar;
        this.f3165d = aVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3163b) {
            case 0:
                this.f3164c.e(this.f3165d);
                break;
            case 1:
                la.z.a(1, "GrpcCallProvider", "connectivityAttemptTimer elapsed. Resetting the channel.", new Object[0]);
                ee.d dVar = this.f3164c;
                if (((ko.h) dVar.f18073e) != null) {
                    la.z.a(1, "GrpcCallProvider", "Clearing the connectivityAttemptTimer", new Object[0]);
                    ((ko.h) dVar.f18073e).d();
                    dVar.f18073e = null;
                }
                ((cf.g) dVar.f18071c).b(new u(dVar, this.f3165d, 4));
                break;
            case 2:
                ee.d dVar2 = this.f3164c;
                ((cf.g) dVar2.f18071c).b(new u(dVar2, this.f3165d, 3));
                break;
            case 3:
                this.f3164c.e(this.f3165d);
                break;
            default:
                this.f3165d.w();
                cf.u uVar = cf.p.f4244c;
                ee.d dVar3 = this.f3164c;
                dVar3.f18070b = Tasks.call(uVar, new t(dVar3, 0));
                break;
        }
    }
}
