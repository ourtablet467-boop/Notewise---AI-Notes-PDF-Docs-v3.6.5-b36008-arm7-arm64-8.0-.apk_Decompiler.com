package dy;

import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Stack {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17307b = 30;

    @Override // java.util.Stack
    public final Object push(Object obj) {
        while (size() >= this.f17307b) {
            remove(0);
        }
        return super.push(obj);
    }
}
