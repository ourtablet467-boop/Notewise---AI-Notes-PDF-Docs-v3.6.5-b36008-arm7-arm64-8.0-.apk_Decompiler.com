package dw;

import android.app.Dialog;
import android.view.View;
import android.view.ViewTreeObserver;
import com.yygg.note.app.note.selectioncontrol.block.BlockSelectionControlDetailsDialogFragment;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class s2 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f17225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f17226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f17227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1.u f17228e;

    public /* synthetic */ s2(s1.u uVar, View view, Dialog dialog, int i11) {
        this.f17225b = i11;
        this.f17228e = uVar;
        this.f17226c = view;
        this.f17227d = dialog;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f17225b) {
            case 0:
                this.f17226c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                ((t2) this.f17228e).y0(this.f17227d);
                break;
            default:
                this.f17226c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                ((BlockSelectionControlDetailsDialogFragment) this.f17228e).P0(this.f17227d);
                break;
        }
    }
}
