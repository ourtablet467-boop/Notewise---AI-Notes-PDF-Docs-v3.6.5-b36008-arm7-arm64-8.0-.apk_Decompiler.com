package r70;

import okhttp3.Request;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public interface d extends Cloneable {
    void b(g gVar);

    void cancel();

    /* JADX INFO: renamed from: clone */
    d mo280clone();

    boolean isCanceled();

    Request request();
}
