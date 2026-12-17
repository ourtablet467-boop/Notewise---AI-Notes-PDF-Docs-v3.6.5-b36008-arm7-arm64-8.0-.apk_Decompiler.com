package z6;

import h00.h1;
import java.util.List;
import w6.i;
import w6.m;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends h1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f47410d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i11, List list) {
        super(list, 9);
        this.f47410d = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // z6.e
    public final w6.d g() {
        switch (this.f47410d) {
            case 0:
                return new w6.e(0, (List) this.f21090c);
            case 1:
                return new i(0, (List) this.f21090c);
            case 2:
                return new w6.e(1, (List) this.f21090c);
            case 3:
                return new i(1, (List) this.f21090c);
            case 4:
                return new i(2, (List) this.f21090c);
            case 5:
                return new m((List) this.f21090c);
            default:
                return new w6.e(2, (List) this.f21090c);
        }
    }
}
