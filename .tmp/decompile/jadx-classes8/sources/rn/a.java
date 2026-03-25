package rn;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.bubble.sharp.model.SearchResultBody;
import com.kakao.talk.bubble.sharp.model.ShareMessageAttachment;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BrandSearchViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001b\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lrn/a;", "Lrn/t;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "<init>", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)V", "Landroid/view/ViewGroup;", "layout", "", "g", "(Landroid/view/ViewGroup;)V", "R", "", "", "p", "()Ljava/util/Map;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a extends t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Activity activity, ShareMessageAttachment shareMessageAttachment, com.kakao.talk.db.model.chatlog.c cVar) {
        super(activity, shareMessageAttachment, cVar);
        Intrinsics.j(activity, "activity");
        Intrinsics.j(shareMessageAttachment, "attachment");
    }

    @Override // rn.t
    public void R(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        SearchResultBody searchResultBodyN = n(0);
        if (searchResultBodyN == null) {
            return;
        }
        String title = searchResultBodyN.getTitle();
        String description = searchResultBodyN.getDescription();
        String imageUrl = searchResultBodyN.getImageUrl();
        View childAt = layout.getChildAt(0);
        ImageView imageView = (ImageView) childAt.findViewById(2131367124);
        if (imageUrl != null) {
            Context context = childAt.getContext();
            Intrinsics.i(context, "getContext(...)");
            Intrinsics.g(imageView);
            t.D(this, context, imageUrl, imageView, searchResultBodyN.D(), searchResultBodyN.m(), 2131231640, null, 64, null);
        }
        TextView textView = (TextView) childAt.findViewById(2131367154);
        if (title == null || title.length() == 0) {
            Intrinsics.g(textView);
            s50.h.e(textView);
        } else {
            Intrinsics.g(textView);
            s50.h.o(textView);
        }
        if (description.length() == 0) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            Intrinsics.h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) (11 * Resources.getSystem().getDisplayMetrics().density);
        } else {
            ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
            Intrinsics.h(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = (int) (5 * Resources.getSystem().getDisplayMetrics().density);
        }
        textView.setText(title);
        TextView textView2 = (TextView) childAt.findViewById(2131363190);
        if (description.length() == 0) {
            Intrinsics.g(textView2);
            s50.h.e(textView2);
        } else {
            Intrinsics.g(textView2);
            s50.h.o(textView2);
        }
        if (title == null || title.length() == 0) {
            ViewGroup.LayoutParams layoutParams3 = textView2.getLayoutParams();
            Intrinsics.h(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = (int) (11 * Resources.getSystem().getDisplayMetrics().density);
        } else {
            ViewGroup.LayoutParams layoutParams4 = textView2.getLayoutParams();
            Intrinsics.h(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = 0;
        }
        textView2.setText(description);
        if ((title == null || title.length() == 0) && description.length() == 0) {
            ViewGroup.LayoutParams layoutParams5 = layout.getLayoutParams();
            Intrinsics.h(layoutParams5, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = (int) (11 * Resources.getSystem().getDisplayMetrics().density);
        } else {
            ViewGroup.LayoutParams layoutParams6 = layout.getLayoutParams();
            Intrinsics.h(layoutParams6, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin = 0;
        }
        Map<String, String> mapL = kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "r1"), TuplesKt.a("text", t())});
        ImageView imageView2 = (ImageView) childAt.findViewById(2131363243);
        if (searchResultBodyN.E()) {
            imageView2.setVisibility(0);
            imageView2.getLayoutParams().width = imageView.getLayoutParams().width;
            imageView2.getLayoutParams().height = imageView.getLayoutParams().height;
            Intrinsics.g(imageView2);
            H(imageView2, searchResultBodyN, mapL);
        } else {
            imageView2.setVisibility(8);
            Intrinsics.g(imageView);
            H(imageView, searchResultBodyN, mapL);
        }
        Intrinsics.g(childAt);
        H(childAt, searchResultBodyN, mapL);
    }

    @Override // rn.t
    public void g(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.removeAllViews();
        layout.addView(getInflater().inflate(2131558975, layout, false));
    }

    @Override // rn.t
    public Map<String, String> p() {
        return kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "k"), TuplesKt.a("text", t())});
    }
}
