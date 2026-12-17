package a50;

import j50.i;
import j50.j;
import java.io.BufferedReader;
import java.util.Iterator;
import k50.e;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import oa.w0;
import v40.h;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f101b;

    public /* synthetic */ d(Object obj, int i11) {
        this.f100a = i11;
        this.f101b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [d50.b, java.lang.Object, v40.h] */
    @Override // j50.i
    public final Iterator iterator() {
        switch (this.f100a) {
            case 0:
                return new c(this);
            case 1:
                ?? block = (h) this.f101b;
                Intrinsics.checkNotNullParameter(block, "block");
                j jVar = new j();
                jVar.f24851e = w0.a(block, jVar, jVar);
                return jVar;
            case 2:
                return (Iterator) this.f101b;
            case 3:
                return new e((CharSequence) this.f101b);
            case 4:
                return ArrayIteratorKt.iterator((Object[]) this.f101b);
            default:
                return ((Iterable) this.f101b).iterator();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(d50.b bVar) {
        this.f100a = 1;
        this.f101b = (h) bVar;
    }

    public d(BufferedReader reader) {
        this.f100a = 0;
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.f101b = reader;
    }
}
