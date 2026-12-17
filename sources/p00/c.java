package p00;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f34061a;

    public c(int i11) {
        switch (i11) {
            case 1:
                this.f34061a = new HashMap();
                break;
            default:
                this.f34061a = new HashMap(3);
                break;
        }
    }

    public void a(Class cls, h hVar) {
        this.f34061a.put(cls, hVar);
    }
}
