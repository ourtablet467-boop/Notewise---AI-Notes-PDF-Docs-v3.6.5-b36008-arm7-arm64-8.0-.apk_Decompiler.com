package sp;

import java.util.HashSet;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashSet f39380b;

    public /* synthetic */ j(HashSet hashSet, int i11) {
        this.f39379a = i11;
        this.f39380b = hashSet;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f39379a) {
            case 0:
                this.f39380b.add(((ay.f) obj).f1835d);
                break;
            default:
                this.f39380b.add((String) obj);
                break;
        }
    }
}
