package ht;

import ay.y;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f22507c;

    public /* synthetic */ a(y yVar, int i11) {
        this.f22506b = i11;
        this.f22507c = yVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f22506b) {
            case 0:
                return this.f22507c.d((String) obj);
            default:
                return this.f22507c.c(((wt.b) obj).f44535c).stream();
        }
    }
}
