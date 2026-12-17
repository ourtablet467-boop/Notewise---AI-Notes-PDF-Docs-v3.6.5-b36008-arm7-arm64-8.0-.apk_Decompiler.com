package s;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f38462b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f38463c;

    public u(v vVar) {
        this.f38463c = new WeakReference(vVar);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i11) {
        switch (this.f38462b) {
            case 0:
                WeakReference weakReference = (WeakReference) this.f38463c;
                if (weakReference.get() != null) {
                    ((v) weakReference.get()).L(true);
                }
                break;
            default:
                ((d0) this.f38463c).Q0.L(true);
                break;
        }
    }

    public u(d0 d0Var) {
        this.f38463c = d0Var;
    }
}
