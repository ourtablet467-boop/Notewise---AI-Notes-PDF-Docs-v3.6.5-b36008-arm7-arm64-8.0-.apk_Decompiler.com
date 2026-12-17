package j50;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class m implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d50.a f24857c;

    public m(i sequence, d50.a transformer, int i11) {
        this.f24855a = i11;
        switch (i11) {
            case 1:
                Intrinsics.checkNotNullParameter(sequence, "sequence");
                Intrinsics.checkNotNullParameter(transformer, "transformer");
                this.f24856b = sequence;
                this.f24857c = transformer;
                break;
            default:
                Intrinsics.checkNotNullParameter(sequence, "sequence");
                Intrinsics.checkNotNullParameter(transformer, "predicate");
                this.f24856b = sequence;
                this.f24857c = transformer;
                break;
        }
    }

    @Override // j50.i
    public final Iterator iterator() {
        switch (this.f24855a) {
            case 0:
                return new f(this);
            case 1:
                return new n(this);
            default:
                return new h(this);
        }
    }

    public m(d50.a getNextValue, Function0 getInitialValue) {
        this.f24855a = 2;
        Intrinsics.checkNotNullParameter(getInitialValue, "getInitialValue");
        Intrinsics.checkNotNullParameter(getNextValue, "getNextValue");
        this.f24856b = getInitialValue;
        this.f24857c = getNextValue;
    }
}
