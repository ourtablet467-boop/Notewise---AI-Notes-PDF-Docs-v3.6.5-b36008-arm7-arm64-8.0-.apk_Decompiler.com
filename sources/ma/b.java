package ma;

import com.google.android.gms.internal.mlkit_vision_digital_ink.q3;
import com.google.android.gms.internal.mlkit_vision_digital_ink.r3;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends q3 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f28686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d f28687h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, int i11) {
        super(dVar);
        this.f28686g = i11;
        switch (i11) {
            case 1:
                Objects.requireNonNull(dVar);
                this.f28687h = dVar;
                super(dVar);
                break;
            case 2:
                Objects.requireNonNull(dVar);
                this.f28687h = dVar;
                super(dVar);
                break;
            default:
                Objects.requireNonNull(dVar);
                this.f28687h = dVar;
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.android.gms.internal.mlkit_vision_digital_ink.q3
    public final Object a(int i11) {
        int i12 = this.f28686g;
        d dVar = this.f28687h;
        switch (i12) {
            case 0:
                Object obj = d.k;
                return dVar.a()[i11];
            case 1:
                return new r3(dVar, i11);
            default:
                Object obj2 = d.k;
                return dVar.b()[i11];
        }
    }
}
