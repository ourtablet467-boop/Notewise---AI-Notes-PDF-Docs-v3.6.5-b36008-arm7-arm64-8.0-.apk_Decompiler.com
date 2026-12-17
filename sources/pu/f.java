package pu;

import java.util.function.Consumer;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Function {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f35728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Consumer f35729c;

    public /* synthetic */ f(Consumer consumer, int i11) {
        this.f35728b = i11;
        this.f35729c = consumer;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f35728b) {
            case 0:
                this.f35729c.accept((ww.h) obj);
                break;
            default:
                this.f35729c.accept((ww.h) obj);
                break;
        }
        return null;
    }
}
