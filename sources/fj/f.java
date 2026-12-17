package fj;

import o40.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface f {
    Object awaitInitialized(t40.c<? super w> cVar);

    <T extends g> boolean containsInstanceOf(i50.c cVar);

    void enqueue(g gVar, boolean z5);

    Object enqueueAndWait(g gVar, boolean z5, t40.c<? super Boolean> cVar);

    void forceExecuteOperations();
}
