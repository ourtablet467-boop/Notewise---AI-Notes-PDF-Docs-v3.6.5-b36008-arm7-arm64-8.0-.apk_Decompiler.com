package ma;

import com.google.android.gms.internal.mlkit_vision_digital_ink_common.zzip;
import com.google.android.gms.internal.mlkit_vision_digital_ink_common.zziq;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28831a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Serializable f28832b;

    public n2(o2 o2Var) {
        this.f28832b = o2Var;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final o2 a() {
        switch (this.f28831a) {
            case 0:
                throw new zzip((String) this.f28832b);
            case 1:
                throw new zziq((String) this.f28832b);
            default:
                return (o2) this.f28832b;
        }
    }

    public n2(zzip zzipVar) {
        this.f28832b = zzipVar.getMessage();
    }

    public n2(zziq zziqVar) {
        this.f28832b = zziqVar.getMessage();
    }
}
