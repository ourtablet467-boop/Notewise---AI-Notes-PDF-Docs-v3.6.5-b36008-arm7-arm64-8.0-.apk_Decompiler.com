package jo;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import uc.f1;
import uc.h2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements tc.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f25218c;

    public /* synthetic */ n(int i11, ArrayList arrayList) {
        this.f25217b = i11;
        this.f25218c = arrayList;
    }

    @Override // tc.k, java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f25217b) {
            case 0:
                return f1.n(this.f25218c);
            case 1:
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = this.f25218c;
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj2 = arrayList.get(i11);
                    i11++;
                    ((File) obj2).delete();
                }
                return bool;
            default:
                return new Pair(h2.l(this.f25218c), (Boolean) ((Pair) obj).second);
        }
    }
}
