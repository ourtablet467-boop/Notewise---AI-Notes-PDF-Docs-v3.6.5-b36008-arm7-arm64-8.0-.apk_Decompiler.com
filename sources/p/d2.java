package p;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d2 extends o1 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f33777n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f33778o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a2 f33779p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public o.m f33780q;

    public d2(Context context, boolean z5) {
        super(context, z5);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f33777n = 21;
            this.f33778o = 22;
        } else {
            this.f33777n = 22;
            this.f33778o = 21;
        }
    }

    @Override // p.o1, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        o.h hVar;
        int headersCount;
        int iPointToPosition;
        int i11;
        if (this.f33779p != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                hVar = (o.h) headerViewListAdapter.getWrappedAdapter();
            } else {
                hVar = (o.h) adapter;
                headersCount = 0;
            }
            o.m mVarB = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i11 = iPointToPosition - headersCount) < 0 || i11 >= hVar.getCount()) ? null : hVar.getItem(i11);
            o.m mVar = this.f33780q;
            if (mVar != mVarB) {
                o.k kVar = hVar.f31166a;
                if (mVar != null) {
                    this.f33779p.d(kVar, mVar);
                }
                this.f33780q = mVarB;
                if (mVarB != null) {
                    this.f33779p.f(kVar, mVarB);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i11, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i11 == this.f33777n) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i11 != this.f33778o) {
            return super.onKeyDown(i11, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (o.h) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (o.h) adapter).f31166a.c(false);
        return true;
    }

    public void setHoverListener(a2 a2Var) {
        this.f33779p = a2Var;
    }

    @Override // p.o1, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
