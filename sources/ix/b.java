package ix;

import com.yygg.note.app.purchase.sharedui.CloudPlansView;
import dx.t;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Predicate {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f24170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f24171c;

    public /* synthetic */ b(t tVar, int i11) {
        this.f24170b = i11;
        this.f24171c = tVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i11 = this.f24170b;
        t tVar = this.f24171c;
        dx.c cVar = (dx.c) obj;
        switch (i11) {
            case 0:
                int i12 = CloudPlansView.f15414d;
                break;
        }
        return cVar.t().equals(tVar);
    }
}
