package gm;

import com.revenuecat.purchases.strings.TTnD.CqsJUZKtUNme;
import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import la.z8;
import o40.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f20652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f20653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f20654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f20655i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f20656j;
    public static final c k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c f20657l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f20658m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f20659n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final c f20660o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final k f20661p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final c f20662q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final c f20663r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final l f20664s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f20665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i50.c f20666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f20667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f20668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f20669e;

    /* JADX WARN: Illegal instructions before constructor call */
    public h(Class type) {
        d fieldEncoding = d.LENGTH_DELIMITED;
        p syntax = p.PROTO_3;
        Intrinsics.checkNotNullParameter(fieldEncoding, "fieldEncoding");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(syntax, "syntax");
        Intrinsics.checkNotNullParameter(type, "<this>");
        this(fieldEncoding, Reflection.getOrCreateKotlinClass(type), syntax, (Object) null);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final n a() {
        n nVar = this.f20669e;
        if (nVar != null) {
            return nVar;
        }
        throw new UnsupportedOperationException("Can't create a repeated adapter from a repeated or packed adapter.");
    }

    public Object b(a reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        k9.i iVar = reader.f20637j;
        if (iVar == null) {
            iVar = new k9.i(reader);
            reader.f20637j = iVar;
        }
        return c(iVar);
    }

    public abstract Object c(k9.i iVar);

    public final Object d(byte[] source) {
        Intrinsics.checkNotNullParameter(source, "bytes");
        int length = source.length;
        Intrinsics.checkNotNullParameter(source, "source");
        return b(new a(length, source));
    }

    public abstract void e(c7.c cVar, Object obj);

    public void f(c7.c writer, int i11, Object obj) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (obj != null) {
            d dVar = this.f20665a;
            writer.D(i11, dVar);
            if (dVar == d.LENGTH_DELIMITED) {
                writer.F(g(obj));
            }
            e(writer, obj);
        }
    }

    public abstract int g(Object obj);

    public int h(int i11, Object obj) {
        int i12;
        if (obj == null) {
            return 0;
        }
        int iG = g(obj);
        int i13 = 5;
        if (this.f20665a == d.LENGTH_DELIMITED) {
            if ((iG & (-128)) == 0) {
                i12 = 1;
            } else if ((iG & (-16384)) == 0) {
                i12 = 2;
            } else if ((iG & (-2097152)) == 0) {
                i12 = 3;
            } else {
                i12 = (iG & (-268435456)) == 0 ? 4 : 5;
            }
            iG += i12;
        }
        d fieldEncoding = d.VARINT;
        Intrinsics.checkNotNullParameter(fieldEncoding, "fieldEncoding");
        int i14 = i11 << 3;
        if ((i14 & (-128)) == 0) {
            i13 = 1;
        } else if ((i14 & (-16384)) == 0) {
            i13 = 2;
        } else if ((i14 & (-2097152)) == 0) {
            i13 = 3;
        } else if ((i14 & (-268435456)) == 0) {
            i13 = 4;
        }
        return iG + i13;
    }

    static {
        d dVar = d.VARINT;
        i50.c orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.TYPE);
        p pVar = p.PROTO_2;
        int i11 = 32;
        c cVar = new c(dVar, orCreateKotlinClass, pVar, Boolean.FALSE, i11, 3);
        f20652f = cVar;
        Class cls = Integer.TYPE;
        int i12 = 0;
        c cVar2 = new c(dVar, Reflection.getOrCreateKotlinClass(cls), pVar, i12, i11, 8);
        f20653g = cVar2;
        new e(cVar2, 0);
        c cVar3 = new c(dVar, Reflection.getOrCreateKotlinClass(cls), pVar, i12, i11, 15);
        f20654h = cVar3;
        new e(cVar3, 0);
        new e(new c(dVar, Reflection.getOrCreateKotlinClass(cls), pVar, i12, i11, 10), 0);
        d dVar2 = d.FIXED32;
        int i13 = 32;
        int i14 = 6;
        c cVar4 = new c(dVar2, Reflection.getOrCreateKotlinClass(cls), pVar, i12, i13, i14);
        f20655i = cVar4;
        new e(cVar4, 0);
        new e(new c(dVar2, Reflection.getOrCreateKotlinClass(cls), pVar, i12, i13, i14), 0);
        Class cls2 = Long.TYPE;
        long j11 = 0L;
        int i15 = 32;
        c cVar5 = new c(dVar, Reflection.getOrCreateKotlinClass(cls2), pVar, j11, i15, 9);
        f20656j = cVar5;
        new e(cVar5, 1);
        c cVar6 = new c(dVar, Reflection.getOrCreateKotlinClass(cls2), pVar, j11, i15, 16);
        k = cVar6;
        new e(cVar6, 1);
        new e(new c(dVar, Reflection.getOrCreateKotlinClass(cls2), pVar, j11, i15, 11), 1);
        d dVar3 = d.FIXED64;
        int i16 = 7;
        c cVar7 = new c(dVar3, Reflection.getOrCreateKotlinClass(cls2), pVar, j11, i13, i16);
        f20657l = cVar7;
        new e(cVar7, 1);
        new e(new c(dVar3, Reflection.getOrCreateKotlinClass(cls2), pVar, j11, i13, i16), 1);
        c cVar8 = new c(dVar2, Reflection.getOrCreateKotlinClass(Float.TYPE), pVar, Float.valueOf(0.0f), i13, 1);
        new b(cVar8, (byte) 0);
        int i17 = 32;
        c cVar9 = new c(dVar3, Reflection.getOrCreateKotlinClass(Double.TYPE), pVar, Double.valueOf(0.0d), i17, 0);
        f20658m = cVar9;
        new b(cVar9);
        d dVar4 = d.LENGTH_DELIMITED;
        c cVar10 = new c(dVar4, Reflection.getOrCreateKotlinClass(l60.k.class), pVar, l60.k.f27200e, i17, 4);
        f20659n = cVar10;
        c cVar11 = new c(dVar4, Reflection.getOrCreateKotlinClass(String.class), pVar, "", i17, 12);
        f20660o = cVar11;
        i50.c orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(w.class);
        p pVar2 = p.PROTO_3;
        int i18 = 48;
        Object obj = null;
        new c(dVar4, orCreateKotlinClass2, pVar2, obj, i18, 5);
        f20661p = new k(dVar4, Reflection.getOrCreateKotlinClass(Map.class), pVar2, null, 48);
        f20662q = new c(dVar4, Reflection.getOrCreateKotlinClass(Map.class), pVar2, obj, i18, 13);
        f20663r = new c(dVar, Reflection.getOrCreateKotlinClass(Void.class), pVar2, null, 48, 14);
        f20664s = new l(dVar4, Reflection.getOrCreateKotlinClass(Object.class), pVar2, null, 48);
        z8.a(cVar9, "type.googleapis.com/google.protobuf.DoubleValue");
        z8.a(cVar8, "type.googleapis.com/google.protobuf.FloatValue");
        z8.a(cVar5, "type.googleapis.com/google.protobuf.Int64Value");
        z8.a(cVar6, "type.googleapis.com/google.protobuf.UInt64Value");
        z8.a(cVar2, "type.googleapis.com/google.protobuf.Int32Value");
        z8.a(cVar3, "type.googleapis.com/google.protobuf.UInt32Value");
        z8.a(cVar, "type.googleapis.com/google.protobuf.BoolValue");
        z8.a(cVar11, CqsJUZKtUNme.FWc);
        z8.a(cVar10, "type.googleapis.com/google.protobuf.BytesValue");
        try {
            new i(dVar4, Reflection.getOrCreateKotlinClass(Duration.class), pVar2, null, 48);
        } catch (NoClassDefFoundError unused) {
            new c();
        }
        try {
            new j(d.LENGTH_DELIMITED, Reflection.getOrCreateKotlinClass(Instant.class), p.PROTO_3, null, 48);
        } catch (NoClassDefFoundError unused2) {
            new c();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public h(d fieldEncoding, i50.c cVar, p syntax, Object obj) {
        d dVar;
        Intrinsics.checkNotNullParameter(fieldEncoding, "fieldEncoding");
        Intrinsics.checkNotNullParameter(syntax, "syntax");
        this.f20665a = fieldEncoding;
        this.f20666b = cVar;
        this.f20667c = syntax;
        this.f20668d = obj;
        boolean z5 = this instanceof g;
        if (!z5 && !(this instanceof n) && fieldEncoding != (dVar = d.LENGTH_DELIMITED)) {
            if (fieldEncoding == dVar) {
                throw new IllegalArgumentException("Unable to pack a length-delimited type.");
            }
            new g(this);
        }
        this.f20669e = ((this instanceof n) || z5) ? null : new n(this);
    }

    public /* synthetic */ h(d dVar, i50.c cVar, p pVar, Object obj, int i11) {
        this(dVar, cVar, pVar, (i11 & 16) != 0 ? null : obj);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(d fieldEncoding, i50.c cVar, p syntax, e20.h hVar) {
        this(fieldEncoding, cVar, syntax, (Object) hVar);
        Intrinsics.checkNotNullParameter(fieldEncoding, "fieldEncoding");
        Intrinsics.checkNotNullParameter(syntax, "syntax");
    }
}
