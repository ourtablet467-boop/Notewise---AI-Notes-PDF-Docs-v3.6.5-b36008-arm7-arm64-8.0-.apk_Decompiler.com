package bz;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yygg.note.app.R;
import com.yygg.note.app.marketplace.browse.MarketplaceBrowseFragment;
import com.yygg.note.app.marketplace.search.MarketplaceSearchFragment;
import com.yygg.note.app.note.overview.NoteOverviewDialogFragment;
import com.yygg.note.app.note.scrollbar.ScrollbarView;
import com.yygg.note.app.targetselection.TargetSelectionDialogFragment;
import fq.o;
import fq.r;
import java.time.Duration;
import java.util.ArrayList;
import na.wd;
import o.b0;
import p.e2;
import p.j0;
import p.m0;
import xq.t1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3798c;

    public /* synthetic */ d(Object obj, int i11) {
        this.f3797b = i11;
        this.f3798c = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i11 = this.f3797b;
        int i12 = 0;
        Object obj = this.f3798c;
        switch (i11) {
            case 0:
                TargetSelectionDialogFragment targetSelectionDialogFragment = (TargetSelectionDialogFragment) obj;
                ((LinearLayout) targetSelectionDialogFragment.f15581d1.f27815a).getViewTreeObserver().removeOnGlobalLayoutListener(this);
                if (targetSelectionDialogFragment.q() != null) {
                    if (targetSelectionDialogFragment.q().getWindow() != null) {
                        int i13 = targetSelectionDialogFragment.w().getDisplayMetrics().heightPixels;
                        ViewGroup.LayoutParams layoutParams = ((LinearLayout) targetSelectionDialogFragment.f15581d1.f27815a).getLayoutParams();
                        layoutParams.height = (int) Math.min(i13 * 0.9f, targetSelectionDialogFragment.w().getDimensionPixelSize(R.dimen.dialog_max_height));
                        ((LinearLayout) targetSelectionDialogFragment.f15581d1.f27815a).setLayoutParams(layoutParams);
                    }
                }
                break;
            case 1:
                MarketplaceBrowseFragment marketplaceBrowseFragment = (MarketplaceBrowseFragment) obj;
                ((LinearLayout) marketplaceBrowseFragment.H0.f5743a).getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int width = ((LinearLayout) marketplaceBrowseFragment.H0.f5743a).getWidth() - (marketplaceBrowseFragment.w().getDimensionPixelSize(R.dimen.page_margin) * 2);
                int dimensionPixelSize = marketplaceBrowseFragment.w().getDimensionPixelSize(R.dimen.marketplace_template_item_margin);
                int iMax = Math.max(2, (width + dimensionPixelSize) / (marketplaceBrowseFragment.w().getDimensionPixelSize(R.dimen.marketplace_template_item_default_width) + dimensionPixelSize));
                int i14 = (width - ((iMax - 1) * dimensionPixelSize)) / iMax;
                androidx.recyclerview.widget.a layoutManager = ((RecyclerView) marketplaceBrowseFragment.H0.f5748f).getLayoutManager();
                layoutManager.getClass();
                ((GridLayoutManager) layoutManager).B1(iMax);
                r rVar = marketplaceBrowseFragment.I0;
                if (rVar.f19393f != i14) {
                    rVar.f19393f = i14;
                    rVar.f20205a.b();
                }
                if (((RecyclerView) marketplaceBrowseFragment.H0.f5748f).getItemDecorationCount() == 0) {
                    ((RecyclerView) marketplaceBrowseFragment.H0.f5748f).i(new o(dimensionPixelSize, iMax, i12));
                }
                break;
            case 2:
                gz.c cVar = (gz.c) obj;
                if (((RecyclerView) cVar.H0.f18075g).getWidth() != 0) {
                    ((RecyclerView) cVar.H0.f18075g).getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    int iMax2 = Math.max(1, (((LinearLayout) cVar.H0.f18070b).getWidth() - (cVar.w().getDimensionPixelSize(R.dimen.page_margin) * 2)) / ((cVar.w().getDimensionPixelSize(R.dimen.page_thumbnail_in_grid_margin) * 2) + cVar.w().getDimensionPixelSize(R.dimen.smaller_page_thumbnail_in_grid_width)));
                    androidx.recyclerview.widget.a layoutManager2 = ((RecyclerView) cVar.H0.f18075g).getLayoutManager();
                    layoutManager2.getClass();
                    ((GridLayoutManager) layoutManager2).B1(iMax2);
                }
                break;
            case 3:
                MarketplaceSearchFragment marketplaceSearchFragment = (MarketplaceSearchFragment) obj;
                ((LinearLayout) marketplaceSearchFragment.G0.f5743a).getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int width2 = ((LinearLayout) marketplaceSearchFragment.G0.f5743a).getWidth() - (marketplaceSearchFragment.w().getDimensionPixelSize(R.dimen.page_margin) * 2);
                int dimensionPixelSize2 = marketplaceSearchFragment.w().getDimensionPixelSize(R.dimen.marketplace_template_item_margin);
                int iMax3 = Math.max(2, (width2 + dimensionPixelSize2) / (marketplaceSearchFragment.w().getDimensionPixelSize(R.dimen.marketplace_template_item_default_width) + dimensionPixelSize2));
                int i15 = (width2 - ((iMax3 - 1) * dimensionPixelSize2)) / iMax3;
                androidx.recyclerview.widget.a layoutManager3 = ((RecyclerView) marketplaceSearchFragment.G0.f5750h).getLayoutManager();
                layoutManager3.getClass();
                ((GridLayoutManager) layoutManager3).B1(iMax3);
                r rVar2 = marketplaceSearchFragment.H0;
                if (rVar2.f19393f != i15) {
                    rVar2.f19393f = i15;
                    rVar2.f20205a.b();
                }
                if (((RecyclerView) marketplaceSearchFragment.G0.f5750h).getItemDecorationCount() == 0) {
                    ((RecyclerView) marketplaceSearchFragment.G0.f5750h).i(new o(dimensionPixelSize2, iMax3, i12));
                }
                break;
            case 4:
                ScrollbarView scrollbarView = (ScrollbarView) obj;
                Duration duration = ScrollbarView.f15160o;
                int height = scrollbarView.k - scrollbarView.getHeight();
                if (height != scrollbarView.f15167j) {
                    scrollbarView.f15167j = height;
                    t1 t1Var = scrollbarView.f15164g;
                    if (t1Var != null) {
                        scrollbarView.c(t1Var.T());
                    }
                }
                break;
            case 5:
                mv.f fVar = (mv.f) obj;
                ((RecyclerView) fVar.K0.f35394e).getViewTreeObserver().removeOnGlobalLayoutListener(this);
                View viewK = wd.k(fVar);
                if (viewK != null) {
                    int iMax4 = Math.max(1, (int) Math.floor(((viewK.getWidth() - (fVar.w().getDimensionPixelSize(R.dimen.page_margin) * 2)) * 1.0f) / ((fVar.w().getDimensionPixelSize(R.dimen.custom_template_thumbnail_item_margin) * 2) + fVar.w().getDimensionPixelSize(R.dimen.custom_template_thumbnail_item_size))));
                    GridLayoutManager gridLayoutManager = (GridLayoutManager) ((RecyclerView) fVar.K0.f35394e).getLayoutManager();
                    gridLayoutManager.getClass();
                    gridLayoutManager.B1(iMax4);
                }
                break;
            case 6:
                o.e eVar = (o.e) obj;
                ArrayList arrayList = eVar.f31141i;
                if (eVar.a() && arrayList.size() > 0 && !((o.d) arrayList.get(0)).f31132a.f34053z) {
                    View view = eVar.f31147p;
                    if (view == null || !view.isShown()) {
                        eVar.dismiss();
                    } else {
                        int size = arrayList.size();
                        while (i12 < size) {
                            Object obj2 = arrayList.get(i12);
                            i12++;
                            ((o.d) obj2).f31132a.g();
                        }
                    }
                }
                break;
            case 7:
                b0 b0Var = (b0) obj;
                e2 e2Var = b0Var.f31120i;
                if (b0Var.a() && !e2Var.f34053z) {
                    View view2 = b0Var.f31124n;
                    if (view2 != null && view2.isShown()) {
                        e2Var.g();
                    } else {
                        b0Var.dismiss();
                    }
                }
                break;
            case 8:
                m0 m0Var = (m0) obj;
                if (!m0Var.getInternalPopup().a()) {
                    m0Var.f33867g.n(m0Var.getTextDirection(), m0Var.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = m0Var.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                break;
            case 9:
                j0 j0Var = (j0) obj;
                m0 m0Var2 = j0Var.H;
                j0Var.getClass();
                if (m0Var2.isAttachedToWindow() && m0Var2.getGlobalVisibleRect(j0Var.F)) {
                    j0Var.s();
                    j0Var.g();
                } else {
                    j0Var.dismiss();
                }
                break;
            case 10:
                tx.f fVar2 = (tx.f) obj;
                ((FrameLayout) fVar2.D0.f35392c).getViewTreeObserver().removeOnGlobalLayoutListener(this);
                fVar2.p0();
                break;
            default:
                NoteOverviewDialogFragment noteOverviewDialogFragment = (NoteOverviewDialogFragment) obj;
                ((RecyclerView) noteOverviewDialogFragment.f15119d1.f27874p).getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int iMax5 = Math.max(1, (noteOverviewDialogFragment.f15119d1.f27860a.getWidth() - (noteOverviewDialogFragment.w().getDimensionPixelSize(R.dimen.page_margin) * 2)) / ((noteOverviewDialogFragment.w().getDimensionPixelSize(R.dimen.page_thumbnail_in_grid_margin) * 2) + noteOverviewDialogFragment.w().getDimensionPixelSize(R.dimen.page_thumbnail_in_grid_width)));
                androidx.recyclerview.widget.a layoutManager4 = ((RecyclerView) noteOverviewDialogFragment.f15119d1.f27874p).getLayoutManager();
                layoutManager4.getClass();
                ((GridLayoutManager) layoutManager4).B1(iMax5);
                break;
        }
    }
}
