package uc;

import java.util.function.Consumer;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Consumer f41159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function f41160c;

    public /* synthetic */ d0(Consumer consumer, Function function, int i11) {
        this.f41158a = i11;
        this.f41159b = consumer;
        this.f41160c = function;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f41158a) {
            case 0:
                this.f41159b.accept(this.f41160c.apply(obj));
                break;
            default:
                this.f41159b.accept(this.f41160c.apply(obj));
                break;
        }
    }
}
