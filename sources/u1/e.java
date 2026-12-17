package u1;

import java.util.function.IntUnaryOperator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements IntUnaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40648a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.IntUnaryOperator
    public final int applyAsInt(int i11) {
        switch (this.f40648a) {
            case 0:
                break;
        }
        return Math.max(i11 - 1, 0);
    }
}
