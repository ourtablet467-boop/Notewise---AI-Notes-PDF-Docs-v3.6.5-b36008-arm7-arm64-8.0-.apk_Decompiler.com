package uc;

import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l3 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Consumer f41244b;

    public /* synthetic */ l3(Consumer consumer, int i11) {
        this.f41243a = i11;
        this.f41244b = consumer;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f41243a) {
            case 0:
                this.f41244b.accept(((Map.Entry) obj).getKey());
                break;
            default:
                q3 q3Var = (q3) obj;
                Object objB = q3Var.b();
                int iA = q3Var.a();
                for (int i11 = 0; i11 < iA; i11++) {
                    this.f41244b.accept(objB);
                }
                break;
        }
    }
}
