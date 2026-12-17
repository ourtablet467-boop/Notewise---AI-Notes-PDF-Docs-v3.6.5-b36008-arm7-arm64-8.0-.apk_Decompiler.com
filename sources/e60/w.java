package e60;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import na.fe;
import na.rc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class w implements a60.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17906a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f17908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f17909d;

    public w(String serialName, Object objectInstance) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(objectInstance, "objectInstance");
        this.f17907b = objectInstance;
        this.f17908c = p40.s.f34277b;
        this.f17909d = rc.a(o40.f.f31488b, new a60.b(2, (Object) serialName, (Object) this));
    }

    @Override // a60.a
    public final Object deserialize(d60.c decoder) {
        switch (this.f17906a) {
            case 0:
                Enum[] enumArr = (Enum[]) this.f17907b;
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                int iS = decoder.s(getDescriptor());
                if (iS >= 0 && iS < enumArr.length) {
                    return enumArr[iS];
                }
                throw new SerializationException(iS + " is not among valid " + getDescriptor().a() + " enum values, values size is " + enumArr.length);
            default:
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                c60.f descriptor = getDescriptor();
                d60.a aVarA = decoder.a(descriptor);
                int iC = aVarA.C(getDescriptor());
                if (iC != -1) {
                    throw new SerializationException(n2.q.g(iC, "Unexpected index "));
                }
                aVarA.c(descriptor);
                return this.f17907b;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, o40.e] */
    @Override // a60.a
    public final c60.f getDescriptor() {
        switch (this.f17906a) {
            case 0:
                return (c60.f) ((o40.l) this.f17909d).getValue();
            default:
                return (c60.f) this.f17909d.getValue();
        }
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object value) {
        switch (this.f17906a) {
            case 0:
                Enum value2 = (Enum) value;
                Intrinsics.checkNotNullParameter(encoder, "encoder");
                Intrinsics.checkNotNullParameter(value2, "value");
                Enum[] enumArr = (Enum[]) this.f17907b;
                int iR = p40.i.r(enumArr, value2);
                if (iR != -1) {
                    encoder.u(getDescriptor(), iR);
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(value2);
                sb2.append(" is not a valid enum ");
                sb2.append(getDescriptor().a());
                sb2.append(", must be one of ");
                String string = Arrays.toString(enumArr);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb2.append(string);
                throw new SerializationException(sb2.toString());
            default:
                Intrinsics.checkNotNullParameter(encoder, "encoder");
                Intrinsics.checkNotNullParameter(value, "value");
                encoder.a(getDescriptor()).c(getDescriptor());
                return;
        }
    }

    public String toString() {
        switch (this.f17906a) {
            case 0:
                return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().a() + '>';
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w(String serialName, Object objectInstance, Annotation[] classAnnotations) {
        this(serialName, objectInstance);
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(objectInstance, "objectInstance");
        Intrinsics.checkNotNullParameter(classAnnotations, "classAnnotations");
        this.f17908c = fe.a(classAnnotations);
    }

    public w(String serialName, Enum[] values) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        this.f17907b = values;
        this.f17909d = rc.b(new a60.b(1, serialName, (Object) this));
    }
}
