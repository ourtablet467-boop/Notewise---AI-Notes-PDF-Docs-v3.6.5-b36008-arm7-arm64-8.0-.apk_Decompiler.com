package eo;

import java.util.Locale;
import oa.bc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final px.b f18174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final px.d f18175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f18176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18177e;

    public f(String str, px.b bVar, px.d dVar, String str2, long j11) {
        this.f18173a = str;
        this.f18174b = bVar;
        this.f18175c = dVar;
        this.f18176d = str2;
        this.f18177e = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f18174b == fVar.f18174b && this.f18177e == fVar.f18177e) {
            return this.f18173a.equals(fVar.f18173a);
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f18177e) + ((this.f18175c.getNumber() + ((this.f18174b.getNumber() + (this.f18173a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        Locale.getDefault();
        StringBuilder sbY = k2.a.Y("RMNoteWriteQueue [", bc.g(this.f18174b), ", ", bc.i(this.f18175c), "] ");
        sbY.append(this.f18173a);
        return sbY.toString();
    }

    public f(String str, px.b bVar) {
        this(str, bVar, px.d.QUEUE_ITEM_STATE_PENDING, null, System.currentTimeMillis());
    }
}
