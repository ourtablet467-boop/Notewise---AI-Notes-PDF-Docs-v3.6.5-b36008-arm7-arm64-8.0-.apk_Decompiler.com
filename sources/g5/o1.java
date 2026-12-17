package g5;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f20137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f20138i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f20139j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f20140l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f20141m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f20142n;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(int i11) {
        if ((this.f20133d & i11) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i11) + " but it is " + Integer.toBinaryString(this.f20133d));
    }

    public final int b() {
        return this.f20136g ? this.f20131b - this.f20132c : this.f20134e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("State{mTargetPosition=");
        sb2.append(this.f20130a);
        sb2.append(", mData=null, mItemCount=");
        sb2.append(this.f20134e);
        sb2.append(", mIsMeasuring=");
        sb2.append(this.f20138i);
        sb2.append(", mPreviousLayoutItemCount=");
        sb2.append(this.f20131b);
        sb2.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
        sb2.append(this.f20132c);
        sb2.append(", mStructureChanged=");
        sb2.append(this.f20135f);
        sb2.append(", mInPreLayout=");
        sb2.append(this.f20136g);
        sb2.append(", mRunSimpleAnimations=");
        sb2.append(this.f20139j);
        sb2.append(", mRunPredictiveAnimations=");
        return a2.b.l(sb2, this.k, '}');
    }
}
