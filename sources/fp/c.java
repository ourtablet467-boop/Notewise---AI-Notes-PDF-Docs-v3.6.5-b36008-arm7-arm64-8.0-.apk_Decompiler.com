package fp;

import cp.g;
import h8.d;
import io.ably.lib.util.AgentHeaderCreator;
import m7.i;
import s7.q;
import s7.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19342a;

    public /* synthetic */ c(int i11) {
        this.f19342a = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // s7.r
    public final /* synthetic */ boolean a(Object obj) {
        switch (this.f19342a) {
            case 0:
                return true;
            default:
                if (obj == null) {
                    return true;
                }
                throw new ClassCastException();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // s7.r
    public final q b(Object obj, int i11, int i12, i iVar) {
        switch (this.f19342a) {
            case 0:
                g gVar = (g) obj;
                return new q(new d("remote_note:" + gVar.f15607b + AgentHeaderCreator.AGENT_DIVIDER + gVar.f15608c), new b(gVar, 0));
            default:
                if (obj != null) {
                    throw new ClassCastException();
                }
                if (i11 <= 0 || i12 <= 0) {
                    return null;
                }
                throw null;
        }
    }
}
