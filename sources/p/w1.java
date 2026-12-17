package p;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class w1 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z1 f34001c;

    public /* synthetic */ w1(z1 z1Var, int i11) {
        this.f34000b = i11;
        this.f34001c = z1Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f34000b) {
            case 0:
                o1 o1Var = this.f34001c.f34032d;
                if (o1Var != null) {
                    o1Var.setListSelectionHidden(true);
                    o1Var.requestLayout();
                }
                break;
            default:
                z1 z1Var = this.f34001c;
                o1 o1Var2 = z1Var.f34032d;
                if (o1Var2 != null && o1Var2.isAttachedToWindow() && z1Var.f34032d.getCount() > z1Var.f34032d.getChildCount() && z1Var.f34032d.getChildCount() <= z1Var.f34041n) {
                    z1Var.A.setInputMethodMode(2);
                    z1Var.g();
                }
                break;
        }
    }
}
