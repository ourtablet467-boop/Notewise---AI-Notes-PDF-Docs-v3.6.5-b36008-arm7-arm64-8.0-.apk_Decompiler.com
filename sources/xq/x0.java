package xq;

import com.yygg.note.app.note.NotePageContainerFragment;
import cy.w3;
import java.time.Duration;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x0 implements Predicate {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f45552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ mr.e f45553c;

    public /* synthetic */ x0(mr.e eVar, int i11) {
        this.f45552b = i11;
        this.f45553c = eVar;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i11 = this.f45552b;
        mr.e eVar = this.f45553c;
        w3 w3Var = (w3) obj;
        switch (i11) {
            case 0:
                Duration duration = NotePageContainerFragment.f15044k1;
                return w3Var.getPageNumber() == eVar.f29358d.intValue();
            default:
                Duration duration2 = NotePageContainerFragment.f15044k1;
                return w3Var.getPageId().equals(eVar.f29357c);
        }
    }
}
