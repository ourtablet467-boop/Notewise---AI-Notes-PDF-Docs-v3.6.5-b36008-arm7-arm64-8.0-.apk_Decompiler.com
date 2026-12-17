package ms;

import com.yygg.note.app.note.scrollbar.ScrollbarView;
import java.time.Duration;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f29376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ScrollbarView f29377c;

    public /* synthetic */ b(ScrollbarView scrollbarView, int i11) {
        this.f29376b = i11;
        this.f29377c = scrollbarView;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f29376b;
        ScrollbarView scrollbarView = this.f29377c;
        switch (i11) {
            case 0:
                scrollbarView.f15169m = null;
                if (scrollbarView.isAttachedToWindow()) {
                    scrollbarView.post(new b(scrollbarView, 1));
                    scrollbarView.f15170n = scrollbarView.f15161d.a(new b(scrollbarView, 2), ScrollbarView.f15160o);
                }
                break;
            case 1:
                Duration duration = ScrollbarView.f15160o;
                scrollbarView.setActivated(false);
                break;
            case 2:
                scrollbarView.f15170n = null;
                if (scrollbarView.isAttachedToWindow()) {
                    scrollbarView.post(new b(scrollbarView, 3));
                }
                break;
            default:
                Duration duration2 = ScrollbarView.f15160o;
                if (!scrollbarView.isActivated()) {
                    scrollbarView.setVisibility(8);
                }
                break;
        }
    }
}
