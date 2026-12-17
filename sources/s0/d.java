package s0;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Callable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f38496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f38497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f38498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f38499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f38500f;

    public /* synthetic */ d(String str, Context context, Object obj, int i11, int i12) {
        this.f38496b = i12;
        this.f38497c = str;
        this.f38498d = context;
        this.f38500f = obj;
        this.f38499e = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f38496b) {
            case 0:
                Object[] objArr = {(c) this.f38500f};
                ArrayList arrayList = new ArrayList(1);
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
                return g.b(this.f38497c, this.f38498d, Collections.unmodifiableList(arrayList), this.f38499e);
            default:
                try {
                    return g.b(this.f38497c, this.f38498d, (List) this.f38500f, this.f38499e);
                } catch (Throwable unused) {
                    return new f(-3);
                }
        }
    }
}
