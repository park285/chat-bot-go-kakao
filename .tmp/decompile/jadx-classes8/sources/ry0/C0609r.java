package ry0;

import Bq.MediaPreviewItem;
import Bq.g;
import E7.d;
import Kp.l;
import Qp.e;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.format.DateUtils;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t;
import com.bumptech.glide.j;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C3283d;
import s50.h;

/* JADX INFO: renamed from: Dq.r, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaSelectedPreviewAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0007\u0018\u0000 \"2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002#$B/\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u001b\u0010\u001cR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\t\u0010 ¨\u0006%"}, d2 = {"LDq/r;", "Landroidx/recyclerview/widget/t;", "LBq/b;", "LDq/r$b;", "Lkotlin/Function1;", "", "onItemClick", "", "", "isSentMedia", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "A", "(Landroid/view/ViewGroup;I)LDq/r$b;", "holder", "position", "", "", "payloads", "w", "(LDq/r$b;ILjava/util/List;)V", "v", "(LDq/r$b;I)V", "B", "()V", "C", "Lkotlin/jvm/functions/Function1;", "getOnItemClick", "()Lkotlin/jvm/functions/Function1;", "D", "E", "b", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0609r extends t<MediaPreviewItem, b> {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Function1<MediaPreviewItem, Unit> onItemClick;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Function1<String, Boolean> isSentMedia;

    /* JADX INFO: renamed from: Dq.r$b */
    /* JADX INFO: compiled from: MediaSelectedPreviewAdapter.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"LDq/r$b;", "Landroidx/recyclerview/widget/RecyclerView$F;", "LQp/e;", "binding", "<init>", "(LQp/e;)V", "LBq/b;", "item", "", "n0", "(LBq/b;)V", "", "isVisible", "v0", "(Z)V", "", "itemCount", "u0", "(LBq/b;I)V", "Landroid/net/Uri;", "uri", "", "dateModified", "q0", "(Landroid/net/Uri;J)V", "C", "LQp/e;", "p0", "()LQp/e;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b extends RecyclerView.F {

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final e binding;

        /* JADX INFO: renamed from: Dq.r$b$a */
        /* JADX INFO: compiled from: MediaSelectedPreviewAdapter.kt */
        @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Dq/r$b$a", "Landroid/view/View$AccessibilityDelegate;", "Landroid/view/View;", "host", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a extends View.AccessibilityDelegate {
            public final /* synthetic */ int a;
            public final /* synthetic */ b b;
            public final /* synthetic */ MediaPreviewItem c;

            public a(int i, b bVar, MediaPreviewItem mediaPreviewItem) {
                this.a = i;
                this.b = bVar;
                this.c = mediaPreviewItem;
            }

            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                String string;
                Intrinsics.j(host, "host");
                Intrinsics.j(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                if (this.a == 1) {
                    string = ((RecyclerView.F) this.b).itemView.getContext().getString(this.c.getMediaType() == g.VIDEO ? l.q : l.o);
                } else {
                    string = ((RecyclerView.F) this.b).itemView.getContext().getString(this.c.getMediaType() == g.VIDEO ? l.r : l.p, Integer.valueOf(this.b.getBindingAdapterPosition() + 1));
                }
                Intrinsics.g(string);
                info.setContentDescription(string);
                info.setHintText(DateUtils.formatDateTime(((RecyclerView.F) this.b).itemView.getContext(), this.c.getDateModified() * ((long) 1000), 81));
                info.setClassName(Button.class.getName());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e eVar) {
            super(eVar.getRoot());
            Intrinsics.j(eVar, "binding");
            this.binding = eVar;
        }

        public final void n0(MediaPreviewItem item) {
            Intrinsics.j(item, "item");
            if (!item.getIsGif()) {
                q0(item.getUri(), item.getDateModified());
                return;
            }
            if (item.getUri() != null) {
                try {
                    C3283d c3283d = C3283d.a;
                    Context context = ((RecyclerView.F) this).itemView.getContext();
                    Intrinsics.i(context, "getContext(...)");
                    float f = 46;
                    Bitmap bitmapV = c3283d.v(context, item.getUri(), new Size((int) (Resources.getSystem().getDisplayMetrics().density * f), (int) (f * Resources.getSystem().getDisplayMetrics().density)));
                    if (bitmapV != null) {
                        this.binding.c.setImageBitmap(bitmapV);
                    }
                } catch (Exception unused) {
                }
            }
        }

        /* JADX INFO: renamed from: p0, reason: from getter */
        public final e getBinding() {
            return this.binding;
        }

        public final void q0(Uri uri, long dateModified) {
            j jVarH = com.bumptech.glide.b.w(this.binding.c).h();
            StringBuilder sb = new StringBuilder();
            sb.append(uri);
            sb.append(dateModified);
            j jVarD = jVarH.n0(new d(sb.toString())).O0(uri).d();
            Intrinsics.i(jVarD, "centerCrop(...)");
            j jVar = jVarD;
            jVar.Z0(jVar.E0().o0(0.3f)).K0(this.binding.c);
        }

        public final void u0(MediaPreviewItem item, int itemCount) {
            Intrinsics.j(item, "item");
            ((RecyclerView.F) this).itemView.setAccessibilityDelegate(new a(itemCount, this, item));
        }

        public final void v0(boolean isVisible) {
            View view = this.binding.b;
            Intrinsics.i(view, "sentMediaBar");
            h.p(view, isVisible);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0609r(Function1<? super MediaPreviewItem, Unit> function1, Function1<? super String, Boolean> function12) {
        super(new C0605n());
        Intrinsics.j(function1, "onItemClick");
        Intrinsics.j(function12, "isSentMedia");
        this.onItemClick = function1;
        this.isSentMedia = function12;
    }

    public static final void x(C0609r c0609r, MediaPreviewItem mediaPreviewItem, View view) {
        Function1<MediaPreviewItem, Unit> function1 = c0609r.onItemClick;
        Intrinsics.g(mediaPreviewItem);
        function1.invoke(mediaPreviewItem);
    }

    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.j(parent, "parent");
        e eVarC = e.c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.i(eVarC, "inflate(...)");
        return new b(eVarC);
    }

    public final void B() {
        try {
            Result.Companion companion = Result.D;
            notifyItemRangeChanged(0, getItemCount(), 1);
            Result.b(Unit.a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            Result.b(ResultKt.a(th));
        }
    }

    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, int position) {
        Intrinsics.j(holder, "holder");
        final MediaPreviewItem mediaPreviewItem = (MediaPreviewItem) getItem(position);
        Intrinsics.g(mediaPreviewItem);
        holder.n0(mediaPreviewItem);
        holder.u0(mediaPreviewItem, getItemCount());
        holder.v0(((Boolean) this.isSentMedia.invoke(String.valueOf(mediaPreviewItem.getId()))).booleanValue());
        holder.getBinding().getRoot().setOnClickListener(new View.OnClickListener() { // from class: Dq.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0609r.x(this.C, mediaPreviewItem, view);
            }
        });
    }

    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, int position, List<Object> payloads) {
        Intrinsics.j(holder, "holder");
        Intrinsics.j(payloads, "payloads");
        if (payloads.isEmpty()) {
            super/*androidx.recyclerview.widget.RecyclerView.h*/.onBindViewHolder(holder, position, payloads);
            return;
        }
        Iterator<T> it = payloads.iterator();
        while (it.hasNext()) {
            if (Intrinsics.e(it.next(), 1)) {
                Object item = getItem(position);
                Intrinsics.i(item, "getItem(...)");
                holder.u0((MediaPreviewItem) item, getItemCount());
            }
        }
    }
}
