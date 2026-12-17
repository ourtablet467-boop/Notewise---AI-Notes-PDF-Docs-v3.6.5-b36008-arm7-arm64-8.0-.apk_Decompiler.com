package uc;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q1 implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Consumer f41294b;

    public /* synthetic */ q1(Consumer consumer, int i11) {
        this.f41293a = i11;
        this.f41294b = consumer;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f41293a) {
            case 0:
                this.f41294b.accept(obj);
                break;
            case 1:
                this.f41294b.accept(obj2);
                break;
            case 2:
                this.f41294b.accept(obj);
                break;
            default:
                this.f41294b.accept(obj2);
                break;
        }
    }
}
