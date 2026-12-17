package uv;

import androidx.lifecycle.i0;
import com.yygg.note.app.note.toolbox.SketchToolboxFragment;
import cy.j9;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SketchToolboxFragment f41645b;

    public /* synthetic */ k(SketchToolboxFragment sketchToolboxFragment, int i11) {
        this.f41644a = i11;
        this.f41645b = sketchToolboxFragment;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        j9 j9Var = (j9) obj;
        switch (this.f41644a) {
            case 0:
                this.f41645b.M0.R(j9Var);
                break;
            default:
                i0 i0Var = this.f41645b.M0.f41664e;
                nr.m mVarP = nr.o.p();
                mVarP.l(j9Var);
                mVarP.j(nr.n.TAP_TOOL_SOURCE_DIRECT);
                i0Var.l(new gy.a((nr.o) mVarP.m19build()));
                break;
        }
    }
}
