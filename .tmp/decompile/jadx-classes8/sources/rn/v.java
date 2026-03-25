package rn;

import android.app.Activity;
import android.content.Context;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.sharp.model.SearchResultBody;
import com.kakao.talk.bubble.sharp.model.SearchResultHeader;
import com.kakao.talk.bubble.sharp.model.ShareMessageAttachment;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: SimpleSearchViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lrn/v;", "Lrn/t;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "shareMessageAttachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "<init>", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)V", "Landroid/view/ViewGroup;", "layout", "", "g", "(Landroid/view/ViewGroup;)V", "R", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class v extends t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Activity activity, ShareMessageAttachment shareMessageAttachment, com.kakao.talk.db.model.chatlog.c cVar) {
        super(activity, shareMessageAttachment, cVar);
        Intrinsics.j(activity, "activity");
        Intrinsics.j(shareMessageAttachment, "shareMessageAttachment");
    }

    @Override // rn.t
    public void R(ViewGroup layout) {
        SearchResultHeader.SearchResultHeaderImage headerImages;
        Intrinsics.j(layout, "layout");
        SearchResultBody searchResultBodyN = n(0);
        if (searchResultBodyN == null) {
            return;
        }
        String title = searchResultBodyN.getTitle();
        String defaultDescription = searchResultBodyN.getDefaultDescription();
        View childAt = layout.getChildAt(0);
        ImageView imageView = (ImageView) childAt.findViewById(2131366222);
        SearchResultHeader contentHeader = getAttachment().getContentHeader();
        if (contentHeader != null && (headerImages = contentHeader.getHeaderImages()) != null) {
            imageView.setVisibility(0);
            Context context = layout.getContext();
            Intrinsics.i(context, "getContext(...)");
            String imageUrl = headerImages.getImageUrl();
            if (imageUrl == null) {
                imageUrl = "";
            }
            Intrinsics.g(imageView);
            t.D(this, context, imageUrl, imageView, headerImages.f(), headerImages.c(), 2131231640, null, 64, null);
            H(imageView, headerImages, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "i1")}));
        }
        ((TextView) childAt.findViewById(2131367154)).setText(Html.fromHtml(title));
        TextView textView = (TextView) childAt.findViewById(2131363190);
        if (defaultDescription == null || StringsKt__StringsKt.z0(defaultDescription)) {
            textView.setVisibility(8);
        } else {
            textView.setText(defaultDescription);
        }
        View viewFindViewById = childAt.findViewById(2131366219);
        Intrinsics.g(viewFindViewById);
        H(viewFindViewById, searchResultBodyN, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "r1"), TuplesKt.a("text", t())}));
        childAt.setContentDescription(title + "," + defaultDescription + "," + App.I.a().getResources().getString(2132025485));
    }

    @Override // rn.t
    public void g(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.removeAllViews();
        layout.addView(getInflater().inflate(2131558985, layout, false));
    }
}
