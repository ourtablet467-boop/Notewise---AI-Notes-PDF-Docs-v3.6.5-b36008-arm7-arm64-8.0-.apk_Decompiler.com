package uc;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g0 implements IntConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Consumer f41188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IntFunction f41189c;

    public /* synthetic */ g0(Consumer consumer, IntFunction intFunction, int i11) {
        this.f41187a = i11;
        this.f41188b = consumer;
        this.f41189c = intFunction;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.IntConsumer
    public final void accept(int i11) {
        switch (this.f41187a) {
            case 0:
                this.f41188b.accept(this.f41189c.apply(i11));
                break;
            default:
                this.f41188b.accept(this.f41189c.apply(i11));
                break;
        }
    }
}
