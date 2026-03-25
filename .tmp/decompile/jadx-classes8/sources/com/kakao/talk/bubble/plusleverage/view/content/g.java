package com.kakao.talk.bubble.plusleverage.view.content;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageAttachment;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButtonListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusCatalogListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusHeader;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
import com.kakao.talk.bubble.plusleverage.model.content.PlusCatalogContent;
import com.kakao.talk.bubble.plusleverage.view.NonScrollableGridLayoutManager;
import eA.M;
import in.y;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C2804o0;

/* JADX INFO: compiled from: PlusCatalogViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0002$%B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\fJ\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\fJ\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\fR\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/g;", "Lcom/kakao/talk/bubble/plusleverage/view/content/n;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;)V", "Landroid/view/ViewGroup;", "layout", "", "z1", "(Landroid/view/ViewGroup;)V", "x1", "w1", "G1", "C1", "B1", "y", "p1", "y1", "D1", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCatalogContent;", "v", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCatalogContent;", "content", "Lin/y;", "w", "Lin/y;", "thumbnailListLayout", "Lin/a;", "x", "Lkotlin/Lazy;", "A1", "()Lin/a;", "adapter", "b", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class g extends n {
    public static final int z = 8;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final PlusCatalogContent content;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final y thumbnailListLayout;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Lazy adapter;

    /* JADX INFO: compiled from: PlusCatalogViewItem.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/g$a;", "", "", "a", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        void a();
    }

    /* JADX INFO: compiled from: PlusCatalogViewItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c extends AdaptedFunctionReference implements Function2<View, PlusLink, Unit> {
        public c(Object obj) {
            super(2, obj, g.class, "setClickListener", "setClickListener(Landroid/view/View;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;Z)V", 0);
        }

        public final void a(View view, PlusLink plusLink) {
            n.W0((g) ((AdaptedFunctionReference) this).receiver, view, plusLink, false, 4, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((View) obj, (PlusLink) obj2);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: PlusCatalogViewItem.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"com/kakao/talk/bubble/plusleverage/view/content/g$d", "Landroidx/recyclerview/widget/GridLayoutManager$c;", "", "position", "f", "(I)I", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends GridLayoutManager.c {
        public d() {
        }

        public int f(int position) {
            return (g.this.A1().getItemCount() % 2 == 0 || position != 0) ? 1 : 2;
        }
    }

    /* JADX INFO: compiled from: PlusCatalogViewItem.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kakao/talk/bubble/plusleverage/view/content/g$e", "Lin/y$b;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "thumbnail", "", "viewItem", "", "a", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Ljava/lang/Object;)F", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class e implements y.b {
        public e() {
        }

        @Override // in.y.b
        public float a(PlusThumbnail thumbnail, Object viewItem) {
            Intrinsics.j(viewItem, "viewItem");
            float width = (thumbnail == null || thumbnail.getWidth() == 0) ? 1.0f : thumbnail.getWidth() / thumbnail.getHeight();
            if (g.this.content.n()) {
                return 1.0f;
            }
            return ((g) viewItem).c0() ? Math.min(Math.max(width, 0.5f), 4.0f) : (thumbnail == null || !thumbnail.h()) ? Math.min(Math.max(width, 0.5f), 3.0f) : g.this.getContext().getResources().getDimensionPixelSize(2131165350) / ((int) (38 * Resources.getSystem().getDisplayMetrics().density));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, PlusLeverageAttachment plusLeverageAttachment) {
        super(context, plusLeverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(plusLeverageAttachment, "leverageAttachment");
        PlusContent content = plusLeverageAttachment.getContent();
        Intrinsics.h(content, "null cannot be cast to non-null type com.kakao.talk.bubble.plusleverage.model.content.PlusCatalogContent");
        PlusCatalogContent plusCatalogContent = (PlusCatalogContent) content;
        this.content = plusCatalogContent;
        this.thumbnailListLayout = new y(plusCatalogContent.getThumbnailCount(), plusCatalogContent.m());
        this.adapter = LazyKt__LazyJVMKt.b(new Function0() { // from class: jn.d
            public final Object invoke() {
                return com.kakao.talk.bubble.plusleverage.view.content.g.v1(this.C);
            }
        });
    }

    private final void B1(ViewGroup layout) {
        ViewGroup viewGroup;
        View viewFindViewById = layout.findViewById(2131362321);
        if (viewFindViewById == null || (viewGroup = (ViewGroup) layout.findViewById(2131362533)) == null) {
            return;
        }
        l1(viewGroup, this.content.h(), this.content.getButtonType());
        List<PlusButtonListItem> listH = this.content.h();
        if (listH == null || listH.isEmpty()) {
            return;
        }
        viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), 0, viewFindViewById.getPaddingRight(), (int) (11 * Resources.getSystem().getDisplayMetrics().density));
    }

    private final void C1(ViewGroup layout) {
        TextView textView;
        String strA;
        String strD;
        PlusHeader header = this.content.getHeader();
        if (header == null || !header.isValid()) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) layout.findViewById(2131364992);
        TextView textView2 = (TextView) viewGroup.findViewById(2131364994);
        if (textView2 == null || (textView = (TextView) viewGroup.findViewById(2131364993)) == null) {
            return;
        }
        PlusHeader header2 = this.content.getHeader();
        n.W0(this, viewGroup, header2 != null ? header2.getLink() : null, false, 4, null);
        PlusHeader header3 = this.content.getHeader();
        if (header3 != null && (strD = header3.d()) != null) {
            s50.h.o(textView2);
            textView2.setText(strD);
        }
        PlusHeader header4 = this.content.getHeader();
        if (header4 == null || (strA = header4.a()) == null) {
            return;
        }
        s50.h.o(textView);
        textView.setText(strA);
    }

    public static final Unit E1(final g gVar, View view) {
        C2804o0 c2804o0;
        com.kakao.talk.db.model.chatlog.c chatLog;
        Intrinsics.j(view, "it");
        com.kakao.talk.db.model.chatlog.c chatLog2 = gVar.getChatLog();
        if (chatLog2 != null && (c2804o0 = chatLog2.v) != null && !c2804o0.I() && (chatLog = gVar.getChatLog()) != null && gVar.J().getLastLogId() == chatLog.getId()) {
            Tp.a aVar = Tp.a.a;
            com.kakao.talk.db.model.chatlog.c chatLog3 = gVar.getChatLog();
            aVar.b(new M(8, chatLog3 != null ? Long.valueOf(chatLog3.getId()) : null, new a() { // from class: jn.f
                @Override // com.kakao.talk.bubble.plusleverage.view.content.g.a
                public final void a() {
                    com.kakao.talk.bubble.plusleverage.view.content.g.F1(this.a);
                }
            }));
        }
        return Unit.a;
    }

    public static final void F1(g gVar) {
        C2804o0 c2804o0;
        com.kakao.talk.db.model.chatlog.c chatLog = gVar.getChatLog();
        if (chatLog == null || (c2804o0 = chatLog.v) == null) {
            return;
        }
        c2804o0.w0(true);
    }

    private final void G1(ViewGroup layout) {
        this.thumbnailListLayout.k(new e());
        this.thumbnailListLayout.e(layout, this);
        y.g(this.thumbnailListLayout, layout, false, this, null, false, 24, null);
    }

    public static final in.a v1(g gVar) {
        return new in.a(new c(gVar), gVar.getOnLongClickListener());
    }

    private final void w1(ViewGroup layout) {
        View viewInflate = getInflater().inflate(2131558931, layout, false);
        layout.addView(viewInflate);
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(2131362533);
        if (viewGroup == null) {
            return;
        }
        w(viewGroup, this.content.h(), this.content.getButtonType());
    }

    private final void x1(ViewGroup layout) {
        View viewInflate = getInflater().inflate(2131559971, layout, false);
        if (viewInflate != null) {
            layout.addView(viewInflate);
        }
    }

    private final void z1(ViewGroup layout) {
        this.thumbnailListLayout.a(getInflater(), layout);
    }

    public final in.a A1() {
        return (in.a) this.adapter.getValue();
    }

    public final void D1(ViewGroup layout) {
        A1().w(this.content.j());
        RecyclerView recyclerViewFindViewById = layout.findViewById(2131364983);
        if (recyclerViewFindViewById != null) {
            bU.m.i(recyclerViewFindViewById, new Function1() { // from class: jn.e
                public final Object invoke(Object obj) {
                    return com.kakao.talk.bubble.plusleverage.view.content.g.E1(this.C, (View) obj);
                }
            });
        }
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void p1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        G1(layout);
        C1(layout);
        D1(layout);
        B1(layout);
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void y(ViewGroup layout) {
        LinearLayout linearLayout;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.j(layout, "layout");
        if (c0() && (linearLayout = (LinearLayout) layout.findViewById(2131362947)) != null && (layoutParams = linearLayout.getLayoutParams()) != null) {
            layoutParams.width = getContext().getResources().getConfiguration().orientation == 1 ? -1 : r50.i.a.i(getContext()) - ((int) (53 * Resources.getSystem().getDisplayMetrics().density));
        }
        z1(layout);
        x1(layout);
        y1(layout);
        w1(layout);
    }

    public final void y1(ViewGroup layout) {
        View viewInflate = getInflater().inflate(2131559961, layout, false);
        if (viewInflate != null) {
            RecyclerView recyclerViewFindViewById = viewInflate.findViewById(2131364983);
            if (recyclerViewFindViewById != null) {
                recyclerViewFindViewById.setAdapter(A1());
                Context context = recyclerViewFindViewById.getContext();
                Intrinsics.i(context, "getContext(...)");
                NonScrollableGridLayoutManager nonScrollableGridLayoutManager = new NonScrollableGridLayoutManager(context, 2, 0, false, 12, null);
                nonScrollableGridLayoutManager.H(new d());
                recyclerViewFindViewById.setLayoutManager(nonScrollableGridLayoutManager);
                List<PlusCatalogListItem> listJ = this.content.j();
                recyclerViewFindViewById.addItemDecoration(new hn.a(listJ != null ? listJ.size() : 0));
            }
            layout.addView(viewInflate);
        }
    }
}
