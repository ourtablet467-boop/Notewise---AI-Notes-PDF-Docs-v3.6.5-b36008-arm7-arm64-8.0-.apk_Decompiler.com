package gm;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends h {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ h f20670t;

    /* JADX WARN: Illegal instructions before constructor call */
    public m(h hVar, i50.c cVar, Object obj) {
        d dVar = d.LENGTH_DELIMITED;
        p pVar = p.PROTO_3;
        this.f20670t = hVar;
        super(dVar, cVar, pVar, obj, 32);
    }

    @Override // gm.h
    public final Object b(a reader) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        h hVar = this.f20670t;
        Object objB = hVar.f20668d;
        int iC = reader.c();
        while (true) {
            int iF = reader.f();
            if (iF == -1) {
                reader.d(iC);
                return objB;
            }
            if (iF == 1) {
                objB = hVar.b(reader);
            } else {
                reader.k(iF);
            }
        }
    }

    @Override // gm.h
    public final Object c(k9.i reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        h hVar = this.f20670t;
        Object objC = hVar.f20668d;
        long jC = reader.c();
        while (true) {
            int iF = ((a) reader.f26186c).f();
            if (iF == -1) {
                reader.m(jC);
                return objC;
            }
            if (iF == 1) {
                objC = hVar.c(reader);
            } else {
                reader.v(iF);
            }
        }
    }

    @Override // gm.h
    public final void e(c7.c writer, Object obj) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (obj != null) {
            h hVar = this.f20670t;
            if (!Intrinsics.areEqual(obj, hVar.f20668d)) {
                hVar.f(writer, 1, obj);
            }
        }
    }

    @Override // gm.h
    public final int g(Object obj) {
        if (obj != null) {
            h hVar = this.f20670t;
            if (!Intrinsics.areEqual(obj, hVar.f20668d)) {
                return hVar.h(1, obj);
            }
        }
        return 0;
    }
}
